package org.bible.controllers;

import org.bible.dtos.BibleVerseRequest;
import org.bible.services.BibleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")


public class BibleControllers {
    @Autowired
    private BibleService bibleService;

    @GetMapping("/read")
    public String getVerse(
            @RequestParam String filePath,
            @RequestParam String bookName,
            @RequestParam int chapter,
            @RequestParam int verse
    ) throws Exception{

        BibleVerseRequest request = new BibleVerseRequest(filePath, bookName, chapter, verse);
        return bibleService.getVerse(request);
    }
}
