package in.sp.main.Utility;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import in.sp.main.Entity.ProductSummary;
import in.sp.main.Entity.UserRegister;
import in.sp.main.Repository.ProductSummaryRepository;
import in.sp.main.Repository.TotalProductRepository;
import jakarta.servlet.http.HttpSession;

@Component
public class ProductUtility {

	@Autowired
	private TotalProductRepository totalProductRepository;

	@Autowired
	private ProductSummaryRepository productSummaryRepo;
	
	
	@Autowired
	private HttpSession session;

	public void updateProductSummaryTable() {
		UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		String currentUserCode = user.getUserCode();

		//List<Object[]> results = totalProductRepository.findTotalQuantityGroupedByName();
		List<Object[]> results = totalProductRepository.findTotalQuantityGroupedByNameForUser(currentUserCode);


		for (Object[] result : results) {
			// Raw data from DB
			String rawName = (String) result[0];
			String rawCategory = (String) result[1];
			Long totalQty = (Long) result[2];
			float price = ((Float) result[3]);

			
			if (rawName == null || rawCategory == null) {
			   // System.out.println("Skipping entry due to null name/category");
			    continue;
			}
			
			// Cleaned / standardized values
			String cleanedName = rawName.trim().toLowerCase();
			String cleanedCategory = rawCategory.trim().toLowerCase();

			String status = (totalQty == 0) ? "Inactive" : (totalQty <= 5) ? "Alert" : "Active";

			// Check if entry already exists
			List<ProductSummary> existing = productSummaryRepo.findByNameAndCategoryAndAddedBy(cleanedName, cleanedCategory, currentUserCode);

			if (existing != null && !existing.isEmpty()) {
				ProductSummary ps = existing.get(0);
				ps.setTotalQuantity(totalQty);
				ps.setStatus(status);
				ps.setCategory(cleanedCategory);
				ps.setPrice(price);
				ps.setAddedBy(currentUserCode);
				productSummaryRepo.save(ps);
			} else {
				ProductSummary newEntry = new ProductSummary();
				newEntry.setName(cleanedName);
				newEntry.setTotalQuantity(totalQty);
				newEntry.setStatus(status);
				newEntry.setCategory(cleanedCategory);
				newEntry.setPrice(price);
				newEntry.setCreatedDate(LocalDate.now());
				newEntry.setCreatedTime(LocalTime.now());
				newEntry.setAddedBy(currentUserCode);
				productSummaryRepo.save(newEntry);
			}
		}
	}


}