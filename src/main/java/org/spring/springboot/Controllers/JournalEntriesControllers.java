package org.spring.springboot.Controllers;

import org.spring.springboot.Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class JournalEntriesControllers {
    private Map<Long,JournalEntry> journalEntries = new HashMap<>();
    @GetMapping("/journal-entries")
    public List<JournalEntry> getAllEntries()
    {
      return new ArrayList<>(journalEntries.values());
    }
    @PostMapping("/journal-entries")
    public JournalEntry createEntry(@RequestBody JournalEntry entry)
    {
        journalEntries.put(entry.getId(),entry);
        return entry;
    }

}
