import React, { useEffect, useState } from 'react';
import {
  obtenerAllProductos,
  crearProducto,
  actualizarProducto,
  eliminarProducto,
} from '../services/productoService';

function ProductoCRUD() {
  const [productos, setProductos] = useState([]);
  const [producto, setProducto] = useState({
    nombre: '',
    descripcion: '',
    precio: '',
  });
  const [modoEdicion, setModoEdicion] = useState(false);
  const [idEditar, setIdEditar] = useState(null);

  useEffect(() => {
    cargarProductos();
  }, []);

  const cargarProductos = async () => {
    const res = await obtenerAllProductos();
    setProductos(res.data);
  };

  const manejarCambio = (e) => {
    const { name, value } = e.target;
    setProducto({ ...producto, [name]: value });
  };

  const manejarEnvio = async () => {

    //Validaciones minimas
    if (!producto.nombre.trim() || !producto.descripcion.trim()) {
        alert('El nombre y la descripción no pueden estar vacíos.');
        return;
    }

    const precioVal = parseFloat(producto.precio);
    if (isNaN(precioVal) || precioVal <= 0) {
        alert('El precio debe ser un número positivo.');
        return;
    }

    if (modoEdicion) {
      await actualizarProducto(idEditar, producto);
    } else {
      await crearProducto(producto);
    }
    setProducto({ nombre: '', descripcion: '', precio: '' });
    setModoEdicion(false);
    setIdEditar(null);
    cargarProductos();
  };

  const iniciarEdicion = (producto) => {
    setProducto({
      nombre: producto.nombre,
      descripcion: producto.descripcion,
      precio: producto.precio,
    });
    setModoEdicion(true);
    setIdEditar(producto.id);
  };

  const borrarProducto = async (id) => {
    await eliminarProducto(id);
    cargarProductos();
  };

  return (
    <div>
      <h2>Gestión de Productos</h2>
      <input
        type="text"
        name="nombre"
        placeholder="Nombre"
        value={producto.nombre}
        onChange={manejarCambio}
      />
      <input
        type="text"
        name="descripcion"
        placeholder="Descripción"
        value={producto.descripcion}
        onChange={manejarCambio}
      />
      <input
        type="number"
        name="precio"
        placeholder="Precio"
        value={producto.precio}
        onChange={manejarCambio}
      />
      <button onClick={manejarEnvio}>
        {modoEdicion ? 'Actualizar' : 'Crear'} producto
      </button>

      <table border="1" style={{ marginTop: '20px' }}>
        <thead>
          <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Descripción</th>
            <th>Precio</th>
            <th>Fecha de Creación</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {productos.map((prod) => (
            <tr key={prod.id}>
              <td>{prod.id}</td>
              <td>{prod.nombre}</td>
              <td>{prod.descripcion}</td>
              <td>{prod.precio}</td>
              <td>{prod.fechaCreacion}</td>
              <td>
                <button onClick={() => iniciarEdicion(prod)}>Editar</button>
                <button onClick={() => borrarProducto(prod.id)}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default ProductoCRUD;