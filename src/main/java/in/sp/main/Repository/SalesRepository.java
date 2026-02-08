package in.sp.main.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.Entity.Sales;

@Repository
public interface SalesRepository extends JpaRepository<Sales, Long> {
}