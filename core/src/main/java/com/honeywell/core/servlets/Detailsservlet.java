package com.honeywell.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.json.Json;
import javax.json.JsonObjectBuilder;
import javax.servlet.Servlet;
import java.io.IOException;

@Component (service= Servlet.class, immediate = true,
property = {
       "sling.servlet.resourceType=honeywell/components/page",
        "sling.servlet.selectors=myselector",
        "sling.servlet.extensions=json",
        "sling.servlet.methods=GET"
})
public class Detailsservlet extends SlingAllMethodsServlet {
 @Override
    public void doGet(SlingHttpServletRequest req, SlingHttpServletResponse resp) throws IOException {
      resp.setContentType("application/json");
      resp.setCharacterEncoding("UTF-8");
      JsonObjectBuilder jsb =Json.createObjectBuilder();
     String currentPagePath = req.getResource().getPath();

     if (currentPagePath.endsWith("/en")) {
         jsb.add("redirectpath", "/content/us/en/hn.html");
     }

     resp.getWriter().write(jsb.build().toString());
 }
}
