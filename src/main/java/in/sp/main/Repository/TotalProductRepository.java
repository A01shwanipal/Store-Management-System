package in.sp.main.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import in.sp.main.Entity.TotalProduct;


@Repository
public interface TotalProductRepository extends JpaRepository<TotalProduct, Long> {
	
	
	
	
	List<TotalProduct> findByAddedBy(String userCode);
	
	 @Query("SELECT t.name, t.category, SUM(t.quantity), t.priceperUnit " +  "FROM TotalProduct t WHERE t.addedBy = :addedBy " + "GROUP BY t.name, t.category, t.priceperUnit")
	List<Object[]> findTotalQuantityGroupedByNameForUser(@Param("addedBy") String addedBy);


	
         // for item yestarday 
		 List<TotalProduct> findByAddedOn(java.time.LocalDate date);

		
		 @Query("SELECT MAX(t.addedOn) FROM TotalProduct t WHERE t.addedOn < CURRENT_DATE")
		 LocalDate findLatestAvailableDate();


		
}
