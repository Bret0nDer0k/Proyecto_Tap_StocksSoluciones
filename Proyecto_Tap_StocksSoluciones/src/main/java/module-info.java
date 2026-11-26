module com.stocksoluciones.proyecto_tap_stockssoluciones {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.stocksoluciones.proyecto_tap_stockssoluciones to javafx.fxml;
    opens com.stocksoluciones.proyecto_tap_stockssoluciones.controller to javafx.fxml;

    exports com.stocksoluciones.proyecto_tap_stockssoluciones;
    exports com.stocksoluciones.proyecto_tap_stockssoluciones.database;
}