package in.sp.main.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entity.TotalProduct;
import in.sp.main.Repository.TotalProductRepository;
import in.sp.main.Utility.ProductUtility;

@Service
public class TotalProductServicesImpl implements TotalProductServices {

	@Autowired
	private TotalProductRepository totalProductRepository;
	
	@Autowired
	private ProductUtility productUtility;
	

	@Override
	public TotalProduct Add_All_Product_Service(TotalProduct totalProduct) {
	    TotalProduct savedProduct = totalProductRepository.save(totalProduct);  
	    productUtility.updateProductSummaryTable();  
	    return savedProduct;
	}


	@Override
	public List<TotalProduct> getAllProducts_Services() {
		return totalProductRepository.findAll();
	}
	
	
	// for user view inventory	
	@Override
	public List<TotalProduct>findByAddedBy(String userCode) {
			return totalProductRepository.findByAddedBy(userCode);
	
	}
	
	

	

	

	

}
