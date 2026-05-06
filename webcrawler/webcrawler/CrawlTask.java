package com.udacity.webcrawler;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

public class CrawlTask implements Runnable {

    String url;
    int depth;
    int maxDepth;
    Map<String,Integer> counts;
    Set<String> visited;
    ExecutorService pool;
    Instant deadline;

    public CrawlTask(String u,int d,int m,
                     Map<String,Integer> c,
                     Set<String> v,
                     ExecutorService p,
                     Instant dl){
        url=u; depth=d; maxDepth=m;
        counts=c; visited=v; pool=p; deadline=dl;
    }

    public void run(){

        if(depth>maxDepth) return;
        if(Instant.now().isAfter(deadline)) return;

        if(!visited.add(url)) return;

        // dummy parsing (can replace with Jsoup later)
        List<String> words = Arrays.asList("java","code","crawler");
        List<String> links = new ArrayList<>();

        for(String w: words){
            counts.merge(w,1,Integer::sum);
        }

        for(String l: links){
            pool.submit(new CrawlTask(
                    l,depth+1,maxDepth,counts,visited,pool,deadline
            ));
        }
    }
}