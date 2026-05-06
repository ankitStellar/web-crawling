package com.udacity.webcrawler;

import java.util.Map;

public class CrawlResult {

    Map<String,Integer> wordCounts;
    int urlsVisited;

    public CrawlResult(Map<String,Integer> w,int u){
        wordCounts=w;
        urlsVisited=u;
    }

    public Map<String,Integer> getWordCounts(){ return wordCounts; }
    public int getUrlsVisited(){ return urlsVisited; }
}