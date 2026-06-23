package com.example.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {
	List<Asset> findByFileNameContainingIgnoreCase(String fileName);
	long countByFileTypeContaining(String fileType);
}