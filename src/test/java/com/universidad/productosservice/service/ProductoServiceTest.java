package com.universidad.productosservice.service;

import com.universidad.productosservice.domain.Producto;
import com.universidad.productosservice.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repo;

    @InjectMocks
    private ProductoService productoService;

    @Test
    void procesarProductoGuardaUnProductoValido() {
        Producto producto = new Producto();
        producto.setNombre("Libro");
        producto.setPrecio(10.0);
        producto.setStock(3);

        when(repo.save(any(Producto.class))).thenReturn(producto);

        Producto resultado = productoService.procesarProducto("Libro", 10.0, 3, "A", true, "Proveedor");

        assertEquals("Libro", resultado.getNombre());
        assertEquals("BAJO", resultado.getEstado());
    }

    @Test
    void procesarProductoRechazaNombreVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> productoService.procesarProducto("", 10.0, 3, "A", true, "Proveedor"));
    }

    @Test
    void listarDevuelveElementosDelRepositorio() {
        when(repo.findAll()).thenReturn(Collections.emptyList());

        assertEquals(0, productoService.listar().size());
    }

    @Test
    void buscarDevuelveNullSiNoExistePorDisenoActual() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        Producto resultado = productoService.buscar(1L);

        assertEquals(null, resultado);
    }
}
