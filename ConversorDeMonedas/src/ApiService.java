import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.Gson;

public class ApiService {

    private static final String API_KEY = "TU_API_KEY_AQUI";

    public MonedaResponse obtenerMonedas(String monedaBase) {

        try {
            String direccion = "https://v6.exchangerate-api.com/v6/"
                    + API_KEY + "/latest/" + monedaBase;

            URL url = new URL(direccion);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");

            BufferedReader lector = new BufferedReader(
                    new InputStreamReader(conexion.getInputStream()));

            StringBuilder respuesta = new StringBuilder();
            String linea;

            while ((linea = lector.readLine()) != null) {
                respuesta.append(linea);
            }

            lector.close();

            Gson gson = new Gson();
            return gson.fromJson(respuesta.toString(), MonedaResponse.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}