module br.sp.senai.projetointegrador.tempo {
    requires javafx.controls;
    requires javafx.fxml;


    opens br.sp.senai.projetointegrador.tempo to javafx.fxml;
    exports br.sp.senai.projetointegrador.tempo;
}