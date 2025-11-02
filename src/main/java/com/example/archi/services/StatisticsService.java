package com.example.archi.services;

import com.example.archi.dto.StatisticsDTO;
import com.example.archi.models.SeanceTest; 
import com.example.archi.repositories.StatisticsRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StatisticsService { 

    @Autowired
    private StatisticsRepository statisticsRepository; 

    public StatisticsDTO getStatistics() {
        // The rest of the logic stays the same
        long totalTests = statisticsRepository.count();
        long totalConfirmed = statisticsRepository.findByStatusTest("confirmed").size();
        long totalCompleted = statisticsRepository.findByStatusTest("completed").size();
        long totalPending = statisticsRepository.findByStatusTest("pending").size();

        Calendar calendar = Calendar.getInstance();
        Date currentDate = calendar.getTime();
        calendar.add(Calendar.MONTH, -12);
        Date startDate = calendar.getTime();
        List<SeanceTest> tests = statisticsRepository.findByDateTestBetween(startDate, currentDate);

        List<Long> testsPerMonth = new ArrayList<>(Collections.nCopies(12, 0L));

        for (SeanceTest test : tests) {
            Calendar testCalendar = Calendar.getInstance();
            testCalendar.setTime(test.getDateTest());
            int month = testCalendar.get(Calendar.MONTH);
            testsPerMonth.set(month, testsPerMonth.get(month) + 1);
        }

        double avgTestsPerMonth = (double) tests.size() / 12;

        return new StatisticsDTO(totalTests, totalConfirmed, totalCompleted, totalPending, avgTestsPerMonth, testsPerMonth);
    }
}
