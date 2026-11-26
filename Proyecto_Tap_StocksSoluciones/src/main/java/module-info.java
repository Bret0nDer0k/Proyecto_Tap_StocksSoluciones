module com.stocksoluciones.proyecto_tap_stockssoluciones {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.stocksoluciones.proyecto_tap_stockssoluciones to javafx.fxml;
    exports com.stocksoluciones.proyecto_tap_stockssoluciones;
}