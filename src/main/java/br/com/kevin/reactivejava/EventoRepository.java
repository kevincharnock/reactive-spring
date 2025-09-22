package br.com.kevin.reactivejava;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface EventoRepository extends ReactiveCrudRepository<Eventos, Long> {
    Flux<Eventos> findByTipo(TipoEvento tipoEvento);
}
