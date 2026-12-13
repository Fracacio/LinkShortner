package br.com.allyson.linkshortner_backend.controller;

import br.com.allyson.linkshortner_backend.model.Link;
import br.com.allyson.linkshortner_backend.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/base")
public class LinkController {

    @Autowired
    private LinkService linkService;

    @GetMapping("/{id}")
    public Link getLinkById(@PathVariable Long id){
        return linkService.getLinkById(id);
    }
}
