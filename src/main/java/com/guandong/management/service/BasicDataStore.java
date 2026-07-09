package com.guandong.management.service;

import com.guandong.management.model.BaseRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Locale;

public class BasicDataStore<T extends BaseRecord> {
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final List<T> records = new ArrayList<>();

    public synchronized List<T> list() {
        return list(null);
    }

    public synchronized List<T> list(String keyword) {
        String query = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        List<T> result = new ArrayList<>();
        for (T record : records) {
            if (query.isEmpty()
                    || record.getCode().toLowerCase(Locale.ROOT).contains(query)
                    || record.getName().toLowerCase(Locale.ROOT).contains(query)) {
                result.add(record);
            }
        }
        return result;
    }

    public synchronized T save(T record) {
        validate(record);
        if (record.getId() == null) {
            record.setId(idGenerator.getAndIncrement());
            records.add(record);
            return record;
        }
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getId().equals(record.getId())) {
                records.set(i, record);
                return record;
            }
        }
        throw new IllegalArgumentException("数据不存在");
    }

    public synchronized T add(T record) {
        return save(record);
    }

    public synchronized void delete(Long id) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getId().equals(id)) {
                records.remove(i);
                return;
            }
        }
        throw new IllegalArgumentException("数据不存在");
    }

    public synchronized int count() {
        return records.size();
    }

    public synchronized boolean exists(Long id) {
        if (id == null) {
            return false;
        }
        for (T record : records) {
            if (record.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public synchronized T get(Long id) {
        for (T record : records) {
            if (record.getId().equals(id)) {
                return record;
            }
        }
        throw new IllegalArgumentException("数据不存在");
    }

    private void normalize(T record) {
        record.setCode(record.getCode().trim());
        record.setName(record.getName().trim());
        if (isBlank(record.getStatus())) {
            record.setStatus("0");
        }
        if (record.getRemark() != null) {
            record.setRemark(record.getRemark().trim());
        }
    }

    private void validate(T record) {
        if (record == null) {
            throw new IllegalArgumentException("数据不能为空");
        }
        if (isBlank(record.getCode())) {
            throw new IllegalArgumentException("编号不能为空");
        }
        if (isBlank(record.getName())) {
            throw new IllegalArgumentException("名称不能为空");
        }
        normalize(record);
        for (T item : records) {
            if (record.getCode().equals(item.getCode())
                    && (record.getId() == null || !record.getId().equals(item.getId()))) {
                throw new IllegalArgumentException("编号已存在");
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
