package com.udacity.webcrawler;

import java.time.*;
import java.util.*;
import java.util.concurrent.*;

public class ParallelWebCrawler {

    ExecutorService pool;
    int maxDepth;
    Duration timeout;

    public ParallelWebCrawler(int threads, int depth, int timeoutSeconds) {
        this.pool = Executors.newFixedThreadPool(threads);
        this.maxDepth = depth;
        this.timeout = Duration.ofSeconds(timeoutSeconds);
    }

    public CrawlResult crawl(List<String> urls) {

        Map<String, Integer> counts = new ConcurrentHashMap<>();
        Set<String> visited = ConcurrentHashMap.newKeySet();

        Instant deadline = Instant.now().plus(timeout);

        CrawlTaskFactory factory = new CrawlTaskFactory();

        List<Future<?>> list = new ArrayList<>();

        for(String u : urls){
            list.add(pool.submit(
                    factory.create(u,0,counts,visited,pool,deadline,maxDepth)
            ));
        }

        for(Future<?> f : list){
            try { f.get(); } catch(Exception e){}
        }

        pool.shutdown();

        return new CrawlResult(counts, visited.size());
    }
}