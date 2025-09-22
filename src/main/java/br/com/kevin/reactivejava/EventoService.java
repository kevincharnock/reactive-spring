package br.com.kevin.reactivejava;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    //flux é um stream que comtem 0 ou muitos elementos
    public Flux<EventoDTO> obterTodos (){
        return eventoRepository.findAll()
                .map(EventoDTO::toDto);
    }


    public Mono<EventoDTO> obterById (Long id){
        return eventoRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                .map(EventoDTO::toDto);
    }

    public Mono<EventoDTO> cadastrar (EventoDTO eventoDTO){
        return eventoRepository.save(eventoDTO.toEntity())
                .map(EventoDTO::toDto);
    }

    public Mono<Void> deleteById (Long id) {
        return eventoRepository.deleteById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)));

    }

    // Método para alterar um evento existente
    public Mono<EventoDTO> alterar(Long id, EventoDTO eventoDTO) {
        return eventoRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Evento não encontrado")))
                .flatMap(eventoExistente -> {
                    // Atualiza os campos do objeto 'eventoExistente' com os dados do 'eventoDTO'
                    eventoExistente.setNome(eventoDTO.getNome());
                    eventoExistente.setTipo(eventoDTO.getTipo());
                    eventoExistente.setData(eventoDTO.getData());
                    eventoExistente.setDescricao(eventoDTO.getDescricao());

                    // Salva a entidade existente, que agora está modificada
                    return eventoRepository.save(eventoExistente);
                })
                // Converte a entidade salva de volta para o DTO de retorno
                .map(EventoDTO::toDto);
    }

    public Flux<EventoDTO> obterPorTipo(String tipo) {

        TipoEvento tipoEvento = TipoEvento.valueOf(tipo.toUpperCase());
        return eventoRepository.findByTipo(tipoEvento)
                .map(EventoDTO::toDto);

    }
}
