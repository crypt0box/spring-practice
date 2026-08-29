package com.springbootbook.ch05database.persistence.repository;

import com.springbootbook.ch05database.persistence.entity.BloodType;
import com.springbootbook.ch05database.persistence.entity.Idol;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.jdbc.JdbcTestUtils;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class IdolRepositoryTest {

    @Autowired
    IdolRepository idolRepository;

    @Autowired
    JdbcClient jdbcClient;

    @Nested
    @DisplayName("selectById()")
    class SelectByIdTest {
        @Test
        @DisplayName("存在するIDを指定すると、該当するアイドルを取得できる")
        void exists() {
            Optional<Idol> actual = idolRepository.selectById(1);
            assertEquals(new Idol(1, "ふじの もも", LocalDate.of(2001, 1, 1), BloodType.A), actual.get());
        }

        @Test
        @DisplayName("存在しないIDを指定すると、空のOptionalが返る")
        void empty() {
            Optional<Idol> actual = idolRepository.selectById(999);
            assertEquals(Optional.empty(), actual);
        }
    }
}
