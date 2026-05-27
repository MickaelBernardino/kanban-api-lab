// Teste de integracao - Failing Fast
package br.com.faculdadedonaduzzi.lab;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefas")   // ← Rota CORRETA no plural
public class TarefaController {

    @GetMapping
    public List<String> listarTarefas() {
        return List.of("Tarefa 1", "Tarefa 2", "Tarefa 3");
    }
}
