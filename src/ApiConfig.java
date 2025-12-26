import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ApiConfig {
    static String getApiKey(){
        //Instanciamos la clase Properties
        Properties propiedades = new Properties();

        try{
            //Cargamos el archivo de configuración de la API
            propiedades.load(new FileInputStream("config.properties"));

            //Leemos la api_key del archivo de configuración
            String key = propiedades.getProperty("api_key");

            //Validamos que la api_key no esté vacía
            if (key == null || key.isEmpty()){
                throw new RuntimeException("No se ha podido cargar una API KEY válida");
            }
            return key;
        }catch(IOException e){
            throw new RuntimeException("Error crítico: No se puede leer el archivo de configuración de la API.");
        }
    }
}
