package org.selfpractice.demo.practicestest01.DesingnPatterns.Builder;

public class Main {
    static void main() {
        HttpRequest httpRequest = new HttpRequest.HttpRequestBuilder("https://google.com", "Google")
                .setBody("Gooooooooooooooooo \t")
                .setHeaders("200 \t")
                .setTimeOutSeconds(30)
                .build();


        System.out.print(httpRequest);
    }
}
