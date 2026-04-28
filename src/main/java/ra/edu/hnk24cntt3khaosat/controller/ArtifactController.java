package ra.edu.hnk24cntt3khaosat.controller;

import org.springframework.stereotype.Controller;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.hnk24cntt3khaosat.entity.Artifact;
import ra.edu.hnk24cntt3khaosat.service.ArtifactService;

@Controller
@RequestMapping("/artifacts")
public class ArtifactController {
    @Autowired
    private ArtifactService artifactService;

    private static final int PAGE_SIZE = 5;

    @GetMapping
    public String listArtifacts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            Model model) {

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.by("date").descending());
        Page<Artifact> artifactPage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            artifactPage = artifactService.searchArtifacts(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            artifactPage = artifactService.getAllArtifacts(pageable);
        }

        model.addAttribute("artifacts", artifactPage.getContent());
        model.addAttribute("currentPage", artifactPage.getNumber());
        model.addAttribute("totalPages", artifactPage.getTotalPages());
        model.addAttribute("totalItems", artifactPage.getTotalElements());
        model.addAttribute("pageSize", PAGE_SIZE);

        if (artifactPage.getTotalElements() == 0) {
            if (keyword != null && !keyword.trim().isEmpty()) {
                model.addAttribute("emptyMessage", "Không tìm thấy hiện vật nào phù hợp với từ khóa: " + keyword);
            } else {
                model.addAttribute("emptyMessage", "Hiện chưa có hiện vật nào trong bảo tàng");
            }
        }

        return "list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("artifact", new Artifact());
        return "form";
    }

    @PostMapping("/save")
    public String saveArtifact(@Valid @ModelAttribute("artifact") Artifact artifact,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "form";
        }

        artifactService.saveArtifact(artifact);
        redirectAttributes.addFlashAttribute("successMessage", "Thêm hiện vật thành công!");
        return "redirect:/artifacts";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        if (!artifactService.existsById(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy hiện vật!");
            return "redirect:/artifacts";
        }

        Artifact artifact = artifactService.getArtifactById(id).get();
        model.addAttribute("artifact", artifact);
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateArtifact(@PathVariable Long id,
                                 @Valid @ModelAttribute("artifact") Artifact artifact,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "edit";
        }

        artifact.setId(id);
        artifactService.updateArtifact(artifact);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật hiện vật thành công!");
        return "redirect:/artifacts";
    }

    @GetMapping("/delete/{id}")
    public String deleteArtifact(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (artifactService.existsById(id)) {
            artifactService.deleteArtifact(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa hiện vật thành công!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy hiện vật để xóa!");
        }
        return "redirect:/artifacts";
    }
}
