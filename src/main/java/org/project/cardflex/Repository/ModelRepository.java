package org.project.cardflex.Repository;

import org.project.cardflex.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//Connects to a Database and Update Database using ID
public abstract class ModelRepository {


    public void execute (String query, Object... params) throws SQLException{
        //Connect to Database
        try (var con = DB.getConnection();
             var stmt = con.prepareStatement(query)){

            // Takes in args for all placeholder values when preparing statement
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i+1,params[i]);// preparing statement by calling the placeholder values
            }


            stmt.executeUpdate();



        }


    }


}
