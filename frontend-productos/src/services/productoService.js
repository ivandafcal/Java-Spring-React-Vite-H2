import axios from 'axios';
const API_URL = 'http://localhost:8080/productos'
//const API_URL = 'http://backend:8080/productos';

//Obtener todos los productos
export const obtenerAllProductos = () => {
  return axios.get(`${API_URL}/allProductos`);
};

//Obtener un producto por su ID
export const obtenerProductoById = (id) => {
  return axios.get(`${API_URL}/id/${id}`);
};

//Crear un nuevo producto
export const crearProducto = (producto) => {
  return axios.post(`${API_URL}/crear`, producto);
};

//Actualizar un producto existente
export const actualizarProducto = (id, producto) => {
  return axios.put(`${API_URL}/update/${id}`, producto);
};

//Eliminar un producto por ID
export const eliminarProducto = (id) => {
  return axios.delete(`${API_URL}/delete/${id}`);
};