package com.example.notesmanagerbackend.controller;

import com.example.notesmanagerbackend.model.Note;
import com.example.notesmanagerbackend.service.NoteService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NotesController {

    @Autowired
    private NoteService noteService;

    @GetMapping
    public List<Note> getNotes(@RequestParam(required = false) String search, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (search != null && !search.isEmpty()) {
            return noteService.findByTitleContainingIgnoreCase(search, userId);
        }
        return noteService.getNotes(userId);
    }

    @PostMapping
    public Note addNote(@RequestBody Note note, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return noteService.addNote(note, userId);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
    }
}
