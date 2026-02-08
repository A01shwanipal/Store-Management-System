package in.sp.main.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import in.sp.main.Entity.ProductSummary;

public interface ProductSummaryRepository extends JpaRepository<ProductSummary, Long> {
	
	
	
	
	
	List<ProductSummary> findByNameAndCategoryAndAddedBy(String name , String category,  String userCode);
	
	  
   
   
   // for total count product 
       
  //  Get all products added by specific user
  List<ProductSummary> findByAddedBy(String addedBy);

  //  Count all products with a specific status (Active, Inactive, Alert) by user
  Long countByStatusAndAddedBy(String status, String addedBy);

  //  Out of Stock count (quantity = 0) by user
  Long countByTotalQuantityAndAddedBy(Long quantity, String addedBy);

  // In Stock count (quantity > 0) by user
  Long countByTotalQuantityGreaterThanAndAddedBy(Long quantity, String addedBy);

  //  Low Stock count (quantity between 1 and 4) by user
  Long countByTotalQuantityBetweenAndAddedBy(Long min, Long max, String addedBy);

    
  
    
 // List methods for  total count

List<ProductSummary> findByTotalQuantityAndAddedBy(Long quantity, String addedBy);
List<ProductSummary> findByTotalQuantityGreaterThanAndAddedBy(Long quantity, String addedBy);
List<ProductSummary> findByTotalQuantityBetweenAndAddedBy(Long min, Long max, String addedBy);


}