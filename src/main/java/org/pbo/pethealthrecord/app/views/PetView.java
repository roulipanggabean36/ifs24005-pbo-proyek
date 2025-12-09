package org.pbo.pethealthrecord.app.views;

import org.pbo.pethealthrecord.app.entities.HealthRecord;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class PetView {

    public List<Map<String, Object>> formatChartData(List<HealthRecord> records) {
        if (records == null || records.isEmpty()) {
            return new ArrayList<>();
        }

        return records.stream()
                .map(record -> {
                    Map<String, Object> dataPoint = new HashMap<>();
                    // Menggunakan getter getRecordDate() sesuai Entity baru
                    dataPoint.put("date", record.getRecordDate().toString());
                    dataPoint.put("weight", record.getWeight());
                    dataPoint.put("diagnosis", record.getDiagnosis());
                    return dataPoint;
                })
                .collect(Collectors.toList());
    }
}