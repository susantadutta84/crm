package site.easy.to.build.crm.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import site.easy.to.build.crm.service.database.DataResetService;

@Controller
public class DataController {
    @Autowired
    private DataResetService dataResetService;

    @GetMapping("/database/reset-data")
    public String reinitializeData(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        dataResetService.reinitializeData();
        
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/default-page"); 
    }

   

}
