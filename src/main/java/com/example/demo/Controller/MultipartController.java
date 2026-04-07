package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.MultipartEntity;
import com.example.demo.Service.MultipartService;

@RestController
@RequestMapping("/multipart")
@CrossOrigin(origins = "http://localhost:5173")
public class MultipartController {

    @Autowired
    private MultipartService serv;

    @PostMapping("/createdata")
    public MultipartEntity createData(
            @RequestParam("name") String name,
            @RequestParam("projectFile") MultipartFile projectFile,
            @RequestParam("images") MultipartFile images) throws Exception {
        return serv.createData(name, projectFile, images);
    }

    @GetMapping("/getdata")
    public List<MultipartEntity> getDataAll(){
        return serv.getData();
    }
    
    @GetMapping("/getpdf/{id}")
    public Optional<MultipartEntity> getPdf(@PathVariable Long id) {
    	
    	return serv.getPdfId(id);
    }
    
    @DeleteMapping("/delete/{id}")
    public void removeData(@PathVariable Long id) {
    	serv.deleteData(id);
    }
}
