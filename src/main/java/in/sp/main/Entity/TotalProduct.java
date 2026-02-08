package in.sp.main.Entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name ="TotalProduct")
public class TotalProduct {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String name;
	    private String category;
	    private String productCode;
	    private int quantity;
	    private float priceperUnit;
	    private LocalDate addedOn;
	    private String addedBy;
   
	    
	@PrePersist
    public void setAddedOnAutomatically() {
        this.addedOn = LocalDate.now();  // Automatically set when saving
    }

	    public float getPriceperUnit() {
		return priceperUnit;
	}

	public void setPriceperUnit(float priceperUnit) {
		this.priceperUnit = priceperUnit;
	}

	public String getAddedBy() {
		return addedBy;
	}

	public void setAddedBy(String addedBy) {
		this.addedBy = addedBy;
	}

	// Getters & Setters (same as before)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public LocalDate getAddedOn() {
        return addedOn;
    }

    public void setAddedOn(LocalDate addedOn) {
        this.addedOn = addedOn;
    }
}




