package com.restaurantes.sistema.service;

import com.restaurantes.sistema.dto.*;
import com.restaurantes.sistema.model.*;
import com.restaurantes.sistema.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }

        Usuario usuario = criarUsuario(dto);
        usuarioRepository.save(usuario);
        return toResponse(usuario);
    }

    public List<UsuarioResponseDTO> buscarPorNome(String nome) {
        return usuarioRepository.findByNomeContainingIgnoreCase(nome)
                .stream().map(this::toResponse).toList();
    }

    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = buscarOuErro(id);

        if (!usuario.getEmail().equals(dto.getEmail()) &&
                usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setLogin(dto.getLogin());
        usuario.setEndereco(toEndereco(dto.getEndereco()));
        usuarioRepository.save(usuario);
        return toResponse(usuario);
    }

    public void trocarSenha(Long id, SenhaDTO dto) {
        Usuario usuario = buscarOuErro(id);

        if (!usuario.getSenha().equals(dto.getSenhaAtual())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Senha atual incorreta");
        }

        usuario.setSenha(dto.getNovaSenha());
        usuarioRepository.save(usuario);
    }

    public void deletar(Long id) {
        buscarOuErro(id);
        usuarioRepository.deleteById(id);
    }

    public boolean validarLogin(LoginDTO dto) {
        return usuarioRepository.findByLoginAndSenha(dto.getLogin(), dto.getSenha()).isPresent();
    }

    private Usuario criarUsuario(UsuarioRequestDTO dto) {
        if ("DONO".equalsIgnoreCase(dto.getTipo())) {
            Dono dono = new Dono();
            dono.setNomeRestaurante(dto.getNomeRestaurante());
            preencherCampos(dono, dto);
            return dono;
        } else if ("CLIENTE".equalsIgnoreCase(dto.getTipo())) {
            Cliente cliente = new Cliente();
            cliente.setCpf(dto.getCpf());
            preencherCampos(cliente, dto);
            return cliente;
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo inválido. Use DONO ou CLIENTE");
    }

    private void preencherCampos(Usuario usuario, UsuarioRequestDTO dto) {
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setLogin(dto.getLogin());
        usuario.setSenha(dto.getSenha());
        usuario.setEndereco(toEndereco(dto.getEndereco()));
    }

    private Usuario buscarOuErro(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
    }

    private Endereco toEndereco(EnderecoDTO dto) {
        if (dto == null) return null;
        Endereco e = new Endereco();
        e.setRua(dto.getRua());
        e.setNumero(dto.getNumero());
        e.setCidade(dto.getCidade());
        e.setCep(dto.getCep());
        return e;
    }

    private UsuarioResponseDTO toResponse(Usuario u) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(u.getId());
        dto.setNome(u.getNome());
        dto.setEmail(u.getEmail());
        dto.setLogin(u.getLogin());
        dto.setUltimaAlteracao(u.getUltimaAlteracao());
        dto.setTipo(u.getClass().getSimpleName().toUpperCase());

        if (u.getEndereco() != null) {
            EnderecoDTO end = new EnderecoDTO();
            end.setRua(u.getEndereco().getRua());
            end.setNumero(u.getEndereco().getNumero());
            end.setCidade(u.getEndereco().getCidade());
            end.setCep(u.getEndereco().getCep());
            dto.setEndereco(end);
        }

        return dto;
    }
}
