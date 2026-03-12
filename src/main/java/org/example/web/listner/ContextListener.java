package org.example.web.listner;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
@WebListener
public class ContextListener implements ServletContextListener {
    private ThreadPoolExecutor executor;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Number of processor's cores = " + cores);
        executor = new ThreadPoolExecutor(
                1,
                1,
                0L,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(4),
                new ThreadFactory() {
                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r, "thread-" + UUID.randomUUID());
                    }
                },
                new ThreadPoolExecutor.AbortPolicy()
        );
        sce.getServletContext().setAttribute("executor", this.executor);
    }
}
