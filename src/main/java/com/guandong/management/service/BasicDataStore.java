package com.guandong.management.service;

import com.guandong.management.model.BaseRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class BasicDataStore<T extends BaseRecord> {
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final List<T> records = new ArrayList<>();

    public List<T> list() {
        return new ArrayList<>(records);
    }

    public T add(T record) {
        validate(record);
        record.setId(idGenerator.getAndIncrement());
        records.add(record);
        return record;
    }

    private void validate(T record) {
        if (isBlank(record.getCode())) {
            throw new IllegalArgumentException("编号不能为空");
        }
        if (isBlank(record.getName())) {
            throw new IllegalArgumentException("名称不能为空");
        }
        for (T item : records) {
            if (record.getCode().equals(item.getCode())) {
                throw new IllegalArgumentException("编号已存在");
            }
        }
        if (isBlank(record.getStatus())) {
            record.setStatus("0");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
