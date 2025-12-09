package com.streamoid.products.service;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.streamoid.products.dto.UploadResult;
import com.streamoid.products.model.Product;
import com.streamoid.products.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.util.*;

@Service
public class CsvService {

    private final ProductRepository repo;

    public CsvService(ProductRepository repo) {
        this.repo = repo;
    }

    public UploadResult upload(MultipartFile file) {
        int stored = 0;
        List<Map<String, Object>> failed = new ArrayList<>();

        try {
            CSVReader reader = new CSVReaderBuilder(new InputStreamReader(file.getInputStream()))
                    .withSkipLines(1)
                    .build();

            String[] row;
            int rowNum = 1;

            while ((row = reader.readNext()) != null) {
                rowNum++;

                if (row.length < 8) {
                    Map<String, Object> err = new HashMap<>();
                    err.put("row", rowNum);
                    err.put("reason", "Invalid format");
                    failed.add(err);
                    continue;
                }

                try {
                    Product p = new Product();
                    p.setSku(row[0]);
                    p.setName(row[1]);
                    p.setBrand(row[2]);
                    p.setColor(row[3]);
                    p.setSize(row[4]);
                    Integer mrp = Integer.parseInt(row[5]);
                    Integer price = Integer.parseInt(row[6]);
                    Integer qty = Integer.parseInt(row[7]);

                    if (price > mrp || qty < 0 || p.getSku().isEmpty() || p.getName().isEmpty() || p.getBrand().isEmpty()) {
                        Map<String, Object> err = new HashMap<>();
                        err.put("row", rowNum);
                        err.put("reason", "Validation failed");
                        failed.add(err);
                        continue;
                    }

                    p.setMrp(mrp);
                    p.setPrice(price);
                    p.setQuantity(qty);

                    repo.save(p);
                    stored++;

                } catch (Exception e) {
                    Map<String, Object> err = new HashMap<>();
                    err.put("row", rowNum);
                    err.put("reason", "Parsing error");
                    failed.add(err);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Upload failed");
        }

        UploadResult r = new UploadResult();
        r.setStored(stored);
        r.setFailed(failed);
        return r;
    }
}
