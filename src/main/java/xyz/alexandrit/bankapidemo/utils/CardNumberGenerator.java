package xyz.alexandrit.bankapidemo.utils;

import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Component
public class CardNumberGenerator {

    private final Set<String> usedNumbers = new HashSet<>();
    private static final Random random = new Random();

    public String generateUniqueCardNumber() {
        String number;
        do {
            number = "453275" + generateRandomDigits(9);
            int checkDigit = calculateCheckDigit(number);
            number += checkDigit;
        } while (usedNumbers.contains(number));

        usedNumbers.add(number);
        return number;
    }

    private String generateRandomDigits(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    private int calculateCheckDigit(String partial) {
        int sum = 0;
        boolean alternate = true;
        for (int i = partial.length() - 1; i >= 0; i--) {
            int n = Integer.parseInt(partial.substring(i, i + 1));
            if (alternate) {
                n *= 2;
                if (n > 9) n = (n % 10) + 1;
            }
            sum += n;
            alternate = !alternate;
        }
        int mod = sum % 10;
        return (mod == 0) ? 0 : 10 - mod;
    }
}
