package com.webdev.service;
import com.webdev.models.entity.File;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.webdev.repository.MerchRepository;
import com.webdev.models.DTO.GetMerchResponse;
import com.webdev.models.entity.Merch;
import com.webdev.mapper.MerchMapper;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MerchService {

    @Autowired
    private MerchRepository merchRepository;

    @Autowired
    private MerchMapper merchMapper;

    @Value("${photo.merch.url}")
    private String photoUrl;

    public List<GetMerchResponse> getMerchList() {
        List<Merch> merch = merchRepository.findAll();
        List<GetMerchResponse> merchResponse = merchMapper.toGetMerchResponseList(merch);

        for(Merch item: merch) {
            for(GetMerchResponse getMerchResponse : merchResponse) {
                if (item.getId().equals(getMerchResponse.getId())) {
                    if(!item.getImages().isEmpty()) {
                        File image = item.getImages().iterator().next();
                        getMerchResponse.setUrl(photoUrl + image.getName() + '.' + image.getExtension());
                    }
                }
            }
        }
        return merchResponse;
    }

    @Transactional
    public void deleteMerchbyId(Long id) {
        merchRepository.deleteById(id);
    }

    @Transactional
    public void addMerch(Merch merch) {
        merchRepository.save(merch);
    }
}
