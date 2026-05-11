import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import Dashboard from "./pages/Dashboard";
import "./styles/global.css";

function App() {
  return (
    <>
      <Dashboard />
      <ToastContainer position="top-right" autoClose={2500} />
    </>
  );
}

export default App;
