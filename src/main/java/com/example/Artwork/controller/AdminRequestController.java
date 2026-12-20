package com.example.Artwork.controller;

import com.example.Artwork.exception.InvalidRequestException;
import com.example.Artwork.model.Artwork;
import com.example.Artwork.model.User;
import com.example.Artwork.service.ArtworkService;
import com.example.Artwork.service.RequestService;
import com.example.Artwork.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/ui/requests")
public class AdminRequestController {
    private final RequestService requestService;
    private final ArtworkService artworkService;
    private final UserService userService;

    public AdminRequestController(RequestService requestService, ArtworkService artworkService,
                                  UserService userService) {
        this.requestService = requestService;
        this.artworkService = artworkService;
        this.userService = userService;
    }

    @GetMapping
    public String list(Model model) {
        Map<Integer, String> userNames = userService.getAllUsers().stream()
                .collect(Collectors.toMap(User::getId, User::getUsername));
        Map<Integer, String> artworkTitles = artworkService.getAllArtworks().stream()
                .collect(Collectors.toMap(Artwork::getId, Artwork::getTitle));
        model.addAttribute("requests", requestService.getAllRequests());
        model.addAttribute("userNames", userNames);
        model.addAttribute("artworkTitles", artworkTitles);
        return "admin-requests";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable("id") int id, RedirectAttributes ra) {
        try {
            requestService.approve(id);
        } catch (InvalidRequestException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/ui/requests";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable("id") int id, RedirectAttributes ra) {
        try {
            requestService.reject(id);
        } catch (InvalidRequestException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/ui/requests";
    }
}