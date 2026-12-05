package springbootrestapi.databinding_session07.init_data;

import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import springbootrestapi.databinding_session07.entity.Product;
import springbootrestapi.databinding_session07.repository.ProductRepository;

import java.time.LocalDate;
import java.util.List;

@Configuration
@AllArgsConstructor

public class InitProducts implements CommandLineRunner {
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if(productRepository.findAll().isEmpty()) {
            List<Product> products = List.of(
                    new Product(null,"Máy tính Dell 01","Dell",10, LocalDate.of(2021,12,21),10,25000000D,null),
                    new Product(null,"Máy tính Dell 01","Dell",10, LocalDate.of(2021,12,21),10,25000000D,null),
                    new Product(null,"Máy tính Dell 01","Dell",10, LocalDate.of(2021,12,21),10,25000000D,null),
                    new Product(null,"Máy tính Dell 01","Dell",10, LocalDate.of(2021,12,21),10,25000000D,null)
            );
            productRepository.saveAll(products);
        }
    }
}
