package vn.iotstar.service;

import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Product;

import java.io.IOException;
import java.util.List;

public interface IProductService {

    List<Product> findAll();

    Product findById(Integer id);

    Product createProduct(String name, String description, Double unitPrice,
                          Integer quantity, Double discount, MultipartFile images,
                          Integer status, Integer categoryId) throws IOException;

    Product updateProduct(Integer id, String name, String description, Double unitPrice,
                          Integer quantity, Double discount, MultipartFile images,
                          Integer status, Integer categoryId) throws IOException;

    boolean deleteProduct(Integer id);
}
