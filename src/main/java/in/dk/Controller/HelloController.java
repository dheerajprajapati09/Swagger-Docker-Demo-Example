package in.dk.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Swagger!";
        
    }
    
    @GetMapping("/dk")
    public String dk()
    {
    	return "Dk Bhai";
    }
}
