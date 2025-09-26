import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import AdminLogin from './components/admin/AdminLogin';
import PendingUsers from './components/admin/PendingUsers';
import UserLogin from './components/user/UserLogin';
import UserRegister from './components/user/UserRegister';
import UserStatus from './components/user/UserStatus';
import Navbar from './components/common/Navbar';

function App() {
  return (
    <Router>
      <Navbar />
      <Routes>
        <Route path="/admin/login" element={<AdminLogin />} />
        <Route path="/admin/pending-users" element={<PendingUsers />} />
        <Route path="/user/login" element={<UserLogin />} />
        <Route path="/user/register" element={<UserRegister />} />
        <Route path="/user/status" element={<UserStatus />} />
        <Route path="/" element={<UserLogin />} />
      </Routes>
    </Router>
  );
}

export default App;
{
  "name": "user-onboarding-frontend",
  "version": "1.0.0",
  "private": true,
  "dependencies": {
    "react": "^18.2.0",
    "react-dom": "^18.2.0",
    "react-router-dom": "^6.23.0",
    "axios": "^1.6.7"
  },
  "scripts": {
    "start": "react-scripts start",
    "build": "react-scripts build",
    "test": "react-scripts test",
    "eject": "react-scripts eject"
  }
}

