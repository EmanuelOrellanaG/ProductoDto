package ProductoDTO.ProductoDTO.Controller;


import ProductoDTO.ProductoDTO.ProductoDTO.ProductoDTO;
import ProductoDTO.ProductoDTO.Service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping ("/api/productos")


public class ProductoController {
@Autowired

    private ProductoService productoService;

@PostMapping
    public ResponseEntity< ?> agregarProducto (@Valid @RequestBody ProductoDTO pro, BindingResult result){
        if (result.hasErrors()){
            return ResponseEntity.badRequest().body(Map.of("Error message", result.getFieldError().getDefaultMessage()));

        }



    ProductoDTO response = productoService.crearProducto(pro).block();

    return ResponseEntity.ok(response);


}


    @GetMapping
    public ResponseEntity<?> obtenerProductos() {
        return ResponseEntity.ok(productoService.obtenerProducto().block());
    }



    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerProductoPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(productoService.obtenerProductoPorId(id).block());
    }


}
