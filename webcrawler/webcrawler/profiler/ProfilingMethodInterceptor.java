package com.udacity.webcrawler.profiler;

import java.lang.reflect.*;

public class ProfilingMethodInterceptor implements InvocationHandler {

    Object target;
    ProfilerImpl profiler;

    public ProfilingMethodInterceptor(Object t,ProfilerImpl p){
        target=t; profiler=p;
    }

    public Object invoke(Object proxy,Method m,Object[] args) throws Throwable {

        if(m.getDeclaringClass()==Object.class &&
                m.getName().equals("equals")){
            return m.invoke(target,args);
        }

        boolean prof = m.isAnnotationPresent(Profiled.class);
        long start=0;

        if(prof) start=System.nanoTime();

        try{
            Object res = m.invoke(target,args);

            if(prof) profiler.record(m,System.nanoTime()-start);

            return res;

        }catch(InvocationTargetException e){
            if(prof) profiler.record(m,System.nanoTime()-start);
            throw e.getCause();
        }catch(IllegalAccessException e){
            throw new RuntimeException(e);
        }
    }
}