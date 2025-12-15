package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.ProfileBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Profile extends AppCompatActivity {

    private TextView navHome, navHistory, navRating, navProfile;
    private ImageView imageView;
    private TextView titleText;
    private Button buttonEdit, buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);

        initViews();
        setupEvents();
        loadUserData();
    }

    private void initViews() {
        titleText = findViewById(R.id.titleText);
        imageView = findViewById(R.id.imageView);
        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);
        buttonEdit = findViewById(R.id.button);
    }

    private void setupEvents() {
        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Màn hình chính");
                Intent intent = new Intent(Profile.this, Movement.class);
                startActivity(intent);
                finish();
            }
        });

        navHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Lịch sử tìm kiếm");
                Intent intent = new Intent(Profile.this, SearchHistory.class);
                startActivity(intent);
                finish();
            }
        });

        navRating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Đánh giá sao");
                Intent intent = new Intent(Profile.this, Rating.class);
                startActivity(intent);
                finish();
            }
        });

        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến Người dùng");
                Intent intent = new Intent(Profile.this, UserNav.class);
                startActivity(intent);
                finish();
            }
        });

        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Nhấn để thay đổi ảnh đại diện");
                changeProfileImage();
            }
        });

        buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở chế độ chỉnh sửa thông tin");
                enableEditMode();
            }
        });

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Đã lưu thông tin thành công");
                disableEditMode();
            }
        });
    }

    private void loadUserData() {
        showToast("Đang tải thông tin người dùng...");

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String username = extras.getString("username", "ABC");
            String firstName = extras.getString("firstName", "Thành");
            String lastName = extras.getString("lastName", "Đỗ");
            String email = extras.getString("email", "tdochi79@gmail.com");
            String joinDate = extras.getString("joinDate", "08/10/2025");
            String address = extras.getString("address", "74 Đường 18m, P.Mộ Lao, Hà Đông, Hà Nội");
            String phone = extras.getString("phone", "0987654321");

            updateUserInfo(username, firstName, lastName, email, joinDate, address, phone);
        }
    }

    private void updateUserInfo(String username, String firstName, String lastName,
                                String email, String joinDate, String address, String phone) {
        // Cập nhật các TextView với dữ liệu mới
    }

    private void enableEditMode() {
        showToast("Chế độ chỉnh sửa đã được bật");
    }

    private void disableEditMode() {
        showToast("Chế độ chỉnh sửa đã được tắt");
    }


    private void changeProfileImage() {
        showToast("Tính năng thay đổi ảnh đang được phát triển");
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(Profile.this, UserNav.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onStart() {
        super.onStart();
        showToast("Chào mừng đến với Hồ sơ người dùng");
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateNavigationColors();
    }

    private void updateNavigationColors() {
        navHome.setTextColor(getResources().getColor(android.R.color.black));
        navHistory.setTextColor(getResources().getColor(android.R.color.black));
        navRating.setTextColor(getResources().getColor(android.R.color.black));
        navProfile.setTextColor(getResources().getColor(android.R.color.white));
        navProfile.setTypeface(null, android.graphics.Typeface.BOLD);
    }

    public static void openProfile(android.content.Context context,
                                   String username, String firstName, String lastName,
                                   String email, String joinDate, String address, String phone) {
        Intent intent = new Intent(context, Profile.class);
        intent.putExtra("username", username);
        intent.putExtra("firstName", firstName);
        intent.putExtra("lastName", lastName);
        intent.putExtra("email", email);
        intent.putExtra("joinDate", joinDate);
        intent.putExtra("address", address);
        intent.putExtra("phone", phone);
        context.startActivity(intent);
    }

    public static class ProfileEdit {
    }
}