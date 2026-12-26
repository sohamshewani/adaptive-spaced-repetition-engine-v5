package com.example.service;

import static org.junit.Assert.*;
import java.io.File;
import java.util.List;
import com.example.engine.CardManager;
import org.junit.Before;
import org.junit.Test;

public class ExportServiceTest {
    private CardManager cardManager;
    private ExportService exportService;

    @Before
    public void setUp() throws Exception {
        cardManager = new CardManager();
        exportService = new ExportService();
    }

    @Test
    public void testExportToMarkdown() throws IOException {
        String filePath = "test.md";
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }

        cardManager.addCard("user1", new Card());
        exportService.exportToMarkdown(cardManager, filePath);
        assertTrue(file.exists());
    }
}