package de.timonexus.planora.repositories;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import de.timonexus.planora.database.QueryResult;
import de.timonexus.planora.models.Abzeichen;
import de.timonexus.planora.models.Model;

public class AbzeichenRepository implements Repository{

    public Model[] loadAll() {
        List<Model> models = new ArrayList<>();

        try (QueryResult query = this.querySQL(this.readSqlFile("sql/Leistungsabzeichen/LoadAll.sql"))){
            ResultSet resultSet = query.getResultSet();

            while (resultSet.next()) {
                models.add(new Abzeichen(resultSet.getInt("id"), resultSet.getString("abzeichenName")));
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }

        return models.toArray(new Model[0]);
    }

    public int safe(Model nValues) {
        int id = nValues.getId();
        Abzeichen values = (Abzeichen) nValues;

        if(id == 0){
            try {
                return this.executeSQLWithGeneratedKey(this.readSqlFile("sql/Leistungsabzeichen/Insert.sql"), values.getAbzeichenName());
            } catch (SQLException | IOException e) {
				e.printStackTrace();
			}
        }else{
            try {
                this.executeSQL(this.readSqlFile("sql/Leistungsabzeichen/Update.sql"), values.getAbzeichenName(), values.getId());
            } catch (SQLException | IOException e) {
				e.printStackTrace();
			}
        }
        return id;
    }

    public void delete(List<Integer> nLineIds) {
        try {
            for(int id : nLineIds){
                this.executeSQL(this.readSqlFile("sql/Leistungsabzeichen/Delete.sql"), id);
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }
    
}
