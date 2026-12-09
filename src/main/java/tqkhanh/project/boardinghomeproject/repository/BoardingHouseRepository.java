// repository/BoardingHouseRepository.java
package tqkhanh.project.boardinghomeproject.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tqkhanh.project.boardinghomeproject.entity.BoardingHouse;
import org.springframework.data.jpa.repository.JpaRepository;
import tqkhanh.project.boardinghomeproject.entity.HouseStatus;

import java.util.List;
import java.util.Optional;

public interface BoardingHouseRepository extends JpaRepository<BoardingHouse, Long> {
    List<BoardingHouse> findByLandlordId(Long landlordId);

    @EntityGraph(attributePaths = "rooms")
    List<BoardingHouse> findByLandlordIdAndStatus(Long landlordId, HouseStatus status);

    Optional<BoardingHouse> findByIdAndLandlordId(Long id, Long landlordId);

    @Query("SELECT DISTINCT h.ward FROM BoardingHouse h WHERE h.ward IS NOT NULL")
    List<String> findDistinctWards();

    @Query("SELECT DISTINCT h.city FROM BoardingHouse h WHERE h.city IS NOT NULL")
    List<String> findDistinctCities();
    
}
