package com.substring.irctc.irctc_backend_revision.dto;

import com.substring.irctc.irctc_backend_revision.entity.TrainImage;
import jakarta.annotation.Resource;

public record TrainImageDataWithResource(
        TrainImage trainImage,
        Resource resource
) {
}
