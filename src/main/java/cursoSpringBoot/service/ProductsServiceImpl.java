package cursoSpringBoot.service;

import cursoSpringBoot.domain.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service("listResourceService")
public class ProductsServiceImpl implements ProductService {

    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(1, "Notebook", 450.10, 12),
            new Product(2, "Mouse", 19.00, 25),
            new Product(3, "Teclado", 26.12, 23),
            new Product(4, "Smartphone", 250.23, 6)
    ));


    @Override
    public List<Product> getProducts() {
        return products;
    }


}
