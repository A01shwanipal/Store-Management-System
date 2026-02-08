package in.sp.main.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.Entity.ProductCart;

public interface ProductcartRepository extends JpaRepository<ProductCart, Long> {
	

}
