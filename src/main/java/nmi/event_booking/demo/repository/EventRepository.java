package nmi.event_booking.demo.repository;

import nmi.event_booking.demo.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}