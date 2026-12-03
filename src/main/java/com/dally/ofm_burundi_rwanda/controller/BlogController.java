package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.custom.ApiResponse;
import com.dally.ofm_burundi_rwanda.entity.Blog;
import com.dally.ofm_burundi_rwanda.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    private final BlogService blogService;

    @Autowired
    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllBlogs(@RequestParam(defaultValue = "10") int limit) {
        List<Blog> blogs = blogService.getLimitedBlogs(limit);
        return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), true, "Blogs retrieved successfully", blogs)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getBlogById(@PathVariable Long id) {
        return blogService.getBlogById(id)
                .map(blog -> ResponseEntity.ok(
                        new ApiResponse(HttpStatus.OK.value(), true, "Blog retrieved successfully", blog)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Blog not found with id: " + id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createBlog(@RequestBody Blog blog) {
        Blog savedBlog = blogService.createBlog(blog);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(HttpStatus.CREATED.value(), true, "Blog created successfully", savedBlog));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateBlog(@PathVariable Long id, @RequestBody Blog blogDetails) {
        Blog updatedBlog = blogService.updateBlog(id, blogDetails);
        if (updatedBlog != null) {
            return ResponseEntity.ok(
                    new ApiResponse(HttpStatus.OK.value(), true, "Blog updated successfully", updatedBlog));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Blog not found with id: " + id));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBlog(@PathVariable Long id) {
        boolean isDeleted = blogService.deleteBlog(id);
        if (isDeleted) {
            return ResponseEntity.ok(
                    new ApiResponse(HttpStatus.OK.value(), true, "Blog deleted successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Blog not found with id: " + id));
        }
    }
}