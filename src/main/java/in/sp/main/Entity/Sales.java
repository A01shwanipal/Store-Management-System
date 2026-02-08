package in.sp.main.Entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

	@Entity
	@Table(name = "sales")
	public class Sales {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String productName;

	    private String category;

	    private int quantity;

	    private float price;

	    private String productCode;

	    private String soldBy;

	    private LocalDateTime soldAt; 

	    public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getProductName() {
			return productName;
		}

		public void setProductName(String productName) {
			this.productName = productName;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}

		public float getPrice() {
			return price;
		}

		public void setPrice(float price) {
			this.price = price;
		}

		public String getProductCode() {
			return productCode;
		}

		public void setProductCode(String productCode) {
			this.productCode = productCode;
		}

		public String getSoldBy() {
			return soldBy;
		}

		public void setSoldBy(String soldBy) {
			this.soldBy = soldBy;
		}

		public LocalDateTime getSoldAt() {
			return soldAt;
		}

		public void setSoldAt(LocalDateTime soldAt) {
			this.soldAt = soldAt;
		}

		// Constructor
	    public Sales() {
	        this.soldAt = LocalDateTime.now(); // Auto add date-time
	    }

	    

}
