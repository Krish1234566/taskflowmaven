package com.google.task.taskflowmaven.controller;

import com.google.task.taskflowmaven.model.Integer;
import com.google.task.taskflowmaven.sampleserviceimpl.SampleServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/hello")
@Service
public class SampleController {

    public final List<com.google.task.taskflowmaven.model.Integer> list = new ArrayList<>();
    @Autowired
    SampleServiceImpl sampleService;

    @PostMapping("/add")
    public List<com.google.task.taskflowmaven.model.Integer> addToList(@RequestBody com.google.task.taskflowmaven.model.Integer integer) {
        return sampleService.add(integer);
    }
    @DeleteMapping("/delete")
    public List<com.google.task.taskflowmaven.model.Integer> detleteFromList(@RequestBody com.google.task.taskflowmaven.model.Integer integer){
        return sampleService.remove(integer);

    }
    @PutMapping("/update")
    public List<com.google.task.taskflowmaven.model.Integer> updateList(@RequestBody Integer integer, @RequestParam("oldInteger") int oldInteger){

      return sampleService.remove(integer);
    }

}