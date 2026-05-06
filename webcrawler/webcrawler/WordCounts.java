package com.udacity.webcrawler;

import java.util.*;
import java.util.stream.*;

public class WordCounts {

    public static Map<String,Integer> sort(Map<String,Integer> map,int limit){

        return map.entrySet()
                .stream()
                .sorted((a,b)->b.getValue()-a.getValue())
                .limit(limit)
                .collect(Collectors.toMap(
                        e->e.getKey(),
                        e->e.getValue(),
                        (a,b)->a,
                        LinkedHashMap::new
                ));
    }
}