package com.autobots.automanager.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autobots.automanager.entidades.Cliente;
import com.autobots.automanager.modelo.ClienteAtualizador;
import com.autobots.automanager.modelo.ClienteSelecionador;
import com.autobots.automanager.repositorios.ClienteRepositorio;

@RestController
@RequestMapping("/clientes")
public class ClienteControle {
	@Autowired
	private ClienteRepositorio repositorio;
	@Autowired
	private ClienteSelecionador selecionador;

	@GetMapping("/palavramagica/{palavra}")
    public String easterEgg(@PathVariable String palavra) {
    if (palavra.equalsIgnoreCase("paranguamicotirrimirruaru")) {
        return " ziriguidú ";
    }
    return "Nada por aqui";
}

	@GetMapping("/{id}")
	public Cliente obterCliente(@PathVariable long id) {
		List<Cliente> clientes = repositorio.findAll();
		return selecionador.selecionar(clientes, id);
	}

	@GetMapping
    public List<Cliente> obterClientes() {
    return repositorio.findAll();
    }

	@PostMapping
    public Cliente cadastrarCliente(@RequestBody Cliente cliente) {
        return repositorio.save(cliente);
    }

	@PutMapping("/{id}")
    public Cliente atualizarCliente(@PathVariable long id, @RequestBody Cliente atualizacao) {
        Cliente cliente = repositorio.findById(id).orElse(null);

        if (cliente != null) {
            ClienteAtualizador atualizador = new ClienteAtualizador();
            atualizador.atualizar(cliente, atualizacao);
            return repositorio.save(cliente);
        }

        return null;
    }

	@DeleteMapping("/{id}")
    public void excluirCliente(@PathVariable long id) {
        Cliente cliente = repositorio.findById(id).orElse(null);

        if (cliente != null) {
            repositorio.delete(cliente);
        }
    }
}
