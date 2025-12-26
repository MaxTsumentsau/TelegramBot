package org.max2ba.service;

import org.max2ba.entity.AppDocument;
import org.max2ba.entity.AppPhoto;
import org.max2ba.entity.BinaryContent;
import org.springframework.core.io.FileSystemResource;

public interface FileService {
    AppDocument getDocument(String id);
    AppPhoto getPhoto(String id);
}
