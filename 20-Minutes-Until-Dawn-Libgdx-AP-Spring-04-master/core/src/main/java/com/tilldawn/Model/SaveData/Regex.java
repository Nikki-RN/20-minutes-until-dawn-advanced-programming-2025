package com.tilldawn.Model.SaveData;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum Regex {
    USERNAME("^[a-zA-Z0-9]{3,20}$"),
    PASSWORD("^(?=.*[0-9])(?=.*[@#$%&()_])(?=.*[A-Z])(?=\\S+$).{8,}$");

    private final String regex;

    Regex(String regex) {
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }

    public Matcher getMatcher(String input) {
        Matcher matcher = Pattern.compile(getRegex()).matcher(input);
        if (matcher.matches()) {
            return matcher;
        }
        return null;
    }
}
