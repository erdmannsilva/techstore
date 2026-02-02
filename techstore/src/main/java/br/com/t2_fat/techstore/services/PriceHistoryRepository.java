package br.com.t2_fat.techstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.t2_fat.techstore.domain.PriceHistory;

public interface PriceHistoryRepository
        extends JpaRepository<PriceHistory, Long> {
}
