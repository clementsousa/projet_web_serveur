package com.uca.gui;

import com.uca.core.FlatCore;
import com.uca.core.PeopleCore;
import com.uca.core.BuildingCore;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class PeopleGUI {

    public static String getAllPeople() throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("people", PeopleCore.getAllPeople());
        input.put("flats", FlatCore.getAllFlats());
        
        input.put("buildings", BuildingCore.getAllBuildings());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("people/people.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    public static void createPeopleForFlat(Map<String,String[]> parametres, String id){
        PeopleCore.createPeopleForFlat(parametres,id);
    }

    public static void deletePeople(String id){
        
        PeopleCore.deletePeople(id);
    }

    public static void updatePeople(Map<String,String[]> parametres, String id){
        PeopleCore.updatePeople(parametres,id);
    }
}

