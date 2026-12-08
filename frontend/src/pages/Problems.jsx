import { useEffect, useState } from "react";
import { Search, Code2, ExternalLink } from "lucide-react";
import api from "../services/api";
import { useNavigate } from "react-router-dom";

const Problems = () => {
    const navigate = useNavigate();
    const [problems, setProblems] = useState([]);
    const [search, setSearch] = useState("");
    const [difficulty, setDifficulty] = useState("ALL");
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchProblems = async () => {
            try {
                const response = await api.get("/problems");
                setProblems(response.data);
            } catch (err) {
                setError("Unable to load problems. Please try again.");
            } finally {
                setLoading(false);
            }
        };

        fetchProblems();
    }, []);

    const filteredProblems = problems.filter((problem) => {
        const keyword = search.toLowerCase();

        const matchesSearch =
            problem.title?.toLowerCase().includes(keyword) ||
            String(problem.problemNumber).includes(keyword);

        const matchesDifficulty =
            difficulty === "ALL" || problem.difficulty === difficulty;

        return matchesSearch && matchesDifficulty;
    });

    return (
        <div className="problems-page">
            <div className="problems-header">
                <div>
                    <h1>Problems Explorer</h1>
                    <p>Explore DSA problems and improve your problem-solving skills.</p>
                </div>

                <div className="problem-count">
                    <Code2 size={20} />
                    <span>{problems.length} Problems</span>
                </div>
            </div>

            <div className="problem-filters">
                <div className="search-box">
                    <Search size={19} />
                    <input
                        type="text"
                        placeholder="Search by problem name or number..."
                        value={search}
                        onChange={(e) => setSearch(e.target.value)}
                    />
                </div>

                <select
                    value={difficulty}
                    onChange={(e) => setDifficulty(e.target.value)}
                >
                    <option value="ALL">All Difficulties</option>
                    <option value="EASY">Easy</option>
                    <option value="MEDIUM">Medium</option>
                    <option value="HARD">Hard</option>
                </select>
            </div>

            {loading && <p className="loading-text">Loading problems...</p>}

            {error && <p className="error-message">{error}</p>}

            {!loading && !error && (
                <>
                    <p className="results-count">
                        Showing {filteredProblems.length} of {problems.length} problems
                    </p>

                    <div className="problems-grid">
                        {filteredProblems.map((problem) => (
                            <div className="problem-card" key={problem.id}>
                                <div className="problem-card-top">
                  <span className="problem-number">
                    #{problem.problemNumber}
                  </span>

                                    <span
                                        className={`difficulty-badge ${problem.difficulty?.toLowerCase()}`}
                                    >
                    {problem.difficulty}
                  </span>
                                </div>

                                <h3>{problem.title}</h3>

                                <div className="problem-card-footer">
                                    <span>LeetCode Problem</span>

                                    <div className="problem-card-actions">
                                        <button
                                            className="view-details-button"
                                            onClick={() => navigate(`/problems/${problem.id}`)}
                                        >
                                            View Details
                                        </button>

                                        <a
                                            href={problem.leetcodeUrl}
                                            target="_blank"
                                            rel="noreferrer"
                                            className="solve-link"
                                        >
                                            Solve <ExternalLink size={15} />
                                        </a>
                                    </div>
                                </div>
                            </div>
                        ))}
                    </div>

                    {filteredProblems.length === 0 && (
                        <div className="empty-state">
                            <h3>No problems found</h3>
                            <p>Try changing your search or difficulty filter.</p>
                        </div>
                    )}
                </>
            )}
        </div>
    );
};

export default Problems;