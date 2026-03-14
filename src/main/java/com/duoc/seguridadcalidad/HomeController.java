package com.duoc.seguridadcalidad;

import java.util.stream.Collectors;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(
            @RequestParam(name = "name", required = false, defaultValue = "Veterinaria Top Cat") String name,
            Model model,
            Authentication authentication) {

        model.addAttribute("name", name);

        if (authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {

            String roles = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .filter(authority -> authority.startsWith("ROLE_"))
                    .map(authority -> authority.replace("ROLE_", ""))
                    .collect(Collectors.joining(", "));

            model.addAttribute("username", authentication.getName());
            model.addAttribute("roles", roles);
        }

        return "home";
    }

    @GetMapping("/")
    public String root(
            @RequestParam(name = "name", required = false, defaultValue = "Veterinaria Top Cat") String name,
            Model model,
            Authentication authentication) {

        model.addAttribute("name", name);

        if (authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {

            String roles = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .filter(authority -> authority.startsWith("ROLE_"))
                    .map(authority -> authority.replace("ROLE_", ""))
                    .collect(Collectors.joining(", "));

            model.addAttribute("username", authentication.getName());
            model.addAttribute("roles", roles);
        }

        return "home";
    }
}