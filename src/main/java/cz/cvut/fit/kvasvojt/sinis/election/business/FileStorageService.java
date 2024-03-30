package cz.cvut.fit.kvasvojt.sinis.election.business;


import cz.cvut.fit.kvasvojt.sinis.election.business.exception.FileStorageException;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.config.FileStorageProperties;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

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

    public void storeFilePDF(MultipartFile multipartFile, Candidate candidate) {

        if (!isValidPDF(multipartFile)) {
            throw new FileStorageException("File is not PDF.");
        }
        if (!isValidNumberOfPages(multipartFile)) {

            throw new FileStorageException("PDF does not have exactly 1 page.");
        }

        String formattedCandidateId = String.format("%03d", candidate.getIdCandidate());
        String fileName = "candidate-" + formattedCandidateId + ".pdf";

        if (fileName.contains("..")) {
            throw new FileStorageException("Sorry! Filename contains invalid path sequence " + fileName);
        }
        try {
            String formattedElectionId = String.format("%03d", candidate.getElection().getIdElection());

            Path targetLocation = this.fileStorageLocation.resolve("election-" + formattedElectionId).resolve(fileName);

            Files.createDirectories(targetLocation);

            Files.copy(multipartFile.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        } catch (InvalidPathException ex) {
            throw new FileStorageException("Could not store file " + fileName + ". Bad Path", ex);
        } catch (IOException ex) {
            throw new FileStorageException("Could not store file " + fileName + ". Please try again!", ex);
        }


    }

    public Path findFileName(Candidate candidate) {
        String formattedCandidateId = String.format("%03d", candidate.getIdCandidate());
        String fileName = "candidate-" + formattedCandidateId + ".pdf"; // +  "_" +  LocalDateTime.now().format(formatter) +".pdf";

        String formattedElectionId = String.format("%03d", candidate.getElection().getIdElection());

        return this.fileStorageLocation.resolve("election-" + formattedElectionId).resolve(fileName);
    }

    private boolean isValidNumberOfPages(MultipartFile file) {


        try {
            PDDocument document = PDDocument.load(file.getInputStream());
            int pageCount = document.getNumberOfPages();
            document.close();

            return pageCount == 1;
        } catch (IOException e) {
            return false;
        }
    }

    private boolean isValidPDF(MultipartFile file) {


        try {
            PDDocument document = PDDocument.load(file.getInputStream());
            document.close();

        } catch (IOException e) {
            return false;
        }

        return true;
    }
}