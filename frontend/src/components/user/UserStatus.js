import React, { useEffect, useState } from 'react';
import { api } from '../../api';

export default function UserStatus() {
  const [status, setStatus] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    api.get('/api/user/status')
      .then(res => setStatus(res.data.status))
      .catch(() => setError('Failed to fetch status'));
  }, []);

  return (
    <div>
      <h2>Your Status</h2>
      {status && <div>Status: {status}</div>}
      {error && <div style={{color:'red'}}>{error}</div>}
    </div>
  );
}
