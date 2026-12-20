package com.example.Artwork.controller;

import com.example.Artwork.exception.ArtworkNotAvailableException;
import com.example.Artwork.model.Artist;
import com.example.Artwork.model.Artwork;
import com.example.Artwork.model.User;
import com.example.Artwork.service.ArtistService;
import com.example.Artwork.service.ArtworkService;
import com.example.Artwork.service.RequestService;
import jakarta.servlet.http.HttpSession;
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
@RequestMapping("/shop")
public class ShopController {
    private final ArtworkService artworkService;
    private final ArtistService artistService;
    private final RequestService requestService;

    public ShopController(ArtworkService artworkService, ArtistService artistService,
                          RequestService requestService) {
        this.artworkService = artworkService;
        this.artistService = artistService;
        this.requestService = requestService;
    }

    @GetMapping
    public String shop(Model model) {
        Map<Integer, String> artistNames = artistService.getAllArtists().stream()
                .collect(Collectors.toMap(Artist::getId, Artist::getName));
        model.addAttribute("artworks", artworkService.getArtworkAvailable("Available"));
        model.addAttribute("artistNames", artistNames);
        return "shop";
    }

    @GetMapping("/artists/{id}")
    public String artistPage(@PathVariable("id") int id, Model model) {
        model.addAttribute("artist", artistService.getArtistById(id));
        model.addAttribute("artworks", artworkService.getArtworksByArtist(id));
        return "artist";
    }

    @PostMapping("/buy/{id}")
    public String buy(@PathVariable("id") int id, HttpSession session, RedirectAttributes ra) {
        User user = (User) session.getAttribute("user");
        try {
            requestService.createRequest(user.getId(), id);
            ra.addFlashAttribute("message", "Request sent");
        } catch (ArtworkNotAvailableException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/shop";
    }

    @GetMapping("/requests")
    public String myRequests(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        Map<Integer, String> artworkTitles = artworkService.getAllArtworks().stream()
                .collect(Collectors.toMap(Artwork::getId, Artwork::getTitle));
        model.addAttribute("requests", requestService.getRequestsByUser(user.getId()));
        model.addAttribute("artworkTitles", artworkTitles);
        return "my-requests";
    }
}