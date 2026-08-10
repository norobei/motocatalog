package jp.co.planaria.sample.motocatalog.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.planaria.sample.motocatalog.beans.Brand;
import jp.co.planaria.sample.motocatalog.beans.Motorcycle;
import jp.co.planaria.sample.motocatalog.services.MotosService;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MotosController {

  @Autowired
  MotosService service;

  @GetMapping("/hello")
  public String hello(@RequestParam(name = "name", required = false, defaultValue = "World") String name, Model model) {
      model.addAttribute("name", name);
      return "test";
  }

  @GetMapping("/motos")
  public String motos(@RequestParam(name = "param", required = false, defaultValue = "") String param, Model model) {
    
    //ブランド
    List<Brand> brands = new ArrayList<>();
    brands = service.getBrands();
    // brands.add(new Brand("01","HONDA"));
    // brands.add(new Brand("02","KAWASAKI"));
    // brands.add(new Brand("03","YAMAHA"));
    // brands.add(new Brand("04","SUZUKI"));
    
    //バイク
    List<Motorcycle> motos = new ArrayList<>();
    motos.add(new Motorcycle(1,"CBJ50",800,1,"空冷",500000,"いい音",new Brand("01","HONDA"),1,null,null));
    motos.add(new Motorcycle(2,"ninja",800,1,"水冷",500000,"すいすい",new Brand("02","KAWASAKI"),1,null,null));
    motos.add(new Motorcycle(3,"Z002 CAFE",800,1,"水冷",1300000,"めっちゃかっこいい",new Brand("02","KAWASAKI"),1,null,null));

    model.addAttribute("param", param);
    model.addAttribute("brands", brands);
    model.addAttribute("motos", motos);

    log.debug("motos: {}" + motos);
    return "moto_list";
  }

}
