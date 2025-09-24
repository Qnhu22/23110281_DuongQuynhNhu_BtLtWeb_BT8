package vn.iotstar.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    // Trang danh mục (hiển thị giao diện list-category.html)
    @GetMapping("/admin/list-category")
    public String listCategory() {
        return "admin/list-category"; 
        // => /templates/admin/list-category.html
    }

    // Trang sản phẩm (hiển thị giao diện list-product.html)
    @GetMapping("/admin/list-product")
    public String listProduct() {
        return "admin/list-product";
        // => /templates/admin/list-product.html
    }
}
