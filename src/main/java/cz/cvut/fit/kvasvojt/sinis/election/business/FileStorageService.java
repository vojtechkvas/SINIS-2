package cz.cvut.fit.kvasvojt.sinis.election.business;


import cz.cvut.fit.kvasvojt.sinis.election.business.exception.FileStorageException;
import cz.cvut.fit.kvasvojt.sinis.election.business.exception.MyFileNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.config.FileStorageProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.format.DateTimeFormatter;

@Service
public class FileStorageService {

    private final Path fileStorageLocation;



    @Autowired
    public FileStorageService(FileStorageProperties fileStorageProperties) {
        this.fileStorageLocation = Paths.get(fileStorageProperties.getUploadDir())
                .toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new FileStorageException("Could not create the directory where the uploaded files will be stored.", ex);
        }
    }

    public String storeFile(MultipartFile file, Long electionId, Long candidateId) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedcandidateId = String.format("%03d", candidateId);
     //   String fileName = "candidate_" + formattedcandidateId +  "_" +  LocalDateTime.now().format(formatter) +".pdf";
        String fileName = "candidate-" + formattedcandidateId +".pdf";
        System.out.println( fileName );
        System.out.println( fileName );
        System.out.println( fileName );

        try {

            if(fileName.contains("..")) {
                throw new FileStorageException("Sorry! Filename contains invalid path sequence " + fileName);
            }

       /*     Path targetLocation = this.fileStorageLocation.resolve(fileName);

            System.out.println( targetLocation );*/

            String formattedElectionId = String.format("%03d", electionId);
            System.out.println( fileStorageLocation );
            System.out.println( fileStorageLocation );
            Path targetLocation2 = this.fileStorageLocation.resolve("election-" +formattedElectionId).resolve(fileName);

            System.out.println( "targetLocation2" );
            System.out.println( targetLocation2 );
            System.out.println( targetLocation2 );


            Path electionDirectory = Paths.get( "election");
            if (!Files.exists(electionDirectory)) {
                Files.createDirectories(electionDirectory);
            }


            System.out.println( electionDirectory );
            System.out.println( electionDirectory );
            System.out.println( electionDirectory );

            Path targetLocation = electionDirectory.resolve(fileName);
            Files.createDirectories(targetLocation2);
            Files.copy(file.getInputStream(), targetLocation2, StandardCopyOption.REPLACE_EXISTING);

            return fileName;
        } catch (IOException ex) {
            throw new FileStorageException("Could not store file " + fileName + ". Please try again!", ex);
        }
    }

    public Resource loadFileAsResource(String fileName) {
        try {
            Path filePath = this.fileStorageLocation.resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if(resource.exists()) {
                return resource;
            } else {
                throw new MyFileNotFoundException("File not found " + fileName);
            }
        } catch (MalformedURLException ex) {
            throw new MyFileNotFoundException("File not found " + fileName, ex);
        }
    }

    public File findFile(Long electionId, Long candidateId) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedcandidateId = String.format("%03d", candidateId);
        String fileName = "candidate-" + formattedcandidateId+".pdf" ; // +  "_" +  LocalDateTime.now().format(formatter) +".pdf";

        String formattedElectionId = String.format("%03d", electionId);
        Path targetLocation2 = this.fileStorageLocation.resolve("election-" +formattedElectionId).resolve(fileName);

System.out.println(  targetLocation2 );
        return   new File(String.valueOf(targetLocation2));
    }
}