package com.udacity.webcrawler.json;

import com.google.gson.Gson;
import java.io.*;
import java.nio.file.*;

public class ConfigurationLoader {

    public CrawlConfig load(Path path){

        try(Reader r = Files.newBufferedReader(path)){
            return new Gson().fromJson(r,CrawlConfig.class);
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}