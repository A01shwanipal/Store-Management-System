package in.sp.main.Services;

import java.util.List;
import in.sp.main.Entity.TotalProduct;



public interface TotalProductServices {

	 public TotalProduct Add_All_Product_Service(TotalProduct totalProduct);

	 List<TotalProduct> getAllProducts_Services();
	 
	 List<TotalProduct> findByAddedBy(String userCode);
	
	 
	
			
			
	 
	 

}
