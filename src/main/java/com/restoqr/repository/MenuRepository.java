package com.restoqr.repository;

import com.restoqr.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<MenuItem, String> {
}
