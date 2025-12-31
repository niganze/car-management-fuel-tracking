package com.aemacademy.backend.servlet;

import com.aemacademy.backend.service.CarService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import java.io.IOException;
import java.util.Map;
import java.util.NoSuchElementException;

@WebServlet("/servlet/fuel-stats")
public class FuelStatsServlet extends HttpServlet {

    @Autowired
    private CarService service;

    @Override
    public void init() {
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String carIdParam = req.getParameter("carId");

        if (carIdParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"carId is required\"}");
            return;
        }

        try {
            Long carId = Long.parseLong(carIdParam);
            Map<String, Double> stats = service.getStats(carId);

            String json = String.format(
                "{\"totalFuel\":%.2f,\"totalCost\":%.2f,\"averageConsumption\":%.2f}",
                stats.get("totalFuel"),
                stats.get("totalCost"),
                stats.get("averageConsumption")
            );

            resp.setContentType("application/json");
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().write(json);

        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Invalid carId\"}");
        } catch (NoSuchElementException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"Car not found\"}");
        }
    }
}
