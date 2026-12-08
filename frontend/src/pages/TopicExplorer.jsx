import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";
import {
    ArrowLeft,
    BookOpen,
    Search,
    Brain,
    ChevronRight,
    Code2,
} from "lucide-react";

function TopicExplorer() {
    const navigate = useNavigate();

    const [topics, setTopics] = useState([]);
    const [search, setSearch] = useState("");
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchTopics = async () => {
            try {
                const response = await api.get("/topics");
                setTopics(response.data);
            } catch (err) {
                setError("Unable to load topics. Please try again.");
            } finally {
                setLoading(false);
            }
        };

        fetchTopics();
    }, []);

    const filteredTopics = topics.filter((topic) =>
        topic.name.toLowerCase().includes(search.toLowerCase())
    );

    return (
        <div className="topic-explorer-page">

            <header className="topic-explorer-header">

                <div className="topic-explorer-brand">
                    <Code2 size={28} />
                    <h2>CodePath</h2>
                </div>

                <button
                    className="topic-back-button"
                    onClick={() => navigate("/dashboard")}
                >
                    <ArrowLeft size={17} />
                    Dashboard
                </button>

            </header>

            <main className="topic-explorer-content">

                <section className="topic-hero">

                    <div className="topic-hero-icon">
                        <Brain size={32} />
                    </div>

                    <h1>Explore DSA Topics</h1>

                    <p>
                        Build your Data Structures and Algorithms
                        knowledge, one concept at a time.
                    </p>

                    <div className="topic-search-box">
                        <Search size={19} />

                        <input
                            type="text"
                            placeholder="Search topics like Arrays, Trees, Graphs..."
                            value={search}
                            onChange={(e) => setSearch(e.target.value)}
                        />
                    </div>

                    <div className="topic-total">
                        <BookOpen size={17} />
                        {topics.length} Topics Available
                    </div>

                </section>

                <section className="topic-results-section">

                    <div className="topic-results-heading">
                        <h2>DSA Learning Topics</h2>
                        <span>{filteredTopics.length} Results</span>
                    </div>

                    {loading ? (

                        <div className="topic-loading">
                            Loading topics...
                        </div>

                    ) : error ? (

                        <div className="error-message">
                            {error}
                        </div>

                    ) : filteredTopics.length === 0 ? (

                        <div className="topic-empty-state">
                            <BookOpen size={35} />
                            <h3>No topics found</h3>
                            <p>Try searching with another topic name.</p>
                        </div>

                    ) : (

                        <div className="topic-explorer-grid">

                            {filteredTopics.map((topic) => (

                                <div
                                    className="topic-explorer-card"
                                    key={topic.id}
                                >

                                    <div className="topic-card-icon">
                                        <BookOpen size={23} />
                                    </div>

                                    <h3>{topic.name}</h3>

                                    <p>
                                        {topic.description ||
                                            "Explore concepts, examples and Java implementations of this topic."}
                                    </p>

                                    <button
                                        className="topic-explore-button"
                                        onClick={() =>
                                            navigate(`/topics/${topic.id}`)
                                        }
                                    >
                                        Start Learning
                                        <ChevronRight size={17} />
                                    </button>

                                </div>

                            ))}

                        </div>

                    )}

                </section>

            </main>

        </div>
    );
}

export default TopicExplorer;