package in.sp.main.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entity.ProductSummary;
import in.sp.main.Repository.ProductSummaryRepository;

@Service
public class ProductSummaryImpl implements ProductSummaryServices {

	@Autowired
	private ProductSummaryRepository productSummaryRepository;
	
	
	// find total count product


	@Override
	public List<ProductSummary> GetAllStockfindByAddedBy(String userCode) {
				return productSummaryRepository.findByAddedBy(userCode);
	}	
	@Override
	public Long getOutOfStockCountByUser(String userCode) {
	    return productSummaryRepository.countByTotalQuantityAndAddedBy(0L, userCode);
	}
	@Override
	public Long getInStockCountByUser(String userCode) {
	    return productSummaryRepository.countByTotalQuantityGreaterThanAndAddedBy(0L, userCode);
	}
	@Override
	public Long getLowStockCountByUser(String userCode) {
	    return productSummaryRepository.countByTotalQuantityBetweenAndAddedBy(1L, 4L, userCode);
	}

	
	
	
	
	
	

	
	// for returning the list of product 
		
	
//	@Override
//	public List<ProductSummary> getAllProductsListServicesServices() {
//	    return productSummaryRepository.findAll();
//	}


	
	@Override
	public List<ProductSummary> getOutOfStockList(String userCode) {
	    return productSummaryRepository.findByTotalQuantityAndAddedBy(0L, userCode);
	}

	@Override
	public List<ProductSummary> getInStockListServices(String userCode) {
	    return productSummaryRepository.findByTotalQuantityGreaterThanAndAddedBy(5L, userCode);
	}

	@Override
	public List<ProductSummary> getLowStockListServices(String userCode) {
	    return productSummaryRepository.findByTotalQuantityBetweenAndAddedBy(1L, 5L, userCode);
	}




	
	
	
	
	
	

	

	}

	



