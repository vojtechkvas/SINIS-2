package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.FileStorageService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.UploadFileResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;


@RestController
public class FileController {

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/uploadFile")
    public UploadFileResponse uploadFile(
            @RequestParam(name = "file", required = true) MultipartFile file,
            @RequestParam(name = "createdComment", required = true) String createdComment
            //     @RequestParam(name = "createdComment", required = false) String createdComment
            /* ,  @Validated @RequestParam("createdComment") Long memberId*/
    ) {

        System.out.println(createdComment);

        String fileName = fileStorageService.storeFile(file, 1L, 1L);


/*
        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/downloadFile/")
                .path(fileName)
                .toUriString();
        */
        String fileDownloadUri = "dd";
        System.out.println(new UploadFileResponse(fileName, fileDownloadUri,
                file.getContentType(), file.getSize()));

        return new UploadFileResponse(fileName, fileDownloadUri,
                file.getContentType(), file.getSize());
    }

    @GetMapping("/downloadFile")
    public ResponseEntity<Resource> downloadFile() throws FileNotFoundException {
        // Load file as Resource
        String fileName = "dd";
        System.out.println("downloadFile  ");
        File file = fileStorageService.findFile(1L, 1L);
        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        // Set content type as application/octet-stream so that browser downloads the file
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        // Return ResponseEntity with the file stream, headers, and status code
        return ResponseEntity.ok()
                .headers(headers)
                .body(resource);
    }
}
