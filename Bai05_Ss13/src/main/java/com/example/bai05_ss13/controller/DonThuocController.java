package com.example.bai05_ss13.controller;

import com.example.bai05_ss13.model.DonThuoc;
import com.example.bai05_ss13.service.DonThuocService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/don-thuoc")
public class DonThuocController {

    private final DonThuocService donThuocService;

    public DonThuocController(DonThuocService donThuocService) {
        this.donThuocService = donThuocService;
    }

    @GetMapping
    public String list(@RequestParam(value = "maBenhNhan", required = false) String maBenhNhan,
                       Model model) {
        List<DonThuoc> dsDonThuoc;
        if (maBenhNhan == null || maBenhNhan.isBlank()) {
            dsDonThuoc = donThuocService.getAll();
        } else {
            dsDonThuoc = donThuocService.searchByMaBenhNhan(maBenhNhan.trim());
        }
        model.addAttribute("dsDonThuoc", dsDonThuoc);
        model.addAttribute("maBenhNhan", maBenhNhan == null ? "" : maBenhNhan);
        return "donthuoc/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        DonThuoc donThuoc = new DonThuoc();
        donThuoc.setNgayKeDon(LocalDate.now());
        donThuoc.setSoLuong(0);
        model.addAttribute("donThuocForm", donThuoc);
        model.addAttribute("isEdit", false);
        return "donthuoc/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("donThuocForm") DonThuoc donThuoc,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "donthuoc/form";
        }
        donThuocService.create(donThuoc);
        redirectAttributes.addFlashAttribute("message", "Them don thuoc thanh cong");
        return "redirect:/don-thuoc";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return donThuocService.getById(id)
                .map(donThuoc -> {
                    model.addAttribute("donThuocForm", donThuoc);
                    model.addAttribute("isEdit", true);
                    return "donthuoc/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Khong tim thay don thuoc");
                    return "redirect:/don-thuoc";
                });
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("donThuocForm") DonThuoc donThuoc,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "donthuoc/form";
        }
        donThuoc.setId(id);
        donThuocService.update(donThuoc);
        redirectAttributes.addFlashAttribute("message", "Cap nhat don thuoc thanh cong");
        return "redirect:/don-thuoc";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        donThuocService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Xoa don thuoc thanh cong");
        return "redirect:/don-thuoc";
    }
}

