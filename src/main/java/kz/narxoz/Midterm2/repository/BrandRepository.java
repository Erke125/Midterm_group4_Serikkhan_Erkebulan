package kz.narxoz.Midterm2.repository;

import kz.narxoz.Midterm2.dto.BrandDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<BrandDto, Long> {
}
