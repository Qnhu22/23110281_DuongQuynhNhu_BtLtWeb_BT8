package vn.iotstar.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/admin/products")
    public String listProducts() {
        return "admin/list-product"; // gọi file templates/admin/list-product.html
    }
}
