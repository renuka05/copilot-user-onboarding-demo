import React from 'react';
import { Link } from 'react-router-dom';

const Navbar = () => (
  <nav style={{ padding: '1rem', background: '#eee' }}>
    <Link to="/user/login">User Login</Link> |{' '}
    <Link to="/user/register">Register</Link> |{' '}
    <Link to="/user/status">Status</Link> |{' '}
    <Link to="/admin/login">Admin Login</Link> |{' '}
    <Link to="/admin/pending-users">Pending Users</Link>
  </nav>
);

export default Navbar;

