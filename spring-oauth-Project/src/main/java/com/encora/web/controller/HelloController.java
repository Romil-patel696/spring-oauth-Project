//package com.encora.web.controller;
//
//import java.security.Principal;
//
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.core.user.OAuth2User; 
//import org.springframework.web.bind.annotation.GetMapping; 
//import org.springframework.web.bind.annotation.RestController;  
//@RestController 
//public class HelloController { 
// @GetMapping("/hello") 
// public String hello(Principal principal) { 
//	 if (principal instanceof OAuth2User oAuth2User) { 
//		 	String name = oAuth2User.getAttribute("name"); 
//		 	return "Hello, " + name + "! You logged in via OAuth2  "; 
//	  } 
//	 	return "Hello, " + principal.getName()+"you logged in via OtherthanOauth"; 
// }
// 
// 
// @GetMapping("/hello2")
// public String hello(Authentication authentication) {
//     Object principal = authentication.getPrincipal();
//     if (principal instanceof OAuth2User oAuth2User) {
//         String name = oAuth2User.getAttribute("name");
//         return "Hello, " + name + "! You logged in via OAuth2";
//     }
//     return "Hello, " + authentication.getName() + " — you logged in via Other method";
// }
//} 
//
//
