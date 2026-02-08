package in.sp.main.Entity;

import java.time.LocalDate;

import java.time.LocalTime;

import jakarta.persistence.*;

@Entity
@Table(name = "ProductSummary")
public class ProductSummary {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
    private String name;
    private String addedBy;

   	@Column(name = "total_quantity")
    private Long totalQuantity;
    private String status;
    private String category;
    private float price;
    @Column(name = "created_date")
    private LocalDate createdDate;
    @Column(name = "created_time")
    private LocalTime createdTime;

   	@PrePersist
	public void onCreate() {
		this.createdDate = LocalDate.now();
		this.createdTime = LocalTime.now();
	}
	public Long getTotalQuantity() {
		return totalQuantity;
	}
	public void setTotalQuantity(Long totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public LocalTime getCreatedTime() {
		return createdTime;
	}

	public void setCreatedTime(LocalTime createdTime) {
		this.createdTime = createdTime;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float f) {
		this.price = f;
	}

	// ✅ Getters & Setters

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

		public String getStatus() {
		return status;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	public void setStatus(String status) {
		this.status = status;
	}
	public String getAddedBy() {
		return addedBy;
	}
	public void setAddedBy(String addedBy) {
		this.addedBy = addedBy;
	}
	
}
