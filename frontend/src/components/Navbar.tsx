import { NavLink } from 'react-router-dom';
import { GraduationCap } from "lucide-react";



const Navbar: React.FC<{ cnie: string; onLogout: () => void }> = ({ cnie, onLogout }) => {
  return (
    <nav className="bg-white shadow border-b border-gray-200">
      <div className="max-w-6xl mx-auto px-0">
        <div className="flex justify-between h-16">
          <div className="flex space-x-8">
            <div className="flex-shrink-0 flex items-center">
              <GraduationCap className="w-8 h-8 m-2 text-blue-600" />
              <span className="text-xl font-bold text-blue-900">EnrollHub</span>
            </div>
            <div className="hidden sm:ml-6 sm:flex sm:space-x-8">
              {/* <Link to="/" className="text-gray-900 inline-flex items-center px-1 pt-1 border-b-2 border-transparent hover:border-blue-500 text-sm font-medium">
                Mes Cours
              </Link> */}
              <NavLink
                to="/"
                className={({ isActive }) =>
                  `inline-flex items-center px-1 pt-1 border-b-2 text-sm font-medium ${
                    isActive
                      ? "border-blue-500 text-blue-600"
                      : "border-transparent text-gray-500 hover:text-gray-900 hover:border-blue-500"
                  }`
                }
              >
                Mes Cours
              </NavLink>

              {/* <Link to="/enroll" className="text-gray-500 hover:text-gray-900 inline-flex items-center px-1 pt-1 border-b-2 border-transparent hover:border-blue-500 text-sm font-medium">
                S'inscrire
              </Link> */}
              <NavLink
                to="/enroll"
                className={({ isActive }) =>
                  `inline-flex items-center px-1 pt-1 border-b-2 text-sm font-medium ${
                    isActive
                      ? "border-blue-500 text-blue-600"
                      : "border-transparent text-gray-500 hover:text-gray-900 hover:border-blue-500"
                  }`
                }
              >
                S'inscrire
              </NavLink>
              
            </div>
          </div>
          <div className="flex items-center space-x-4">
            <span className="text-sm text-gray-600">CNIE: <span className="font-semibold">{cnie}</span></span>
            <button
              onClick={onLogout}
              className="bg-red-50 text-red-600 hover:bg-red-100 px-3 py-1.5 rounded-md text-sm font-medium border border-red-200 transition-colors"
            >
              Déconnexion
            </button>
          </div>
        </div>
      </div>
    </nav>
  );
};

export default Navbar ;