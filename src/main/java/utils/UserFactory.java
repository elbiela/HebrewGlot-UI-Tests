package utils;

import dto.User;
import net.datafaker.Faker;

import static utils.PropertiesReader.*;

public class UserFactory {
    static Faker faker = new Faker();

    public static User positiveLoginUser() {
        User user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password(getProperty("base.properties", "password"))
                .build();
        return user;
    }

    // регаю только на свою почту, через + (name+123456@gmail.com), письма придут мне
    public static User positiveRegistrationUser() {
        String[] email = getProperty("base.properties", "registrationEmail").split("@");
        User user = User.builder()
                .name(faker.name().firstName())
                .email(email[0] + "+" + faker.number().digits(6) + "@" + email[1])
                .password(getProperty("base.properties", "password"))
                .build();
        return user;
    }
}
