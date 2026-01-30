import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { motion } from 'framer-motion';
import { User, Mail, ArrowRight } from 'lucide-react';
import { createUser, getUser } from '../services/api';

const Login = () => {
    const [userId, setUserId] = useState('');
    const [email, setEmail] = useState('');
    const [plan, setPlan] = useState('FREE');
    const [error, setError] = useState('');
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');

        try {
            // Try to create user
            const user = await createUser({ id: userId, email, planType: plan });
            localStorage.setItem('userId', user.id);
            navigate('/dashboard');
        } catch (err) {
            // If user already exists (Conflict), try to log them in
            if (err.message.includes("exists already")) { // Adjust based on backend error message
                try {
                    const existingUser = await getUser(userId);
                    localStorage.setItem('userId', existingUser.id);
                    navigate('/dashboard');
                } catch (loginErr) {
                    setError("User exists but could not login: " + loginErr.message);
                }
            } else {
                setError(err.message);
            }
        }
    };

    return (
        <div className="flex items-center justify-center min-h-screen bg-gradient-to-br from-gray-900 to-black overflow-hidden relative">
            {/* Background blobs */}
            <div className="absolute top-[-10%] left-[-10%] w-96 h-96 bg-purple-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob"></div>
            <div className="absolute bottom-[-10%] right-[-10%] w-96 h-96 bg-cyan-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob animation-delay-2000"></div>

            <motion.div
                initial={{ opacity: 0, y: 20 }}
                animate={{ opacity: 1, y: 0 }}
                className="glass p-8 rounded-2xl w-full max-w-md z-10"
            >
                <div className="text-center mb-8">
                    <h1 className="text-4xl font-bold bg-clip-text text-transparent bg-gradient-to-r from-cyan-400 to-purple-400 neon-text">
                        StreamHub
                    </h1>
                    <p className="text-gray-300 mt-2">Enter the future of streaming</p>
                </div>

                <form onSubmit={handleSubmit} className="space-y-6">
                    <div className="relative">
                        <User className="absolute left-3 top-3 text-gray-400" size={20} />
                        <input
                            type="text"
                            placeholder="Username / ID"
                            value={userId}
                            onChange={(e) => setUserId(e.target.value)}
                            className="w-full bg-white/10 border border-white/20 rounded-lg py-3 pl-10 pr-4 text-white placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-purple-500 transition-all"
                            required
                        />
                    </div>

                    <div className="relative">
                        <Mail className="absolute left-3 top-3 text-gray-400" size={20} />
                        <input
                            type="email"
                            placeholder="Email Address"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            className="w-full bg-white/10 border border-white/20 rounded-lg py-3 pl-10 pr-4 text-white placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-purple-500 transition-all"
                            required
                        />
                    </div>

                    <div className="space-y-2">
                        <p className="text-sm text-gray-400">Select Plan:</p>
                        <div className="flex gap-4">
                            {['FREE', 'BASIC', 'PREMIUM'].map((p) => (
                                <button
                                    key={p}
                                    type="button"
                                    onClick={() => setPlan(p)}
                                    className={`flex-1 py-2 rounded-lg text-sm font-medium transition-all ${plan === p
                                            ? 'bg-gradient-to-r from-purple-500 to-cyan-500 text-white shadow-lg'
                                            : 'bg-white/5 text-gray-400 hover:bg-white/10'
                                        }`}
                                >
                                    {p}
                                </button>
                            ))}
                        </div>
                    </div>

                    {error && <p className="text-red-400 text-sm text-center">{error}</p>}

                    <button
                        type="submit"
                        className="w-full py-3 bg-white/10 hover:bg-white/20 border border-white/30 rounded-lg text-white font-semibold flex items-center justify-center gap-2 group transition-all hover:scale-[1.02]"
                    >
                        Get Started
                        <ArrowRight className="group-hover:translate-x-1 transition-transform" size={20} />
                    </button>
                </form>
            </motion.div>
        </div>
    );
};

export default Login;
