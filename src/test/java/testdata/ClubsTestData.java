package testdata;

import models.clubs.ClubReviewWriteBodyModel;
import net.datafaker.Faker;

public class ClubsTestData {

    public static final Faker FAKER = new Faker();

    public static ClubReviewWriteBodyModel randomClubReviewBody(int clubId) {
        return new ClubReviewWriteBodyModel(
                clubId,
                FAKER.lorem().paragraph(2),
                FAKER.number().numberBetween(1, 5),
                FAKER.number().numberBetween(1, 500)
        );
    }
}
