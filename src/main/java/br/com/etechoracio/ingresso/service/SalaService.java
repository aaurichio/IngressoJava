package br.com.etechoracio.ingresso.service;

import br.com.etechoracio.ingresso.dto.FilmeSessoesResponseDTO;
import br.com.etechoracio.ingresso.dto.SalaResponseDTO;
import br.com.etechoracio.ingresso.dto.SessaoSalaResponseDTO;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import br.com.etechoracio.ingresso.mapper.FilmeMapper;
import br.com.etechoracio.ingresso.mapper.SalaMapper;
import br.com.etechoracio.ingresso.repository.FilmeRepository;
import br.com.etechoracio.ingresso.repository.SalaRepository;
import br.com.etechoracio.ingresso.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SalaService {

    @Autowired
    private SalaRepository salaRepository;

    @Autowired
    private SalaMapper salaMapper;

    @Autowired
    private SessaoRepository sessaoRepository;

    public List<SalaResponseDTO> findByIdSessao() {
        var result = salaRepository.findByIdSessaoAndDataExclusaoIsNull(SimNaoEnum.S);
        return salaMapper.toRespostaDTOList(result);
    }
}
