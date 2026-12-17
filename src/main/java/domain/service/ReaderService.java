package domain.service;

import domain.model.Reader;

import java.util.List;

public interface ReaderService {

    void addReader(Reader reader);
    void removeReader(long id);
    Reader findReader(long id);
    List<Reader> getAllReaders();
}
