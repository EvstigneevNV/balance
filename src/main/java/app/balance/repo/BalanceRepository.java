package app.balance.repo;

import app.balance.entity.Balance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface BalanceRepository extends JpaRepository<Balance, Long> {

    Optional<Balance> findByName(String name);

    boolean existsByName(String name);

    @Modifying
    @Query("UPDATE Balance b SET b.value = :value WHERE b.name = :name")
    void updateValue(@Param("value") BigDecimal value, @Param("name") String name);
}
