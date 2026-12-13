package br.com.allyson.linkshortner_backend.repository;

import br.com.allyson.linkshortner_backend.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LinkRepository extends JpaRepository<Link, Long> {
}
