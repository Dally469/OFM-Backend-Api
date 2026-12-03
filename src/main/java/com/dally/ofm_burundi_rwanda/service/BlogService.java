package com.dally.ofm_burundi_rwanda.service;

import com.dally.ofm_burundi_rwanda.entity.Blog;
import com.dally.ofm_burundi_rwanda.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    private final BlogRepository blogRepository;

    @Autowired
    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    public Optional<Blog> getBlogById(Long id) {
        return blogRepository.findById(id);
    }

    public Blog createBlog(Blog blog) {
        // Set creation timestamp
        blog.setCreatedAt(LocalDateTime.now());
        return blogRepository.save(blog);
    }

    public Blog updateBlog(Long id, Blog blogDetails) {
        return blogRepository.findById(id)
                .map(existingBlog -> {
                    existingBlog.setTitle(blogDetails.getTitle());
                    existingBlog.setCategory(blogDetails.getCategory());
                    existingBlog.setImages(blogDetails.getImages());
                    existingBlog.setParagraph(blogDetails.getParagraph());
                    existingBlog.setUpdatedAt(LocalDateTime.now());
                    return blogRepository.save(existingBlog);
                })
                .orElse(null);
    }

    public boolean deleteBlog(Long id) {
        return blogRepository.findById(id)
                .map(blog -> {
                    blogRepository.delete(blog);
                    return true;
                })
                .orElse(false);
    }

    public List<Blog> getLimitedBlogs(int limit) {
        PageRequest pageRequest = PageRequest.of(0, limit);
        return blogRepository.findAllWithLimit(pageRequest);
    }
}