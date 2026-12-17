package domain.repository;

import domain.model.LibraryItem;
import domain.model.Reader;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface ReaderRepository {

    void save(Reader reader);
    void delete(long id);
    Reader findReaderById(long id);
    List<Reader> findAll();

}
