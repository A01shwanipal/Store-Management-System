package in.sp.main.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entity.ProductCart;
import in.sp.main.Repository.ProductcartRepository;

@Service
public class ProductCartServices {
	@Autowired
	private ProductcartRepository productcartRepository;

	public void addproductcart(ProductCart productcart) {
		productcartRepository.save(productcart);
	}

	
	public List<ProductCart> getAllProducts() {
			    return productcartRepository.findAll();
	}

}