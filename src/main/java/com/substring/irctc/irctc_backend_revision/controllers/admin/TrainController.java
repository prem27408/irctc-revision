package com.substring.irctc.irctc_backend_revision.controllers.admin;

import com.substring.irctc.irctc_backend_revision.dto.ErrorResponse;
import com.substring.irctc.irctc_backend_revision.dto.PagedResponse;
import com.substring.irctc.irctc_backend_revision.dto.TrainDto;
import com.substring.irctc.irctc_backend_revision.dto.TrainImageDataWithResource;
import com.substring.irctc.irctc_backend_revision.entity.TrainImage;
import com.substring.irctc.irctc_backend_revision.service.FileUploadService;
import com.substring.irctc.irctc_backend_revision.service.TrainImageService;
import com.substring.irctc.irctc_backend_revision.service.impl.TrainServiceImpl;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;

@RestController("adminTrainController")
@RequestMapping("/admin/trains")
public class TrainController {

    private TrainServiceImpl trainService;
    private FileUploadService fileUploadService;
    private TrainImageService trainImageService;

    public TrainController(FileUploadService fileUploadService, TrainImageService trainImageService, TrainServiceImpl trainService) {
        this.fileUploadService = fileUploadService;
        this.trainImageService = trainImageService;
        this.trainService = trainService;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<TrainDto>> all(
            @RequestParam(value = "page",defaultValue = "0") int page,
            @RequestParam(value = "size",defaultValue = "10") int size,
            @RequestParam(value = "sortBy",defaultValue = "name") String sortBy,
            @RequestParam(value = "sortDir",defaultValue = "asc") String sortDir
    ){
        return new ResponseEntity<>(trainService.all(page,size,sortBy,sortDir), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<TrainDto> add(@Valid @RequestBody TrainDto trainDto){
        return new ResponseEntity<>(this.trainService.add(trainDto), HttpStatus.CREATED);
    }

    @GetMapping("/{trainNo}")
    public ResponseEntity<TrainDto> get(@PathVariable("trainNo") Long trainNo){
        return new ResponseEntity<>(trainService.get(trainNo),HttpStatus.OK);
    }

    @DeleteMapping("/{trainNo}")
    public ResponseEntity<Void> delete(@PathVariable Long trainNo){
        this.trainService.delete(trainNo);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //1st implementation
//    @PostMapping("/photo")
//    public ImageMetaData uploadTrainPhoto(@RequestParam("file") MultipartFile file) throws IOException {
//
//        //learn how to upload in cloudinary
//        //process the file
//        ImageMetaData imageMetaData = fileUploadService.upload(file);
//        return imageMetaData;
//    }

    //implement paging and sorting station api
    @PostMapping("/upload/{trainNo}")
    public ResponseEntity<?> uploadTrainImage(@PathVariable Long trainNo,@RequestParam("image") MultipartFile image) throws IOException {
        String contentType=image.getContentType();
        System.out.println(contentType);
        if(contentType.toLowerCase().startsWith("image")){
            return new ResponseEntity<>(trainImageService.upload(image,trainNo),HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(new ErrorResponse("Image not uploaded","403",false),HttpStatus.BAD_REQUEST);
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainDto> updateTrain(@PathVariable Long id,@RequestBody TrainDto trainDto){
        return new ResponseEntity<>(trainService.updateTrain(id,trainDto),HttpStatus.OK);
    }

    //to fetch train Image by TrainNo
    //how to add image in cloudinary
    @GetMapping("/{trainId}/image")
    public ResponseEntity<Resource> serveTrainImage(@PathVariable Long trainId) throws MalformedURLException {

        TrainImageDataWithResource trainImageDataWithResource = trainImageService.loadTrainImageByTrainNo(trainId);
        TrainImage trainImage = trainImageDataWithResource.trainImage();
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(trainImage.getFileType()))
                .body(trainImageDataWithResource.resource());
    }

    //trains:search by title

}
