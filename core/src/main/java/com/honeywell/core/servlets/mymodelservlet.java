package com.honeywell.core.servlets;


import com.honeywell.core.models.Getdetails1;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.models.annotations.Model;
import org.osgi.service.component.annotations.Component;

import javax.jcr.Node;
import javax.jcr.RepositoryException;
import javax.servlet.Servlet;
import java.io.IOException;

@Component(service =Servlet.class,immediate = true,
        property = { "sling.servlet.resourceType=/content/us/en",
                "sling.servlet.selectors=one",
                "sling.servlet.extensions=json",
                "sling.servlet.methods=GET"

        })
public class mymodelservlet extends SlingAllMethodsServlet  {

    public void doGet(SlingHttpServletRequest req , SlingHttpServletResponse res)throws IOException {
        res.setContentType("Application/json");
        res.setCharacterEncoding("UTF-8");
       Resource resu=req.getResource();
        Getdetails1 Model =resu.adaptTo(Getdetails1.class);
       String studentname1= Model.getStudentname1();


    }
}
