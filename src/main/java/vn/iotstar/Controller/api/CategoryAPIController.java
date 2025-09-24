package vn.iotstar.Controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Category;
import vn.iotstar.service.ICategoryService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
public class CategoryAPIController {

    @Autowired
    private ICategoryService categoryService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Category> list = categoryService.findAll();
        return ResponseEntity.ok(Map.of("success", true, "data", list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Integer id) {
        Category cat = categoryService.findById(id);
        if (cat == null) {
            return ResponseEntity.ok(Map.of("success", false, "message", "Không tìm thấy Category"));
        }
        return ResponseEntity.ok(Map.of("success", true, "data", cat));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestParam("categoryName") String name,
                                    @RequestParam(value = "images", required = false) MultipartFile images,
                                    @RequestParam(value = "status", required = false, defaultValue = "1") Integer status) {
        try {
            Category cat = categoryService.createCategory(name, images, status);
            return ResponseEntity.ok(Map.of("success", true, "data", cat));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Integer id,
                                    @RequestParam("categoryName") String name,
                                    @RequestParam(value = "images", required = false) MultipartFile images,
                                    @RequestParam(value = "status", required = false, defaultValue = "1") Integer status) {
        try {
            Category cat = categoryService.updateCategory(id, name, images, status);
            if (cat == null) {
                return ResponseEntity.ok(Map.of("success", false, "message", "Category không tồn tại"));
            }
            return ResponseEntity.ok(Map.of("success", true, "data", cat));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id) {
        boolean ok = categoryService.deleteCategory(id);
        if (!ok) {
            return ResponseEntity.ok(Map.of("success", false, "message", "Không xóa được Category"));
        }
        return ResponseEntity.ok(Map.of("success", true));
    }
}
