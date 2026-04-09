package com.klu.skill15.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@PostMapping("/add")
	public String add() {
	    System.out.println("ADMIN API HIT");   // 🔥 ADD THIS
	    return "Added by ADMIN";
	}
    @DeleteMapping("/delete")
    public String delete() {
        return "Deleted by ADMIN";
    }
}