package ra.edu.hnk24cntt3khaosat.service;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.hnk24cntt3khaosat.entity.Artifact;

import java.util.Optional;

public interface ArtifactService {
    Page<Artifact> getAllArtifacts(Pageable pageable);
    Page<Artifact> searchArtifacts(String keyword, Pageable pageable);
    Optional<Artifact> getArtifactById(Long id);
    Artifact saveArtifact(Artifact artifact);
    Artifact updateArtifact(Artifact artifact);
    void deleteArtifact(Long id);
    boolean existsById(Long id);
}
