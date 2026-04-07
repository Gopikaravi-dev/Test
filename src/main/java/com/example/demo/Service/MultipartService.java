package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.MultipartEntity;
import com.example.demo.Repository.MultipartRepository;

@Service
public class MultipartService {

    @Autowired
    private MultipartRepository repo;

    public MultipartEntity createData(String name,
                                      MultipartFile projectFile,
                                      MultipartFile images) throws Exception {

        MultipartEntity data = new MultipartEntity();

        data.setName(name);
        data.setProjectFile(projectFile.getBytes());
        data.setImages(images.getBytes());

        return repo.save(data);
    }

    public List<MultipartEntity> getData(){
    	
    	
        return repo.findAll();
    }

	public void deleteData(Long data) {
		repo.deleteById(data);
		
	}

	public Optional<MultipartEntity> getPdfId(Long id) {
	 Optional<MultipartEntity> pdf= repo.findById(id);
		return pdf;
	}

}







//
//package com.example.demo.Service;
//
////import java.nio.file.Files;
////import java.nio.file.Path;
////import java.nio.file.Paths;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////import org.springframework.web.multipart.MultipartFile;
////
////import com.example.demo.Entity.MultipartEntity;
////import com.example.demo.Repository.MultipartRepository;
////
////@Service
////public class MultipartService {
////
////    @Autowired
////    private MultipartRepository repo;
////
////    private final String uploadDir = "uploads/";
////
////    public MultipartEntity createData(MultipartFile images,
////                                      MultipartFile projectFile,
////                                      String name
////                                      ) throws Exception {
////
////        Path projectPath = Paths.get(uploadDir + projectFile.getOriginalFilename());
////        Files.write(projectPath, projectFile.getBytes());
////
////        Path imagePath = Paths.get(uploadDir + images.getOriginalFilename());
////        Files.write(imagePath, images.getBytes());
////
////        MultipartEntity data = new MultipartEntity();
////
////        data.setName(name);
////        data.setProjectFile(projectPath.toString());
////        data.setImages(imagePath.toString());
////
////        return repo.save(data);
////    }
////}
////
//
//import java.io.IOException;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.example.demo.Entity.MultipartEntity;
//import com.example.demo.Repository.MultipartRepository;
//
//@Service
//public class MultipartService {
//
//	@Autowired
//	private MultipartRepository repo;
//
//	public List<MultipartEntity> getData() {
//		return repo.findAll();
//	}   
//
//	public MultipartEntity createData(MultipartFile images2, MultipartFile projectFile, MultipartFile images) throws IOException {
//		 MultipartEntity data = new MultipartEntity();
//
//	        data.setName(images2);
//	        data.setProjectFile(projectFile.getBytes());
//	        data.setImages(images.getBytes());
//
//		return data;
//	}
//
//	
//}
