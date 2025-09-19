package com.uca.gui;

import com.uca.core.FlatCore;
import com.uca.core.PeopleCore;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class FlatGUI {

    public static String getAllFlats() throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("flats", FlatCore.getAllFlats());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("Flats/Flats.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }

    public static String getInfoFlat(String n) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();
        try {
            int id = Integer.parseInt(n);
            Map<String, Object> input = new HashMap<>();

            input.put("flat", FlatCore.getInfoFlat(id));
            input.put("people", PeopleCore.getPeopleFromFlat(id));
            Writer output = new StringWriter();

            Template template = configuration.getTemplate("flats/infoFlat.ftl");
            template.setOutputEncoding("UTF-8");
            template.process(input, output);

            return output.toString();
        } catch (IOException | TemplateException | NumberFormatException e) {
            e.printStackTrace();
            return null;
        }
        
    }

    public static void createFlatForBuilding(Map<String,String[]> parametres, String id){
        FlatCore.createFlatForBuilding(parametres,id);
    }

    public static void deleteFlat(String id){
        FlatCore.deleteFlat(id);
    }

    public static void updateFlat(Map<String,String[]> parametres, String id){
        FlatCore.updateFlat(parametres,id);
    }
}

