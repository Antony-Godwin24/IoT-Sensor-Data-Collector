import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import './Navbar.css';

const Navbar = () => {
  const { user, logout, isAdmin } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <Link to="/dashboard" className="navbar-brand">
          <span className="brand-icon">📊</span>
          IoT Sensor Collector
        </Link>

        <div className="navbar-links">
          {isAdmin() && (
            <Link to="/admin" className="nav-link">
              <span className="nav-icon">👑</span>
              Admin Dashboard
            </Link>
          )}
          <Link to="/dashboard" className="nav-link">
            <span className="nav-icon">📈</span>
            Dashboard
          </Link>
          <Link to="/add-data" className="nav-link">
            <span className="nav-icon">➕</span>
            Add Data
          </Link>
          <Link to="/history" className="nav-link">
            <span className="nav-icon">📜</span>
            History
          </Link>
          <Link to="/profile" className="nav-link">
            <span className="nav-icon">👤</span>
            Profile
          </Link>
          <button onClick={handleLogout} className="btn btn-danger nav-logout">
            Logout
          </button>
        </div>

        <div className="navbar-user">
          <span className="user-role">{user?.role}</span>
          <span className="user-name">{user?.username}</span>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;
