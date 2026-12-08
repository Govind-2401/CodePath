import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import ReactMarkdown from "react-markdown";
import remarkGfm from "remark-gfm";
import { ArrowLeft, BookOpen, Code2 } from "lucide-react";
import api from "../services/api";

function TopicLearning() {
    const { id } = useParams();
    const navigate = useNavigate();

    const [topic, setTopic] = useState(null);
    const [notes, setNotes] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchTopicLearning = async () => {
            try {
                const [topicResponse, notesResponse] = await Promise.all([
                    api.get(`/topics/${id}`),
                    api.get(`/notes/topic/${id}`),
                ]);

                setTopic(topicResponse.data);
                setNotes(notesResponse.data);
            } catch (err) {
                setError("Unable to load this topic. Please try again.");
            } finally {
                setLoading(false);
            }
        };

        fetchTopicLearning();
    }, [id]);

    if (loading) {
        return <div className="learning-page">Loading topic...</div>;
    }

    if (error || !topic) {
        return (
            <div className="learning-page">
                <p className="error-message">
                    {error || "Topic not found."}
                </p>

                <button onClick={() => navigate("/topics")}>
                    Back to Topics
                </button>
            </div>
        );
    }

    return (
        <div className="learning-page">

            <header className="learning-header">
                <button
                    className="topic-back-button"
                    onClick={() => navigate("/topics")}
                >
                    <ArrowLeft size={17} />
                    All Topics
                </button>

                <div className="topic-explorer-brand">
                    <Code2 size={25} />
                    <h2>CodePath</h2>
                </div>
            </header>

            <main className="learning-content">

                <section className="learning-card">

                    <div className="topic-card-icon">
                        <BookOpen size={25} />
                    </div>

                    <h1>{topic.name}</h1>

                    <p>{topic.description}</p>

                    <div className="topic-total">
                        <BookOpen size={16} />
                        Topic Learning Module
                    </div>

                </section>

                <section className="learning-card">

                    <h2>Learn the Concepts</h2>

                    {notes.length === 0 ? (

                        <div className="topic-empty-state">
                            <BookOpen size={35} />
                            <h3>Learning content coming soon</h3>
                            <p>
                                Structured lessons for this topic
                                will be available here.
                            </p>
                        </div>

                    ) : (

                        notes.map((note) => (

                            <article
                                className="topic-lesson"
                                key={note.id}
                            >
                                <h3>{note.title}</h3>

                                <div className="markdown-content">
                                    <ReactMarkdown remarkPlugins={[remarkGfm]}>
                                        {note.content}
                                    </ReactMarkdown>
                                </div>

                            </article>

                        ))

                    )}

                </section>

            </main>

        </div>
    );
}

export default TopicLearning;