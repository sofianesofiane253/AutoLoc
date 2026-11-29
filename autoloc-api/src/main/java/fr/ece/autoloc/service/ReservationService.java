
package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.*;
import fr.ece.autoloc.repository.ReservationRepository;
import fr.ece.autoloc.repository.VehiculeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            VehiculeRepository vehiculeRepository) {
        this.reservationRepository = reservationRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    @Transactional(readOnly = true)
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Réservation introuvable : " + id));
    }

    public Reservation saveReservation(Reservation reservation) {
        verifierDates(reservation.getDateDebut(), reservation.getDateFin());
        return reservationRepository.save(reservation);
    }

    public Reservation creerReservationClient(
            Client client,
            Long idVehicule,
            LocalDate dateDebut,
            LocalDate dateFin) {

        verifierDates(dateDebut, dateFin);

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Véhicule introuvable."));

        if (vehicule.getStatut() != StatutVehicule.DISPONIBLE) {
            throw new IllegalArgumentException(
                    "Ce véhicule n'est pas disponible.");
        }

        List<Reservation> reservations =
                reservationRepository.findByVehicule_IdVehicule(idVehicule);

        boolean conflit = reservations.stream().anyMatch(r ->
                r.getStatut() != StatutReservation.ANNULEE
                        && dateDebut.isBefore(r.getDateFin())
                        && dateFin.isAfter(r.getDateDebut())
        );

        if (conflit) {
            throw new IllegalArgumentException(
                    "Ce véhicule est déjà réservé sur cette période.");
        }

        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setVehicule(vehicule);
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setStatut(StatutReservation.EN_ATTENTE);

        return reservationRepository.save(reservation);
    }

    private void verifierDates(LocalDate debut, LocalDate fin) {
        if (debut == null || fin == null) {
            throw new IllegalArgumentException(
                    "Les deux dates sont obligatoires.");
        }

        if (debut.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La date de début ne peut pas être dans le passé.");
        }

        if (!fin.isAfter(debut)) {
            throw new IllegalArgumentException(
                    "La date de fin doit être après la date de début.");
        }
    }

    public void annulerReservationClient(Long idReservation, Long idClient) {
        Reservation reservation = getReservationById(idReservation);

        if (reservation.getClient() == null
                || !reservation.getClient().getIdClient().equals(idClient)) {
            throw new IllegalArgumentException(
                    "Vous ne pouvez pas annuler cette réservation.");
        }

        if (reservation.getStatut() == StatutReservation.TERMINEE) {
            throw new IllegalArgumentException(
                    "Une réservation terminée ne peut pas être annulée.");
        }

        reservation.setStatut(StatutReservation.ANNULEE);
        reservationRepository.save(reservation);
    }

    public void deleteReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Réservation introuvable : " + id);
        }
        reservationRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository
                .findByClient_IdClientOrderByDateDebutDesc(idClient);
    }
}
