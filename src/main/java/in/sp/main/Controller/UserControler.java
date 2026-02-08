package in.sp.main.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.sp.main.Entity.ProductCart;
import in.sp.main.Entity.ProductSummary;
import in.sp.main.Entity.Sales;
import in.sp.main.Entity.TotalProduct;

import in.sp.main.Entity.UserRegister;
import in.sp.main.Listener.ActiveUserListener;
import in.sp.main.Repository.ProductSummaryRepository;
import in.sp.main.Repository.UserRepository;
import in.sp.main.Services.ProductCartServices;
import in.sp.main.Services.ProductSummaryServices;
import in.sp.main.Services.SalesService;
import in.sp.main.Services.TotalProductServices;
import in.sp.main.Services.UserServices;
import in.sp.main.Utility.ProductUtility;
import in.sp.main.Wrapper.SalesWrapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@SessionAttributes("sessionAtribute")
public class UserControler {

	@Autowired
	private SalesService salesService;
	@Autowired
	private UserServices userservices;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private TotalProductServices totalProductServices;
	@Autowired
	private ProductSummaryServices productSummaryServices;
	@Autowired
	private ProductSummaryRepository productSummaryRepository;
	
	@Autowired
	private ProductUtility productUtility;

	@GetMapping("/index")
	public String showindexpage() {

		return "index";
	}
	
	

	@GetMapping("/backbutton")
	public String show_backtoindex_page() {

		return "index";
	}

	// For user Login

	@GetMapping("/userlogin")
	public String show_user_login_page(Model model) {
		model.addAttribute("user", new UserRegister());
		return "userlogin";
	}

	@PostMapping("/userdashbord")
	public String handle_user_login_(@RequestParam("userCode") String userCode,
			@RequestParam("password") String password, Model model,
			HttpSession session) {

		// Trim to avoid whitespace issues
		userCode = userCode.trim();
		password = password.trim();

		System.out.println("Trimmed IVMID: " + userCode);
		System.out.println("Trimmed Password: " + password);

		try {
			Boolean isAuthenticated = userservices.UserloginUserService(userCode, password);
			if (isAuthenticated) {
				UserRegister authenticateduser = userRepository.findByUserCode(userCode);
				model.addAttribute("sessionAtribute", authenticateduser);

				// for user active status

				session.setAttribute("loggedInUser", authenticateduser);
				ActiveUserListener.addUser(session, authenticateduser);

				return "redirect:/userdashbord";

			} else {
				model.addAttribute("errorMsg", "Incorrect IVMid or Password");
				return "userlogin";
			}
		} catch (Exception ex) {
			model.addAttribute("errorMsg", "Internal Error! Please try again.");
			return "userlogin";
		}
	}

	@GetMapping("/userdashbord")
	public String showDashboard(@ModelAttribute("sessionAtribute") UserRegister user, Model model) {

		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		
		// 3. Total Products
		List<ProductSummary> productList = productSummaryServices.GetAllStockfindByAddedBy(userCode);
		model.addAttribute("totalproduct", productList.size());
		

		// 4. Out of Stock Products
		Long outOfStockProduct = productSummaryServices.getOutOfStockCountByUser(userCode);
		model.addAttribute("outOfStockProduct", outOfStockProduct);

		// 5. In Stock Products
		Long inStockProduct = productSummaryServices.getInStockCountByUser(userCode);
		model.addAttribute("InStockProduct", inStockProduct);

		// 6. Low Stock Products
		Long lowStockProduct = productSummaryServices.getLowStockCountByUser(userCode);
		model.addAttribute("LowStockProduct", lowStockProduct);

		return "userdashbord";
	}

	// user Login finished

	
	
	// User sidebar dashbord stasrt

	@GetMapping("/Dashbord")
	public String DashBordPage() {
		return "redirect:/userdashbord";
	}

	@GetMapping("/NewInventoryUser")
	public String Open_NewInventoryUser_Page(Model model ) {
		model.addAttribute("totalproduct", new TotalProduct());
		return "NewInventoryUser";
	}

	@PostMapping("/NewInventoryUserForm")
	public String Open_NewInventoryUser_Form(@ModelAttribute("sessionAtribute") UserRegister user,
			                                 @ModelAttribute TotalProduct totalProduct) {

		totalProduct.setAddedBy(user.getUserCode()); // ya user.getFullname()
		totalProduct.setAddedOn(LocalDate.now());

		totalProductServices.Add_All_Product_Service(totalProduct);
		
		productUtility.updateProductSummaryTable();
		return "redirect:/NewInventoryUser";
	}

	
	

	@GetMapping("/ViewallProduct")
	public String ViewallProduct_Page(HttpSession session, Model model) {
		UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		List<ProductSummary> summaryList = productSummaryRepository.findByAddedBy(user.getUserCode());
		model.addAttribute("summaryList", summaryList);
		return "TotalProductSummary";
	}

	
	
	@GetMapping("/userReport")
	public String UserReportPage(HttpSession session,Model model) {
		
		UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		// 3. Total Products
		List<ProductSummary> productList = productSummaryServices.GetAllStockfindByAddedBy(userCode);
		model.addAttribute("totalproduct", productList.size());

		// 4. Out of Stock Products
		Long outOfStockProduct = productSummaryServices.getOutOfStockCountByUser(userCode);
		model.addAttribute("outOfStockProduct", outOfStockProduct);

		// 5. In Stock Products
		Long inStockProduct = productSummaryServices.getInStockCountByUser(userCode);
		model.addAttribute("InStockProduct", inStockProduct);

		// 6. Low Stock Products
		Long lowStockProduct = productSummaryServices.getLowStockCountByUser(userCode);
		model.addAttribute("LowStockProduct", lowStockProduct);

		return "ReportsUser";
	}

	@GetMapping("/help")
	public String userhel_Page() {
		return "null";
	}

	@GetMapping("/Logout")
	public String openlogoutpage() {

		return "logout";
	}

	@GetMapping("/yeslogout")
	public String logoutUser(SessionStatus sessionStatus,HttpSession session) {
		sessionStatus.setComplete();
		session.invalidate();
		return "redirect:/userlogin";
	}

	@GetMapping("/logoutcanel")
	public String canellogout() {
		return "redirect:/userdashbord";
	}

	
	
	// Summary cards

	@GetMapping("/TotalStockProductList")
	public String showProductSummaryList(HttpSession session ,Model model) {
		
   UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		List<ProductSummary> productList = productSummaryServices.GetAllStockfindByAddedBy(userCode);
		model.addAttribute("products", productList);
		return "TotalProductList_User";
	}

	@GetMapping("/LowStockProductList")
	public String showLowStockSummary( HttpSession session,Model model) {
		
     UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		List<ProductSummary> list = productSummaryServices.getLowStockListServices(userCode);
		model.addAttribute("LowstockList", list);
		return "LowStockProductListUser";
	}

	@GetMapping("/OutOfStockProductList")
	public String showOutOfStockSummary(HttpSession session, Model model) {
		
     UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		List<ProductSummary> list = productSummaryServices.getOutOfStockList(userCode);
		model.addAttribute("OutofStocltList", list);
		return "OutStockProductListUser";
	}

	@GetMapping("/InStockProductList")
	public String showInStockSummary( HttpSession session,Model model) {
		
        UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		List<ProductSummary> list = productSummaryServices.getInStockListServices(userCode);
		model.addAttribute("InStocktList", list);
		return "InStockProductListUser";
	}

	@GetMapping("#")
	public String Notification_Page() {
		return "#";
	}

	@GetMapping("/sales")
	public String Openslaes_Page() {
		return "Sales";
	}

	@PostMapping("/salesform")
	public String handleMultiSaleForm(HttpServletRequest request, HttpSession session) {
	UserRegister user = (UserRegister) session.getAttribute("loggedInUser");
		
		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		//String userCode = user.getUserCode();

		String[] productNames = request.getParameterValues("productName");
		String[] categories = request.getParameterValues("category");
		String[] quantities = request.getParameterValues("quantity");
		String[] prices = request.getParameterValues("price");
		String[] productCodes = request.getParameterValues("productCode");
		String soldBy = request.getParameter("soldBy");

		SalesWrapper wrapper = new SalesWrapper();
		List<Sales> list = new ArrayList<>();

		for (int i = 0; i < productNames.length; i++) {
			Sales sale = new Sales();
			sale.setProductName(productNames[i]);
			sale.setCategory(categories[i]);
			sale.setQuantity(Integer.parseInt(quantities[i]));
			sale.setPrice(Float.parseFloat(prices[i]));
			sale.setProductCode(productCodes[i]);
			sale.setSoldBy(soldBy);
			sale.setSoldAt(LocalDateTime.now());

			list.add(sale);
		}

		wrapper.setSalesList(list);

		// Save via service
		salesService.saveAllSalesServices(wrapper.getSalesList());
		return "Sales";
	}
	
	

	@GetMapping("/UsesSummary")
	public String UsesProductSummary(Model model) {
		List<Sales> sales = salesService.getAllSalesServices();
		model.addAttribute("product", sales);
		return "ProductUsesSummary";

	}

	@GetMapping("/")
	public String Payment_Page() {
		return "";
	}

	// Quick Actions

	@Autowired
	private ProductCartServices productCartServices;

	@GetMapping("/Select_Product_Add")
	public String Select_Product_Add_Page(Model model) {
		List<ProductCart> allProducts = productCartServices.getAllProducts();

		model.addAttribute("productList", allProducts);
		return "Select_Product_Add";
	}

	@PostMapping("/Select_Product_Add_Form")
	public String Select_Product_Add_Form(TotalProduct totalProduct) {
		totalProductServices.Add_All_Product_Service(totalProduct);
		productUtility.updateProductSummaryTable();

		return "redirect:/Select_Product_Add";
	}

	@GetMapping("/viewinventry")
	public String viewInventoryPage(Model model, HttpSession session) {
		UserRegister user = (UserRegister) session.getAttribute("loggedInUser");

		if (user == null) {
			return "redirect:/login";
		}

		// productUtility.updateProductSummaryTable();
		List<TotalProduct> productList = totalProductServices.findByAddedBy(user.getUserCode());
		model.addAttribute("products", productList);
		return "ViewInventryUser";
	}

	@GetMapping("/GenerateReport")
	public String reportPage(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("someFlag", true);
		return "redirect:/userReport";
		// return "redirect:/userReport";
	}

	@GetMapping("/userProfile")
	public String OpenUserProfilePge() {
		return "UserProfile";
	}

	@GetMapping("/userhistory")
	public String userHistoryPage() {
		
		return "history";

	}

	@GetMapping("/userFeedBackForm")
	public String feedbackPage() {
		return "userFeedBack";
	}
	
	
	
	

	// For report pages side bar dashbord

	@GetMapping("/reportdashbord")
	public String reportdashbord_page() {

		return "redirect:/userdashbord";
	}

	@GetMapping("/Inventryreport")
	public String Inventry_Report_page() {

		return "redirect:/ViewInventryUser";
	}

	// for report page

	@GetMapping("/Generate_report")
	public String Report_reportPage(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("someFlag", true);
		return "redirect:/userReport";
	}

	@GetMapping("/reportlogout")
	public String report_page_logout() {
		return "redirect:/Logout";
	}

// uppper boxex 

	@GetMapping(value = "/api/products/{type}", produces = "text/html")
	public String loadTableFragment(@PathVariable String type, Model model,HttpSession session) {
		
		UserRegister user = (UserRegister) session.getAttribute("loggedInUser");

		if (user == null || user.getUserCode() == null) {
			return "redirect:/userlogin";
		}
		String userCode = user.getUserCode();
		
		List<ProductSummary> list;

		switch (type) {
		case "InStock":
			list = productSummaryServices.getInStockListServices(userCode);
			break;
		case "LowStock":
			list = productSummaryServices.getLowStockListServices(userCode);
			break;
		case "OutOfStock":
			list = productSummaryServices.getOutOfStockList(userCode);
			break;
		case "TotalStock":
		default:
			list = productSummaryServices.GetAllStockfindByAddedBy(userCode);
		}

		model.addAttribute("products", list);

		// ✅ Final return
		return "fragments/product_table :: productTable";
	}

}
