// src/pages/Signup.tsx
import React, { useState } from "react";

/*
  Why these imports?
  - React + useState: build a controlled form and manage form values + state.
*/

function Signup(): JSX.Element {
  // form state
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  // UI state
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState<string | null>(null);

  // Called when user clicks "Sign Up"
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMessage(null);

    try {
      // Replace URL if backend runs on different host/port
      const res = await fetch("http://localhost:8080/api/users/signup", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          // Add other headers as needed (auth, etc.)
        },
        body: JSON.stringify({
          name,
          email,
          password,
        }),
      });

      // 2xx success
      if (res.ok) {
        const data = await res.text(); // or res.json() if backend returns JSON
        setMessage("Signup successful! Please login.");
        // Optionally redirect to login page
        // e.g. navigate('/login') if you use react-router's useNavigate
      } else {
        // Non-2xx, get server-provided error message
        const errText = await res.text();
        setMessage(`Signup failed: ${errText || res.statusText}`);
      }
    } catch (err: any) {
      // Network error / CORS issue / server down
      setMessage(`Request failed: ${err.message}`);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ padding: 24, color: "white" }}>
      <h2>Create Your Account 🚀</h2>

      <form onSubmit={handleSubmit} style={{ display: "flex", gap: 12, alignItems: "center" }}>
        <input
          placeholder="Full Name"
          value={name}
          onChange={(e) => setName(e.target.value)}
          required
          style={{ padding: "8px 10px" }}
        />
        <input
          placeholder="Email address"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
          type="email"
          style={{ padding: "8px 10px" }}
        />
        <input
          placeholder="Create password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
          type="password"
          style={{ padding: "8px 10px" }}
        />
        <button type="submit" disabled={loading} style={{ padding: "8px 14px" }}>
          {loading ? "Signing..." : "Sign Up"}
        </button>
      </form>

      <div style={{ marginTop: 12 }}>
        <small>
          Already have an account? <a href="/login">Log in</a>
        </small>
      </div>

      {message && (
        <div style={{ marginTop: 12 }}>
          <strong>{message}</strong>
        </div>
      )}
    </div>
  );
}

export default Signup;