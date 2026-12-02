package br.com.pwbe.doauniforme.service;

import br.com.pwbe.doauniforme.model.PontoColeta;
import br.com.pwbe.doauniforme.repository.PontoColetaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PontoColetaService {

    private final PontoColetaRepository pontoColetaRepository;

    public PontoColetaService(PontoColetaRepository pontoColetaRepository) {
        this.pontoColetaRepository = pontoColetaRepository;
    }

    public List<PontoColeta> listarTodos() {
        return pontoColetaRepository.findAll();
    }

    public PontoColeta salvar(PontoColeta pontoColeta) {
        return pontoColetaRepository.save(pontoColeta);
    }

    public void excluir(Long id) {
        pontoColetaRepository.deleteById(id);
    }
}
