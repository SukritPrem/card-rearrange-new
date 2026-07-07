package service;

import com.fasterxml.jackson.databind.ObjectMapper;
import data.*;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReArrangeCard {

    public static List<Account> covert(File file) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Account> accounts = new ArrayList<>();

        Cards c = mapper.readValue(file,Cards.class);

        Map<String, List<CardDetail>> cardsByAccount = c.getCards().stream()
                .collect(Collectors.groupingBy(CardDetail::getAccountNumber));

        for (Map.Entry<String, List<CardDetail>> entry : cardsByAccount.entrySet()) {
            String accountNumber = entry.getKey();
            List<CardDetail> cards = entry.getValue();

            Map<String, List<CardDetail>> cardsByProduct = cards.stream()
                    .collect(Collectors.groupingBy(CardDetail::getProductName));

//                            System.out.println(accountNumber);

            List<Product> listNewProduct = new ArrayList<>();
            for (Map.Entry<String, List<CardDetail>> e : cardsByProduct.entrySet()) {
                String product = e.getKey();
                List<CardDetail> cardsProduct = e.getValue();

//                                System.out.println(product);
                double sum = 0;
                for( int i=0; i< cardsProduct.size();i++){
                    CardDetail card = cardsProduct.get(i);
                    sum = sum + Double.parseDouble(card.getBalance());
                }
                double roundedBalance = new BigDecimal(sum)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();


                List<Detail> details = new ArrayList<>();
                for( int i=0; i< cardsProduct.size();i++){
                    Detail d = new Detail(cardsProduct.get(i).getCardNumber(),cardsProduct.get(i).getBalance(),Utilhelp.convertExpireDate(cardsProduct.get(i).getExpireDate()));
                    details.add(d);
                }

                List<Detail> detailList = details.stream()
                        .sorted(Comparator.comparing(Detail::getCardNumber))
                        .toList();

                Product n = new Product(product,String.valueOf(roundedBalance), detailList);
                listNewProduct.add(n);
            }

            Account a = new Account(accountNumber,listNewProduct);
//
            accounts.add(a);
        }

        List<Account> accountList = accounts.stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .toList();
//        accountList.forEach(k -> {
//            // 1. Print the header account number
//            System.out.println("Account: " + k.getAccountNumber());
//
//            // 2. Loop and print each detail item safely
//            k.getDetails().forEach(p -> {
//                System.out.println("  Detail: " + p.getName());
//
//                p.getDetails().forEach(d ->{
//                    System.out.println(d.getCardNumber());
//                });
//            });
//        });

        return accountList;
    }
}
