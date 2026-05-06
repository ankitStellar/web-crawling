package com.udacity.webcrawler.json;

import java.util.List;

public class CrawlConfig {

    List<String> startPages;
    int maxDepth;
    int timeoutSeconds;
    int popularWordCount;
    int threadCount;

    public List<String> getStartPages(){ return startPages; }
    public int getMaxDepth(){ return maxDepth; }
    public int getTimeoutSeconds(){ return timeoutSeconds; }
    public int getPopularWordCount(){ return popularWordCount; }
    public int getThreadCount(){ return threadCount; }
}