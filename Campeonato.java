import java.util.ArrayList;
import java.util.List;

public class Campeonato {
    private List<Categoria> categorias = new ArrayList<>();

    public void adicionarCategoria(Categoria c){
        categorias.add(c);
    }

    public List<Categoria> getCategorias(){
        return categorias;
    }

}