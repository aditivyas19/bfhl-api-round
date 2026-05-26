package com.aditivyas.bfhl.service;

import com.aditivyas.bfhl.dto.BfhlRequest;
import com.aditivyas.bfhl.dto.BfhlResponse;
import com.aditivyas.bfhl.exception.InvalidInputException;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "aditi_vyas_25012005";
    private static final String EMAIL = "aditivyas231009@acropolis.in";
    private static final String ROLL_NUMBER = "0827IT231010";

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        if (request == null || request.getData() == null) {
            throw new InvalidInputException("data is required");
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        StringBuilder lettersForConcat = new StringBuilder();
        BigInteger sum = BigInteger.ZERO;

        for (String item : request.getData()) {
            if (item == null) {
                throw new InvalidInputException("data values cannot be null");
            }

            if (isNumber(item)) {
                BigInteger number = new BigInteger(item);
                sum = sum.add(number);

                if (number.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabet(item)) {
                alphabets.add(item.toUpperCase());
                lettersForConcat.append(item);
            } else {
                specialCharacters.add(item);
            }
        }

        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId(USER_ID);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NUMBER);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(sum.toString());
        response.setConcatString(makeConcatString(lettersForConcat.toString()));
        return response;
    }

    private boolean isNumber(String value) {
        return value.matches("-?\\d+");
    }

    private boolean isAlphabet(String value) {
        return value.matches("[a-zA-Z]+");
    }

    private String makeConcatString(String letters) {
        StringBuilder result = new StringBuilder();
        String reversed = new StringBuilder(letters).reverse().toString();

        for (int i = 0; i < reversed.length(); i++) {
            char current = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(current));
            } else {
                result.append(Character.toLowerCase(current));
            }
        }

        return result.toString();
    }
}
