package com.example.session09_hibernate.controller;

import com.example.session09_hibernate.model.Category;
import com.example.session09_hibernate.model.Seed;
import com.example.session09_hibernate.service.CategoryService;
import com.example.session09_hibernate.service.SeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/seeds")
public class SeedController {
    @Autowired
    public SeedService seedService;
    @Autowired
    public CategoryService categoryService;
    @GetMapping
    public String showSeeds(Model model, @RequestParam (name = "page",defaultValue = "1") int page,
                            @RequestParam (name = "size",defaultValue = "5") int size,
                            @RequestParam (name = "searchName", required = false) String searchName) {
        List<Seed> seeds = seedService.findAllSeed(page, size,searchName);
        long totalElements = seedService.countAllSeed(searchName);
        int totalPages = (int) Math.ceil(totalElements/(double) size);
        List<Integer> pages = new ArrayList<Integer>();
        for (int i = 1; i <= totalPages; i++) {
            pages.add(i);
        }
        model.addAttribute("searchName", searchName);
        model.addAttribute("pages", pages);
        model.addAttribute("seeds", seeds);
        model.addAttribute("page",page);
        model.addAttribute("size",size);
        return "listSeed";
    }
    @GetMapping ("/add")
    public String showAddForm(Model model) {
        Seed seed = new Seed();
        model.addAttribute("seed", seed);
        model.addAttribute("categories", categoryService.findAll());
        return "addSeedForm";
    }
    @PostMapping ("/add")
    public String addSeed(@ModelAttribute("seed") Seed seed, Model model) {
        //validate kt trung lap ten
        if (seedService.existsBySeedName(seed.getSeedName())) {
            model.addAttribute("error", "Tên hạt giống đã tồn tại!");
            model.addAttribute("categories", categoryService.findAll());
            return "addSeedForm";
        }
        seedService.saveSeed(seed);
        return "redirect:/seeds";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long seedId, Model model) {
        Seed seed = seedService.findSeedById(seedId);
        if (seed == null) {
            return "redirect:/seeds";
        }

        model.addAttribute("seed", seed);
        model.addAttribute("categories", categoryService.findAll());
        return "editSeedForm";
    }
    @PostMapping ("/edit/{id}")
    public String updateSeed(@PathVariable("id") Long seedId, @ModelAttribute("seed") Seed seed, Model model) {
        Seed existingSeed = seedService.findSeedById(seedId);

        if (existingSeed == null) {
            return "redirect:/seeds";
        }
        if (!existingSeed.getSeedName().equals(seed.getSeedName()) && seedService.existsBySeedName(seed.getSeedName())) {
            model.addAttribute("error","Tên hạt giống đã tồn tại!");
            model.addAttribute("categories", categoryService.findAll());
            return "editSeedForm";
        }

        existingSeed.setSeedName(seed.getSeedName());
        existingSeed.setQuantity(seed.getQuantity());
        existingSeed.setCatalog(seed.getCatalog());
        boolean result = seedService.updateSeed(seed);
        if (!result) {
            model.addAttribute("error", "Cập nhật hạt giống thất bại!");
            model.addAttribute("categories", categoryService.findAll());
            return "editSeedForm";
        }
        return "redirect:/seeds";
    }
    @GetMapping ("/delete/{id}")
    public String deleteSeed(@PathVariable("id") Long seedId, RedirectAttributes redirectAttributes) {
        boolean result = seedService.deleteSeed(seedId);
       if (result) {
           redirectAttributes.addFlashAttribute("message", "Seed has been deleted!");
       }else {
           redirectAttributes.addFlashAttribute("error", "Delete seed failed");
       }
       return "redirect:/seeds";

        }

    }




