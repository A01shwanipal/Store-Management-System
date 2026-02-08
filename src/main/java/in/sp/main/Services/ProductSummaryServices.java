package in.sp.main.Services;

import java.util.List;
import in.sp.main.Entity.ProductSummary;

public interface ProductSummaryServices {
	
	//public List< ProductSummaryServices>TotalProductSizeServices();
	
	 List<ProductSummary> GetAllStockfindByAddedBy(String addedBy);
	Long getOutOfStockCountByUser(String userCode);
	Long getInStockCountByUser(String userCode);
	Long getLowStockCountByUser(String userCode);

	
	
	// for list return 1.
	//List<ProductSummary> findByNameAndAddedBy(String name, String AddedBy);

	   // public List<ProductSummary> getAllProductsListServicesServices();

	    public List<ProductSummary> getOutOfStockList(String userCode);
	    public List<ProductSummary> getInStockListServices(String userCode) ;
	    public List<ProductSummary> getLowStockListServices(String userCode) ;

}