package com.springbootbook.ch03java;

import java.time.LocalDate;
import java.util.Optional;

public class IdolRepository {
    public Optional<Idol> findById(Integer id) {
        if (id == 1) {
            Idol idol = new Idol(1, "ふじの もも", LocalDate.of(2001, 1, 1), BloodType.A);
            Optional<Idol> idolOptional = Optional.of(idol);
            return idolOptional;
        }
        return Optional.empty();
    }
}
