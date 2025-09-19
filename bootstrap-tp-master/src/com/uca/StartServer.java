package com.uca;

import com.uca.dao._Initializer;
import com.uca.gui.*;

import static spark.Spark.*;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import com.uca.gui.*;

import java.security.Key;
import java.nio.file.Files;
import java.nio.file.Paths;

import java.util.Map;
import java.util.HashMap;
import java.util.Date;




public class StartServer {
    private final static Key cleSecrete=Keys.secretKeyFor(SignatureAlgorithm.HS256);;
    private final static int delay=15*60000; // 15 minutes

    public static String convertHTMLToString(String fichier) {
        String contenu = "";
        try {
            contenu = new String(Files.readAllBytes(Paths.get(fichier)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return contenu;
    }


    private static boolean verifierJeton(String jeton) {
        try {
            Jwts.parser().setSigningKey(cleSecrete).parseClaimsJws(jeton);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private static String genererJeton(String subject){
        Date actuel = new Date();
        
        Date expiration = new Date(actuel.getTime() + delay); 
        
        try {
            String jwt = Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(actuel)
                .setExpiration(expiration)
                .signWith(SignatureAlgorithm.HS256, cleSecrete)
                .compact();
            return jwt;
            
        } catch (JwtException | IllegalArgumentException | NullPointerException e) {
            
            e.printStackTrace();
            return null;
        }
       
    }

    public static void main(String[] args) {
        //Configure Spark
        staticFiles.location("/static/");
        port(8081);
        _Initializer.Clear(); // Commenter cette ligne et la ligne "_Initializer.Test()" afin d'enlever le test par défaut (et la supression de la BDD à chaque lancement)
        _Initializer.Init();
        _Initializer.Test();  // Commenter cette ligne et la ligne "_Initializer.Clear()" afin d'enlever le test par défaut (et la supression de la BDD à chaque lancement)
        before((req, res) -> {
            
            String path = req.pathInfo();
            if (!path.equals("/login") && !path.equals("/signup") && !path.equals("/") && !path.equals("/users") && !path.startsWith("/static/") && !path.equals("/disconnect")) {
                String jeton = req.cookie("jwt");
                if (jeton == null || !verifierJeton(jeton)) {
                    res.redirect("/login?path="+path);
                    halt();
                    
                }
            }
        });

        get("/login", (req,res) -> {
            res.type("text/html");
            return convertHTMLToString("src/main/resources/static/login.html");
        });

        post("/login", (req,res) ->{
            String username = req.queryParams("username");
            String password = req.queryParams("password");

            if(UserGUI.UserValide(username,password)){
                
                String jeton=genererJeton(username);
                
                res.cookie("/", "jwt", jeton, delay, false);
                res.cookie("/", "user", username, delay, false);
                String redi=req.queryParamOrDefault("path","/");

                res.redirect(redi);
                
            }else{
                res.redirect("/login");
            }
            return null;

        });

        get("/signup", (req,res) -> {
            res.type("text/html");
            return convertHTMLToString("src/main/resources/static/signup.html");
            
        });

        post("/signup", (req,res) ->{        
            UserGUI.createUser(req.queryMap().toMap());
            res.redirect("");
            return null;
        });

        post("/disconnect", (req, res) -> {
            res.removeCookie("jwt");
            res.removeCookie("user");
            res.redirect("/");
            return null;
        });

        get("/people", (req, res) -> {
            return PeopleGUI.getAllPeople();
        });
        
        get("/users", (req, res) -> {
            return UserGUI.getAllUsers();
        });

        get("/buildings", (req, res) -> {
            return BuildingGUI.getAllBuildings();
        });

        post("/buildings", (req, res) -> {
            BuildingGUI.createBuilding(req.queryMap().toMap());
            res.redirect("/buildings");
            return null;
        });

        post("/buildings/delete/:id-building", (req, res) -> {
            String id = req.params(":id-building");
            BuildingGUI.deleteBuilding(id);
            String redi= "/buildings";
            res.redirect(redi);
            return null;
        });

        post("/buildings/delete/:id-building", (req, res) -> {
            String id = req.params(":id-building");
            BuildingGUI.deleteBuilding(id);
            String redi= "/buildings";
            res.redirect(redi);
            return null;
        });


        get("/buildings/:id-building", (req, res) -> {
            String id = req.params(":id-building");
            String result=BuildingGUI.getInfoBuilding(id);
            if(result!=null){
                return result;
            }else{
                res.status(404);
                return null;
            }
        });

        post("/buildings/:id-building/union", (req, res) -> {
            String id = req.params(":id-building");
            UnionGUI.createUnionForBuilding(req.queryMap().toMap(),id);
            String redi= "/buildings/"+id;
            res.redirect(redi);
            return null;
        });

        post("/buildings/:id-building/update/union", (req, res) -> {
            String id = req.params(":id-building");
            UnionGUI.updateUnion(req.queryMap().toMap(),id);
            String redi= "/buildings/"+id;
            res.redirect(redi);
            return null;
        });


        post("/buildings/:id-building/flat", (req, res) -> {
            String id = req.params(":id-building");
            FlatGUI.createFlatForBuilding(req.queryMap().toMap(),id);
            String redi= "/buildings/"+id;
            res.redirect(redi);
            return null;
        });

        post("/buildings/:id-building/delete/:id-flat", (req, res) -> {
            String idBuild = req.params(":id-building");
            String idFlat = req.params(":id-flat");
            FlatGUI.deleteFlat(idFlat);
            String redi= "/buildings/"+idBuild;
            res.redirect(redi);
            return null;
        });
        

        post("/buildings/:id-building/update/building", (req, res) -> {
            String id = req.params(":id-building");
            BuildingGUI.updateBuilding(req.queryMap().toMap(),id);
            String redi= "/buildings";
            res.redirect(redi);
            return null;
        });

        post("/buildings/:id-building/update/flat/:id-flat", (req, res) -> {
            String idBuild = req.params(":id-building");
            String idFlat = req.params(":id-flat");
            FlatGUI.updateFlat(req.queryMap().toMap(),idFlat);
            String redi= "/buildings/" + idBuild;
            res.redirect(redi);
            return null;
        });


        get("/flats/:id-flat", (req, res) -> {
            String id = req.params(":id-flat");
            return FlatGUI.getInfoFlat(id);
        });

        post("/flats/:id-flat", (req, res) -> {
            String id = req.params(":id-flat");
            PeopleGUI.createPeopleForFlat(req.queryMap().toMap(),id);
            String redi= "/flats/"+id;
            res.redirect(redi);
            return null;
        });

        post("/flats/:id-flat/delete/:id-people", (req, res) -> {
            String idFlat = req.params(":id-flat");
            String idPeople = req.params(":id-people");
            PeopleGUI.deletePeople(idPeople);
            String redi= "/flats/"+idFlat;
            res.redirect(redi);
            return null;
        });

        post("/flats/:id-flat/people/update/:id-people", (req, res) -> {
            String id = req.params(":id-people");
            String idFlat = req.params(":id-flat");
            PeopleGUI.updatePeople(req.queryMap().toMap(),id);
            String redi= "/flats/" + idFlat;
            res.redirect(redi);
            return null;
        });


        post("/people/delete/:id-people", (req, res) -> {
            String idPeople = req.params(":id-people");
            PeopleGUI.deletePeople(idPeople);
            String redi= "/people";
            res.redirect(redi);
            return null;
        });
        
        post("/people/update/:id-people", (req, res) -> {
            String id = req.params(":id-people");
            PeopleGUI.updatePeople(req.queryMap().toMap(),id);
            String redi= "/people";
            res.redirect(redi);
            return null;
        });

        get("/statistics", (req, res) -> {
            return BuildingGUI.getStatsBuilding();
        });

        get("/*", (req, res) -> {
            String jeton = req.cookie("jwt");
            return IndexGUI.getIndex(verifierJeton(jeton));
        });

        
    }
}