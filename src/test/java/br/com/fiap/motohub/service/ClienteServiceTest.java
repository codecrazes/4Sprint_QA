package br.com.fiap.motohub.service;

import br.com.fiap.motohub.model.Cliente;
import br.com.fiap.motohub.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteService service;

    // 1 Listar todos os clientes
    @Test
    void deveListarTodosOsClientes() {
        when(repository.findAll()).thenReturn(List.of(new Cliente(), new Cliente()));

        var lista = service.listarTodos();

        assertEquals(2, lista.size());
        verify(repository, times(1)).findAll();
    }

    //  2 Salvar cliente
    @Test
    void deveSalvarClienteCorretamente() {
        Cliente cliente = new Cliente();
        cliente.setNome("Caroline");

        when(repository.save(cliente)).thenReturn(cliente);

        Cliente salvo = service.salvar(cliente);

        assertEquals("Caroline", salvo.getNome());
        verify(repository).save(cliente);
    }

    // 2 Atualizar cliente com sucesso
    @Test
    void deveAtualizarClienteComSucesso() {
        Cliente existente = new Cliente();
        existente.setId(1L);
        existente.setNome("Antigo");
        existente.setEmail("antigo@email.com");

        Cliente atualizado = new Cliente();
        atualizado.setNome("Novo");
        atualizado.setEmail("novo@email.com");
        atualizado.setTelefone("9999");

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any(Cliente.class))).thenReturn(existente);

        Cliente resultado = service.atualizar(1L, atualizado);

        assertEquals("Novo", resultado.getNome());
        assertEquals("novo@email.com", resultado.getEmail());
        verify(repository).save(existente);
    }

    // 3 Erro ao atualizar cliente inexistente
    @Test
    void deveLancarExcecaoQuandoClienteNaoExisteAoAtualizar() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        Cliente novo = new Cliente();
        novo.setNome("Teste");

        var ex = assertThrows(RuntimeException.class,
                () -> service.atualizar(99L, novo));

        assertTrue(ex.getMessage().contains("Cliente não encontrado"));
        verify(repository, never()).save(any());
    }
}
