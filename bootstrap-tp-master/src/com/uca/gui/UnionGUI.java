package com.uca.gui;

import com.uca.core.UnionCore;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class UnionGUI {

    public static String getAllUnions() throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("unions", UnionCore.getAllUnions());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("Unions/Unions.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }
    public static void createUnionForBuilding(Map<String,String[]> parametres, String id){
        UnionCore.createUnionForBuilding(parametres,id);
    }
    public static void updateUnion(Map<String,String[]> parametres, String id){
        UnionCore.updateUnion(parametres,id);
    }
}
