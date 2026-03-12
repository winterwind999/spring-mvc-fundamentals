package com.winterwind999.spring_mvc_fundamentals.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FormController {

    @RequestMapping(value = "/form", method = RequestMethod.GET)
    public String form() {

        return "form";
    }

//    version 1
//    @RequestMapping("add")
//    public String formResult(HttpServletRequest httpServletRequest) {
//        int num1 = Integer.parseInt(httpServletRequest.getParameter("num1"));
//        int num2 = Integer.parseInt(httpServletRequest.getParameter("num2"));
//
//        HttpSession httpSession = httpServletRequest.getSession();
//        httpSession.setAttribute("sum", num1 + num2);
//
//        return "form-result";
//    }

//    version 2
//    @RequestMapping("add")
//    public String formResult(@RequestParam int num1, @RequestParam int num2, HttpSession httpSession) {
//        httpSession.setAttribute("sum", num1 + num2);
//
//        return "form-result";
//    }

//    version 3
//    @RequestMapping("add")
//    public String formResult(@RequestParam int num1, @RequestParam int num2, Model model) {
//        model.addAttribute("sum", num1 + num2);
//        return "form-result";
//    }

//    version 4
//    @RequestMapping("add")
//    public String formResult(@RequestParam int num1, @RequestParam int num2, ModelMap modelMap) {
//        modelMap.addAttribute("sum", num1 + num2);
//        return "form-result";
//    }

//    version 5
    @RequestMapping("add")
    public ModelAndView formResult(@RequestParam int num1, @RequestParam int num2) {
        ModelAndView mv = new ModelAndView("form-result");
        mv.addObject("sum", num1 + num2);
        return mv;
    }
}
