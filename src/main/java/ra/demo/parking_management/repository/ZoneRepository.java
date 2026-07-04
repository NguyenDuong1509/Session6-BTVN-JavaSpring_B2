package ra.demo.parking_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.parking_management.model.entity.Zone;

import java.util.Optional;
@Repository
public interface ZoneRepository extends JpaRepository<Zone,Long> {
    Optional<Zone> findByName(String name);
}
