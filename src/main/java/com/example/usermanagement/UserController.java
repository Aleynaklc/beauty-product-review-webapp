package com.example.usermanagement;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;



@Controller
public class UserController {
	@Autowired
    private ProductRepository productRepository;

    
    @Autowired
    private UserService userService;
    @Autowired
    private ProductService productService;
    
    @Autowired 
    private ReviewService reviewService;
    @Autowired
    private MyCustomValidator myCustomValidator;

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("userInfo", new UserInfo()); 
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@ModelAttribute UserInfo userInfo, Model model) {
        boolean loginSuccess = userService.authenticateUser(userInfo.getEmail(), userInfo.getPassword());

        if (loginSuccess) {
            return "home";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }
    @GetMapping("/registration")
    public String showRegistrationPage (Model model){
    	model.addAttribute("newMember",new UserInfo());
    	return "registration";
    	
    }
    
    @PostMapping("/registration")
    public String registeredMember(@Valid @ModelAttribute("newMember") UserInfo userInfo, BindingResult result,Model model, RedirectAttributes attributes) {

    	myCustomValidator.validate(userInfo, result);
        if (result.hasErrors()) {
            return "registration";
        }
        userService.registerUser(userInfo);
        return "redirect:/login"; //eger direk login yazarsan hata veriyor 
    }
    /*
     * Önce registration açılıyor getme pingle model ile user info objesine oluşturup 
     * HtmL‘de kullanılmak üzere gönderdik buradan girilen veriler post mapping ile user 
     * info ya kaydedildi sonralogin gitme ping’e yönlendirme yaptı şimdi gitme Ping’de model 
     * ile userınfo nesnesi gönderiliyor böylece sayfada girilen bilgiler sonrasında post Meeping 
     *  modelattribute yardımıyla user infoya alınıyor burada da userservice yardımıyla sayfada girilen bilgilerle 
     *  şimdi girdiğimiz bilgilerin uyuşup uyuşmadığını kontrol ediyor doğruysa ana sayfaya gönderiyor değilse tekrar 
     *  aynı sayfayı aç hata yazısıyla
     */
   
    @GetMapping("/home")
    public String showHomePage(Model model) {
        model.addAttribute("faceProducts", productService.getProductsByCategory("face"));
        model.addAttribute("eyeProducts", productService.getProductsByCategory("eye"));
        model.addAttribute("lipProducts", productService.getProductsByCategory("lip"));
       
        return "home";
    }
   
    @GetMapping("/reviews")
    public String showReviewPage(Model model) {
        //List<Product> products = productService.getAllProducts();
        List<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        model.addAttribute("review", new Review()); 
        //model.addAttribute("products", products);
        model.addAttribute("newProduct", new Product());
        model.addAttribute("products", productService.findAll());
        return "review";
    }
    
    
   
    
   
    @GetMapping("/product/formreview")
    public String showsubmitedreview(@ModelAttribute Product product,Model model) {
        List<Review> reviews = reviewService.getAllReview();
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        model.addAttribute("reviews", reviews);
        return "myfavorites";
    }
    
    
    @PostMapping("/product/add")
    public String addProduct(@ModelAttribute("newProduct") Product product) {
        productService.saveProduct(product);
        return "redirect:/reviews"; 
    }
    @GetMapping("/product/addreview")
    public String addReview(Model model) {
    	
    	
    	model.addAttribute("review",new Review());
      
        return "reviews"; 
    }
    
    
    

    
   
    
@GetMapping("/product/list")
public String showProductList(Model model) {
    List<Product> products = productService.getAllProducts();
    model.addAttribute("products", products);
    return "product-list";
}
    
@GetMapping("/product/form")
public String showProductList1(Model model) {
    List<Product> products = productService.getAllProducts();
    model.addAttribute("products", products);
    return "product-list";
}
    
@GetMapping("product/delete/{id}")
public String deleteProduct(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
    try {
        productService.deleteProductById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Product deleted successfully.");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("errorMessage", "Product could not be deleted.");
    }
    return "redirect:/product/list"; // direk product-list yazarsan hata verir //ya da ürün listesine yönlendirdiğin sayfa
}

@PostMapping("/product/addreview")
public String addReview1(@RequestParam("productId") Long productId,
                         @ModelAttribute("review") Review review,
                         Model model) {
    
    Product selectedProduct = productService.getProductById(productId);
    review.setProduct(selectedProduct);

    reviewService.saveReview(review);
    
    return "redirect:/reviews";
}

/*
 * @PostMapping("/product/addreview1")
    public String addReview1(@ModelAttribute("review") Review review ,Model model,RedirectAttributes attributes) {
    	model.addAttribute("review",new Review());
    	List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
       reviewService.saveReview(review);
        return "redirect:/reviews"; 
    }
 */


}









