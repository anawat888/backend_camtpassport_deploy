package se331.camtpassport.service;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.dao.LevelDao;
import se331.camtpassport.dao.BenefitDao;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.Benefit;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class BenefitServiceImpl implements BenefitService {
    final LevelDao levelDao;
    final BenefitDao benefitDao;

    @Override
    @Transactional
    public Benefit save(Long levelId, Benefit benefit) {
        checkTitle(benefit);
        Level level = levelDao.findById(levelId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Level not found"));

        benefit.setId(null); // กัน client ส่ง id มาแล้วกลายเป็นการแก้ของเดิม
        benefit.setLevel(level); // เซตเวลให้ benefit
        level.getBenefits().add(benefit);
        return benefitDao.save(benefit);
    }

    @Override
    @Transactional
    public Benefit update(Long id, Benefit benefit) {
        checkTitle(benefit);
        Benefit output = benefitDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Benefit not found"));

        output.setTitle(benefit.getTitle());
        output.setDescription(benefit.getDescription());

        return benefitDao.save(output);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Benefit output = benefitDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Benefit not found"));

        benefitDao.delete(output);
    }

    private void checkTitle(Benefit benefit) {
        if (benefit.getTitle() == null || benefit.getTitle().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Benefit title is required");
        }
    }
}
