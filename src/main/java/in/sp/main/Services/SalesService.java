package in.sp.main.Services;
import java.util.List;
import in.sp.main.Entity.Sales;

public interface SalesService {

   //  public void AddSaleServices(Sales sale, String UserCode);
    public void saveAllSalesServices(List<Sales> salesList);
    public List<Sales> getAllSalesServices() ;
}
