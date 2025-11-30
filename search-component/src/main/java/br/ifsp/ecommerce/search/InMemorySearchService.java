package br.ifsp.ecommerce.search;

import br.ifsp.ecommerce.domain.Book;
import br.ifsp.ecommerce.domain.BookFormat;
import br.ifsp.ecommerce.domain.BookStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class InMemorySearchService implements SearchService {

    private final List<Book> books = new ArrayList<>();

    public InMemorySearchService() {
        seed();
    }

    private void seed() {
        books.add(new Book(1L, "Clean Code", "Robert C. Martin", "Alta Books", "Programação",
                BookFormat.BROCHURA, BookStatus.DISPONIVEL, 10, 464, 2008,
                BigDecimal.valueOf(100.00)));

        books.add(new Book(2L, "Design Patterns", "GOF", "Addison Wesley", "Programação",
                BookFormat.CAPA_DURA, BookStatus.DISPONIVEL, 5, 395, 1994,
                BigDecimal.valueOf(200.00)));

        books.add(new Book(3L, "The Pragmatic Programmer", "Andrew Hunt", "Addison Wesley", "Programação",
                BookFormat.DIGITAL, BookStatus.DISPONIVEL, 8, 352, 2019,
                BigDecimal.valueOf(150.00)));

        books.add(new Book(4L, "Refactoring", "Martin Fowler", "Addison Wesley", "Programação",
                BookFormat.BROCHURA, BookStatus.FORA_DE_CIRCULACAO, 0, 431, 1999,
                BigDecimal.valueOf(180.00)));
    }

    @Override
    public List<Book> searchByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByPublisher(String publisher) {
        return books.stream()
                .filter(b -> b.getPublisher().toLowerCase().contains(publisher.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> searchByCategory(String category) {
        return books.stream()
                .filter(b -> b.getCategory().toLowerCase().contains(category.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Book findById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
