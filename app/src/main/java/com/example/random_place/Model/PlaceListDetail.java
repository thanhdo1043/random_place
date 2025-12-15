package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.PlaceListDetailBinding;
import com.example.random_place.R;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

public class PlaceListDetail extends AppCompatActivity {
    private TextView navHome, navHistory, navRating, navProfile;
    private ImageView imageView;
    private TextView titleText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.search_detail); // Giả sử XML của bạn được lưu trong search_detail.xml

        // Ánh xạ các view
        initViews();

        // Thiết lập sự kiện click
        setupClickListeners();

        // Nhận dữ liệu từ Intent
        receiveIntentData();
    }

    private void initViews() {
        // Ánh xạ các view từ XML
        titleText = findViewById(R.id.titleText);
        imageView = findViewById(R.id.imageView);

        // Bottom navigation
        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);
    }

    private void setupClickListeners() {
        // Bottom navigation click listeners
        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang màn hình chính
                Intent intent = new Intent(PlaceListDetail.this, Movement.class);
                startActivity(intent);
                finish();
            }
        });

        navHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang lịch sử tìm kiếm
                Intent intent = new Intent(PlaceListDetail.this, SearchHistory.class);
                startActivity(intent);
                finish();
            }
        });

        navRating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang đánh giá sao
                Intent intent = new Intent(PlaceListDetail.this, Rating.class);
                startActivity(intent);
                finish();
            }
        });

        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang người dùng
                Intent intent = new Intent(PlaceListDetail.this, UserNav.class);
                startActivity(intent);
                finish();
            }
        });

        // Có thể thêm click listener cho imageView nếu muốn
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Xem ảnh lớn");
                // Có thể mở activity xem ảnh fullscreen ở đây
            }
        });
    }

    private void receiveIntentData() {
        // Nhận dữ liệu từ Intent nếu có
        Intent intent = getIntent();
        if (intent != null) {
            String placeName = intent.getStringExtra("place_name");
            String address = intent.getStringExtra("address");
            String rating = intent.getStringExtra("rating");
            int imageResource = intent.getIntExtra("image_resource", R.drawable.anh_11);

            // Cập nhật giao diện với dữ liệu nhận được
            updateUI(placeName, address, rating, imageResource);
        }
    }

    private void updateUI(String placeName, String address, String rating, int imageResource) {
        // Cập nhật tiêu đề nếu có dữ liệu
        if (placeName != null && titleText != null) {
            titleText.setText("Chi tiết: " + placeName);
        }

        // Cập nhật ảnh nếu có dữ liệu
        if (imageView != null && imageResource != 0) {
            imageView.setImageResource(imageResource);
        }

        // Có thể cập nhật các TextView khác ở đây nếu cần
        // Ví dụ: hiển thị địa chỉ, đánh giá trong card info
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // Quay lại màn hình trước đó
        Intent intent = new Intent(PlaceListDetail.this, NewPlaceList.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Khôi phục trạng thái khi quay lại activity
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Lưu trạng thái khi rời khỏi activity
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Dọn dẹp tài nguyên
    }
}