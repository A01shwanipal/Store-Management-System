package in.sp.main.Entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="Productcart")
public class ProductCart {
	

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 private String  productname;
	 private String  imageurl;
		 private String  Addeddate;
	 
	 public String getAddeddate() {
		return Addeddate;
	}
	 public void setAddeddate(String addeddate) {
		 Addeddate = addeddate;
	 }
	 
	 
	 
	 public Long getId() {
		return id;
	}
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getProductname() {
		 return productname;
	 }
	 public void setProductname(String productname) {
		 this.productname = productname;
	 }
	 public String getImageurl() {
		 return imageurl;
	 }
	 public void setImageurl(String imageurl) {
		 this.imageurl = imageurl;
	 }
	 
	 
	 

}
