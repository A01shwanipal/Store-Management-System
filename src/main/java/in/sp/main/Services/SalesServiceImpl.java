package in.sp.main.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entity.Sales;
import in.sp.main.Repository.SalesRepository;

@Service
public class SalesServiceImpl implements SalesService{
	
 @Autowired
    private SalesRepository salesRepository;

 @Override
  public void saveAllSalesServices(List<Sales> salesList) {
	 salesRepository.saveAll(salesList);
	
 }

 @Override
 public List<Sales> getAllSalesServices() {
	 return salesRepository.findAll();
 }
}
