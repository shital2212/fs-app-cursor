import { useCallback, useEffect, useState } from "react";
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import { clearSession, getStoredUsername, getToken } from "./auth/tokenStorage";
import Dashboard from "./pages/Dashboard";
import LoginPage from "./pages/LoginPage";
import "./styles/global.css";

function App() {
  const [sessionUser, setSessionUser] = useState<string | null>(() =>
    getToken() ? getStoredUsername() : null
  );

  const handleLogout = useCallback(() => {
    clearSession();
    setSessionUser(null);
  }, []);

  useEffect(() => {
    const onForcedLogout = () => {
      setSessionUser(null);
    };
    window.addEventListener("auth:logout", onForcedLogout);
    return () => window.removeEventListener("auth:logout", onForcedLogout);
  }, []);

  return (
    <>
      {sessionUser ? (
        <Dashboard username={sessionUser} onLogout={handleLogout} />
      ) : (
        <LoginPage onAuthenticated={(name) => setSessionUser(name)} />
      )}
      <ToastContainer position="top-right" autoClose={2500} />
    </>
  );
}

export default App;
