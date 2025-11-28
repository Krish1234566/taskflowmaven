package com.google.task.taskflowmaven.sampleserviceimpl;

import com.google.task.taskflowmaven.model.Integer;
import com.google.task.taskflowmaven.service.SampleService;

import java.util.ArrayList;
import java.util.List;

public class SampleServiceImpl implements SampleService {
    private final List<Integer> list = new ArrayList<>();

    SampleServiceImpl sampleService=new SampleServiceImpl();
    @Override
    public List<Integer> add(Integer integer) {
        list.add(integer);
        return list;
    }

    @Override
    public List<Integer> delete(Integer integer) {
        list.remove(integer);
        return list;
    }

    @Override
    public List<Integer> update(Integer integer, int oldInteger) {
        list.add(oldInteger,integer);
        return list;
    }

    @Override
    public List<Integer> get(Integer integer) {
        return list;
    }

    @Override
    public List<Integer> remove(Integer integer) {
        list.remove(integer);
        return list;
    }
}
