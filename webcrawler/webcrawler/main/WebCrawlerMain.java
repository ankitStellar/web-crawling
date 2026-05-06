package com.udacity.webcrawler.main;

import com.udacity.webcrawler.*;
import com.udacity.webcrawler.json.*;

import java.nio.file.Path;

public class WebCrawlerMain {

    public static void main(String[] args){

        if(args.length==0){
            System.out.println("give config file");
            return;
        }

        ConfigurationLoader loader = new ConfigurationLoader();
        CrawlConfig cfg = loader.load(Path.of(args[0]));

        ParallelWebCrawler crawler =
                new ParallelWebCrawler(
                        cfg.getThreadCount(),
                        cfg.getMaxDepth(),
                        cfg.getTimeoutSeconds()
                );

        CrawlResult result =
                crawler.crawl(cfg.getStartPages());

        result = new CrawlResult(
                WordCounts.sort(result.getWordCounts(), cfg.getPopularWordCount()),
                result.getUrlsVisited()
        );

        new CrawlResultWriter().write(result,null);
    }
}