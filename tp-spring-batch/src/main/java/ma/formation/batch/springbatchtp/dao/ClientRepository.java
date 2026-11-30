package ma.formation.batch.springbatchtp.dao;

import ma.formation.batch.springbatchtp.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
