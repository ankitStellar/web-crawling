package com.udacity.webcrawler.profiler;

import java.lang.reflect.Method;
import java.util.*;

public class ProfilerImpl {

    Map<String,List<Long>> data = new HashMap<>();

    public void record(Method m,long t){
        data.computeIfAbsent(m.getName(),k->new ArrayList<>()).add(t);
    }
}