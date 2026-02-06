import React, { useEffect, useState } from "react";
import { planApi } from "../api.js";

const empty = { nombre: "", tipo: "VIDA", primaBase: "", coberturaMax: "" };

export default function Planes() {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(empty);
  const [editId, setEditId] = useState(null);
  const [msg, setMsg] = useState("");

  const load = async () => {
    const { data } = await planApi.get("/api/planes");
    setItems(data);
  };

  useEffect(() => { load(); }, []);

  const onSubmit = async (e) => {
    e.preventDefault();
    setMsg("");
    try {
      const payload = {
        ...form,
        primaBase: Number(form.primaBase),
        coberturaMax: Number(form.coberturaMax),
      };

      if (editId) {
        await planApi.put(`/api/planes/${editId}`, payload);
        setMsg("Plan actualizado.");
      } else {
        await planApi.post("/api/planes", payload);
        setMsg("Plan creado.");
      }
      setForm(empty);
      setEditId(null);
      await load();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error.");
    }
  };

  const onEdit = (p) => {
    setEditId(p.id);
    setForm({
      nombre: p.nombre,
      tipo: p.tipo,
      primaBase: String(p.primaBase),
      coberturaMax: String(p.coberturaMax),
    });
    setMsg("");
  };

  const onDelete = async (id) => {
    if (!confirm("¿Eliminar plan?")) return;
    setMsg("");
    try {
      await planApi.delete(`/api/planes/${id}`);
      setMsg("Plan eliminado.");
      await load();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error.");
    }
  };

  return (
    <div>
      <h2>Planes</h2>

      <form className="form" onSubmit={onSubmit}>
        <div className="grid">
          <input placeholder="Nombre" value={form.nombre}
                 onChange={(e) => setForm({ ...form, nombre: e.target.value })} />

          <select value={form.tipo} onChange={(e) => setForm({ ...form, tipo: e.target.value })}>
            <option value="VIDA">VIDA</option>
            <option value="AUTO">AUTO</option>
            <option value="SALUD">SALUD</option>
          </select>

          <input placeholder="Prima Base" type="number" step="0.01" value={form.primaBase}
                 onChange={(e) => setForm({ ...form, primaBase: e.target.value })} />

          <input placeholder="Cobertura Máx" type="number" step="0.01" value={form.coberturaMax}
                 onChange={(e) => setForm({ ...form, coberturaMax: e.target.value })} />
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
            <th>ID</th><th>Nombre</th><th>Tipo</th><th>Prima Base</th><th>Cobertura Máx</th><th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {items.map((p) => (
            <tr key={p.id}>
              <td>{p.id}</td>
              <td>{p.nombre}</td>
              <td>{p.tipo}</td>
              <td>{p.primaBase}</td>
              <td>{p.coberturaMax}</td>
              <td className="row-actions">
                <button className="secondary" onClick={() => onEdit(p)}>Editar</button>
                <button className="danger" onClick={() => onDelete(p.id)}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
