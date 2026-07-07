package service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Utilhelp {

        public static String convertExpireDate(String raw) {
            DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("ddMMyyyy");
            DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            LocalDate beDate = LocalDate.parse(raw, inputFormat);
            LocalDate adDate = beDate.minusYears(543);

            return adDate.format(outputFormat);
        }
}
