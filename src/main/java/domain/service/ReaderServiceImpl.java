package domain.service;

import domain.exception.ReaderNotFoundException;
import domain.exception.ReaderWithIdAlreadyExistsException;
import domain.model.Reader;
import domain.repository.LibraryItemRepository;
import domain.repository.ReaderRepository;

import java.util.List;

public class ReaderServiceImpl implements ReaderService{

    private final LibraryItemRepository libraryItemRepository;
    private final ReaderRepository readerRepository;

    public ReaderServiceImpl(LibraryItemRepository libraryItemRepository, ReaderRepository readerRepository) {
        this.libraryItemRepository = libraryItemRepository;
        this.readerRepository = readerRepository;
    }

    @Override
    public void addReader(Reader reader) {
        if (readerRepository.findReaderById(reader.getId()) != null) {
            throw new ReaderWithIdAlreadyExistsException(reader.getId());
        }
        readerRepository.save(reader);
    }

    @Override
    public void removeReader(long id) {
        if (readerRepository.findReaderById(id) == null) {
            throw new ReaderNotFoundException(id);
        }
        readerRepository.delete(id);
    }

    @Override
    public Reader findReader(long id) {
        Reader reader = readerRepository.findReaderById(id);
        if (reader == null) {
            throw new ReaderNotFoundException(id);
        }
        return reader;
    }

    @Override
    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }
}
