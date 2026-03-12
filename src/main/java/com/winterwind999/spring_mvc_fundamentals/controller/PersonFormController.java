package com.winterwind999.spring_mvc_fundamentals.controller;

import com.winterwind999.spring_mvc_fundamentals.model.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class PersonFormController {

    @RequestMapping(value = "/person-form", method = RequestMethod.GET)
    public String personForm() {

        return "person-form";
    }

    @RequestMapping("addPerson")
    public String personFormResult(
            @ModelAttribute Person person
    ) {
//        ModelAndView mv = new ModelAndView("person-form-result");
//        mv.addObject("person", person);
//        return mv;
        return "person-form-result";
    }

    @ModelAttribute
    public void modelData(Model model) {
        model.addAttribute("firstName", "firstName");
        model.addAttribute("lastName", "lastName");
    }
}
