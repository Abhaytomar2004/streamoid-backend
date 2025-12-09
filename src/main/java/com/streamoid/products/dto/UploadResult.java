package com.streamoid.products.dto;

import java.util.List;
import java.util.Map;

public class UploadResult {
    private int stored;
    private List<Map<String, Object>> failed;

    public int getStored() { return stored; }
    public void setStored(int stored) { this.stored = stored; }
    public List<Map<String, Object>> getFailed() { return failed; }
    public void setFailed(List<Map<String, Object>> failed) { this.failed = failed; }
}
