import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import ReactMarkdown from "react-markdown";
import remarkGfm from "remark-gfm";
import "../styles/ProblemLearning.css";
import {
    BookOpen,
    Lightbulb,
    Code2,
    PlayCircle,
    ExternalLink,
    CheckCircle,
    Clock,
    RotateCcw,
} from "lucide-react";
import api from "../services/api";

function ProblemLearning() {
    const { id } = useParams();

    const [problem, setProblem] = useState(null);
    const [topics, setTopics] = useState([]);
    const [notes, setNotes] = useState([]);
    const [hints, setHints] = useState([]);
    const [pseudocode, setPseudocode] = useState(null);
    const [resources, setResources] = useState([]);
    const [progress, setProgress] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");
    const [updating, setUpdating] = useState(false);

    useEffect(() => {
        const fetchLearningData = async () => {
            setLoading(true);
            setError("");

            try {
                const problemResponse = await api.get(`/problems/${id}`);
                setProblem(problemResponse.data);

                const results = await Promise.allSettled([
                    api.get(`/problems/${id}/topics`),
                    api.get(`/notes/problem/${id}`),
                    api.get(`/hints/problem/${id}`),
                    api.get(`/pseudocodes/problem/${id}`),
                    api.get(`/resources/problem/${id}`),
                    api.get(`/progress/problem/${id}`),
                ]);

                const topicData =
                    results[0].status === "fulfilled"
                        ? results[0].value.data
                        : [];

                setTopics(Array.isArray(topicData) ? topicData : []);

                setNotes(
                    results[1].status === "fulfilled" &&
                    Array.isArray(results[1].value.data)
                        ? results[1].value.data
                        : []
                );

                setHints(
                    results[2].status === "fulfilled"
                        ? results[2].value.data
                        : []
                );

                setPseudocode(
                    results[3].status === "fulfilled"
                        ? results[3].value.data
                        : null
                );

                setResources(
                    results[4].status === "fulfilled"
                        ? results[4].value.data
                        : []
                );

                setProgress(
                    results[5].status === "fulfilled"
                        ? results[5].value.data
                        : null
                );

            } catch (err) {
                console.error("Learning page error:", err);
                setError("Unable to load problem details.");
            } finally {
                setLoading(false);
            }
        };

        fetchLearningData();
    }, [id]);

    const updateProgress = async (status) => {
        try {
            setUpdating(true);

            const response = await api.post("/progress", {
                problemId: Number(id),
                status,
            });

            setProgress(response.data);
        } catch (err) {
            alert("Unable to update progress. Please try again.");
        } finally {
            setUpdating(false);
        }
    };

    const notesByTopic = notes.reduce((groups, note) => {
        const topicName = note.topicName || "General";

        if (!groups[topicName]) {
            groups[topicName] = [];
        }

        groups[topicName].push(note);

        return groups;
    }, {});

    if (loading) {
        return <div className="learning-loading">Loading Learning Page...</div>;
    }

    if (error || !problem) {
        return <div className="error-message">{error || "Problem not found."}</div>;
    }

    return (
        <div className="learning-page">
            <header className="learning-header">
                <div>
                    <h1>Problem Learning</h1>
                    <p>Understand the concept before solving the problem.</p>
                </div>

                <a
                    href={problem.leetcodeUrl}
                    target="_blank"
                    rel="noreferrer"
                    className="leetcode-button"
                >
                    Solve on LeetCode <ExternalLink size={16} />
                </a>
            </header>

            <section className="learning-card problem-details">
                <span className="problem-number">
                    #{problem.problemNumber}
                </span>

                <span className={`difficulty-badge ${problem.difficulty?.toLowerCase()}`}>
                    {problem.difficulty}
                </span>

                <h2>{problem.title}</h2>
                <p>{problem.description || "No description available."}</p>
            </section>

            <section className="learning-card">
                <h2><BookOpen size={21} /> Related Topics</h2>

                {topics.length > 0 ? (
                    <div className="learning-tags">
                        {topics.map((topic) => (
                            <span key={topic.id}>{topic.name}</span>
                        ))}
                    </div>
                ) : (
                    <p>No related topics available.</p>
                )}
            </section>

            <section className="learning-card">
                <h2><BookOpen size={21} /> Learning Notes</h2>

                {notes.length > 0 ? (
                    Object.entries(notesByTopic).map(([topicName, topicNotes]) => (
                        <div className="notes-topic-group" key={topicName}>
                            <h3 className="notes-topic-heading">
                                {topicName}
                            </h3>

                            {topicNotes.map((note) => (
                                <div className="learning-item" key={note.id}>
                                    <h3>{note.title}</h3>

                                    <div className="markdown-content">
                                        <ReactMarkdown remarkPlugins={[remarkGfm]}>
                                            {note.content}
                                        </ReactMarkdown>
                                    </div>
                                </div>
                            ))}
                        </div>
                    ))
                ) : (
                    <p>No learning notes available for this problem.</p>
                )}
            </section>

            <section className="learning-card">
                <h2><Lightbulb size={21} /> Progressive Hints</h2>

                {hints.length > 0 ? (
                    hints.map((hint) => (
                        <details className="hint-item" key={hint.id}>
                            <summary>Hint {hint.hintOrder}</summary>
                            <p>{hint.content}</p>
                        </details>
                    ))
                ) : (
                    <p>No hints available.</p>
                )}
            </section>

            <section className="learning-card">
                <h2><Code2 size={21} /> Pseudocode</h2>

                {pseudocode ? (
                    <pre className="pseudocode-content">
                        {pseudocode.content}
                    </pre>
                ) : (
                    <p>No pseudocode available.</p>
                )}
            </section>

            <section className="learning-card">
                <h2><PlayCircle size={21} /> Learning Resources</h2>

                {resources.length > 0 ? (
                    resources.map((resource) => (
                        <div className="resource-item" key={resource.id}>
                            <div>
                                <h3>{resource.title}</h3>
                                <span>{resource.resourceType}</span>
                            </div>

                            <a
                                href={resource.url}
                                target="_blank"
                                rel="noreferrer"
                            >
                                Open <ExternalLink size={15} />
                            </a>
                        </div>
                    ))
                ) : (
                    <p>No learning resources available.</p>
                )}
            </section>

            <section className="learning-card">
                <h2>Update Your Progress</h2>

                <div className="progress-actions">
                    <button
                        disabled={updating}
                        onClick={() => updateProgress("NOT_ATTEMPTED")}
                    >
                        <Clock size={17} /> Not Attempted
                    </button>

                    <button
                        disabled={updating}
                        onClick={() => updateProgress("ATTEMPTED")}
                    >
                        Attempted
                    </button>

                    <button
                        disabled={updating}
                        onClick={() => updateProgress("SOLVED")}
                    >
                        <CheckCircle size={17} /> Solved
                    </button>

                    <button
                        disabled={updating}
                        onClick={() => updateProgress("NEED_REVISION")}
                    >
                        <RotateCcw size={17} /> Need Revision
                    </button>
                </div>

                <p className="current-progress">
                    Current Status: {progress?.status || "NOT_ATTEMPTED"}
                </p>
            </section>
        </div>
    );
}

export default ProblemLearning;