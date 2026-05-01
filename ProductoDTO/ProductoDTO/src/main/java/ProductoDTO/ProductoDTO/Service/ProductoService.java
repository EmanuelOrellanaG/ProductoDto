package ProductoDTO.ProductoDTO.Service;


import ProductoDTO.ProductoDTO.ProductoDTO.ProductoDTO;
import org.springframework.stereotype.Service;


import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.List;

@Service
public class ProductoService {

    private final WebClient webClient;


    public ProductoService(WebClient webClient) {
        this.webClient = webClient;
    }


    public Mono<List<ProductoDTO>> obtenerProducto() {
        return webClient.get()
                .uri("/api/producto")
                .retrieve()
                .bodyToFlux(ProductoDTO.class)
                .collectList();
    }


    public Mono<ProductoDTO> obtenerProductoPorId(Integer id) {
        return webClient.get()
                .uri("/api/producto/{id}", id)
                .retrieve()
                .bodyToMono(ProductoDTO.class);
    }

    public Mono<ProductoDTO> crearProducto(ProductoDTO productoDTO) {
        return webClient.post()
                .uri("/api/producto")
                .bodyValue(productoDTO)
                .retrieve()
                .bodyToMono(ProductoDTO.class);
    }


}
