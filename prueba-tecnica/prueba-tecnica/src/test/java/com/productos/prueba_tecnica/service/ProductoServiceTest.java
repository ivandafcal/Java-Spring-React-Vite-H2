package com.productos.prueba_tecnica.service;

import com.productos.prueba_tecnica.model.Producto;
import com.productos.prueba_tecnica.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto productoTest;

    @BeforeEach
    void tester(){

        MockitoAnnotations.openMocks(this);
        productoTest = new Producto();
        productoTest.setId(1L);
        productoTest.setNombre("ProductoTesting");
        productoTest.setDescripcion("Producto para conseguir trabajar en NTTData");
        productoTest.setPrecio(100.0);
        productoTest.setFechaCreacion(LocalDate.of(2025,8,2));
    }

    @Test
    void testCrearProducto(){
        when(productoRepository.save(any(Producto.class))).thenReturn(productoTest);
        Producto creado = productoService.crearProducto(productoTest);
        assertNotNull(creado);
        assertEquals("ProductoTesting", creado.getNombre());
        verify(productoRepository,times(1)).save(productoTest);
    }

    @Test
    void testGetProductoById_existe(){
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoTest));
        Optional<Producto> resultado = productoService.obtenerProductoById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("ProductoTesting",resultado.get().getNombre());
        verify(productoRepository).findById(1L);
    }

    @Test
    void testGetProductoById_noExiste() {
        when(productoRepository.findById(100L)).thenReturn(Optional.empty());
        Optional<Producto> resultado = productoService.obtenerProductoById(100L);
        assertFalse(resultado.isPresent());
        verify(productoRepository).findById(100L);
    }

    @Test
    void testActualizarProducto() {
        Producto actualizado = new Producto();
        actualizado.setNombre("Producto Actualizado");
        actualizado.setDescripcion("Descripción actualizada");
        actualizado.setPrecio(19.99);
        actualizado.setFechaCreacion(LocalDate.of(1999, 12, 12));

        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoTest));
        when(productoRepository.save(any(Producto.class))).thenReturn(productoTest);

        Optional<Producto> resultado = productoService.actualizarProducto(1L, actualizado);
        assertTrue(resultado.isPresent());
        assertEquals("Producto Actualizado", resultado.get().getNombre());

        verify(productoRepository).findById(1L);
        verify(productoRepository).save(any(Producto.class));
    }

    @Test
    void testEliminarProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoTest));
        doNothing().when(productoRepository).deleteById(1L);

        Optional<Producto> eliminado = productoService.eliminarProducto(1L);

        assertTrue(eliminado.isPresent());
        assertEquals("ProductoTesting", eliminado.get().getNombre());
        verify(productoRepository).findById(1L);
        verify(productoRepository).deleteById(1L);
    }
}
