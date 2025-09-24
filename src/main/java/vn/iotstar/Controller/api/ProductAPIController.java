package vn.iotstar.Controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Product;
import vn.iotstar.service.IProductService;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductAPIController {

    @Autowired
    private IProductService productService;

    @GetMapping
    public Map<String, Object> getAll() {
        List<Product> list = productService.findAll();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", list);
        return res;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Integer id) {
        Product p = productService.findById(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", p != null);
        res.put("data", p);
        return res;
    }

    @PostMapping
    public Map<String, Object> create(@RequestParam String productName,
                                      @RequestParam(required = false) String description,
                                      @RequestParam Double unitPrice,
                                      @RequestParam(required = false) Integer quantity,
                                      @RequestParam(required = false) Double discount,
                                      @RequestParam(required = false) MultipartFile images,
                                      @RequestParam Integer status,
                                      @RequestParam Integer categoryId) throws IOException {
        Product p = productService.createProduct(productName, description, unitPrice, quantity, discount, images, status, categoryId);
        Map<String, Object> res = new HashMap<>();
        res.put("success", p != null);
        res.put("data", p);
        return res;
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Integer id,
                                      @RequestParam String productName,
                                      @RequestParam(required = false) String description,
                                      @RequestParam Double unitPrice,
                                      @RequestParam(required = false) Integer quantity,
                                      @RequestParam(required = false) Double discount,
                                      @RequestParam(required = false) MultipartFile images,
                                      @RequestParam Integer status,
                                      @RequestParam Integer categoryId) throws IOException {
        Product p = productService.updateProduct(id, productName, description, unitPrice, quantity, discount, images, status, categoryId);
        Map<String, Object> res = new HashMap<>();
        res.put("success", p != null);
        res.put("data", p);
        return res;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Integer id) {
        boolean ok = productService.deleteProduct(id);
        Map<String, Object> res = new HashMap<>();
        res.put("success", ok);
        return res;
    }
}
