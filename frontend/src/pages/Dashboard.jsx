
import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { motion, AnimatePresence } from 'framer-motion';
import { Play, Lock, User as UserIcon, LogOut, ChevronUp, Bell, Search, Info } from 'lucide-react';
import { getUser, getVideos, upgradePlan } from '../services/api';
import PlanSelector from '../components/PlanSelector';

// Mapping titles to High Quality images (Unsplash/Posters)
const MOVIE_IMAGES = {
    "Avatar 2": "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?q=80&w=2868&auto=format&fit=crop", // Sci-fi/Water
    "Breaking Bad": "https://images.unsplash.com/photo-1626814026160-2237a95fc5a0?q=80&w=2940&auto=format&fit=crop", // Lab/Dark
    "The Crown": "https://images.unsplash.com/photo-1595769816263-9b910be24d5f?q=80&w=2940&auto=format&fit=crop", // Royal/Castle
    "Stranger Things": "https://images.unsplash.com/photo-1626814026160-2237a95fc5a0?q=80&w=2940&auto=format&fit=crop", // Retro/Dark (reusing for vibe)
    "The Midnight Club": "https://images.unsplash.com/photo-1509248961158-e54f6934749c?q=80&w=2937&auto=format&fit=crop", // Spooky
};

const DEFAULT_IMAGE = "https://images.unsplash.com/photo-1485846234645-a62644f84728?q=80&w=2918&auto=format&fit=crop";

const Dashboard = () => {
    const navigate = useNavigate();
    const [user, setUser] = useState(null);
    const [videos, setVideos] = useState([]);
    const [showPlans, setShowPlans] = useState(false);
    const [scrollScrolled, setScrollScrolled] = useState(false);

    // Navbar scroll effect
    useEffect(() => {
        const handleScroll = () => {
            setScrollScrolled(window.scrollY > 50);
        };
        window.addEventListener('scroll', handleScroll);
        return () => window.removeEventListener('scroll', handleScroll);
    }, []);

    useEffect(() => {
        const fetchData = async () => {
            const userId = localStorage.getItem('userId');
            if (!userId) {
                navigate('/');
                return;
            }
            try {
                const userData = await getUser(userId);
                setUser(userData);

                // Fetch ALL videos to show catalog
                const response = await fetch('http://localhost:8080/api/videos');
                if (!response.ok) throw new Error("Failed to fetch videos");
                const allVideos = await response.json();
                setVideos(allVideos);
            } catch (err) {
                console.error(err);
                if (err.message === "User not found") navigate('/');
            }
        };
        fetchData();
    }, [navigate]);

    const handlePlanChange = async (newPlan) => {
        if (!user) return;
        try {
            const updatedUser = await upgradePlan(user.id, newPlan);
            setUser(updatedUser);
            setShowPlans(false);
        } catch (err) {
            alert("Failed to change plan: " + err.message);
        }
    };

    const isLocked = (video) => {
        if (!user) return true;
        const plans = { 'FREE': 0, 'BASIC': 1, 'PREMIUM': 2 };
        const userLevel = plans[user.subscription.type] || 0;
        const videoLevel = plans[video.requiredPlan] || 0;
        return userLevel < videoLevel;
    };

    if (!user) return (
        <div className="min-h-screen bg-slate-900 flex items-center justify-center">
            <div className="w-16 h-16 border-4 border-purple-500 border-t-transparent rounded-full animate-spin"></div>
        </div>
    );

    const featuredVideo = videos.find(v => v.title === "Avatar 2") || videos[0];

    return (
        <div className="min-h-screen bg-[#0a0a0b] text-white font-sans selection:bg-purple-500/30">
            {/* Navbar */}
            <nav className={`fixed top-0 w-full z-50 transition-all duration-300 ${scrollScrolled ? 'bg-black/80 backdrop-blur-md shadow-lg border-b border-white/5' : 'bg-transparent'}`}>
                <div className="px-8 py-4 flex justify-between items-center max-w-[1800px] mx-auto">
                    <div className="flex items-center gap-12">
                        <div className="text-2xl font-bold bg-clip-text text-transparent bg-gradient-to-r from-cyan-400 to-purple-400 neon-text cursor-pointer" onClick={() => navigate('/dashboard')}>
                            StreamHub
                        </div>
                        <div className="hidden md:flex items-center gap-8 text-sm font-medium text-gray-300">
                            <span className="text-white cursor-pointer">Home</span>
                            <span className="hover:text-white transition-colors cursor-pointer">Movies</span>
                            <span className="hover:text-white transition-colors cursor-pointer">Series</span>
                            <span className="hover:text-white transition-colors cursor-pointer">Latest</span>
                        </div>
                    </div>

                    <div className="flex items-center gap-6">
                        <Search className="text-gray-400 hover:text-white cursor-pointer transition-colors" size={20} />
                        <Bell className="text-gray-400 hover:text-white cursor-pointer transition-colors" size={20} />

                        <div className="h-8 w-[1px] bg-gray-700 mx-2"></div>

                        <div className="flex items-center gap-3 cursor-pointer group" onClick={() => setShowPlans(true)}>
                            <div className="text-right hidden sm:block">
                                <p className="text-xs text-gray-400">Current Plan</p>
                                <p className="text-sm font-bold text-cyan-400 group-hover:text-cyan-300 transition-colors">{user.subscription.type}</p>
                            </div>
                            <div className="h-10 w-10 rounded-full bg-gradient-to-br from-purple-600 to-blue-600 p-[2px]">
                                <div className="h-full w-full rounded-full bg-black flex items-center justify-center overflow-hidden">
                                    <UserIcon size={20} className="text-gray-300" />
                                </div>
                            </div>
                        </div>

                        <button onClick={() => { localStorage.removeItem('userId'); navigate('/'); }} className="text-gray-500 hover:text-red-400 transition-colors ml-4">
                            <LogOut size={20} />
                        </button>
                    </div>
                </div>
            </nav>

            {/* Hero Section */}
            {featuredVideo && (
                <div className="relative h-[85vh] w-full">
                    {/* Hero Background Image */}
                    <div className="absolute inset-0">
                        <motion.img
                            initial={{ scale: 1.1 }}
                            animate={{ scale: 1 }}
                            transition={{ duration: 10 }}
                            src={MOVIE_IMAGES[featuredVideo.title] || DEFAULT_IMAGE}
                            className="w-full h-full object-cover"
                            alt="Hero"
                        />
                        <div className="absolute inset-0 bg-gradient-to-r from-black via-black/60 to-transparent"></div>
                        <div className="absolute inset-0 bg-gradient-to-t from-[#0a0a0b] via-transparent to-transparent"></div>
                    </div>

                    {/* Hero Content */}
                    <div className="relative z-10 h-full flex items-center px-8 md:px-16 max-w-[1800px] mx-auto">
                        <div className="max-w-xl space-y-6 mt-20">
                            <motion.div
                                initial={{ opacity: 0, y: 20 }}
                                animate={{ opacity: 1, y: 0 }}
                                className="flex items-center gap-3"
                            >
                                <span className="px-3 py-1 bg-purple-600/90 backdrop-blur-sm rounded-md text-xs font-bold tracking-wider shadow-[0_0_15px_rgba(147,51,234,0.5)]">
                                    TOP RATED
                                </span>
                                <span className="text-gray-300 text-sm font-medium">{featuredVideo.quality} • 2024</span>
                            </motion.div>

                            <motion.h1
                                initial={{ opacity: 0, y: 20 }}
                                animate={{ opacity: 1, y: 0 }}
                                transition={{ delay: 0.1 }}
                                className="text-6xl md:text-7xl font-bold leading-tight"
                            >
                                {featuredVideo.title}
                            </motion.h1>

                            <motion.p
                                initial={{ opacity: 0, y: 20 }}
                                animate={{ opacity: 1, y: 0 }}
                                transition={{ delay: 0.2 }}
                                className="text-gray-300 text-lg leading-relaxed line-clamp-3"
                            >
                                An immersive experience that transports you to a new dimension.
                                Witness the spectacular journey that redefines entertainment.
                                Available now in {featuredVideo.quality}.
                            </motion.p>

                            <motion.div
                                initial={{ opacity: 0, y: 20 }}
                                animate={{ opacity: 1, y: 0 }}
                                transition={{ delay: 0.3 }}
                                className="flex flex-wrap gap-4 pt-4"
                            >
                                {isLocked(featuredVideo) ? (
                                    <button
                                        onClick={() => setShowPlans(true)}
                                        className="px-8 py-4 bg-white/10 hover:bg-white/20 border border-white/20 rounded-xl flex items-center gap-3 backdrop-blur-md transition-all group"
                                    >
                                        <Lock size={20} className="text-gray-300 group-hover:text-white" />
                                        <span className="font-semibold">Unlock Premium</span>
                                    </button>
                                ) : (
                                    <button className="px-8 py-4 bg-purple-600 hover:bg-purple-700 rounded-xl font-bold flex items-center gap-3 transition-all hover:scale-105 shadow-[0_0_25px_rgba(147,51,234,0.4)]">
                                        <Play fill="currentColor" size={20} />
                                        <span>Watch Now</span>
                                    </button>
                                )}
                                <button className="px-8 py-4 bg-gray-600/40 hover:bg-gray-600/60 backdrop-blur-md rounded-xl font-semibold flex items-center gap-3 transition-all">
                                    <Info size={20} />
                                    <span>More Info</span>
                                </button>
                            </motion.div>
                        </div>
                    </div>
                </div>
            )}

            {/* Content Section */}
            <div className="relative z-20 -mt-20 px-8 md:px-16 pb-20 max-w-[1800px] mx-auto">
                <div className="mb-10">
                    <h2 className="text-2xl font-bold mb-6 flex items-center gap-3">
                        <span className="w-1.5 h-8 bg-gradient-to-b from-cyan-400 to-purple-500 rounded-full"></span>
                        Trending Now
                    </h2>

                    <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
                        {videos.filter(v => v.title !== featuredVideo.title).map((video, index) => {
                            const locked = isLocked(video);
                            return (
                                <motion.div
                                    key={video.id}
                                    initial={{ opacity: 0, y: 20 }}
                                    whileInView={{ opacity: 1, y: 0 }}
                                    viewport={{ once: true }}
                                    transition={{ delay: index * 0.1 }}
                                    whileHover={{ y: -10, scale: 1.02 }}
                                    className="group relative aspect-[2/3] bg-gray-900 rounded-xl overflow-hidden shadow-2xl cursor-pointer ring-1 ring-white/10 hover:ring-purple-500/50 transition-all"
                                >
                                    <img
                                        src={MOVIE_IMAGES[video.title] || DEFAULT_IMAGE}
                                        alt={video.title}
                                        className={`w-full h-full object-cover transition-transform duration-500 group-hover:scale-110 ${locked ? 'grayscale-[0.8]' : ''}`}
                                    />

                                    <div className="absolute inset-0 bg-gradient-to-t from-black via-black/20 to-transparent opacity-60 group-hover:opacity-80 transition-opacity"></div>

                                    {/* Locked Overlay */}
                                    {locked && (
                                        <div className="absolute inset-0 flex items-center justify-center bg-black/60 backdrop-blur-[2px]">
                                            <div className="flex flex-col items-center gap-2 p-4 rounded-lg bg-black/40 border border-white/10">
                                                <Lock size={24} className="text-white/70" />
                                                <span className="text-xs font-bold uppercase tracking-wider text-white/70">
                                                    {video.requiredPlan}
                                                </span>
                                            </div>
                                        </div>
                                    )}

                                    {/* Hover Content */}
                                    <div className="absolute inset-x-0 bottom-0 p-4 translate-y-4 group-hover:translate-y-0 transition-transform duration-300">
                                        <h3 className="text-lg font-bold text-white mb-1 drop-shadow-md">{video.title}</h3>
                                        <div className="flex items-center justify-between text-xs font-medium text-gray-300">
                                            <span className="px-2 py-0.5 bg-white/20 rounded backdrop-blur-sm">{video.quality}</span>
                                            {!locked && <Play size={32} className="text-purple-400 fill-purple-400/20 drop-shadow-[0_0_10px_rgba(168,85,247,0.5)]" />}
                                        </div>
                                    </div>
                                </motion.div>
                            );
                        })}
                    </div>
                </div>
            </div>

            <AnimatePresence>
                {showPlans && (
                    <PlanSelector
                        currentPlan={user.subscription.type}
                        onSelect={handlePlanChange}
                        onClose={() => setShowPlans(false)}
                    />
                )}
            </AnimatePresence>
        </div>
    );
};

export default Dashboard;
