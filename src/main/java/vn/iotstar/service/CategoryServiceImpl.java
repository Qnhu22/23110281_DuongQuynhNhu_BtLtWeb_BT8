package vn.iotstar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Category;
import vn.iotstar.repository.CategoryRepository;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements ICategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Thư mục uploads ngang với pom.xml
    private final String uploadDir = System.getProperty("user.dir") + "/uploads";

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category findById(Integer id) {
        Optional<Category> opt = categoryRepository.findById(id);
        return opt.orElse(null);
    }

    @Override
    public Category createCategory(String name, MultipartFile images, Integer status) throws IOException {
        Category cat = new Category();
        cat.setCategoryName(name);
        cat.setStatus(status != null ? status : 1);

        if (images != null && !images.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + images.getOriginalFilename();

            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File saveFile = new File(dir, fileName);
            images.transferTo(saveFile);

            cat.setImages(fileName); // chỉ lưu tên file vào DB
        }

        return categoryRepository.save(cat);
    }

    @Override
    public Category updateCategory(Integer id, String name, MultipartFile images, Integer status) throws IOException {
        Category cat = findById(id);
        if (cat == null) return null;

        cat.setCategoryName(name);
        cat.setStatus(status != null ? status : 1);

        if (images != null && !images.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + images.getOriginalFilename();

            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File saveFile = new File(dir, fileName);
            images.transferTo(saveFile);

            cat.setImages(fileName);
        }

        return categoryRepository.save(cat);
    }

    @Override
    public boolean deleteCategory(Integer id) {
        Category cat = findById(id);
        if (cat != null) {
            categoryRepository.delete(cat);
            return true;
        }
        return false;
    }
}
