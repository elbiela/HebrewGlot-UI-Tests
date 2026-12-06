package data_providers;

import dto.User;
import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class UserDataProvider {
    @DataProvider
    public Iterator<User> dataProviderWrongEmail() {
        return readUsers("src/test/resources/wrong_email_hebrewglot.csv");
    }

    @DataProvider
    public Iterator<User> dataProviderWrongPassword() {
        return readUsers("src/test/resources/wrong_password_hebrewglot.csv");
    }

    private Iterator<User> readUsers(String fileName) {
        List<User> list = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader
                (new FileReader(fileName))) {
            String line = bufferedReader.readLine();
            while (line != null) {
                String[] splitLine = line.split(",");
                list.add(User.builder()
                        .name("Ela")
                        .email(splitLine[0])
                        .password(splitLine[1])
                        .build());
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("created exception");
        }
        return list.listIterator();
    }
}
