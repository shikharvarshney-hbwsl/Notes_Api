package com.notesapiapplication.notesApiApplication.service;

import com.notesapiapplication.notesApiApplication.entity.Note;
import com.notesapiapplication.notesApiApplication.entity.User;
import com.notesapiapplication.notesApiApplication.exception.NoteNotFoundException;
import com.notesapiapplication.notesApiApplication.exception.UnauthorizedException;
import com.notesapiapplication.notesApiApplication.repository.NoteRepository;
import com.notesapiapplication.notesApiApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private UserRepository userRepository;

    private User getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Note createNote(String title, String content, String username) {
        User user = getUser(username);

        Note note = new Note();
        note.setTitle(title);
        note.setContent(content);
        note.setUser(user);

        return noteRepository.save(note);
    }

    public List<Note> getAllNotes(String username) {
        return noteRepository.findByUser(getUser(username));
    }

    public Note getNoteById(Long id, String username) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note not found"));

        if (!note.getUser().getUsername().equals(username)) {
            throw new UnauthorizedException("Access denied");
        }

        return note;
    }

    public void deleteNote(Long id, String username) {

        Note note = getNoteById(id, username);
        noteRepository.delete(note);
    }

    public List<Note> searchNotes(String title, String username) {
        return noteRepository.findByUserAndTitleContaining(getUser(username), title);
    }
}
