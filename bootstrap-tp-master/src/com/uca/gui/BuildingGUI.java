package com.uca.gui;

import com.uca.core.BuildingCore;
import com.uca.core.UnionCore;
import com.uca.entity.PeopleEntity;
import com.uca.core.FlatCore;
import com.uca.core.PeopleCore;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;

public class BuildingGUI {

    public static String getAllBuildings() throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        input.put("buildings", BuildingCore.getAllBuildings());

        Writer output = new StringWriter();
        Template template = configuration.getTemplate("buildings/buildings.ftl");
        template.setOutputEncoding("UTF-8");
        template.process(input, output);

        return output.toString();
    }


    public static String getInfoBuilding(String n) throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        Map<String, Object> input = new HashMap<>();

        try {
            int id=Integer.parseInt(n);
            input.put("building", BuildingCore.getInfoBuilding(id));
            input.put("union", UnionCore.getUnionFromBuilding(id));
            input.put("flats", FlatCore.getFlatsFromBuilding(id));
            Writer output = new StringWriter();
            Template template = configuration.getTemplate("buildings/infoBuilding.ftl");
            template.setOutputEncoding("UTF-8");
            template.process(input, output);

            return output.toString();
        } catch (IOException | TemplateException | NumberFormatException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getStatsBuilding() throws IOException, TemplateException {
        Configuration configuration = _FreeMarkerInitializer.getContext();

        try {
            Map<String, Object> input = new HashMap<>();
            
            Map<String, Float[]>  percentageRentedperBuild=BuildingCore.getStatsPerBuilding();
            
            input.put("emptyAll", percentageRentedperBuild);
            Float percentageForAll=0.0f;
            Float rentedFlats = 0.0f;
            Float totalFlats = 0.0f;
            for(Float[] value : percentageRentedperBuild.values()){
                if(value[1]!=0){
                    rentedFlats += value[0];
                    totalFlats += value[1];
                }                
            }
            percentageForAll = rentedFlats/totalFlats;
            input.put("percentageAll", percentageForAll);
            input.put("buildings", BuildingCore.getAllBuildings());
        

            ArrayList<PeopleEntity> peoples = PeopleCore.getAllPeople();
            Float peopleRenting = 0.0f;
            Float peopleNotRenting = 0.0f;
            for (PeopleEntity people : peoples) {
                if(people.getIsRenter()){
                    peopleRenting++;
                }
                peopleNotRenting++;
            }
            input.put("percentageRenter", peopleRenting/peopleNotRenting);
            Writer output = new StringWriter();
            

            Template template = configuration.getTemplate("buildings/statsBuildings.ftl");
            template.setOutputEncoding("UTF-8");
            template.process(input, output);

            return output.toString();
        } catch (IOException | TemplateException | NumberFormatException e) {
            e.printStackTrace();
            return null;
        }
        
    }


    public static void createBuilding(Map<String,String[]> req){
        BuildingCore.createBuilding(req);
    }

    public static void deleteBuilding(String id){
        BuildingCore.deleteBuilding(id);
    }

    public static void updateBuilding(Map<String,String[]> parametres, String id){
        BuildingCore.updateBuilding(parametres,id);
    }

}
