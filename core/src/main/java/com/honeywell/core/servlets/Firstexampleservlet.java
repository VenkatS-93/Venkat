package com.honeywell.core.servlets;

import com.google.gson.JsonObject;
import com.honeywell.core.models.Servletexamplemodel;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletResourceTypes;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class, immediate = true)
@SlingServletResourceTypes(
        resourceTypes = "honeywell/components/borewelldetails",
        methods = "GET",
        extensions = "json"
)

public class Firstexampleservlet extends SlingSafeMethodsServlet {
    @Override
    public void doGet(SlingHttpServletRequest req, SlingHttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        Resource reou = req.getResource();

        JsonObject obj = new JsonObject();
        if (reou != null) {
            Servletexamplemodel model = reou.adaptTo(Servletexamplemodel.class);
            if (model != null) {
                obj.addProperty("fname", model.getFname());
                obj.addProperty("lname", model.getLname());
                obj.addProperty("mname", model.getMname());
            }
        } else {
            obj.addProperty("fname", "my servlet is null and it was showing me error ");
            obj.addProperty("lname", "");
        }
        resp.getWriter().write(obj.toString());

    }
}

