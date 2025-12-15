package com.example.random_place.Model;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;

import com.example.random_place.databinding.MovementBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.HashMap;
import java.util.Map;

public class Movement extends AppCompatActivity {

    // Khai báo các view
    private LinearLayout item1Layout, item2Layout, item3Layout, item4Layout;
    private TextView loadMoreText;
    private TextView navHome, navHistory, navRating, navProfile;

    // Thêm ImageButton
    private ImageButton imageButton1, imageButton2, imageButton3, imageButton4;

    // Firebase Firestore
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.movement);

        // Khởi tạo Firestore
        firestore = FirebaseFirestore.getInstance();

        // Tìm tất cả các view theo ID
        findViews();

        // Thiết lập sự kiện click
        setupClickListeners();

        // Tải dữ liệu từ Firebase (nếu cần)
        loadDataFromFirebase();
    }

    private void findViews() {
        item1Layout = findViewById(R.id.item1Layout);
        item2Layout = findViewById(R.id.item2Layout);
        item3Layout = findViewById(R.id.item3Layout);
        item4Layout = findViewById(R.id.item4Layout);

        loadMoreText = findViewById(R.id.loadMoreText);

        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);

        imageButton1 = findViewById(R.id.imageButton6);
        imageButton2 = findViewById(R.id.imageButton5);
        imageButton3 = findViewById(R.id.imageButton2);
        imageButton4 = findViewById(R.id.imageButton4);
    }

    private void setupClickListeners() {

        // Khi click vào 1 hình ảnh -> mở chi tiết + lưu lịch sử
        View.OnClickListener imageButtonClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Movement.this, MovementDetail.class);
                String placeName = "";
                String address = "";
                String timeDistance = "";
                int imageRes = 0;

                if (v == imageButton1) {
                    placeName = "Tiệm Di Út";
                    address = "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội";
                    timeDistance = "Hôm qua - 300m";
                    imageRes = R.drawable.anh_1;
                } else if (v == imageButton2) {
                    placeName = "SAKU - Cơm trà Nhật Bản - Ao Sen";
                    address = "N. 6/9A P. Ao Sen, P. Mộ Lao";
                    timeDistance = "2 ngày trước - 330m";
                    imageRes = R.drawable.anh_2;
                } else if (v == imageButton3) {
                    placeName = "Bún đậu - Bún riêu cua Lê Gia";
                    address = "19 ngõ 2 Ao Sen - Hà Đông";
                    timeDistance = "4 ngày trước - 279m";
                    imageRes = R.drawable.anh_3;
                } else if (v == imageButton4) {
                    placeName = "Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen";
                    address = "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao";
                    timeDistance = "1 tuần trước - 400m";
                    imageRes = R.drawable.anh_4;
                }

                // Gửi dữ liệu sang trang chi tiết
                intent.putExtra("place_name", placeName);
                intent.putExtra("address", address);
                intent.putExtra("time_distance", timeDistance);
                intent.putExtra("image_resource", imageRes);

                // Lưu lịch sử tìm kiếm lên Firebase
                saveSearchHistoryToFirebase(placeName, address, timeDistance);

                // Chuyển trang
                startActivity(intent);

                Toast.makeText(Movement.this, "Đang mở chi tiết...", Toast.LENGTH_SHORT).show();
            }
        };

        // Gán listener cho các ImageButton
        if (imageButton1 != null) imageButton1.setOnClickListener(imageButtonClickListener);
        if (imageButton2 != null) imageButton2.setOnClickListener(imageButtonClickListener);
        if (imageButton3 != null) imageButton3.setOnClickListener(imageButtonClickListener);
        if (imageButton4 != null) imageButton4.setOnClickListener(imageButtonClickListener);

        // Bottom Navigation
        View.OnClickListener navClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetNavColors();

                if (v == navHome) {
                    navHome.setTextColor(getResources().getColor(android.R.color.black));
                    Toast.makeText(Movement.this, "Màn hình chính", Toast.LENGTH_SHORT).show();
                } else if (v == navHistory) {
                    navHistory.setTextColor(getResources().getColor(android.R.color.black));
                    Intent intent = new Intent(Movement.this, SearchHistory.class);
                    startActivity(intent);
                    finish();
                } else if (v == navRating) {
                    navRating.setTextColor(getResources().getColor(android.R.color.black));
                    Intent intent = new Intent(Movement.this, Rating.class);
                    startActivity(intent);
                    finish();
                } else if (v == navProfile) {
                    navProfile.setTextColor(getResources().getColor(android.R.color.white));
                    Intent intent = new Intent(Movement.this, UserNav.class);
                    startActivity(intent);
                    finish();
                }
            }
        };

        navHome.setOnClickListener(navClickListener);
        navHistory.setOnClickListener(navClickListener);
        navRating.setOnClickListener(navClickListener);
        navProfile.setOnClickListener(navClickListener);
    }

    // 🔹 Hàm lưu lịch sử tìm kiếm lên Firebase
    private void saveSearchHistoryToFirebase(String placeName, String address, String timeDistance) {
        Map<String, Object> history = new HashMap<>();
        history.put("placeName", placeName);
        history.put("address", address);
        history.put("timeDistance", timeDistance);
        history.put("timestamp", System.currentTimeMillis());
        history.put("userId", getCurrentUserId()); // Thêm userId nếu có authentication

        firestore.collection("search_history")
                .add(history)
                .addOnSuccessListener(documentReference -> {})
                .addOnFailureListener(e -> {});
    }

    // 🔹 Hàm tải dữ liệu từ Firebase (ví dụ cho các tính năng mở rộng)
    private void loadDataFromFirebase() {
        // Ví dụ: Tải danh sách nhà hàng từ Firebase
        firestore.collection("restaurants")
                .limit(4) // Giới hạn 4 kết quả
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        int count = 0;
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            // Xử lý dữ liệu nhà hàng từ Firebase
                            String name = document.getString("name");
                            String address = document.getString("address");
                            // Cập nhật UI với dữ liệu từ Firebase
                            updateRestaurantUI(count, name, address);
                            count++;
                        }
                    } else {
                    }
                });
    }

    // 🔹 Hàm cập nhật UI với dữ liệu từ Firebase
    private void updateRestaurantUI(int index, String name, String address) {
        // Tuỳ thuộc vào cấu trúc XML của bạn, cập nhật các TextView tương ứng
        // Ví dụ:
        // if (index == 0) {
        //     TextView tvName1 = findViewById(R.id.tvRestaurantName1);
        //     TextView tvAddress1 = findViewById(R.id.tvRestaurantAddress1);
        //     if (tvName1 != null) tvName1.setText(name);
        //     if (tvAddress1 != null) tvAddress1.setText(address);
        // }
        // Và tương tự cho các index khác...
    }

    // 🔹 Hàm lấy userId hiện tại (nếu có authentication)
    private String getCurrentUserId() {
        // Nếu bạn sử dụng Firebase Authentication
        // return FirebaseAuth.getInstance().getCurrentUser().getUid();

        // Tạm thời trả về giá trị mặc định
        return "anonymous_user";
    }

    // 🔹 Hàm thêm nhà hàng mới vào Firebase (cho admin)
    private void addRestaurantToFirebase(String name, String address, String description, String imageUrl) {
        Map<String, Object> restaurant = new HashMap<>();
        restaurant.put("name", name);
        restaurant.put("address", address);
        restaurant.put("description", description);
        restaurant.put("imageUrl", imageUrl);
        restaurant.put("rating", 0.0);
        restaurant.put("reviewCount", 0);
        restaurant.put("createdAt", System.currentTimeMillis());

        firestore.collection("restaurants")
                .add(restaurant)
                .addOnSuccessListener(documentReference -> {})
                .addOnFailureListener(e -> {});
    }

    // 🔹 Hàm cập nhật đánh giá nhà hàng
    private void updateRestaurantRating(String restaurantId, double newRating, int newReviewCount) {
        firestore.collection("restaurants")
                .document(restaurantId)
                .update(
                        "rating", newRating,
                        "reviewCount", newReviewCount
                )
                .addOnSuccessListener(aVoid -> {})
                .addOnFailureListener(e -> {});
    }

    private void resetNavColors() {
        navHome.setTextColor(getResources().getColor(android.R.color.black));
        navHistory.setTextColor(getResources().getColor(android.R.color.black));
        navRating.setTextColor(getResources().getColor(android.R.color.black));
        navProfile.setTextColor(getResources().getColor(android.R.color.white));
    }
}