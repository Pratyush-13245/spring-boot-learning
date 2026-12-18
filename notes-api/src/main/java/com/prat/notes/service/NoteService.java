package com.prat.notes.service;

import com.prat.notes.models.Note;
import com.prat.notes.repository.NoteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {   // DI again
        this.noteRepository = noteRepository;
    }

    public List<Note> getAll() {
        return noteRepository.findAll();
    }

    public Note getById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found with id " + id));
    }

    public Note create(Note note) {
        return noteRepository.save(note);
    }

    public Note update(Long id, Note updated) {
        Note existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setContent(updated.getContent());
        return existing;
    }

    public void delete(Long id) {
        if (!noteRepository.deleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found with id " + id);
        }
    }
}