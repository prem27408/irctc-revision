package com.substring.irctc.irctc_backend_revision.service;

import com.substring.irctc.irctc_backend_revision.dto.ImageMetaData;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileUploadService {

    ImageMetaData upload(MultipartFile file) throws IOException;
}
