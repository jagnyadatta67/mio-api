package com.miostore.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CacheAdminController {

    @Autowired
    private CacheManager cacheManager;

    // Clears all caches
    @DeleteMapping("/api/admin/clear-cache")
    public String clearAllCaches() {
        cacheManager.getCacheNames().forEach(name -> {
            cacheManager.getCache(name).clear();
        });
        return "✅ All caches cleared successfully!";
    }
}