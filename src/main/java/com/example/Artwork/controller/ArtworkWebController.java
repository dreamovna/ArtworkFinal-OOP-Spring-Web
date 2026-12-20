package com.example.Artwork.controller;

import com.example.Artwork.model.Artist;
import com.example.Artwork.model.Artwork;
import com.example.Artwork.service.ArtistService;
import com.example.Artwork.service.ArtworkService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/ui/artworks")
public class ArtworkWebController {
    private final ArtworkService artworkService;
    private final ArtistService artistService;



    public ArtworkWebController(ArtworkService artworkService, ArtistService artistService) {
        this.artworkService = artworkService;
        this.artistService = artistService;
    }

    // список
    @GetMapping
    public String showArtworkList(Model model) {
        Map<Integer, String> artistNames = artistService.getAllArtists().stream()
                .collect(Collectors.toMap(Artist::getId, Artist::getName));
        model.addAttribute("artworks", artworkService.getAllArtworks());
        model.addAttribute("artistNames", artistNames);
        return "artworks";
    }

    // открыть форму добавления
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("artwork", new Artwork());
        model.addAttribute("artists", artistService.getAllArtists());
        return "add-artwork";
    }

    // сохранить новую
    @PostMapping("/save")
    public String saveArtwork(@ModelAttribute("artwork") Artwork artwork) {
        artworkService.addArtwork(artwork);
        return "redirect:/ui/artworks";
    }

    // открыть форму редактирования
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("artwork", artworkService.getArtworkById(id));
        model.addAttribute("artists", artistService.getAllArtists());
        return "edit-artwork";
    }

    // обновить
    @PostMapping("/update/{id}")
    public String updateArtwork(@PathVariable("id") int id,
                                @ModelAttribute("artwork") Artwork artwork) {
        artworkService.updateArtwork(id, artwork);
        return "redirect:/ui/artworks";
    }

    // удалить
    @GetMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable("id") int id) {
        artworkService.deleteArtwork(id);
        return "redirect:/ui/artworks";
    }
}