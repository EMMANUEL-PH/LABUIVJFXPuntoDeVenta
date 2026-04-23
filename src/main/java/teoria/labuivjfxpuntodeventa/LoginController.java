package teoria.labuivjfxpuntodeventa;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class LoginController implements Initializable 
{
    @FXML
    private AnchorPane root;
    @FXML
    private TextField txtUsuario, txtContraseña;
    @FXML
    private Label lblInfo;

    @Override
    public void initialize(URL url, ResourceBundle rb) 
    {
        txtUsuario.requestFocus();
    }

    @FXML
private void onAceptarButtonClick() 
{
    System.out.println(">>> Click en Aceptar");
    System.out.println("Usuario: [" + txtUsuario.getText() + "]");
    System.out.println("Contraseña: [" + txtContraseña.getText() + "]");
    
    if (!txtUsuario.getText().equals("admin") || !txtContraseña.getText().equals("campusjalpa")) 
    {
        System.out.println(">>> Credenciales incorrectas");
        lblInfo.setStyle("-fx-text-fill: red;");
        lblInfo.setText("Nombre de Usuario o Contraseña incorrectos");
        txtUsuario.requestFocus();
    } 
    else 
    {
        try 
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ventanaprincipal-view.fxml"));
            Parent rootPrincipal = loader.load();

            Stage stage = (Stage) root.getScene().getWindow();
            stage.setScene(new Scene(rootPrincipal));
            stage.setMaximized(true);
            stage.show();
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}
}