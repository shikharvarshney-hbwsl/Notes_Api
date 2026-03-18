package com.notesapiapplication.notesApiApplication.controller;

import com.notesapiapplication.notesApiApplication.dto.NoteDTO;
import com.notesapiapplication.notesApiApplication.entity.Note;
import com.notesapiapplication.notesApiApplication.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping
    public Note create(@RequestBody NoteDTO dto, Principal principal) {
        return noteService.createNote(
                dto.getTitle(),
                dto.getContent(),
                principal.getName()
        );
    }

    @GetMapping
    public List<Note> getAll(Principal principal) {
        return noteService.getAllNotes(principal.getName());
    }

    @GetMapping("/{id}")
    public Note getById(@PathVariable Long id, Principal principal) {
        return noteService.getNoteById(id, principal.getName());
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, Principal principal) {
        noteService.deleteNote(id, principal.getName());
        return "Deleted successfully";
    }

    @GetMapping("/search")
    public List<Note> search(@RequestParam String title, Principal principal) {
        return noteService.searchNotes(title, principal.getName());
    }
}
