package br.com.kevin.reactivejava;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.time.Duration;

@RestController
@RequestMapping("/eventos")
public class EventoController {

//    @Autowired
    //removendo autowired e adicionando Sink
    private final EventoService eventoService;

    private final Sinks.Many<EventoDTO> eventoSink;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
        //Sincronizar varios eventos para o client
        //backopressura lida com a capacidade do server de enviar e o client de receber, fluxo de dados e controle
        this.eventoSink = Sinks.many().multicast().onBackpressureBuffer();
    }

    //ao invés de usar LIST usar o FLUX que é não bloqueante, e sim assincrno
    //FLUX DEVOLVE NENHUM OU UMA LISTA DE MUITOS EVENTOS

    //Indicar que é um publisher utilizar produces
    @GetMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<EventoDTO> obterTodos (){
        return eventoService.obterTodos();
    }


    //Devolver os streams
    @GetMapping(value = "/categoria/{tipo}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<EventoDTO> obterPorTipo (@PathVariable String tipo){
//        return Flux.from(eventoService.obterPorTipo(tipo))
//                .delayElements(Duration.ofSeconds(4));
            return Flux.merge(eventoService.obterPorTipo(tipo), eventoSink.asFlux())
                    .delayElements(Duration.ofSeconds(4));

    }

    @GetMapping("/{id}")
    //MONO É UM STREAM DE EVENTOS QUE POSSUI 0 OU 1
    public Mono<EventoDTO> obterById (@PathVariable Long id){
        return eventoService.obterById(id);
    }

    @PostMapping
    public Mono<EventoDTO> cadastrar (@RequestBody EventoDTO eventoDTO) {
        return eventoService.cadastrar(eventoDTO)
                .doOnSuccess(e -> eventoSink.tryEmitNext(e));
    }

    @DeleteMapping("/{id}")
    public Mono<Void> excluir (@PathVariable Long id){
        return eventoService.deleteById(id);
    }

    //Passando id como pathparam e o body dto para alteracao completa
    @PutMapping("/{id}")
    public Mono<EventoDTO> alterar(@PathVariable Long id, @RequestBody EventoDTO eventoDTO) {
        // O ID da URL é o recurso que você quer atualizar
        // o eventoDTO do corpo da requisição contém os novos dados
        return eventoService.alterar(id, eventoDTO);
    }

}
