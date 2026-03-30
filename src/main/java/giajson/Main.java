package giajson;

import java.io.IOError;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.nio.file.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class Main {
    public static void main(String[] args) {

        Gson gson = new Gson();
        String json_data_medlemmar="";
        String json_data_besökande="";
        String json_data_fhjälp="";
        String json_data_avstängda="";
        try
        {
            json_data_medlemmar= Files.readString(Paths.get("medlemmar.json"));
            json_data_besökande= Files.readString(Paths.get("besökande.json"));
            json_data_fhjälp= Files.readString(Paths.get("f_hjälpen.json"));
            json_data_avstängda= Files.readString(Paths.get("avstängda.json"));

        }
        catch(IOException e){
            IO.println("Fil-Fel: "+ e.getMessage());
        }

        // IO.println(json_data);
        // Konverterar json till objekt
        Type kontoListaTyp = new TypeToken<HashSet<Deltagare>>(){}.getType();
        Set<Deltagare> medlemmar = gson.fromJson(json_data_medlemmar, kontoListaTyp);
        Set<Deltagare> besökande = gson.fromJson(json_data_besökande, kontoListaTyp);
        Set<Deltagare> fhjälp = gson.fromJson(json_data_fhjälp, kontoListaTyp);
        Set<Deltagare> avstängda = gson.fromJson(json_data_avstängda, kontoListaTyp);
        // IO.println(fhjälp.size());
        // IO.println(medlemmar.size());
        // medlemmar.retainAll(fhjälp);
        // IO.println(medlemmar.size());



        Set<Deltagare> deltagare = new HashSet<>(besökande);
        deltagare.removeAll(avstängda);
        IO.println("Antal deltagare: " + deltagare.size());
        
        try {
            String jsonOutput = gson.toJson(deltagare);
            Files.writeString(Paths.get("deltagare.json"), jsonOutput);
        } catch (IOException e) {
            IO.println("Fil-Fel: " + e.getMessage());
        }
    }
}