
package com.alumni.util;

import java.sql.Connection;

public class DBConnectionTest {

    public static void main(String[] args) {
        try {
            Connection con = DBUtil.getConnection();

            if (con != null) {
                System.out.println("Database Connected Successfully!");
                con.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
