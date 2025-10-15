package kz.narxoz.Midterm2.repository;

import kz.narxoz.Midterm2.dto.PcDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PcRepository extends JpaRepository<PcDto , Long> {
}
