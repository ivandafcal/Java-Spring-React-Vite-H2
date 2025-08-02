package com.productos.prueba_tecnica.service;

import com.productos.prueba_tecnica.model.Producto;
import com.productos.prueba_tecnica.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    //Create
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    //GetProductobyId (optional para comprobar si existe o no el producto)
    public Optional<Producto> obtenerProductoById(Long id){
        return productoRepository.findById(id);
    }

    //GetAllProductos
    public List<Producto> obtenerAllProductos(){
        return productoRepository.findAll();
    }

    //Put-Actualizar Producto
    public Optional<Producto> actualizarProducto(Long id, Producto productoActualizado){
        return productoRepository.findById(id).map(productoExistente -> {
            productoExistente.setNombre(productoActualizado.getNombre());
            productoExistente.setDescripcion(productoActualizado.getDescripcion());
            productoExistente.setPrecio(productoActualizado.getPrecio());
            //productoExistente.setFechaCreacion(productoActualizado.getFechaCreacion());
            return productoRepository.save(productoExistente);
        });
    }

    //Delete (devolviendo el body del producto eliminado)
    public Optional<Producto> eliminarProducto(Long id){
        Optional<Producto> producto = productoRepository.findById(id);
        producto.ifPresent(p -> productoRepository.deleteById(id));
        return producto;
    }

}
