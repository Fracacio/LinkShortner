package br.com.allyson.linkshortner_backend.service;

import br.com.allyson.linkshortner_backend.model.Link;
import br.com.allyson.linkshortner_backend.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LinkService {
    @Autowired
    private LinkRepository linkRepository;

    public Link getLinkById(Long id){
        Optional<Link> link = linkRepository.findById(id);
        if(link.isPresent()){
            Link l = link.get();
            return new Link(l.getUrlRedirect());
        } else {
            return null;
        }
    }
}
