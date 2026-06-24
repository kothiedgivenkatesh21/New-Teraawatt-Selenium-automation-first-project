package Apputils;

import java.util.Random;

import com.github.javafaker.Business;
import com.github.javafaker.Faker;
import com.github.javafaker.Name;

public class FakerUtils {

    private static Faker faker = new Faker();

    public static String getFirstName() {
        return faker.name().firstName();
    }
    
    public static String vendorName() {
    	return faker.name().username();
    }
    
    public static String country() {
    	return faker.country().name();
    }
    
    public static String number() {
    	return faker.number().digit();
    }

    public static Business businesname() {
    	return faker.business();
    }
    public static String getLastName() {
        return faker.name().lastName();
    }

    public static String getEmail() {
        return faker.internet().emailAddress();
    }

    public static String getPhoneNumber() {
        return faker.phoneNumber().cellPhone();
    }

    public static String getCompanyName() {
        return faker.company().name();
    }

	public static String vendorName1() {
		// TODO Auto-generated method stub
		return faker.name().username();
	}


    public static String getRandomDescription() {
        String[] descriptions = {
            "High quality product with premium features.",
            "Designed for durability and long-term performance.",
            "Compact and lightweight design for everyday use.",
            "Suitable for professional and personal applications.",
            "Advanced technology with user-friendly interface."
        };
        Random random = new Random();
        return descriptions[random.nextInt(descriptions.length)];
    }

}