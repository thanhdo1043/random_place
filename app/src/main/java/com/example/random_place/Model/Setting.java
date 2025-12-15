package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.SettingBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Setting extends AppCompatActivity {
    private LinearLayout item1Layout, item2Layout, item3Layout, item4Layout, item5Layout, item6Layout;
    private ImageButton imageButton1, imageButton2, imageButton3, imageButton4, imageButton5, imageButton6;
    private TextView navHome, navHistory, navRating, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.setting);

        initViews();
        setupEvents();
    }

    private void initViews() {
        item1Layout = findViewById(R.id.item1Layout);
        item2Layout = findViewById(R.id.item2Layout);
        item3Layout = findViewById(R.id.item3Layout);
        item4Layout = findViewById(R.id.item4Layout);
        item5Layout = findViewById(R.id.item5Layout);
        item6Layout = findViewById(R.id.item6Layout);

        imageButton1 = findViewById(R.id.imageButton1);
        imageButton2 = findViewById(R.id.imageButton2);
        imageButton3 = findViewById(R.id.imageButton3);
        imageButton4 = findViewById(R.id.imageButton4);
        imageButton5 = findViewById(R.id.imageButton5);
        imageButton6 = findViewById(R.id.imageButton6);

        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);
    }

    private void setupEvents() {
        item1Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Thông tin và liên hệ");
            }
        });

        item2Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Mật khẩu");
            }
        });

        item3Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Quyền riêng tư và bảo mật");
            }
        });

        item4Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Cài đặt thông báo");
            }
        });

        item5Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Cài đặt ngôn ngữ và vị trí");
            }
        });

        item6Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Bộ nhớ tạm");
            }
        });

        imageButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Thông tin và liên hệ");
            }
        });

        imageButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Mật khẩu");
            }
        });

        imageButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Quyền riêng tư và bảo mật");
            }
        });

        imageButton4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Cài đặt thông báo");
            }
        });

        imageButton5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Cài đặt ngôn ngữ và vị trí");
            }
        });

        imageButton6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở Bộ nhớ tạm");
            }
        });

        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Màn hình chính");
                Intent intent = new Intent(Setting.this, Movement.class);
                startActivity(intent);
                finish();
            }
        });

        navHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Lịch sử tìm kiếm");
                // Chuyển đến SearchHistory Activity
                Intent intent = new Intent(Setting.this, SearchHistory.class);
                startActivity(intent);
                finish();
            }
        });

        navRating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Đánh giá sao");
                // Chuyển đến Rating Activity
                Intent intent = new Intent(Setting.this, Rating.class);
                startActivity(intent);
                finish();
            }
        });

        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Người dùng");
                Intent intent = new Intent(Setting.this, UserNav.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // Quay trở về UserNav khi nhấn nút Back
        Intent intent = new Intent(Setting.this, UserNav.class);
        startActivity(intent);
        finish();
    }
}