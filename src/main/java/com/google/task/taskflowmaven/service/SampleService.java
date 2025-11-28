package com.google.task.taskflowmaven.service;

import com.google.task.taskflowmaven.model.Integer;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface SampleService {
    List<Integer> add(Integer integer);
    List<Integer> delete(Integer integer);
    List<Integer> update(Integer integer,int oldInteger);
    List<Integer> get(Integer integer);

    List<Integer> remove(Integer integer);
}
