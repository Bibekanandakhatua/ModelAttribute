package com.zomatoorder.contoller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ZomatoOrderController {
	
	@GetMapping("orderStatus/{orderId}")
	@ResponseBody
	public String checkOrder(@PathVariable("orderId")  String orderID) {
		
		System.out.println("your order is sucessfully delivared"+orderID);
		return "098098";
		
	}

}
