package com.substring.irctc.irctc_backend_revision.dto;

import java.time.LocalDateTime;

public class ImageMetaData {

    private String fileName;
    private String fileId;
    private String fileType;
    private String contentType;
    private Long fileSize;
    private LocalDateTime uploadedAt;

    public ImageMetaData(String contentType, String fileId, String fileName, Long fileSize, String fileType, LocalDateTime uploadedAt) {
        this.contentType = contentType;
        this.fileId = fileId;
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.fileType = fileType;
        this.uploadedAt = uploadedAt;
    }

    public ImageMetaData(){}

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}
