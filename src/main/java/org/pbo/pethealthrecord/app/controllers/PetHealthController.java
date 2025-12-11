package org.pbo.pethealthrecord.app.controllers;

import org.pbo.pethealthrecord.app.dto.PetHealthForm;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.services.AuthTokenService;
import org.pbo.pethealthrecord.app.services.PetHealthService;
import org.pbo.pethealthrecord.app.utils.ConstUtil;
import org.pbo.pethealthrecord.app.views.PetView; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays; 
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/pet")
public class PetHealthController {

    @Autowired private PetHealthService petService;
    @Autowired private AuthTokenService authService;

    // Helper untuk ambil user dari token
    private User getUser(String token) {
        return authService.getUserByToken(token);
    }
    
    // Helper untuk daftar jenis hewan
    private List<String> getJenisHewanList() {
        return Arrays.asList(
            "Anjing", "Kucing", "Burung", "Hamster", 
            "Kelinci", "Ikan", "Reptil", "Kura-kura", "Lainnya"
        );
    }

    // 1. TAMPILKAN LIST
    @GetMapping
    public String listPage(@CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token, Model model) {
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        model.addAttribute("pets", petService.getAll(user.getId()));
        model.addAttribute("userName", user.getName());
        return PetView.LIST; 
    }

    // 2. FORM TAMBAH
    @GetMapping("/add")
    public String addPage(@CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token, Model model) {
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        model.addAttribute("form", new PetHealthForm());
        model.addAttribute("userName", user.getName());
        model.addAttribute("jenisHewanList", getJenisHewanList());
        
        return PetView.FORM; 
    }

    // 3. PROSES SIMPAN
    @PostMapping("/save")
    public String saveRecord(@CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token, 
                             @ModelAttribute PetHealthForm form,
                             RedirectAttributes redirectAttributes) {
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        petService.save(form, user.getId());
        redirectAttributes.addFlashAttribute("successMessage", "Data hewan berhasil disimpan!");
        return "redirect:/pet";
    }

    // 4. FORM EDIT
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable UUID id, 
                           @CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token, 
                           Model model) {
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        var existingPet = petService.getById(id);
        
        model.addAttribute("pet", existingPet); 
        model.addAttribute("form", new PetHealthForm()); 
        model.addAttribute("userName", user.getName());
        model.addAttribute("jenisHewanList", getJenisHewanList());
        
        return PetView.EDIT; 
    }

    // 5. PROSES UPDATE
    @PostMapping("/update/{id}")
    public String updateRecord(@PathVariable UUID id, 
                               @CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token,
                               @ModelAttribute PetHealthForm form,
                               RedirectAttributes redirectAttributes) { 
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        petService.update(id, form);
        redirectAttributes.addFlashAttribute("successMessage", "Data hewan berhasil diperbarui!");
        return "redirect:/pet";
    }

    // 6. HAPUS
    @GetMapping("/delete/{id}")
    public String deleteRecord(@PathVariable UUID id,
                               @CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token,
                               RedirectAttributes redirectAttributes) { 
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        petService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Data hewan berhasil dihapus!");
        return "redirect:/pet";
    }

    // 7. DETAIL PAGE
    @GetMapping("/detail/{id}")
    public String detailPage(@PathVariable UUID id, 
                             @CookieValue(value = ConstUtil.AUTH_COOKIE_NAME, defaultValue = "") String token,
                             Model model) {
        User user = getUser(token);
        if (user == null) return "redirect:/login";

        var pet = petService.getById(id);

        model.addAttribute("pet", pet);
        model.addAttribute("userName", user.getName());
        return PetView.DETAIL; 
    }
}