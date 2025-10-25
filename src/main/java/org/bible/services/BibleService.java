package org.bible.services;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import exceptions.ScriptureNotFoundException;
import org.bible.dtos.BibleVerseRequest;
import org.bible.models.Bible;
import org.bible.models.Verse;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class  BibleService {
    public Bible readBibleFromFile(String filePath) {
        Bible bible = null;
        try {
            XmlMapper xmlMapper = new XmlMapper();
            bible = xmlMapper.readValue(new File(filePath), Bible.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bible;
    }

    public String getVerse(BibleVerseRequest request) {
        Bible bible = readBibleFromFile(request.getFilePath());

        return bible.getBooks().stream()
                .filter(book -> book.getBname().equalsIgnoreCase(request.getBookName()))
                .flatMap(book -> book.getChapters().stream())
                .filter(chapter -> chapter.getCnumber() == request.getChapter())
                .flatMap(chapter -> chapter.getVerses().stream())
                .filter(verse -> verse.getVnumber() == request.getVerse())
                .map(verse -> verse.getValue())
                .findFirst()
                .orElseThrow(() -> new ScriptureNotFoundException("Scripture not found"));
    }
}
