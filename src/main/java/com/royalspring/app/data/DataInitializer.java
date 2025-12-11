package com.royalspring.app.data;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional
public class DataInitializer implements CommandLineRunner {

    private static final Integer NUMBERS = 500;

    @Override
    public void run(String... args) throws Exception {
//        initialData();
    }

    private void initialData() {

    }
}