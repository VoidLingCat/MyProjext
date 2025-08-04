package com.example.demo.HomeCareInstitution;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/institutions")
public class HomeCareInstitutionController {

	@Autowired
	private HomeCareInstitutionRepository repo;

	// 查詢全部
	@GetMapping
	public String list(Model model) {
		List<HomeCareInstitution> list = repo.findAll();
		model.addAttribute("institutions", list);
		return "institution/list";
	}

	// 顯示新增表單
	@GetMapping("/add")
	public String addForm(Model model) {
		model.addAttribute("institution", new HomeCareInstitution());
		return "institution/form";
	}

	// 儲存（新增或修改）
	@PostMapping("/save")
	public String save(@ModelAttribute HomeCareInstitution institution) {
		institution.setModifierAccount("admin");
		institution.setModifiedAt(java.time.LocalDateTime.now());

		if (institution.getId() == null) {
			institution.setCreatorAccount("admin");
			institution.setCreatedAt(java.time.LocalDateTime.now());
		}

		repo.save(institution);
		return "redirect:/institutions";
	}

	// 顯示修改表單
	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Integer id, Model model) {
		HomeCareInstitution institution = repo.findById(id).orElseThrow();
		model.addAttribute("institution", institution);
		return "institution/form";
	}

	// 刪除
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Integer id) {
		repo.deleteById(id);
		return "redirect:/institutions";
	}

    //登入
	@GetMapping("/institutions")
	public String listInstitutions(Model model) {
		model.addAttribute("list", repo.findAll());
		return "institution/list"; // templates/institution/list.html
	}
}