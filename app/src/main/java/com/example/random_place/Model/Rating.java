package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.RatingBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class Rating extends AppCompatActivity {

    private RatingBar ratingBarFoodQuality, ratingBarTechnique, ratingBarValue, ratingBarConsistency;
    private EditText etShareExperience, etName;
    private Button btnSubmitReview, btnViewMoreRestaurants;
    private TextView navHome, navHistory, navRating, navProfile;
    private TextView tvCommentCount, tvOverallRating, tvExcellentCount, tvGoodCount, tvAverageCount, tvPoorCount;
    private TextView tvUserNameRating, tvFoodTitle, tvCommentContent;
    private boolean isPlaceholderVisible = true;
    private FirebaseFirestore firestore;
    private String currentRestaurantId;
    private String currentRestaurantName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rating);


        firestore = FirebaseFirestore.getInstance();

        initViews();
        setupRatingBars();
        setupShareExperienceEditText();
        setupNameEditText();
        setupSubmitButton();
        setupViewMoreRestaurantsButton();
        setupBottomNavigation();

        receiveRestaurantData();
        loadCommentsFromFirebase();
    }

    private void initViews() {
        ratingBarFoodQuality = findViewById(R.id.ratingBarTechnique2);
        ratingBarTechnique = findViewById(R.id.ratingBarTechnique);
        ratingBarValue = findViewById(R.id.ratingBarValue);
        ratingBarConsistency = findViewById(R.id.ratingBarConsistency);

        etShareExperience = findViewById(R.id.editTextText2);
        etName = findViewById(R.id.editTextText);
        btnSubmitReview = findViewById(R.id.btnSubmitReview);
        btnViewMoreRestaurants = findViewById(R.id.button4);

        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);

        tvCommentCount = findViewById(R.id.tvCommentCount);
        tvOverallRating = findViewById(R.id.tvOverallRating);
        tvExcellentCount = findViewById(R.id.tvExcellentCount);
        tvGoodCount = findViewById(R.id.tvGoodCount);
        tvAverageCount = findViewById(R.id.tvAverageCount);
        tvPoorCount = findViewById(R.id.tvPoorCount);
        tvUserNameRating = findViewById(R.id.tvUserNameRating);
        tvFoodTitle = findViewById(R.id.tvFoodTitle);
        tvCommentContent = findViewById(R.id.tvCommentContent);
    }


    private void loadCommentsFromFirebase() {
        if (currentRestaurantId == null) {
            updateCommentData();
            return;
        }

        firestore.collection("reviews")
                .whereEqualTo("restaurantId", currentRestaurantId)
                .limit(10)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        int commentCount = 0;
                        int excellentCount = 0, goodCount = 0, averageCount = 0, poorCount = 0;
                        float totalRating = 0;

                        for (QueryDocumentSnapshot document : task.getResult()) {
                            commentCount++;
                            float rating = document.getDouble("averageRating").floatValue();
                            totalRating += rating;

                            if (rating >= 4.5) excellentCount++;
                            else if (rating >= 3.5) goodCount++;
                            else if (rating >= 2.5) averageCount++;
                            else poorCount++;

                            if (commentCount == 1) {
                                displayLatestComment(document);
                            }
                        }

                        updateCommentUI(commentCount, totalRating, excellentCount, goodCount, averageCount, poorCount);

                    } else {
                        updateCommentData();
                    }
                });
    }


    private void displayLatestComment(QueryDocumentSnapshot document) {
        String userName = document.getString("userName");
        String foodTitle = document.getString("foodTitle");
        String comment = document.getString("comment");
        float rating = document.getDouble("averageRating").floatValue();

        if (tvUserNameRating != null) {
            tvUserNameRating.setText(userName + "   " + rating + "/10");
        }
        if (tvFoodTitle != null && foodTitle != null) {
            tvFoodTitle.setText(foodTitle);
        }
        if (tvCommentContent != null && comment != null) {
            tvCommentContent.setText(comment);
        }
    }


    private void updateCommentUI(int commentCount, float totalRating, int excellentCount,
                                 int goodCount, int averageCount, int poorCount) {
        if (tvCommentCount != null) {
            tvCommentCount.setText(commentCount + " bình luận");
        }

        if (tvOverallRating != null && commentCount > 0) {
            float average = totalRating / commentCount;
            tvOverallRating.setText(String.format(Locale.getDefault(), "%.1f %s",
                    average, getRatingText(average)));
        }

        if (tvExcellentCount != null) {
            tvExcellentCount.setText("Tuyệt vời " + excellentCount);
        }
        if (tvGoodCount != null) {
            tvGoodCount.setText("Khá tốt " + goodCount);
        }
        if (tvAverageCount != null) {
            tvAverageCount.setText("Trung bình " + averageCount);
        }
        if (tvPoorCount != null) {
            tvPoorCount.setText("Kém " + poorCount);
        }
    }

    private String getRatingText(float rating) {
        if (rating >= 4.5) return "Tuyệt vời";
        else if (rating >= 3.5) return "Khá tốt";
        else if (rating >= 2.5) return "Trung bình";
        else return "Kém";
    }


    private void saveReviewToFirebase(float foodQuality, float technique, float value,
                                      float consistency, String userName, String shareExperience, float averageRating) {

        Map<String, Object> review = new HashMap<>();
        review.put("restaurantId", currentRestaurantId);
        review.put("restaurantName", currentRestaurantName);
        review.put("userName", userName);
        review.put("foodQuality", foodQuality);
        review.put("technique", technique);
        review.put("value", value);
        review.put("consistency", consistency);
        review.put("averageRating", averageRating);
        review.put("comment", shareExperience);
        review.put("foodTitle", "Món đã thử");
        review.put("timestamp", System.currentTimeMillis());
        review.put("userId", getCurrentUserId());

        firestore.collection("reviews")
                .add(review)
                .addOnSuccessListener(documentReference -> {
                    updateRestaurantRating(averageRating);
                    loadCommentsFromFirebase();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(Rating.this, "Lỗi khi lưu đánh giá", Toast.LENGTH_SHORT).show();
                });
    }

    private void updateRestaurantRating(float newRating) {
        if (currentRestaurantId == null) return;

        firestore.collection("restaurants")
                .document(currentRestaurantId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        double currentRating = documentSnapshot.getDouble("rating");
                        long currentReviewCount = documentSnapshot.getLong("reviewCount");

                        double updatedRating = ((currentRating * currentReviewCount) + newRating) / (currentReviewCount + 1);
                        long updatedReviewCount = currentReviewCount + 1;

                        Map<String, Object> updates = new HashMap<>();
                        updates.put("rating", updatedRating);
                        updates.put("reviewCount", updatedReviewCount);

                        firestore.collection("restaurants")
                                .document(currentRestaurantId)
                                .update(updates)
                                .addOnSuccessListener(aVoid -> {})
                                .addOnFailureListener(e -> {});
                    }
                });
    }
    private void updateCommentData() {
        if (tvCommentCount != null) {
            tvCommentCount.setText("1 bình luận");
        }
        if (tvOverallRating != null) {
            tvOverallRating.setText("8.0 Khá tốt");
        }
        if (tvExcellentCount != null) {
            tvExcellentCount.setText("Tuyệt vời 0");
        }
        if (tvGoodCount != null) {
            tvGoodCount.setText("Khá tốt 1");
        }
        if (tvAverageCount != null) {
            tvAverageCount.setText("Trung bình 0");
        }
        if (tvPoorCount != null) {
            tvPoorCount.setText("Kém 0");
        }
        if (tvUserNameRating != null) {
            tvUserNameRating.setText("Chip Ng   8.0/10");
        }
        if (tvFoodTitle != null) {
            tvFoodTitle.setText("Nem chua rán + cá bò");
        }
        if (tvCommentContent != null) {
            tvCommentContent.setText("Di vào ngõ Tam Thương cũng không biết hàng nào với hàng nào nên cứ hàng đầu ngõ đỗ xe vào luôn. Cảm nhận đầu tiên đó là cô chủ rất nhiệt tình. Vì lúc đó 2 bọn mình vừa ăn no về nên không gọi nhiều món nữa mà chỉ gọi cá bò và nem chua rán thôi. Nem ở đây be bé, gọi hẳn 20 cái mà vẫn bay sạch. Điểm khác biệt đó là nem không bọc (hoặc ít) bột chiên xù như chỗ khác nên ăn mềm mềm. Cá bò ăn cũng ôn, không có gì để nhận xét cả. Chốt lại để mà nói ngon thì không phải, ăn cho vui miệng hoặc tiện đường đi chơi phố cổ ghế vào thôi chứ vi cũng không có gì đặc biệt lắm.");
        }
    }

    private void setupNameEditText() {
        etName.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus && etName.getText().toString().equals("Name")) {
                    etName.setText("");
                } else if (!hasFocus && etName.getText().toString().isEmpty()) {
                    etName.setText("Name");
                }
            }
        });

        etName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void receiveRestaurantData() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("SELECTED_RESTAURANT_NAME")) {
            String restaurantName = intent.getStringExtra("SELECTED_RESTAURANT_NAME");
            String address = intent.getStringExtra("SELECTED_RESTAURANT_ADDRESS");
            String rating = intent.getStringExtra("SELECTED_RESTAURANT_RATING");
            String reviewCount = intent.getStringExtra("SELECTED_RESTAURANT_REVIEW_COUNT");
            int imageResource = intent.getIntExtra("SELECTED_RESTAURANT_IMAGE", R.drawable.anh_15);

            currentRestaurantId = intent.getStringExtra("SELECTED_RESTAURANT_ID");
            currentRestaurantName = restaurantName;

            updateRatingUI(restaurantName, address, rating, reviewCount, imageResource);
            Toast.makeText(this, "Đang đánh giá: " + restaurantName, Toast.LENGTH_SHORT).show();
        }
    }

    private void updateRatingUI(String restaurantName, String address, String rating, String reviewCount, int imageResource) {
        TextView tvRestaurantName = findViewById(R.id.tvRestaurantName);
        if (tvRestaurantName != null && restaurantName != null) {
            tvRestaurantName.setText(restaurantName);
        }

        TextView tvRestaurantAddress = findViewById(R.id.tvRestaurantAddress);
        if (tvRestaurantAddress != null && address != null) {
            tvRestaurantAddress.setText(address);
        }

        TextView tvRatingValue = findViewById(R.id.tvRatingValue);
        if (tvRatingValue != null && rating != null) {
            tvRatingValue.setText(rating);
        }

        TextView tvReviewCount = findViewById(R.id.tvReviewCount);
        if (tvReviewCount != null && reviewCount != null) {
            tvReviewCount.setText(reviewCount);
        }

        ImageView imageViewRestaurant = findViewById(R.id.imageView2);
        if (imageViewRestaurant != null) {
            imageViewRestaurant.setImageResource(imageResource);
        }

        RatingBar ratingBarOverall = findViewById(R.id.ratingBarOverall);
        if (ratingBarOverall != null && rating != null) {
            try {
                float ratingValue = Float.parseFloat(rating);
                ratingBarOverall.setRating(ratingValue);
            } catch (NumberFormatException e) {
                ratingBarOverall.setRating(0f);
            }
        }
    }

    private void setupRatingBars() {
        RatingBar.OnRatingBarChangeListener ratingListener = (ratingBar, rating, fromUser) -> {
        };

        ratingBarFoodQuality.setOnRatingBarChangeListener(ratingListener);
        ratingBarTechnique.setOnRatingBarChangeListener(ratingListener);
        ratingBarValue.setOnRatingBarChangeListener(ratingListener);
        ratingBarConsistency.setOnRatingBarChangeListener(ratingListener);
    }

    private void setupShareExperienceEditText() {
        showPlaceholder();

        etShareExperience.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus && isPlaceholderVisible) {
                    etShareExperience.setText("");
                    isPlaceholderVisible = false;
                } else if (!hasFocus && etShareExperience.getText().toString().isEmpty()) {
                    showPlaceholder();
                }
            }
        });

        etShareExperience.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.toString().isEmpty()) {
                    isPlaceholderVisible = true;
                } else {
                    isPlaceholderVisible = false;
                }
            }
        });
    }

    private void showPlaceholder() {
        etShareExperience.setText("Chia sẻ trải nghiệm của bạn");
        isPlaceholderVisible = true;
    }

    private void setupSubmitButton() {
        btnSubmitReview.setOnClickListener(v -> {
            if (validateRatings()) {
                submitReview();
            } else {
                Toast.makeText(Rating.this,
                        "Vui lòng đánh giá tất cả các tiêu chí",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupViewMoreRestaurantsButton() {
        btnViewMoreRestaurants.setOnClickListener(v -> {
            Intent intent = new Intent(Rating.this, RatingDetail.class);
            startActivity(intent);
        });
    }

    private void setupBottomNavigation() {
        navHome.setOnClickListener(v -> {
            Intent intent = new Intent(Rating.this, Movement.class);
            startActivity(intent);
            finish();
        });

        navHistory.setOnClickListener(v -> {
            Intent intent = new Intent(Rating.this, SearchHistory.class);
            startActivity(intent);
            finish();
        });

        navRating.setOnClickListener(v -> {
            Toast.makeText(Rating.this, "Đã ở trang đánh giá", Toast.LENGTH_SHORT).show();
        });

        navProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Rating.this, UserNav.class);
            startActivity(intent);
            finish();
        });
    }

    private boolean validateRatings() {
        return ratingBarFoodQuality.getRating() > 0 &&
                ratingBarTechnique.getRating() > 0 &&
                ratingBarValue.getRating() > 0 &&
                ratingBarConsistency.getRating() > 0;
    }

    private void submitReview() {
        float foodQuality = ratingBarFoodQuality.getRating();
        float technique = ratingBarTechnique.getRating();
        float value = ratingBarValue.getRating();
        float consistency = ratingBarConsistency.getRating();

        String userName = etName.getText().toString();
        if (userName.equals("Name")) {
            userName = "Người dùng ẩn danh";
        }

        String shareExperience;
        if (isPlaceholderVisible || etShareExperience.getText().toString().equals("Chia sẻ trải nghiệm của bạn")) {
            shareExperience = "Không có chia sẻ";
        } else {
            shareExperience = etShareExperience.getText().toString().trim();
        }


        float averageRating = (foodQuality + technique + value + consistency) / 4;


        String ratingMessage = String.format(Locale.getDefault(),
                "Điểm đánh giá trung bình: %.1f sao\nCảm ơn bạn đã đánh giá!",
                averageRating);
        Toast.makeText(this, ratingMessage, Toast.LENGTH_LONG).show();


        saveReviewToFirebase(foodQuality, technique, value, consistency, userName, shareExperience, averageRating);

        resetForm();
    }

    private void resetForm() {
        ratingBarFoodQuality.setRating(0);
        ratingBarTechnique.setRating(0);
        ratingBarValue.setRating(0);
        ratingBarConsistency.setRating(0);

        etName.setText("Name");
        showPlaceholder();

        etShareExperience.clearFocus();
        etName.clearFocus();
    }

    private String getCurrentUserId() {
        return "anonymous_user";
    }
}