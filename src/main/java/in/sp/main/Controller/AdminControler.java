package in.sp.main.Controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import in.sp.main.Entity.ProductCart;
import in.sp.main.Entity.ProductSummary;
import in.sp.main.Entity.TotalProduct;
import in.sp.main.Entity.UserRegister;
import in.sp.main.Listener.ActiveUserListener;
import in.sp.main.Repository.TotalProductRepository;
import in.sp.main.Services.AdminServices;
import in.sp.main.Services.ProductCartServices;
import in.sp.main.Services.ProductSummaryServices;
import in.sp.main.Services.TotalProductServices;
import in.sp.main.Utility.ProductUtility;

@Controller
@SessionAttributes("sessionAtribute")
public class AdminControler {
	@Autowired
	private ProductSummaryServices productSummaryServices;
	@Autowired
	private AdminServices adminservices;

	@Autowired
	private TotalProductServices totalProductServices;
	@Autowired
	private TotalProductRepository totalProductRepository;
	
	@Autowired
	 private ProductUtility productUtility;
	
	@GetMapping("/adminlogin")
	public String show_admin_login_page() {
		return "adminlogin";
	}

	// for admin login but now not login

//	@GetMapping("/admindashboarddd")
//	public String totalusercont_dashbord_page(Model model) {
//
//		List<UserRegister> users = adminservices.getAllUsers();
//		model.addAttribute("totalCount", users.size());
//
//		// 3. Total Products
//		List<ProductSummaryServices> productList = productSummaryServices.TotalProductSizeServices();
//		model.addAttribute("totalproduct", productList.size());
//
//		// 4. Out of Stock Products
//		Long outOfStockProduct = productSummaryServices.TotalProductOutOfStockServices(0);
//		model.addAttribute("outOfStockProduct", outOfStockProduct);
//
//		// 5. In Stock Products
//		Long inStockProduct = productSummaryServices.TotalProductInStockServices(0);
//		model.addAttribute("InStockProduct", inStockProduct);
//
//		// 6. Low Stock Products
//		Long lowStockProduct = productSummaryServices.TotalProductLowStockServices(1, 5);
//		model.addAttribute("LowStockProduct", lowStockProduct);
//
//		// for user active ststus
//		Map<String, UserRegister> usersMap = ActiveUserListener.getActiveUsers();
//		List<UserRegister> userList = new ArrayList<>(usersMap.values());
//		model.addAttribute("totalActiveUsers", userList.size());
//
//		return "admindashbord";
//	}

	// for Middle box
	// RETURN LIST PRODUCT

//	@GetMapping("/TotalProductList")
//	public String getAllProducts_Page(Model model) {
//		List<ProductSummary> productList = productSummaryServices.getAllProductsListServicesServices();
//		model.addAttribute("products", productList);
//		return "TotalProductListAdmin";
//
//	}
//
//	@GetMapping("/instock_product")
//	public String In_stock_product(Model model) {
//		List<ProductSummary> list = productSummaryServices.getInStockListServices(0);
//		model.addAttribute("InStocktList", list);
//		return "InStockProductListAdmin";
//	}
//
//	@GetMapping("/outstock_product")
//	public String out_stock_product(Model model) {
//		List<TotalProduct> OutofStocltList = totalProductServices.getOutOfStockProductListServices(0);
//		model.addAttribute("OutofStocltList", OutofStocltList);
//		return "OutOfStockProductListAdmin";
//	}
//
//	@GetMapping("/LowStockProduct")
//	public String Active_user_Today(Model model) {
//		List<ProductSummary> list = productSummaryServices.getLowStockListServices(1, 5);
//		model.addAttribute("LowstockList", list);
//		return "LowStockProductAdmin";
//	}

	@GetMapping("/total_user")
	public String open_totalUser_page(Model model) {
		List<UserRegister> users = adminservices.getAllUsers();
		model.addAttribute("users", users);
		return "TotalUserAdmin";
	}

	@GetMapping("/active-today")
	public String showActiveToday(Model model) {
		Map<String, UserRegister> usersMap = ActiveUserListener.getActiveUsers();
		List<UserRegister> userList = new ArrayList<>(usersMap.values());
		model.addAttribute("activeUsers", userList);
		model.addAttribute("totalActiveUsers", userList.size());
		return "ActiveUserAdmin";
	}

	@GetMapping("/pending-requests")
	public String viewPendingRequests(Model model) {
//	    List<Request> pending = requestRepository.findByStatus("PENDING");
//	    model.addAttribute("pendingRequests", pending);
		return "pending_requests_page";
	}

	@GetMapping("/errors-reported")
	public String showErrorReports(Model model) {
		return "ErrorReport";
	}

	// for admin dashbord

	@GetMapping("/AdminProfile")
	public String OpenAdminProfilePage(Model model) {
		return "AdminProfile";
	}

	@GetMapping("/userregister") // or add new user
	public String show_user_register_page(Model model) {
		model.addAttribute("user", new UserRegister());
		return "UserRegisterAdmin";
	}

	@PostMapping("/userregform")
	public String hamdle_User_reister_Form(@ModelAttribute("user") UserRegister user, Model model) {
		adminservices.registerUserService(user);
		model.addAttribute("code", user.getUserCode());
		return "registersuccess";
	}

	@GetMapping("/AddNewProduct")
	public String Open_AddNewProduct_Page() {
		return "AddNewProductAdmin";
	}

	@PostMapping("/AddNewProductForm")
	public String Add_All_Product(TotalProduct totalProduct) {
		totalProductServices.Add_All_Product_Service(totalProduct);
		//productUtility.updateProductSummaryTable();
		
		return "redirect:/AddNewProduct";
	}

	@GetMapping("/ManageUser")
	public String OpenUserManagePage(Model model) {
		return "UserManage";

	}

	// Quick Operations Start

	@GetMapping("/ViewInventry")
	public String ViewInventryPage(Model model) {
		List<TotalProduct> product = totalProductServices.getAllProducts_Services();
		model.addAttribute("ProductList", product);
		return "ViewInventryAdmin";
	}

	@GetMapping("/AddNewProductAsView")
	public String Open_AddNewProduct_PageForViewUser(Model model) {
		model.addAttribute("productcart", new ProductCart());
		return "AddNewProductAsUserView";
	}

	@Autowired
	private ProductCartServices productCartServices;

	@PostMapping("/AddNewProductFormViewUser")
	public String Add_All_ProductForViewUser(@RequestParam("productname") String productname,
			@RequestParam("Addeddate")  String productdate,
			@RequestParam("imageurl") MultipartFile file,RedirectAttributes redirectAttributes) {

		try {
			// Save image to static/images folder
			String uploadDir = new File("src/main/resources/static/images").getAbsolutePath();
			String fileName = file.getOriginalFilename();
			Path filePath = Paths.get(uploadDir, fileName);
			Files.write(filePath, file.getBytes());

			// Prepare object
			ProductCart product = new ProductCart();
			product.setProductname(productname);
			product.setAddeddate(productdate);
			product.setImageurl("/images/" + fileName); // this is the relative URL to access from frontend

			// Save to DB
			productCartServices.addproductcart(product);
			//productUtility.updateProductSummaryTable();
			redirectAttributes.addFlashAttribute("successMsg", "Course Added Successfully..");

		} catch (IOException e) {
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("errorMsg", "Course  not due techinical issues...");
		}

		return "redirect:/AddNewProductAsView";
	}

	
	
	@GetMapping("/ItemAddeddYesterdy")
	public String showItemsAddedYesterday(Model model) {
		LocalDate today = LocalDate.now(); // 27 July 2025
		LocalDate targetDate = today.minusDays(1); // 26 July 2025

		// Step 1: Try to get items for yesterday
		List<TotalProduct> products = totalProductRepository.findByAddedOn(targetDate);

		// Step 2: If none found, get latest available date before today
		if (products == null || products.isEmpty()) {
			LocalDate fallbackDate = totalProductRepository.findLatestAvailableDate();
			if (fallbackDate != null) {
				products = totalProductRepository.findByAddedOn(fallbackDate);
				model.addAttribute("fallbackDate", fallbackDate); // Optional, for UI display
			}
		} else {
			model.addAttribute("fallbackDate", targetDate); // Optional
		}

		model.addAttribute("productList", products);
		return "ItemAddedYesturday";
	}

	@GetMapping("/viewUser")
	public String ViewAllUser_page(Model model) {
		List<UserRegister> users = adminservices.getAllUsers();
		model.addAttribute("users", users);
		return "ViewAiiUserAdmin";
	}

	@GetMapping("/InventryReport")
	public String InventryReportPage_page(Model model) {
		return "InventoryReport";
	}

	@GetMapping("/AdminLogout")
	public String openlogoutpage() {
		return "adminlogout";
	}

	@GetMapping("/yesadminlogout")
	public String yeslogout(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
		return "adminlogin";
	}

	@GetMapping("/adminlogoutcanel")
	public String canellogout() {
		return "redirect:/admindashboarddd";
	}

	@GetMapping("/dashboardlogut")
	public String dashboardlogutlogout() {
		return "redirect:/admindashboarddd";
	}

}