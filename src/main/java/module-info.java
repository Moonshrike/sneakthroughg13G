module TheGame {
    requires javafx.controls;
    requires javafx.fxml;
            
            requires com.dlsc.formsfx;
                        
    opens TheGame to javafx.fxml;
    exports TheGame;
}