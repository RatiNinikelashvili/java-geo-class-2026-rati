package ge.ibsu.demo.repositories;

import ge.ibsu.demo.entities.Order;
import ge.ibsu.demo.entities.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o " +
            "WHERE LOWER(o.customerName) LIKE LOWER(CONCAT('%', :customerName, '%')) " +
            "AND o.status = :status " +
            "ORDER BY o.createdAt DESC")
    List<Order> searchByCustomerNameAndStatus(String customerName, OrderStatus status);
}