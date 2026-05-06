package com.udacity.webcrawler;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

public class CrawlTaskFactory {

    public CrawlTask create(String url,int depth,
                            Map<String,Integer> counts,
                            Set<String> visited,
                            ExecutorService pool,
                            Instant deadline,
                            int maxDepth){

        return new CrawlTask(url,depth,maxDepth,counts,visited,pool,deadline);
    }
}