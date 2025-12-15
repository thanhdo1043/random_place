package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.RatingDetailBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class RatingDetail extends AppCompatActivity {
    private TextView navHome, navHistory, navRating, navProfile;
    private TextView loadMoreText;
    private FloatingActionButton floatingActionButton;
    private LinearLayout item1Layout, item2Layout, item3Layout, item4Layout;
    private ImageButton imageButton6, imageButton5, imageButton2, imageButton4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rating_detail);

        initViews();
        setupClickListeners();
        setupBottomNavigation();
    }

    private void initViews() {
        // Khởi tạo các item layout
        item1Layout = findViewById(R.id.item1Layout);
        item2Layout = findViewById(R.id.item2Layout);
        item3Layout = findViewById(R.id.item3Layout);
        item4Layout = findViewById(R.id.item4Layout);

        // Khởi tạo các image button
        imageButton6 = findViewById(R.id.imageButton6);
        imageButton5 = findViewById(R.id.imageButton5);
        imageButton2 = findViewById(R.id.imageButton2);
        imageButton4 = findViewById(R.id.imageButton4);

        // Khởi tạo các view khác
        loadMoreText = findViewById(R.id.loadMoreText);
        floatingActionButton = findViewById(R.id.floatingActionButton);

        // Khởi tạo bottom navigation
        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);
    }

    private void setupClickListeners() {
        // Xử lý click trên các item nhà hàng - GIỮ NGUYÊN CHỨC NĂNG CŨ + THÊM TRẢ VỀ DỮ LIỆU
        item1Layout.setOnClickListener(v -> {
            openRestaurantDetail("Tiệm Di Út", "5 sao(6 đánh giá)", "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội", R.drawable.anh_11);
            returnToRatingWithRestaurantData("Tiệm Di Út", "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội", "5.0", "6 đánh giá", R.drawable.anh_11);
        });

        item2Layout.setOnClickListener(v -> {
            openRestaurantDetail("SAKU - Cơm trà Nhật Bản - Ao Sen", "4.7 sao(1112 đánh giá)", "N. 6/9A P. Ao Sen, P. Mộ Lao", R.drawable.anh_12);
            returnToRatingWithRestaurantData("SAKU - Cơm trà Nhật Bản - Ao Sen", "N. 6/9A P. Ao Sen, P. Mộ Lao", "4.7", "1112 đánh giá", R.drawable.anh_12);
        });

        item3Layout.setOnClickListener(v -> {
            openRestaurantDetail("Bún đậu - Bún riêu cua Lê Gia", "4.1 sao(81 đánh giá)", "19 ngõ 2 Ao Sen - Hà Đông", R.drawable.anh_13);
            returnToRatingWithRestaurantData("Bún đậu - Bún riêu cua Lê Gia", "19 ngõ 2 Ao Sen - Hà Đông", "4.1", "81 đánh giá", R.drawable.anh_13);
        });

        item4Layout.setOnClickListener(v -> {
            openRestaurantDetail("Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen", "4.3 sao(185 đánh giá)", "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao", R.drawable.anh_14);
            returnToRatingWithRestaurantData("Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen", "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao", "4.3", "185 đánh giá", R.drawable.anh_14);
        });

        // Xử lý click trên các image button - GIỮ NGUYÊN CHỨC NĂNG CŨ + THÊM TRẢ VỀ DỮ LIỆU
        imageButton6.setOnClickListener(v -> {
            openRestaurantDetail("Tiệm Di Út", "5 sao(6 đánh giá)", "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội", R.drawable.anh_11);
            returnToRatingWithRestaurantData("Tiệm Di Út", "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội", "5.0", "6 đánh giá", R.drawable.anh_11);
        });

        imageButton5.setOnClickListener(v -> {
            openRestaurantDetail("SAKU - Cơm trà Nhật Bản - Ao Sen", "4.7 sao(1112 đánh giá)", "N. 6/9A P. Ao Sen, P. Mộ Lao", R.drawable.anh_12);
            returnToRatingWithRestaurantData("SAKU - Cơm trà Nhật Bản - Ao Sen", "N. 6/9A P. Ao Sen, P. Mộ Lao", "4.7", "1112 đánh giá", R.drawable.anh_12);
        });

        imageButton2.setOnClickListener(v -> {
            openRestaurantDetail("Bún đậu - Bún riêu cua Lê Gia", "4.1 sao(81 đánh giá)", "19 ngõ 2 Ao Sen - Hà Đông", R.drawable.anh_13);
            returnToRatingWithRestaurantData("Bún đậu - Bún riêu cua Lê Gia", "19 ngõ 2 Ao Sen - Hà Đông", "4.1", "81 đánh giá", R.drawable.anh_13);
        });

        imageButton4.setOnClickListener(v -> {
            openRestaurantDetail("Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen", "4.3 sao(185 đánh giá)", "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao", R.drawable.anh_14);
            returnToRatingWithRestaurantData("Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen", "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao", "4.3", "185 đánh giá", R.drawable.anh_14);
        });

        // Xử lý xem thêm - GIỮ NGUYÊN
        loadMoreText.setOnClickListener(v -> {
            Toast.makeText(RatingDetail.this, "Đang tải thêm nhà hàng...", Toast.LENGTH_SHORT).show();
            // Thêm logic để tải thêm nhà hàng ở đây
        });

        // Xử lý floating action button - GIỮ NGUYÊN
        floatingActionButton.setOnClickListener(v -> {
            Toast.makeText(RatingDetail.this, "Tìm kiếm nhà hàng", Toast.LENGTH_SHORT).show();
            // Có thể mở activity tìm kiếm hoặc dialog tìm kiếm
        });
    }

    // PHƯƠNG THỨC CŨ - GIỮ NGUYÊN
    private void openRestaurantDetail(String restaurantName, String rating, String address, int imageResource) {
        // Tạo Intent để chuyển sang màn hình chi tiết (SearchDetail)
        Intent intent = new Intent(RatingDetail.this, SearchDetail.class);

        // Truyền dữ liệu động qua Intent
        intent.putExtra("place_name", restaurantName);
        intent.putExtra("rating", rating);
        intent.putExtra("address", address);
        intent.putExtra("image_resource", imageResource);

        // Thêm các thông tin khác nếu có
        intent.putExtra("open_time", "08:00 - 22:00"); // Giờ mở cửa mặc định
        intent.putExtra("facilities", "Có chỗ đỗ xe, WiFi miễn phí, Phục vụ tại bàn");

        startActivity(intent);
    }

    // THÊM PHƯƠNG THỨC MỚI - TRẢ VỀ DỮ LIỆU CHO RATING
    private void returnToRatingWithRestaurantData(String restaurantName, String address, String rating, String reviewCount, int imageResource) {
        Intent resultIntent = new Intent();

        resultIntent.putExtra("SELECTED_RESTAURANT_NAME", restaurantName);
        resultIntent.putExtra("SELECTED_RESTAURANT_ADDRESS", address);
        resultIntent.putExtra("SELECTED_RESTAURANT_RATING", rating);
        resultIntent.putExtra("SELECTED_RESTAURANT_REVIEW_COUNT", reviewCount);
        resultIntent.putExtra("SELECTED_RESTAURANT_IMAGE", imageResource);

        setResult(RESULT_OK, resultIntent);
        finish();

        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
    }

    private void setupBottomNavigation() {
        navHome.setOnClickListener(v -> {
            // Chuyển về màn hình chính (Movement)
            Intent intent = new Intent(RatingDetail.this, Movement.class);
            startActivity(intent);
            finish();
        });

        navHistory.setOnClickListener(v -> {
            // Chuyển sang lịch sử tìm kiếm
            Intent intent = new Intent(RatingDetail.this, SearchHistory.class);
            startActivity(intent);
            finish();
        });

        navRating.setOnClickListener(v -> {
            // Chuyển sang màn hình đánh giá
            Intent intent = new Intent(RatingDetail.this, Rating.class);
            startActivity(intent);
            finish();
        });

        navProfile.setOnClickListener(v -> {
            // Chuyển sang màn hình người dùng
            Intent intent = new Intent(RatingDetail.this, UserNav.class);
            startActivity(intent);
            finish();
        });
    }

    // Thêm phương thức để cập nhật dữ liệu động nếu cần
    public void updateRestaurantData() {
        // Có thể thêm logic để cập nhật dữ liệu nhà hàng từ Firebase
        // Ví dụ: cập nhật số lượng đánh giá, rating trung bình, v.v.
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cập nhật dữ liệu khi quay lại màn hình
        updateRestaurantData();
    }
}