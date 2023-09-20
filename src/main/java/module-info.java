module sneakthrough {
    requires javafx.controls;
    requires javafx.fxml;
            
            requires com.dlsc.formsfx;
                        
    opens sneakthrough to javafx.fxml;
    exports sneakthrough;
}