package com.example.notesmanagerbackend.service;

import com.example.notesmanagerbackend.model.Note;
import com.example.notesmanagerbackend.model.User;
import com.example.notesmanagerbackend.repository.NoteRepository;
import com.example.notesmanagerbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
    @Autowired private NoteRepository noteRepository;
    @Autowired private UserRepository userRepository;

    public List<Note> getNotes(Long userId){
        return noteRepository.findByUserId(userId);
    }

    public List<Note> findByTitleContainingIgnoreCase(String search, Long userId){
        return noteRepository.findByUserIdAndTitleContainingIgnoreCase(userId, search);
    }

    public Note addNote(Note note, Long userId){
        User user = userRepository.findById(userId).orElseThrow();
        note.setUser(user);
        return noteRepository.save(note);
    }

    public void deleteNote(Long id){
        noteRepository.deleteById(id);
    }
}
