package com.cartrack.CarTrackPro.serviceImgl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cartrack.CarTrackPro.entity.NewsTypeEntity;
import com.cartrack.CarTrackPro.repository.NewsTypeRepository;
import com.cartrack.CarTrackPro.service.NewsTypeService;

@Service
@Transactional
public class NewsTypeServiceImpl implements NewsTypeService {

    @Autowired
    private NewsTypeRepository newsTypeRepository;

    @Override
    public NewsTypeEntity save(NewsTypeEntity newsType) {
        return newsTypeRepository.save(newsType);
    }

    @Override
    public List<NewsTypeEntity> getAll() {
        return newsTypeRepository.findAll();
    }

    @Override
    public Optional<NewsTypeEntity> getById(Integer id) {
        return newsTypeRepository.findById(id);
    }

    @Override
    public NewsTypeEntity update(Integer id, NewsTypeEntity newsType) {
        return newsTypeRepository.findById(id).map(existing -> {
            if (newsType.getName() != null)
                existing.setName(newsType.getName());
            if (newsType.getDescription() != null)
                existing.setDescription(newsType.getDescription());
            return newsTypeRepository.save(existing);
        }).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        newsTypeRepository.deleteById(id);
    }
}
