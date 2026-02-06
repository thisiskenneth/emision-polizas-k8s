import React, { useEffect, useState } from "react";
import { clienteApi, planApi, polizaApi } from "../api.js";

const empty = {
  numeroPoliza: "",
  fechaInicio: "",
  fechaFin: "",
  primaMensual: "",
  estado: "ACTIVA",
  clienteId: "",
  planSeguroId: "",
};

export default function Polizas() {
  const [items, setItems] = useState([]);
  const [clientes, setClientes] = useState([]);
  const [planes, setPlanes] = useState([]);
  const [form, setForm] = useState(empty);
  const [editId, setEditId] = useState(null);
  const [msg, setMsg] = useState("");

  const loadAll = async () => {
    const [pol, cli, pla] = await Promise.all([
      polizaApi.get("/api/polizas"),
      clienteApi.get("/api/clientes"),
      planApi.get("/api/planes"),
    ]);
    setItems(pol.data);
    setClientes(cli.data);
    setPlanes(pla.data);
  };

  useEffect(() => { loadAll(); }, []);

  const onSubmit = async (e) => {
    e.preventDefault();
    setMsg("");
    try {
      const payload = {
        ...form,
        primaMensual: Number(form.primaMensual),
        clienteId: Number(form.clienteId),
        planSeguroId: Number(form.planSeguroId),
      };

      if (editId) {
        await polizaApi.put(`/api/polizas/${editId}`, payload);
        setMsg("Póliza actualizada.");
      } else {
        await polizaApi.post("/api/polizas", payload);
        setMsg("Póliza creada.");
      }

      setForm(empty);
      setEditId(null);
      await loadAll();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error (revisa cliente/plan y fechas).");
    }
  };

  const onEdit = (p) => {
    setEditId(p.id);
    setForm({
      numeroPoliza: p.numeroPoliza,
      fechaInicio: p.fechaInicio,
      fechaFin: p.fechaFin,
      primaMensual: String(p.primaMensual),
      estado: p.estado,
      clienteId: String(p.clienteId),
      planSeguroId: String(p.planSeguroId),
    });
    setMsg("");
  };

  const onDelete = async (id) => {
    if (!confirm("¿Eliminar póliza?")) return;
    setMsg("");
    try {
      await polizaApi.delete(`/api/polizas/${id}`);
      setMsg("Póliza eliminada.");
      await loadAll();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error.");
    }
  };

  const onCancelar = async (id) => {
    setMsg("");
    try {
      await polizaApi.patch(`/api/polizas/${id}/cancelar`);
      setMsg("Póliza cancelada.");
      await loadAll();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error.");
    }
  };

  return (
    <div>
      <h2>Pólizas</h2>

      <form className="form" onSubmit={onSubmit}>
        <div className="grid">
          <input placeholder="Número Póliza" value={form.numeroPoliza}
                 onChange={(e) => setForm({ ...form, numeroPoliza: e.target.value })} />

          <input type="date" value={form.fechaInicio}
                 onChange={(e) => setForm({ ...form, fechaInicio: e.target.value })} />

          <input type="date" value={form.fechaFin}
                 onChange={(e) => setForm({ ...form, fechaFin: e.target.value })} />

          <input placeholder="Prima Mensual" type="number" step="0.01" value={form.primaMensual}
                 onChange={(e) => setForm({ ...form, primaMensual: e.target.value })} />

          <select value={form.estado} onChange={(e) => setForm({ ...form, estado: e.target.value })}>
            <option value="ACTIVA">ACTIVA</option>
            <option value="CANCELADA">CANCELADA</option>
          </select>

          <select value={form.clienteId} onChange={(e) => setForm({ ...form, clienteId: e.target.value })}>
            <option value="">-- Cliente --</option>
            {clientes.map((c) => (
              <option key={c.id} value={c.id}>
                {c.id} - {c.nombres}
              </option>
            ))}
          </select>

          <select value={form.planSeguroId} onChange={(e) => setForm({ ...form, planSeguroId: e.target.value })}>
            <option value="">-- Plan --</option>
            {planes.map((p) => (
              <option key={p.id} value={p.id}>
                {p.id} - {p.nombre} ({p.tipo})
              </option>
            ))}
          </select>
        </div>

        <div className="actions">
          <button type="submit">{editId ? "Actualizar" : "Crear"}</button>
          {editId && (
            <button type="button" className="secondary" onClick={() => { setEditId(null); setForm(empty); }}>
              Cancelar edición
            </button>
          )}
        </div>
      </form>

      {msg && <p className="msg">{msg}</p>}

      <table className="table">
        <thead>
          <tr>
            <th>ID</th><th>#</th><th>Inicio</th><th>Fin</th><th>Prima</th><th>Estado</th><th>Cliente</th><th>Plan</th><th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {items.map((p) => (
            <tr key={p.id}>
              <td>{p.id}</td>
              <td>{p.numeroPoliza}</td>
              <td>{p.fechaInicio}</td>
              <td>{p.fechaFin}</td>
              <td>{p.primaMensual}</td>
              <td>{p.estado}</td>
              <td>{p.clienteId}</td>
              <td>{p.planSeguroId}</td>
              <td className="row-actions">
                <button className="secondary" onClick={() => onEdit(p)}>Editar</button>
                <button className="danger" onClick={() => onDelete(p.id)}>Eliminar</button>
                {p.estado !== "CANCELADA" && (
                  <button onClick={() => onCancelar(p.id)}>Cancelar</button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
