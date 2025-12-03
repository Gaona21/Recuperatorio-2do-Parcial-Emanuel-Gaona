package recuperatoriospemanuelgaona;

import com.google.gson.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorJson implements IArchivo<Producto> {

    private Gson gson;

    public GestorJson() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    @Override
    public void guardar(String ruta, List<Producto> lista) throws IOException {
        try (Writer writer = new FileWriter(ruta)) {
            this.gson.toJson(lista, writer);
        }
    }

    @Override
    public List<Producto> leer(String ruta) throws IOException {
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(ruta)) {

            JsonElement elemento = JsonParser.parseReader(reader);

            if (elemento.isJsonNull() || !elemento.isJsonArray()) {
                return new ArrayList<>();
            }

            JsonArray array = elemento.getAsJsonArray();
            List<Producto> lista = new ArrayList<>();

            for (JsonElement item : array) {
                JsonObject obj = item.getAsJsonObject();

                if (obj.has("tipoAdvertencia")) {
                    ProductoQuimico q = gson.fromJson(item, ProductoQuimico.class);
                    lista.add(q);
                } else {
                    ProductoEcologico e = gson.fromJson(item, ProductoEcologico.class);
                    lista.add(e);
                }
            }
            return lista;
        }
    }
}
