package ra.demo.parking_management.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ra.demo.parking_management.model.entity.Vehicle;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle , Long> {
    Optional<Vehicle> findByLicensePlate(String licensePlate);
    @Query("""
        select v from Vehicle v
        where lower(v.licensePlate) like lower(concat('%', :keyword, '%'))
           or lower(v.color) like lower(concat('%', :keyword, '%'))
           or lower(str(v.type)) like lower(concat('%', :keyword, '%'))
        """)
    Page<Vehicle> findByKeyword(String keyword, Pageable pageable);
}
