package ra.edu.hnk24cntt3khaosat.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.hnk24cntt3khaosat.entity.Artifact;
import ra.edu.hnk24cntt3khaosat.repository.ArtifactRepository;
import ra.edu.hnk24cntt3khaosat.service.ArtifactService;

import java.util.Optional;

@Service
@Transactional
public class ArtifactServiceImpl implements ArtifactService {
    @Autowired
    private ArtifactRepository artifactRepository;

    @Override
    public Page<Artifact> getAllArtifacts(Pageable pageable) {
        return artifactRepository.findAll(pageable);
    }

    @Override
    public Page<Artifact> searchArtifacts(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return artifactRepository.findAll(pageable);
        }
        return artifactRepository.searchByKeyword(keyword.trim(), pageable);
    }

    @Override
    public Optional<Artifact> getArtifactById(Long id) {
        return artifactRepository.findById(id);
    }

    @Override
    public Artifact saveArtifact(Artifact artifact) {
        return artifactRepository.save(artifact);
    }

    @Override
    public Artifact updateArtifact(Artifact artifact) {
        return artifactRepository.save(artifact);
    }

    @Override
    public void deleteArtifact(Long id) {
        artifactRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return artifactRepository.existsById(id);
    }
}
