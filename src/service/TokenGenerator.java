package service;

public class TokenGenerator {
    private static int nextToken = 1;

    private TokenGenerator() {
    }

    public static int generateToken() {
        return nextToken++;
    }
}
