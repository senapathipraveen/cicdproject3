package klu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Controller
@RequestMapping
public class ArthimaticController {
	 @GetMapping("/add/{A}/{B}")
	  public String add(@PathVariable("A") int a, @PathVariable("B") int b)
	  {
	    return "Addition = " + (a+b);
	  }
	  @GetMapping("/sub/{A}/{B}")
	  public String sub(@PathVariable("A") int a, @PathVariable("B") int b)
	  {
	    return "Sub = " + (a-b);
	  }
	

}
