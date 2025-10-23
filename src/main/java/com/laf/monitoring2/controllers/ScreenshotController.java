package com.laf.monitoring2.controllers;


import com.laf.monitoring2.ScreenshotStore;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/screenshots")
public class ScreenshotController {
    private final ScreenshotStore store;
//    private final Map<String, byte[]> latestScreenshots = new ConcurrentHashMap<>();

    public ScreenshotController(final ScreenshotStore store) {
        this.store = store;
    }

    @PostMapping("/{studentId}")
    public ResponseEntity<String> uploadScreenshot(@PathVariable String studentId, @RequestParam("file") MultipartFile file) throws IOException {

//        try {
//            latestScreenshots.put(studentId, file.getBytes());
//            return ResponseEntity.ok("Screenshot received for student " + studentId);
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body("Error saving screenshot");
//        }
        store.getLatestScreenshots().put(studentId,file.getBytes());
        return ResponseEntity.ok().body("Successfully uploaded screenshot");

    }

    @GetMapping("/{studentId}")
    public ResponseEntity<byte[]> getScreenshot(@PathVariable String studentId) {
//        byte[] image = latestScreenshots.get(studentId);
//        if (image == null) {return ResponseEntity.notFound().build();}

        byte[] image =store.getLatestScreenshots().get(studentId);
        if(image == null) { return ResponseEntity.notFound().build(); }

        return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(image);


    }

//    @GetMapping
//    public ResponseEntity<Map<String, String>> listStudents(){
//        return ResponseEntity.ok(latestScreenshots.keySet().stream().collect(Collectors.toMap(id -> id, id -> "/screenshots/" + id)));
//    }

}
