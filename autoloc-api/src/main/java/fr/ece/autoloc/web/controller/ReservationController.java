
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Reservation;
import fr.ece.autoloc.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(
                    reservationService.getReservationById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/client/{idClient}")
    public List<Reservation> getByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @PostMapping
    public ResponseEntity<Reservation> create(
            @RequestBody Reservation reservation) {
        return ResponseEntity.ok(
                reservationService.saveReservation(reservation));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(
            @PathVariable Long id,
            @RequestBody Reservation reservation) {
        try {
            reservationService.getReservationById(id);
            reservation.setIdReservation(id);
            return ResponseEntity.ok(
                    reservationService.saveReservation(reservation));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            reservationService.deleteReservation(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
