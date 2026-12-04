package se331.camtpassport.service;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.dao.LevelDao;
import se331.camtpassport.dao.BenefitDao;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.Benefit;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import jakarta.transaction.Transactional;


@Service
@RequiredArgsConstructor
public class BenefitServiceImpl implements BenefitService {
    final LevelDao levelDao;
    final BenefitDao benefitDao;

    @Override
    @Transactional
    public Benefit save(Long levelId, Benefit benefit) {
        Level level = levelDao.findById(levelId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Level not found"));

        benefit.setLevel(level); // เซตเวลให้ benefit
        level.getBenefits().add(benefit);
        return benefitDao.save(benefit);
    }
}
