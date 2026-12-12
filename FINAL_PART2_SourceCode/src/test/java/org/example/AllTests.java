package org.example;

public class AllTests {
    public static void main(String[] args) {
        BookFactoryTest.run();
        FavoriteRepositoryTest.run();
        JsonUtilTest.run();
        BookServiceFacadeTest.run();
        System.out.println("All tests passed.");
    }
}
