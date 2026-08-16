package com.ezertech.biblioteca.web;

import com.ezertech.biblioteca.domain.AppUser;
import com.ezertech.biblioteca.domain.Reservation;
import com.ezertech.biblioteca.security.AppUserPrincipal;
import com.ezertech.biblioteca.service.ReservationService;
import com.ezertech.biblioteca.web.dto.ReservationCreateRequest;
import com.ezertech.biblioteca.web.dto.ReservationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponse> create(
            @Valid @RequestBody ReservationCreateRequest request,
            @AuthenticationPrincipal AppUserPrincipal principal) {
        Reservation reservation = reservationService.create(request.bookId(), principal.getUser().getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(ReservationResponse.from(reservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(
            @PathVariable Long id,
            @AuthenticationPrincipal AppUserPrincipal principal) {
        AppUser user = principal.getUser();
        reservationService.cancel(id, user.getEmail(), user.getRole());
        return ResponseEntity.noContent().build();
    }
}
