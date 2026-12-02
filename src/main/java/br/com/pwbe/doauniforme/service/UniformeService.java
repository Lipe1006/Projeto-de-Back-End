package br.com.pwbe.doauniforme.service;

import br.com.pwbe.doauniforme.model.Solicitacao;
import br.com.pwbe.doauniforme.model.StatusUniforme;
import br.com.pwbe.doauniforme.model.Uniforme;
import br.com.pwbe.doauniforme.repository.SolicitacaoRepository;
import br.com.pwbe.doauniforme.repository.UniformeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniformeService {

    private final UniformeRepository uniformeRepository;
    private final SolicitacaoRepository solicitacaoRepository;

    public UniformeService(UniformeRepository uniformeRepository, SolicitacaoRepository solicitacaoRepository) {
        this.uniformeRepository = uniformeRepository;
        this.solicitacaoRepository = solicitacaoRepository;
    }

    public List<Uniforme> listarComFiltros(String escola, String tipo, String tamanho, StatusUniforme status) {
        return uniformeRepository.filtrar(escola, tipo, tamanho, status);
    }

    public Uniforme buscarPorId(Long id) {
        return uniformeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Uniforme não encontrado: " + id));
    }

    public Uniforme salvar(Uniforme uniforme) {
        if (uniforme.getStatus() == null) {
            uniforme.setStatus(StatusUniforme.DISPONIVEL);
        }
        return uniformeRepository.save(uniforme);
    }

    public void excluir(Long id) {
        uniformeRepository.deleteById(id);
    }

    public void alterarStatus(Long id, StatusUniforme novoStatus) {
        Uniforme uniforme = buscarPorId(id);
        uniforme.setStatus(novoStatus);
        uniformeRepository.save(uniforme);
    }

    public void registrarInteresse(Long uniformeId, Solicitacao solicitacao) {
        Uniforme uniforme = buscarPorId(uniformeId);
        solicitacao.setUniforme(uniforme);
        solicitacaoRepository.save(solicitacao);
        uniforme.setStatus(StatusUniforme.RESERVADA);
        uniformeRepository.save(uniforme);
    }
}
