package com.example.archi.services;

import com.example.archi.models.Option;
import com.example.archi.repositories.OptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OptionService {
    private final OptionRepository optionRepository;

    public OptionService(OptionRepository optionRepository) {
        this.optionRepository = optionRepository;
    }


    public Option addOption(Option option) {
        return optionRepository.save(option);
    }


    public Option createOption(Option option) {
        return optionRepository.save(option);
    }

    public void deleteOption(Long id) {
        optionRepository.deleteById(id);
    }
    public List<Option> getAllOptions() {
        return optionRepository.findAll();
    }


    public List<Option> getOptionsByIds(List<Long> optionIds) {
        return optionRepository.findAllById(optionIds);
    }

}



