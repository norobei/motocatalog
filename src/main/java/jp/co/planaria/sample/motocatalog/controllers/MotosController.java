package jp.co.planaria.sample.motocatalog.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MotosController {

  @GetMapping("/hello")
  public String hello(@RequestParam(name = "name") String name, Model model) {
      model.addAttribute("name", name);
      return "test";
  }

  @GetMapping("path")
  public String getMethodName(@RequestParam String param) {
      return new String();
  }
  
}
