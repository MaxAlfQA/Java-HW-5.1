package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FrilanceServiceTest {
    @Test
    public void testFrilanceService3Month() {
        FrilanceService service = new FrilanceService();
        int income = 10000;
        int expenses = 3000;
        int threshold = 20000;
        int expected = 3;

        int actual = service.calculate(income, expenses, threshold);
        Assertions.assertEquals(expected, actual);

    }
    @Test
    public void testFrilanceService2Mounth() {
        FrilanceService service = new FrilanceService();
        int income = 100_000;
        int expenses = 6000;
        int threshold = 150000;
        int expected = 2;
        int actual = service.calculate(income, expenses, threshold);
    }

}