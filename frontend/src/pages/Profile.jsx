import React from 'react';
import Navbar from '../components/Navbar';
import { useAuth } from '../context/AuthContext';
import './Profile.css';

const Profile = () => {
  const { user } = useAuth();

  return (
    <div>
      <Navbar />
      <div className="profile-container">
        <div className="profile-card glass-card">
          <div className="profile-header">
            <div className="profile-avatar">
              {user?.username?.charAt(0).toUpperCase()}
            </div>
            <h1>{user?.username}</h1>
            <p className="profile-role">{user?.role}</p>
          </div>

          <div className="profile-details">
            <div className="profile-detail-item">
              <div className="detail-label">Email</div>
              <div className="detail-value">{user?.email}</div>
            </div>
            <div className="profile-detail-item">
              <div className="detail-label">Role</div>
              <div className="detail-value">
                <span className={`badge ${user?.role === 'ADMIN' ? 'badge-critical' : 'badge-normal'}`}>
                  {user?.role}
                </span>
              </div>
            </div>
            <div className="profile-detail-item">
              <div className="detail-label">Account Status</div>
              <div className="detail-value">
                <span className="badge badge-normal">Active</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Profile;
