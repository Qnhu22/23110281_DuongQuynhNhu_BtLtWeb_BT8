package vn.iotstar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.CategoryRepository;
import vn.iotstar.repository.ProductRepository;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private final String uploadDir = System.getProperty("user.dir") + "/uploads";

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public Product createProduct(String name, String description, Double unitPrice,
                                 Integer quantity, Double discount, MultipartFile images,
                                 Integer status, Integer categoryId) throws IOException {
        Product p = new Product();
        p.setProductName(name);
        p.setDescription(description);
        p.setUnitPrice(unitPrice);
        p.setQuantity(quantity);
        p.setDiscount(discount);
        p.setStatus(status != null ? status : 1);
        p.setCreateDate(new Date());

        if (images != null && !images.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + images.getOriginalFilename();
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();
            images.transferTo(new File(dir, fileName));
            p.setImages(fileName);
        }

        if (categoryId != null) {
            Category c = categoryRepository.findById(categoryId).orElse(null);
            p.setCategory(c);
        }

        return productRepository.save(p);
    }

    @Override
    public Product updateProduct(Integer id, String name, String description, Double unitPrice,
                                 Integer quantity, Double discount, MultipartFile images,
                                 Integer status, Integer categoryId) throws IOException {
        Product p = findById(id);
        if (p == null) return null;

        p.setProductName(name);
        p.setDescription(description);
        p.setUnitPrice(unitPrice);
        p.setQuantity(quantity);
        p.setDiscount(discount);
        p.setStatus(status != null ? status : 1);

        if (images != null && !images.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + images.getOriginalFilename();
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();
            images.transferTo(new File(dir, fileName));
            p.setImages(fileName);
        }

        if (categoryId != null) {
            Category c = categoryRepository.findById(categoryId).orElse(null);
            p.setCategory(c);
        }

        return productRepository.save(p);
    }

    @Override
    public boolean deleteProduct(Integer id) {
        Product p = findById(id);
        if (p != null) {
            productRepository.delete(p);
            return true;
        }
        return false;
    }
}
