package com.uca.gui;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public class IndexGUI {
    public static String getIndex(boolean isConnected) {
        Configuration configuration = _FreeMarkerInitializer.getContext();
        try {
            Map<String, Object> input = new HashMap<>();
            input.put("isConnected", isConnected);
            Writer output = new StringWriter();

            Template template = configuration.getTemplate("index.ftl");
            template.setOutputEncoding("UTF-8");
            template.process(input, output);

            return output.toString();
        } catch (IOException | TemplateException | NumberFormatException e) {
            e.printStackTrace();
            return null;
        }
    }
}
