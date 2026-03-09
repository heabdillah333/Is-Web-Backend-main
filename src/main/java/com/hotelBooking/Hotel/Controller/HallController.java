package com.hotelBooking.Hotel.Controller;

import com.hotelBooking.Hotel.Models.Hall;
import com.hotelBooking.Hotel.Services.HallServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/halls")
public class HallController {

    @Autowired
    private HallServices hallServices;

    private static final String IMAGE_DIRECTORY = "src/main/resources/uploaded_images/";

    @PostMapping("/add")
    public ResponseEntity<Hall> addHall(
            @RequestParam("hallType") String hallType,
            @RequestParam("hallPrice") int hallPrice,
            @RequestParam("hallPicture") MultipartFile hallPicture
    ) {
        try {
            File directory = new File(IMAGE_DIRECTORY);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String uniqueFilename = UUID.randomUUID().toString() + "_" + hallPicture.getOriginalFilename();
            Path path = Paths.get(IMAGE_DIRECTORY + uniqueFilename);
            Files.write(path, hallPicture.getBytes());

            Hall hall = new Hall();
            hall.setHallType(hallType);
            hall.setHallPrice(hallPrice);
            hall.setHallPicture(uniqueFilename);
            hall.setHallStatus("Active");

            Hall savedHall = hallServices.saveHall(hall);

            return ResponseEntity.ok(savedHall);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        }
    }

    @GetMapping("/get")
    public List<Hall> getHalls() {
        try {
            return hallServices.getAllHalls();
        } catch (Exception e) {
            e.printStackTrace();
            return (List<Hall>) ResponseEntity.status(500).body(null);
        }
    }

    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            Path path = Paths.get(IMAGE_DIRECTORY).resolve(filename);
            Resource resource = new UrlResource(path.toUri());
            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        }
    }

    @DeleteMapping("/delete/{hallId}")
    public ResponseEntity<Void> deleteHall(@PathVariable int hallId) {
        try {
            hallServices.deleteHall(hallId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}