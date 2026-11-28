package tramites;

import tramites.enums.EstatusTramite;
import tramites.enums.TipoTramite;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class OficinaGubernamental {
    private final TreeSet<Tramite> tramites;

    public OficinaGubernamental() {
        this.tramites = new TreeSet<>();
    }

    public Tramite registrarTramite(String nombrePersona, TipoTramite tipo, EstatusTramite estatus) {
        int nuevoFolio = generarFolio(tipo);
        Tramite nuevoTramite = new Tramite(nuevoFolio, nombrePersona, tipo, estatus);
        tramites.add(nuevoTramite);
        return nuevoTramite;
    }

    public Tramite buscarPorFolio(int folio) {
        Tramite encontrado = tramites.floor(new Tramite(folio));
        if (encontrado != null && encontrado.getFolio() == folio) {
            return encontrado;
        }
        return null;
    }

    public List<Tramite> obtenerTramitesPorTipo(TipoTramite tipoBuscado) {
        List<Tramite> listaAuxiliar = new ArrayList<>();
        for (Tramite t : tramites) {
            if (t.getTipo() == tipoBuscado) {
                listaAuxiliar.add(t);
            }
        }
        return listaAuxiliar;
    }

    private int generarFolio(TipoTramite tipo) {
        int base = tipo.getPrefijo() * 10000;
        int folioMaximo = base;

        for (Tramite t : tramites) {
            if (t.getTipo() == tipo && t.getFolio() > folioMaximo) {
                folioMaximo = t.getFolio();
            }
        }
        return folioMaximo + 1;
    }
}
