package com.example.databinding.databinding;

public class BookRatingUtil {
    public static String getRatingString(int rating) {
        switch (rating) {
            case 1:
                return "一星";
        }
        return "";
    }
}
