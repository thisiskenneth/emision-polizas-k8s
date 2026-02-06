import React, { useEffect, useState } from "react";
import { clienteApi } from "../api.js";

const empty = { nombres: "", identificacion: "", email: "", telefono: "" };

export default function Clientes() {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(empty);
  const [editId, setEditId] = useState(null);
  const [msg, setMsg] = useState("");

  const load = async () => {
    const { data } = await clienteApi.get("/api/clientes");
    setItems(data);
  };

  useEffect(() => { load(); }, []);

  const onSubmit = async (e) => {
    e.preventDefault();
    setMsg("");
    try {
      if (editId) {
        await clienteApi.put(`/api/clientes/${editId}`, form);
        setMsg("Cliente actualizado.");
      } else {
        await clienteApi.post("/api/clientes", form);
        setMsg("Cliente creado.");
      }
      setForm(empty);
      setEditId(null);
      await load();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error.");
    }
  };

  const onEdit = (c) => {
    setEditId(c.id);
    setForm({
      nombres: c.nombres,
      identificacion: c.identificacion,
      email: c.email,
      telefono: c.telefono,
    });
    setMsg("");
  };

  const onDelete = async (id) => {
    if (!confirm("¿Eliminar cliente?")) return;
    setMsg("");
    try {
      await clienteApi.delete(`/api/clientes/${id}`);
      setMsg("Cliente eliminado.");
      await load();
    } catch (err) {
      setMsg(err?.response?.data?.message || "Error.");
    }
  };

  return (
    <div>
      <h2>Clientes</h2>

      <form className="form" onSubmit={onSubmit}>
        <div className="grid">
          <input placeholder="Nombres" value={form.nombres}
                 onChange={(e) => setForm({ ...form, nombres: e.target.value })} />
          <input placeholder="Identificación" value={form.identificacion}
                 onChange={(e) => setForm({ ...form, identificacion: e.target.value })} />
          <input placeholder="Email" value={form.email}
                 onChange={(e) => setForm({ ...form, email: e.target.value })} />
          <input placeholder="Teléfono" value={form.telefono}
                 onChange={(e) => setForm({ ...form, telefono: e.target.value })} />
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
            <th>ID</th><th>Nombres</th><th>Identificación</th><th>Email</th><th>Teléfono</th><th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {items.map((c) => (
            <tr key={c.id}>
              <td>{c.id}</td>
              <td>{c.nombres}</td>
              <td>{c.identificacion}</td>
              <td>{c.email}</td>
              <td>{c.telefono}</td>
              <td className="row-actions">
                <button className="secondary" onClick={() => onEdit(c)}>Editar</button>
                <button className="danger" onClick={() => onDelete(c.id)}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
