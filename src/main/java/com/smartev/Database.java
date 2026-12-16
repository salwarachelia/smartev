/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.smartev;

import com.smartev.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.SQLException;

/** Kompatibilitas pemanggil lama; konfigurasi berada di DatabaseConfig. */
public class Database {
    public static Connection getConnection() throws SQLException {
        return DatabaseConfig.getConnection();
    }
}

