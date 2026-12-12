package pl.wsb.bilety.zamowienie.application;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ZamowienieNieZnalezioneException extends RuntimeException {

    public ZamowienieNieZnalezioneException(Long id) {
        super("Nie ma zamowienia o numerze " + id);
    }
}