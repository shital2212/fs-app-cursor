import { type FormEvent, useState } from "react";
import { toast } from "react-toastify";
import { authApi } from "../api/authApi";
import { setSession } from "../auth/tokenStorage";

type Mode = "login" | "register";

type LoginPageProps = {
  onAuthenticated: (username: string) => void;
};

function LoginPage({ onAuthenticated }: LoginPageProps) {
  const [mode, setMode] = useState<Mode>("login");
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [busy, setBusy] = useState(false);

  const handleSubmit = async (event: FormEvent) => {
    event.preventDefault();
    setBusy(true);
    try {
      const data =
        mode === "login"
          ? await authApi.login(username.trim(), password)
          : await authApi.register(username.trim(), password);
      setSession(data.accessToken, data.username);
      onAuthenticated(data.username);
      toast.success(mode === "login" ? "Signed in" : "Account created");
    } catch {
      toast.error(mode === "login" ? "Sign-in failed" : "Registration failed");
    } finally {
      setBusy(false);
    }
  };

  return (
    <main className="container auth-layout">
      <header className="header">
        <h1>To-Do Task Tracker</h1>
        <p>Sign in to manage your tasks. Demo account: username <code>demo</code>, password <code>demo12345</code>.</p>
      </header>
      <div className="card form auth-card">
        <h2>{mode === "login" ? "Sign in" : "Create account"}</h2>
        <form onSubmit={(e) => void handleSubmit(e)}>
          <label>
            Username
            <input
              autoComplete="username"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
              minLength={mode === "register" ? 3 : 1}
              maxLength={50}
            />
          </label>
          <label>
            Password
            <input
              type="password"
              autoComplete={mode === "login" ? "current-password" : "new-password"}
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              minLength={mode === "register" ? 8 : 1}
              maxLength={72}
            />
          </label>
          <div className="button-row">
            <button type="submit" className="primary" disabled={busy}>
              {busy ? "Please wait…" : mode === "login" ? "Sign in" : "Register"}
            </button>
            <button type="button" onClick={() => setMode(mode === "login" ? "register" : "login")}>
              {mode === "login" ? "Need an account? Register" : "Have an account? Sign in"}
            </button>
          </div>
        </form>
      </div>
    </main>
  );
}

export default LoginPage;
