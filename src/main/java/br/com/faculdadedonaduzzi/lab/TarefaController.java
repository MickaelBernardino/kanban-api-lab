package br.com.faculdadedonaduzzi.lab;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tarefas")   // ← Rota CORRETA no plural
public class TarefaController {

    @GetMapping
    public List<String> listarTarefas() {
        return List.of("Tarefa 1", "Tarefa 2", "Tarefa 3");
    }
}
