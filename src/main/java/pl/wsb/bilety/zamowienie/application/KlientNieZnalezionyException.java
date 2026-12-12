package pl.wsb.bilety.zamowienie.application;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class KlientNieZnalezionyException extends RuntimeException {

    public KlientNieZnalezionyException(Long id) {
        super("Nie ma klienta o numerze " + id);
    }
}