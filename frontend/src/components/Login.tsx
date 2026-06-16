import { useState } from "react";
import { useNavigate } from "react-router-dom";





const Login: React.FC<{ onLogin: (cnie: string) => void }> = ({ onLogin }) => {
  const [cnie, setCnie] = useState('');
  const navigate = useNavigate();

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!cnie.trim()) {
      alert('Veuillez entrer votre CNIE.');
      return;
    }
    onLogin(cnie.trim().toUpperCase());
    navigate('/');
  };

  return (
    <div className="flex items-center justify-center min-h-screen bg-slate-100">
      <div className="bg-white p-8 rounded-xl shadow-md border border-gray-100 w-full max-w-sm">
        <h2 className="text-2xl font-bold mb-6 text-center text-blue-900">Connexion</h2>
        <form onSubmit={handleSubmit} className="space-y-4">
          <div>
            <label htmlFor="cnie" className="block text-sm font-medium text-gray-700 mb-1">CNIE étudiant</label>
            <input
              id="cnie"
              type="text"
              value={cnie}
              onChange={(e) => setCnie(e.target.value)}
              placeholder="ex: CD2387"
              className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none transition-colors"
            />
          </div>
          <button
            type="submit"
            className="w-full bg-blue-600 hover:bg-blue-700 text-white font-medium py-2.5 rounded-lg transition-colors shadow-sm"
          >
            Se connecter
          </button>
        </form>
      </div>
    </div>
  );
};



export default Login ;
