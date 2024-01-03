package cz.cvut.fel.omo.parties.interfaces;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.EnumSet;

public abstract class Party
{
    //TODO what should be protected and what should be private that is the question :(
    protected final PartyType partyType;
    protected final EnumSet<PartyType> allowRequestAccept;
    protected Party(PartyType newType, String configName)
    {
        JSONObject jsonConfig = loadJsonConfig(configName);
        this.allowRequestAccept = loadAllowedPartyTypes(jsonConfig);
        this.partyType = newType;
    }

    private JSONObject loadJsonConfig(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get("configs" + File.separator + filePath)));
            return new JSONObject(content);
        } catch (IOException e) {
            e.printStackTrace();
            return new JSONObject();
        }
    }

    private EnumSet<PartyType> loadAllowedPartyTypes(JSONObject jsonConfig) {
        if (jsonConfig.has("allowedPartyTypes")) {
            JSONArray jsonArray = jsonConfig.getJSONArray("allowedPartyTypes");
            EnumSet<PartyType> allowedPartyTypes = EnumSet.noneOf(PartyType.class);

            for (int i = 0; i < jsonArray.length(); i++) {
                String partyTypeString = jsonArray.getString(i);
                PartyType partyType = PartyType.valueOf(partyTypeString);
                allowedPartyTypes.add(partyType);
            }

            return allowedPartyTypes;
        } else {
            return EnumSet.noneOf(PartyType.class);
        }
    }

    public Boolean canAccept(PartyType type)
    {
        return this.allowRequestAccept.contains(type);
    }
    public PartyType getPartyType() {
        return partyType;
    }

}
