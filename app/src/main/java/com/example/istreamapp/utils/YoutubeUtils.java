package com.example.istreamapp.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class YoutubeUtils {

    public static String extractVideoId(String url) {
        String pattern = "(?:youtu.be/|youtube.com/watch\\?v=|youtube.com/embed/|youtube.com/shorts/)([a-zA-Z0-9_-]{11})";
        Matcher matcher = Pattern.compile(pattern).matcher(url);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }
}