package br.ifsp.ecommerce.search;

import br.ifsp.ecommerce.domain.Book;
import java.util.List;

public interface SearchService {
    List<Book> searchByTitle(String title);
    List<Book> searchByAuthor(String author);
    List<Book> searchByPublisher(String publisher);
    List<Book> searchByCategory(String category);
    Book findById(Long id);
}
