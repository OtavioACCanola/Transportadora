package br.com.fretesmvc.dao; // Pacote onde a classe está localizada (DAO = Data Access Object)

import br.com.fretesmvc.model.Frete; // Importa a classe Frete do pacote model
import java.util.*; // Importa utilitários como List, ArrayList
import java.util.stream.Collectors; // Importa Collectors para uso com Stream API
import java.time.*; // Importa classes para trabalhar com datas (LocalDate, LocalDateTime, etc.)

public class FreteDAO { // Classe responsável pelo gerenciamento dos objetos Frete em memória

    // Lista que armazena todos os fretes cadastrados
    private final List<Frete> lista = new ArrayList<>();

    // Método para salvar (adicionar) um frete na lista
    public void salvar(Frete f) {
        lista.add(f);
    }

    // Método que retorna todos os fretes cadastrados
    // Cria uma nova lista a partir da original para evitar modificações externas indevidas
    public List<Frete> listar() {
        return new ArrayList<>(lista);
    }

    // Método que busca fretes dentro de um intervalo de datas (período)
    // Parâmetros:
    //  - ini: data inicial
    //  - fim: data final
    public List<Frete> findByPeriodo(LocalDate ini, LocalDate fim) {
        return lista.stream() // Cria um fluxo (stream) da lista de fretes
                    .filter(f -> { // Aplica um filtro para selecionar apenas os fretes no período desejado
                        var d = f.getDataHora().toLocalDate(); // Converte a data/hora do frete para apenas a data
                        // Retorna true se a data do frete estiver entre ini e fim (inclusive)
                        return !d.isBefore(ini) && !d.isAfter(fim);
                    })
                    .collect(Collectors.toList()); // Coleta e retorna os fretes filtrados em uma nova lista
    }
}
