import  { useState } from 'react';
import { BrowserRouter, Routes, Route, Navigate} from 'react-router-dom';

import Login from './components/Login';
import Navbar from './components/Navbar';
import Dashboard from './components/Dashboard';
import EnrollmentForm from './components/EnrollmentForm';




export default function App() {
  const [currentUserCnie, setCurrentUserCnie] = useState<string | null>(
    localStorage.getItem('currentUserCnie')
  );

  const handleLogin = (cnie: string) => {
    setCurrentUserCnie(cnie);
    localStorage.setItem('currentUserCnie', cnie);
  };

  const handleLogout = () => {
    setCurrentUserCnie(null);
    localStorage.removeItem('currentUserCnie');
  };

  return (
    <BrowserRouter>
      <div className="min-h-screen bg-slate-100 font-sans text-gray-800">
        <Routes>
          <Route 
            path="/login" 
            element={
              currentUserCnie ? <Navigate to="/" replace /> : <Login onLogin={handleLogin} />
            } 
          />
          
          <Route 
            path="/*" 
            element={
              currentUserCnie ? (
                <>
                  <Navbar cnie={currentUserCnie} onLogout={handleLogout} />
                  <Routes>
                    <Route path="/" element={<Dashboard cnie={currentUserCnie} />} />
                    <Route path="/enroll" element={<EnrollmentForm cnie={currentUserCnie} />} />
                    <Route path="*" element={<Navigate to="/" replace />} />
                  </Routes>
                </>
              ) : (
                <Navigate to="/login" replace />
              )
            } 
          />
        </Routes>
      </div>
    </BrowserRouter>
  );
}
