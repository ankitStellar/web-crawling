package com.udacity.webcrawler.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.udacity.webcrawler.CrawlResult;

import java.io.*;
import java.nio.file.*;

public class CrawlResultWriter {

    public void write(CrawlResult res, Path out){

        Gson g = new GsonBuilder().setPrettyPrinting().create();

        if(out==null){
            System.out.println(g.toJson(res));
            return;
        }

        try(Writer w = Files.newBufferedWriter(out)){
            g.toJson(res,w);
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}