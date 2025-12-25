package mk.ukim.finki.wp.june2025g1.web;

import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.june2025g1.model.Industry;
import mk.ukim.finki.wp.june2025g1.model.Startup;
import mk.ukim.finki.wp.june2025g1.service.FounderService;
import mk.ukim.finki.wp.june2025g1.service.StartupService;
import org.hibernate.sql.ast.tree.expression.Star;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping({"/","/startups"})
@AllArgsConstructor
public class StartupController {

    private final StartupService startupService;
    private final FounderService founderService;


    @GetMapping

    public String listAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double valuation,
            @RequestParam(required = false) Integer yearFounded,
            @RequestParam(required = false) Industry industry,
            @RequestParam(required = false) Long founderId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            Model model
    ) {

        Page<Startup> products = this.startupService.findPage(name, valuation, yearFounded, industry, founderId,pageNum-1, pageSize);
        model.addAttribute("namw", name);
        model.addAttribute("valuation", valuation);

        model.addAttribute("yearFounded", yearFounded);
        model.addAttribute("industrie", industry);
        model.addAttribute("foundersId", founderId);
        model.addAttribute("industries", Industry.values());
        model.addAttribute("founders", this.founderService.listAll());

        return "list";
    }

    @GetMapping("/startups/add")
    public String showAdd(Model model) {
        model.addAttribute("industries", Industry.values());
        model.addAttribute("founders", founderService.listAll());
        return "form";
    }

    @GetMapping("/startups/edit/{id}")
    public String showEdit(@PathVariable Long id, Model model) {
        Startup startup = startupService.findById(id);
        model.addAttribute("startup", startup);
        model.addAttribute("industries", Industry.values());
        model.addAttribute("founders", founderService.listAll());
        return "form";
    }


    // CREATE: tests expect POST /startups
    @PostMapping("/startups")
    public String create(
            @RequestParam String name,
            @RequestParam Double valuation,
            @RequestParam Integer yearFounded,
            @RequestParam Industry industry,
            @RequestParam Long founderId
    ) {
        startupService.create(name, valuation, yearFounded, industry, founderId);
        return "redirect:/startups";
    }

    // UPDATE: tests expect POST /startups/{id}
    @PostMapping("/startups/{id}")
    public String update(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam Double valuation,
            @RequestParam Integer yearFounded,
            @RequestParam Industry industry,
            @RequestParam Long founderId
    ) {
        startupService.update(id, name, valuation, yearFounded, industry, founderId);
        return "redirect:/startups";
    }

    // Leave yours too (because your list.html uses /startups/delete/{id})
    @PostMapping("/startups/delete/{id}")
    public String delete(@PathVariable Long id) {
        startupService.delete(id);
        return "redirect:/startups";
    }

    @PostMapping({"/startups/deactivate/{id}", "/startups/close/{id}"})
    public String deactivate(@PathVariable Long id) {
        startupService.deactivate(id);
        return "redirect:/startups";
    }
}
