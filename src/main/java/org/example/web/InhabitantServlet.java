package org.example.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.service.InhabitantService;
import org.example.web.dto.InhabitantDto;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

@WebServlet("/inhabitants")
public class InhabitantServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    InhabitantService service = new InhabitantService(objectMapper);

    private ThreadPoolExecutor executor;

    @Override
    public void init() throws ServletException {
        Object attr = getServletContext().getAttribute("executor");
        if (attr instanceof ThreadPoolExecutor) {
            this.executor = (ThreadPoolExecutor) attr;
        } else {
            System.err.println("'executor' was not found or has wrong type!");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String task_result;
        if (executor == null) {
            response.sendError(500, "Серверна помилка: пул потоків не ініціалізовано.");
            return;
        }

        try {
            executor.submit(() -> {
                //System.out.println("START WORK IN: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(15000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).get();

            //Set headers
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            //Call Service
            List<InhabitantDto> list = service.createInhabitantResponse();

            //Write response
            String jsonBody = objectMapper.writeValueAsString(list);

            //Add length header
            response.setContentLength(jsonBody.getBytes(StandardCharsets.UTF_8).length);
            task_result="Sussess";
            System.out.println("Task was compleated with result " +task_result +". Now in queue " + executor.getQueue().size());

            //Push response
            response.getWriter().print(jsonBody);
            response.getWriter().flush();

        } catch (RejectedExecutionException e) {
            // коли буде > 5 запитів одночасно
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Мій пул переповнений!");
            task_result="500 The pool is overloaded";
            System.out.println("Task was compleated with result " +task_result +". Now in queue " + executor.getQueue().size());
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Compleated tasks: " + executor.getCompletedTaskCount());
    }

}
