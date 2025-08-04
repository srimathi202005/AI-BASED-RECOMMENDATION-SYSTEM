package recommender;

import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.impl.similarity.PearsonCorrelationSimilarity;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;

import java.io.File;
import java.util.List;

public class MahoutRecommender {
    public static void main(String[] args) throws Exception {
        // Load data from CSV
        DataModel model = new FileDataModel(new File("data.csv"));

        // Compute similarity
        UserSimilarity similarity = new PearsonCorrelationSimilarity(model);

        // Define neighborhood of 2 closest users
        UserNeighborhood neighborhood = new NearestNUserNeighborhood(2, similarity, model);

        // Build recommender
        GenericUserBasedRecommender recommender =
                new GenericUserBasedRecommender(model, neighborhood, similarity);

        // Get top 3 recommendations for user with ID = 1
        List<RecommendedItem> recommendations = recommender.recommend(1, 3);

        // Display recommendations
        System.out.println("Top 3 recommendations for user 1:");
        for (RecommendedItem recommendation : recommendations) {
            System.out.printf("Item: %d, Estimated Preference: %.2f%n",
                    recommendation.getItemID(), recommendation.getValue());
        }
    }
}
