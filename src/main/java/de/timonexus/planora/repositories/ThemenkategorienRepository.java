package de.timonexus.planora.repositories;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import de.timonexus.planora.database.QueryResult;
import de.timonexus.planora.models.Model;
import de.timonexus.planora.models.Themenkategorie;

public class ThemenkategorienRepository implements Repository{

    public Model[] loadAll() {
        List<Model> models = new ArrayList<>();

        try (QueryResult query = this.querySQL(this.readSqlFile("sql/Themenkategorie/LoadAll.sql"))){
            ResultSet resultSet = query.getResultSet();

            while (resultSet.next()) {
                models.add(new Themenkategorie(resultSet.getInt("id"), resultSet.getString("themenkategorieName")));
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }

        return models.toArray(new Model[0]);
    }

    public int safe(Model nValues) {
        int id = nValues.getId();
        Themenkategorie values = (Themenkategorie) nValues;

        if(id == 0){
            try {
                return this.executeSQLWithGeneratedKey(this.readSqlFile("sql/Themenkategorie/Insert.sql"), values.getThemenkategorieName());
            } catch (SQLException | IOException e) {
				e.printStackTrace();
			}
        }else{
            try {
                this.executeSQL(this.readSqlFile("sql/Themenkategorie/Update.sql"), values.getThemenkategorieName(), values.getId());
            } catch (SQLException | IOException e) {
				e.printStackTrace();
			}
        }
        return id;
    }

    public void delete(List<Integer> nLineIds) {
        try {
            for(int id : nLineIds){
                this.executeSQL(this.readSqlFile("sql/Themenkategorie/Delete.sql"), id);
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }
    
}
