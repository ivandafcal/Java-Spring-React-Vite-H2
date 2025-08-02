package com.productos.prueba_tecnica.controller;

import com.productos.prueba_tecnica.model.Producto;
import com.productos.prueba_tecnica.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    //crear un nuevo producto
    @PostMapping("/crear")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto){
        Producto nuevoProducto = productoService.crearProducto(producto);
        return ResponseEntity.ok(nuevoProducto);
    }

    //obtener producto byId
    @GetMapping("/id/{id}")
    public ResponseEntity<Producto> obtenerProductoById(@PathVariable Long id){
        return productoService.obtenerProductoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //obtener lista de todos los productos
    @GetMapping("/allProductos")
    public ResponseEntity<List<Producto>> obtenerAllProductos(){
        List<Producto> productos = productoService.obtenerAllProductos();
        return ResponseEntity.ok(productos);
    }

    //actualizar producto byId
    @PutMapping("/update/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto producto){
        return productoService.actualizarProducto(id, producto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //borrar producto byId (devolviendo body)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id){
        Optional<Producto> eliminado = productoService.eliminarProducto(id);
        return eliminado
                .<ResponseEntity<?>> map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
