package com.logesh.SpringBootWebOne;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class HomeController {
    
    @RequestMapping("/")
    public String home() {
        System.out.println("HomeController: home() method called");
        return "index";
    }

    /*@RequestMapping("/add")
    public String addNumbers(HttpServletRequest request, HttpSession session) {
        int num1 = Integer.parseInt(request.getParameter("num1"));
        int num2 = Integer.parseInt(request.getParameter("num2"));
        int sum = num1 + num2;

        session.setAttribute("result", sum);
        System.out.println("HomeController: addNumbers() method called with num1=" + num1 + ", num2=" + num2 + ", sum=" + sum);
        return "result.jsp";
    }*/

    /*@RequestMapping("/add")
    public String addNumbers(int num1, int num2) {
        int sum = num1 + num2;
        System.out.println("HomeController: addNumbers() method called with num1=" + num1 + ", num2=" + num2 + ", sum=" + sum);
        return "result.jsp" + sum;
    }*/

    /*@RequestMapping("/add")
    public String addNumbers(@RequestParam("num1") int n, @RequestParam("num2") int m, Model model) {
        int sum = n + m;
        model.addAttribute("result", sum);
        System.out.println("HomeController: addNumbers() method called with num1=" + n + ", num2=" + m + ", sum=" + sum);
        return "result";
    }*/

    @RequestMapping("/add")
    public ModelAndView addNumbers(@RequestParam("num1") int n, @RequestParam("num2") int m, ModelAndView model) {
        int sum = n + m;
        model.addObject("result", sum);
        model.setViewName("result");
        System.out.println("HomeController: addNumbers() method called with num1=" + n + ", num2=" + m + ", sum=" + sum);
        return model;
    }

    /*@RequestMapping("/addAnimal")
    public ModelAndView addAnimal(@RequestParam("name") String name, @RequestParam("species") String species, ModelAndView model) {
        Animal animal = new Animal();
        animal.setName(name);
        animal.setSpecies(species);
        model.addObject("animal", animal);
        model.setViewName("animalResult");
        System.out.println("HomeController: addAnimal() method called with name=" + name + ", species=" + species);
        return model;
    }*/

    @RequestMapping("/addAnimal")
    public String addAnimal(Animal animal) {
        System.out.println("HomeController: addAnimal() method called with name=" + animal.getName() + ", species=" + animal.getSpecies());
        return "animalResult";
    }

    @ModelAttribute("pet")
    public String getPet() {    
        return "Buddy the Dog";
    }
}
