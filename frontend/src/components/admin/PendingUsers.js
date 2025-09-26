import React, { useEffect, useState } from 'react';
import { api } from '../../api';

export default function PendingUsers() {
  const [users, setUsers] = useState([]);
  const [error, setError] = useState('');

  useEffect(() => {
    api.get('/api/admin/pending-users')
      .then(res => setUsers(res.data))
      .catch(() => setError('Failed to load users'));
  }, []);

  const handleAction = (id, action) => {
    api.post(`/api/admin/${action}/${id}`)
      .then(() => setUsers(users.filter(u => u.id !== id)))
      .catch(() => setError('Action failed'));
  };

  return (
    <div>
      <h2>Pending Users</h2>
      {error && <div style={{color:'red'}}>{error}</div>}
      <ul>
        {users.map(u => (
          <li key={u.id}>
            {u.username} ({u.email})
            <button onClick={() => handleAction(u.id, 'approve')}>Approve</button>
            <button onClick={() => handleAction(u.id, 'reject')}>Reject</button>
          </li>
        ))}
      </ul>
    </div>
  );
}

