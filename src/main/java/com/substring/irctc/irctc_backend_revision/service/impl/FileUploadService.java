package com.substring.irctc.irctc_backend_revision.service.impl;

import com.substring.irctc.irctc_backend_revision.dto.ImageMetaData;
import com.substring.irctc.irctc_backend_revision.helper.Helper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;

//1st implimentation
@Service
public class FileUploadService implements com.substring.irctc.irctc_backend_revision.service.FileUploadService {

    @Value("${file.upload.folder}")
    private String folder;

    @Override
    public ImageMetaData upload(MultipartFile file) throws IOException {
        String originalFileName = file.getOriginalFilename();

        InputStream inputStream = file.getInputStream();
//        String folder="uploads/";

        if(!Files.exists(Paths.get(folder))){
//            System.out.println("creating folder");
            Files.createDirectories(Paths.get(folder));
        }
//        String fileNameWithPath=folder+ UUID.randomUUID()+"_"+originalFileName;
        String fileNameWithPath= Helper.getFileName(folder,file.getOriginalFilename());

        //lets upload the file
        Files.copy(file.getInputStream(),Paths.get(fileNameWithPath), StandardCopyOption.REPLACE_EXISTING);

        ImageMetaData metaData=new ImageMetaData();
        metaData.setFileId(UUID.randomUUID().toString());
        metaData.setFileName(fileNameWithPath);
        metaData.setFileSize(file.getSize());
        metaData.setContentType(file.getContentType());
        metaData.setFileName(file.getOriginalFilename());
        metaData.setUploadedAt(LocalDateTime.now());

        return metaData;
    }
}
