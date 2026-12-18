package com.prat.notes.repository;

import com.prat.notes.models.Note;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class NoteRepository {

    private final List<Note> notes = new ArrayList<>();
    private Long nextId = 3L;

    public NoteRepository() {
        notes.add(new Note(1L, "Spring", "Learn beans"));
        notes.add(new Note(2L, "Swagger", "Test APIs"));
    }

    public List<Note> findAll() {
        return notes;
    }

    public Optional<Note> findById(Long id) {
        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst();
    }

    public Note save(Note note) {
        note.setId(nextId++);
        notes.add(note);
        return note;
    }

    public boolean deleteById(Long id) {
        return notes.removeIf(note -> note.getId().equals(id));
    }
}