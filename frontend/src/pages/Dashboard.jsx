import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import { useAuth } from "../context/AuthContext";
import {
    Code2,
    BookOpen,
    CheckCircle,
    Clock,
    RotateCcw,
    LogOut,
    Brain,
} from "lucide-react";

function Dashboard() {
    const { logout } = useAuth();
    const navigate = useNavigate();

    const [stats, setStats] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchStats = async () => {
            try {
                const response = await api.get("/dashboard/stats");
                setStats(response.data);
            } catch (err) {
                setError("Unable to load dashboard statistics.");
            } finally {
                setLoading(false);
            }
        };

        fetchStats();
    }, []);

    const handleLogout = () => {
        logout();
        window.location.href = "/login";
    };

    if (loading) {
        return <div className="dashboard-loading">Loading Dashboard...</div>;
    }

    if (error) {
        return <div className="error-message">{error}</div>;
    }

    const cards = [
        {
            title: "Total Problems",
            value: stats?.totalProblems ?? 0,
            icon: BookOpen,
        },
        {
            title: "Solved",
            value: stats?.solvedProblems ?? 0,
            icon: CheckCircle,
        },
        {
            title: "Attempted",
            value: stats?.attemptedProblems ?? 0,
            icon: Clock,
        },
        {
            title: "Need Revision",
            value: stats?.needRevisionProblems ?? 0,
            icon: RotateCcw,
        },
    ];

    return (
        <div className="dashboard-page">
            <header className="dashboard-header">
                <div className="dashboard-brand">
                    <Code2 size={30} />
                    <h2>CodePath</h2>
                </div>

                <div className="dashboard-actions">

                    <button
                        className="problems-button"
                        onClick={() => navigate("/topics")}
                    >
                        <Brain size={18} />
                        Explore Topics
                    </button>

                    <button
                        className="problems-button"
                        onClick={() => navigate("/problems")}
                    >
                        <BookOpen size={18} />
                        Explore Problems
                    </button>

                    <button className="logout-button" onClick={handleLogout}>
                        <LogOut size={18} />
                        Logout
                    </button>

                </div>
            </header>

            <main className="dashboard-content">
                <h1>Welcome to CodePath!</h1>
                <p>Track your DSA learning progress in one place.</p>

                <section className="stats-grid">
                    {cards.map((card) => {
                        const Icon = card.icon;

                        return (
                            <div className="stat-card" key={card.title}>
                                <Icon size={28} />
                                <h3>{card.title}</h3>
                                <strong>{card.value}</strong>
                            </div>
                        );
                    })}
                </section>

                <section className="topic-section">
                    <h2>Topic-wise Progress</h2>

                    {stats?.topicStats?.length > 0 ? (
                        <div className="topic-list">
                            {stats.topicStats.map((topic) => (
                                <div className="topic-card" key={topic.topicId}>
                                    <h3>{topic.topicName}</h3>

                                    <p>
                                        Solved: {topic.solvedProblems} / {topic.totalProblems}
                                    </p>

                                    <div className="progress-bar">
                                        <div
                                            className="progress-fill"
                                            style={{
                                                width: `${
                                                    topic.totalProblems > 0
                                                        ? (topic.solvedProblems / topic.totalProblems) * 100
                                                        : 0
                                                }%`,
                                            }}
                                        />
                                    </div>
                                </div>
                            ))}
                        </div>
                    ) : (
                        <p>No topic statistics available.</p>
                    )}
                </section>
            </main>
        </div>
    );
}

export default Dashboard;