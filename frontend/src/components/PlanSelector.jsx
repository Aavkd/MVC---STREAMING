
import { motion } from 'framer-motion';
import { Check, X } from 'lucide-react';

const PLAN_DETAILS = {
    FREE: { price: "€0", features: ["SD Quality", "Limited Catalog", "Ads"] },
    BASIC: { price: "€9.99", features: ["HD Quality", "Basic Catalog", "No Ads"] },
    PREMIUM: { price: "€15.99", features: ["4K Quality", "Full Catalog", "Download"] }
};

const PlanSelector = ({ currentPlan, onSelect, onClose }) => {
    return (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 backdrop-blur-sm p-4">
            <motion.div
                initial={{ scale: 0.9, opacity: 0 }}
                animate={{ scale: 1, opacity: 1 }}
                className="glass w-full max-w-4xl p-8 rounded-2xl relative"
            >
                <button
                    onClick={onClose}
                    className="absolute top-4 right-4 text-gray-400 hover:text-white"
                >
                    <X size={24} />
                </button>

                <h2 className="text-3xl font-bold text-center mb-8 neon-text">CHOOSE YOUR PLAN</h2>

                <div className="grid md:grid-cols-3 gap-6">
                    {Object.entries(PLAN_DETAILS).map(([type, details]) => (
                        <motion.div
                            key={type}
                            whileHover={{ scale: 1.05 }}
                            onClick={() => onSelect(type)}
                            className={`p-6 rounded-xl border relative cursor-pointer transition-all ${currentPlan === type
                                    ? 'bg-purple-900/40 border-purple-500 shadow-[0_0_20px_rgba(168,85,247,0.4)]'
                                    : 'bg-white/5 border-white/10 hover:border-white/30'
                                }`}
                        >
                            <h3 className="text-xl font-bold mb-2">{type}</h3>
                            <div className="text-3xl font-bold text-cyan-400 mb-4">{details.price}<span className="text-sm text-gray-400">/mo</span></div>

                            <ul className="space-y-3 mb-6">
                                {details.features.map((f, i) => (
                                    <li key={i} className="flex items-center gap-2 text-sm text-gray-300">
                                        <Check size={16} className="text-green-400" /> {f}
                                    </li>
                                ))}
                            </ul>

                            <button className={`w-full py-2 rounded-lg font-bold transition-colors ${currentPlan === type
                                    ? 'bg-purple-600 text-white cursor-default'
                                    : 'bg-white/10 hover:bg-white/20 text-white'
                                }`}>
                                {currentPlan === type ? 'Current Plan' : 'Select Plan'}
                            </button>
                        </motion.div>
                    ))}
                </div>
            </motion.div>
        </div>
    );
};

export default PlanSelector;
