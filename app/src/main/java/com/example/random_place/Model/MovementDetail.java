package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.MovementDetailBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.HashMap;
import java.util.Map;

public class MovementDetail extends AppCompatActivity {

    private TextView titleText;
    private ImageView imageView;
    private LinearLayout infoCardLayout;
    private TextView navHome, navHistory, navRating, navProfile;

    // Các TextView để hiển thị dữ liệu từ Intent
    private TextView startPointText, endPointText, timeText, distanceText, speedText, durationText;

    // Firebase Firestore
    private FirebaseFirestore firestore;
    private String movementId; // ID của movement để query từ Firebase

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.movement_detail);

        // Khởi tạo Firebase Firestore
        firestore = FirebaseFirestore.getInstance();

        initializeViews();
        setupData();
        setupClickListeners();

        Toast.makeText(MovementDetail.this, "Nhật ký di chuyển chi tiết", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        // Chỉ khai báo các view có ID thực sự tồn tại trong XML
        titleText = findViewById(R.id.titleText);
        imageView = findViewById(R.id.imageView);
        infoCardLayout = findViewById(R.id.infoCardLayout);

        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);

        // CHỈ GIỮ LẠI CÁC ID CÓ TRONG XML
        startPointText = findViewById(R.id.startPointText);
        endPointText = findViewById(R.id.endPointText);
        timeText = findViewById(R.id.timeText);
        distanceText = findViewById(R.id.distanceText);
        speedText = findViewById(R.id.speedText);
        durationText = findViewById(R.id.durationText);
    }

    private void setupData() {
        Intent intent = getIntent();
        if (intent != null) {
            String placeName = intent.getStringExtra("place_name");
            String address = intent.getStringExtra("address");
            String timeDistance = intent.getStringExtra("time_distance");
            int imageResource = intent.getIntExtra("image_resource", R.drawable.anh_1);

            // Lấy movementId nếu có từ Intent (cho chức năng mở rộng)
            movementId = intent.getStringExtra("movement_id");

            // Nếu có movementId, tải dữ liệu từ Firebase
            if (movementId != null) {
                loadMovementDetailFromFirebase(movementId);
            } else {
                // Nếu không có movementId, sử dụng dữ liệu từ Intent
                displayMovementData(placeName, address, timeDistance, imageResource);
            }

            // Lưu lịch sử xem chi tiết lên Firebase
            saveMovementViewToFirebase(placeName, address);

        } else {
            // Nếu không có Intent, hiển thị dữ liệu mặc định
            displayDefaultData();
        }
    }

    // 🔥 Hàm hiển thị dữ liệu movement
    private void displayMovementData(String placeName, String address, String timeDistance, int imageResource) {
        if (titleText != null && placeName != null) {
            titleText.setText("Chi tiết: " + placeName);
        }

        if (imageView != null) {
            imageView.setImageResource(imageResource);
        }

        // SỬ DỤNG CÁC TEXTVIEW CÓ SẴN TRONG XML
        if (endPointText != null) {
            endPointText.setText(placeName != null ? placeName : "Tiệm Di Út");
        }

        if (startPointText != null) {
            startPointText.setText("T Coffee Mèo - 1G, khu Dệt, P.Ao Sen");
        }

        if (timeText != null) {
            timeText.setText("Hôm qua, 8:00 Sáng");
        }

        if (distanceText != null) {
            distanceText.setText("300m");
        }

        if (speedText != null) {
            speedText.setText("5km/h");
        }

        if (durationText != null) {
            durationText.setText("5 phút");
        }

        // Hiển thị thông báo
        Toast.makeText(this, "Đang xem: " + placeName, Toast.LENGTH_SHORT).show();
    }

    // 🔥 Hàm hiển thị dữ liệu mặc định
    private void displayDefaultData() {
        if (titleText != null) {
            titleText.setText("Nhật ký di chuyển chi tiết");
        }

        if (imageView != null) {
            imageView.setImageResource(R.drawable.anh_1);
        }
    }

    // 🔥 Hàm tải chi tiết movement từ Firebase
    private void loadMovementDetailFromFirebase(String movementId) {
        firestore.collection("movements")
                .document(movementId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        DocumentSnapshot document = task.getResult();
                        if (document.exists()) {
                            // Lấy dữ liệu từ Firebase
                            String placeName = document.getString("placeName");
                            String address = document.getString("address");
                            String startPoint = document.getString("startPoint");
                            String endPoint = document.getString("endPoint");
                            String time = document.getString("time");
                            String distance = document.getString("distance");
                            String speed = document.getString("speed");
                            String duration = document.getString("duration");
                            String imageUrl = document.getString("imageUrl");

                            // Cập nhật UI với dữ liệu từ Firebase
                            updateUIWithFirebaseData(placeName, address, startPoint, endPoint,
                                    time, distance, speed, duration);

                        } else {
                            Toast.makeText(this, "Không tìm thấy dữ liệu movement", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, "Lỗi khi tải dữ liệu", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // 🔥 Hàm cập nhật UI với dữ liệu từ Firebase
    private void updateUIWithFirebaseData(String placeName, String address, String startPoint,
                                          String endPoint, String time, String distance,
                                          String speed, String duration) {
        if (titleText != null && placeName != null) {
            titleText.setText("Chi tiết: " + placeName);
        }

        if (endPointText != null && endPoint != null) {
            endPointText.setText(endPoint);
        }

        if (startPointText != null && startPoint != null) {
            startPointText.setText(startPoint);
        }

        if (timeText != null && time != null) {
            timeText.setText(time);
        }

        if (distanceText != null && distance != null) {
            distanceText.setText(distance);
        }

        if (speedText != null && speed != null) {
            speedText.setText(speed);
        }

        if (durationText != null && duration != null) {
            durationText.setText(duration);
        }
    }

    // 🔥 Hàm lưu lịch sử xem movement lên Firebase
    private void saveMovementViewToFirebase(String placeName, String address) {
        Map<String, Object> viewData = new HashMap<>();
        viewData.put("placeName", placeName);
        viewData.put("address", address);
        viewData.put("timestamp", System.currentTimeMillis());
        viewData.put("userId", getCurrentUserId());
        viewData.put("type", "movement_view");

        firestore.collection("user_activity")
                .add(viewData)
                .addOnSuccessListener(documentReference -> {})
                .addOnFailureListener(e -> {});
    }

    // 🔥 Hàm thêm đánh giá cho movement (tính năng mở rộng)
    private void addMovementRating(float rating, String comment) {
        if (movementId == null) {
            Toast.makeText(this, "Không thể đánh giá movement này", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> ratingData = new HashMap<>();
        ratingData.put("movementId", movementId);
        ratingData.put("rating", rating);
        ratingData.put("comment", comment);
        ratingData.put("userId", getCurrentUserId());
        ratingData.put("timestamp", System.currentTimeMillis());

        firestore.collection("movement_ratings")
                .add(ratingData)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Đánh giá thành công!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Lỗi khi đánh giá", Toast.LENGTH_SHORT).show();
                });
    }

    // 🔥 Hàm lấy userId hiện tại
    private String getCurrentUserId() {
        // Nếu có Firebase Authentication
        // return FirebaseAuth.getInstance().getCurrentUser().getUid();

        // Tạm thời trả về giá trị mặc định
        return "anonymous_user";
    }

    private void setupClickListeners() {
        View.OnClickListener navClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = "";

                if (v == navHome) {
                    message = "Màn hình chính";
                    // QUAY LẠI MOVEMENT
                    Intent intent = new Intent(MovementDetail.this, Movement.class);
                    startActivity(intent);
                    finish(); // Đóng activity hiện tại
                } else if (v == navHistory) {
                    message = "Lịch sử tìm kiếm";
                    // CHUYỂN SANG SEARCHHISTORY
                    Intent intent = new Intent(MovementDetail.this, SearchHistory.class);
                    startActivity(intent);
                    finish();
                } else if (v == navRating) {
                    message = "Đang chuyển sang đánh giá sao...";
                    // CHUYỂN SANG RATING
                    Intent intent = new Intent(MovementDetail.this, Rating.class);
                    startActivity(intent);
                    finish();
                } else if (v == navProfile) {
                    message = "Người dùng";
                    // CHUYỂN SANG USER
                    Intent intent = new Intent(MovementDetail.this, UserNav.class);
                    startActivity(intent);
                    finish();
                }

                Toast.makeText(MovementDetail.this, message, Toast.LENGTH_SHORT).show();
                updateNavSelection(v);
            }
        };

        // Chỉ gán click listener cho view không null
        if (navHome != null) navHome.setOnClickListener(navClickListener);
        if (navHistory != null) navHistory.setOnClickListener(navClickListener);
        if (navRating != null) navRating.setOnClickListener(navClickListener);
        if (navProfile != null) navProfile.setOnClickListener(navClickListener);

        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MovementDetail.this, "Ảnh tuyến đường", Toast.LENGTH_SHORT).show();
                    // Có thể thêm tính năng xem ảnh toàn màn hình
                }
            });
        }

        if (infoCardLayout != null) {
            infoCardLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MovementDetail.this, "Thông tin chi tiết chuyến đi", Toast.LENGTH_SHORT).show();
                    // Có thể thêm tính năng chia sẻ chuyến đi
                }
            });
        }
    }

    private void updateNavSelection(View selectedView) {
        resetNavColors();

        if (selectedView instanceof TextView) {
            TextView selectedTextView = (TextView) selectedView;
            selectedTextView.setTextColor(getResources().getColor(android.R.color.black));
            selectedTextView.setTypeface(null, android.graphics.Typeface.BOLD);
        }
    }

    private void resetNavColors() {
        if (navHome != null) {
            navHome.setTextColor(getResources().getColor(android.R.color.black));
            navHome.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
        if (navHistory != null) {
            navHistory.setTextColor(getResources().getColor(android.R.color.black));
            navHistory.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
        if (navRating != null) {
            navRating.setTextColor(getResources().getColor(android.R.color.black));
            navRating.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
        if (navProfile != null) {
            navProfile.setTextColor(getResources().getColor(android.R.color.white));
            navProfile.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // Quay lại Movement khi nhấn nút back
        Intent intent = new Intent(MovementDetail.this, Movement.class);
        startActivity(intent);
        finish();
    }
}