import React from "react";
import { NavLink, Route, Routes } from "react-router-dom";
import Clientes from "./pages/Clientes.jsx";
import Planes from "./pages/Planes.jsx";
import Polizas from "./pages/Polizas.jsx";

export default function App() {
  return (
    <div className="container">
      <header className="header">
        <h1>Emisión de Pólizas</h1>
        <nav className="nav">
          <NavLink to="/" end className={({ isActive }) => isActive ? "active" : ""}>Clientes</NavLink>
          <NavLink to="/planes" className={({ isActive }) => isActive ? "active" : ""}>Planes</NavLink>
          <NavLink to="/polizas" className={({ isActive }) => isActive ? "active" : ""}>Pólizas</NavLink>
        </nav>
      </header>

      <main className="card">
        <Routes>
          <Route path="/" element={<Clientes />} />
          <Route path="/planes" element={<Planes />} />
          <Route path="/polizas" element={<Polizas />} />
        </Routes>
      </main>
    </div>
  );
}
