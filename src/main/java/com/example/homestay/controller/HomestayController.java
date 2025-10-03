package com.example.homestay.controller;

import com.example.homestay.model.Homestay;
import com.example.homestay.service.CityService;
import com.example.homestay.service.IHomestayService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/homestays")
@RequiredArgsConstructor
public class HomestayController {
    private final IHomestayService homestayService;
    private final CityService cityService;

    // ====== LIST + SEARCH ======
    @GetMapping
    public String listHomestays(@RequestParam(required = false) Long cityId, Model model) {
        List<Homestay> homestays;
        if (cityId != null) {
            homestays = homestayService.findByCityId(cityId);
        } else {
            homestays = homestayService.findAll();
        }
        model.addAttribute("homestays", homestays);
        model.addAttribute("cities", cityService.findAll());
        model.addAttribute("selectedCityId", cityId);
        return "homestays/list";
    }

    // ====== VIEW DETAIL ======
    @GetMapping("/view/{id}")
    public String viewHomestay(@PathVariable Long id, Model model) {
        Homestay homestay = homestayService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Homestay ID: " + id));
        model.addAttribute("homestay", homestay);
        return "homestays/view";
    }

    // ====== CREATE ======
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("homestay", new Homestay());
        model.addAttribute("cities", cityService.findAll());
        return "homestays/create";
    }

    @PostMapping("/create")
    public String createHomestay( @Valid @ModelAttribute("homestay") Homestay homestay,BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("homestay", homestay);
            return "homestays/create";
        }
        homestayService.save(homestay);
        redirectAttributes.addFlashAttribute("success", "Thêm homestay thành công!");
        return "redirect:/homestays";
    }

    // ====== UPDATE ======
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Homestay homestay = homestayService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid Homestay ID: " + id));
        model.addAttribute("homestay", homestay);
        model.addAttribute("cities", cityService.findAll());
        return "homestays/update";
    }

    @PostMapping("/edit/{id}")
    public String updateHomestay(@PathVariable Long id, @ModelAttribute Homestay homestay) {
        homestay.setId(id);
        homestayService.save(homestay);
        return "redirect:/homestays";
    }

    // ====== DELETE ======
    @GetMapping("/delete/{id}")
    public String deleteHomestay(@PathVariable Long id, Model model) {
        model.addAttribute("id", id);
        return "homestays/delete";
    }

    @PostMapping("/delete/{id}")
    public String deleteHomestay(@PathVariable Long id) {
        homestayService.deleteById(id);
        return "redirect:/homestays";
    }
}
