package com.example.random_place.Model;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import com.example.random_place.R;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class UserNav extends AppCompatActivity {

    private ImageButton imageButton1, imageButton2, imageButton3, imageButton4, imageButton5, imageButton6;
    private LinearLayout item1Layout, item2Layout, item3Layout, item4Layout, item5Layout, item6Layout;
    private TextView navHome, navHistory, navRating, navProfile;
    private FirebaseFirestore firestore;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user);
        firestore = FirebaseFirestore.getInstance();
        initializeViews();
        setupClickListeners();
        checkLocationPermission();
        saveUserActivityToFirebase("user_profile_opened");
    }

    private void initializeViews() {
        imageButton1 = findViewById(R.id.imageButton1);
        imageButton2 = findViewById(R.id.imageButton2);
        imageButton3 = findViewById(R.id.imageButton3);
        imageButton4 = findViewById(R.id.imageButton4);
        imageButton5 = findViewById(R.id.imageButton5);
        imageButton6 = findViewById(R.id.imageButton6);

        item1Layout = findViewById(R.id.item1Layout);
        item2Layout = findViewById(R.id.item2Layout);
        item3Layout = findViewById(R.id.item3Layout);
        item4Layout = findViewById(R.id.item4Layout);
        item5Layout = findViewById(R.id.item5Layout);
        item6Layout = findViewById(R.id.item6Layout);

        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);

        updateNavSelection(navProfile);
    }

    private void setupClickListeners() {
        imageButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Thông tin người dùng được chọn");
                saveUserActivityToFirebase("user_info_clicked");
                openUserProfile();
            }
        });

        imageButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Cài đặt chung được chọn");
                saveUserActivityToFirebase("general_settings_clicked");
                Intent intent = new Intent(UserNav.this, Setting.class);
                startActivity(intent);
                finish();
            }
        });

        imageButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Hồ sơ của bạn được chọn");
                saveUserActivityToFirebase("profile_settings_clicked");
                openProfileSettings();
            }
        });

        imageButton4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Đề xuất địa điểm được chọn");
                saveUserActivityToFirebase("saved_locations_clicked");
                Intent intent = new Intent(UserNav.this, NewPlaceList.class);
                startActivity(intent);
                finish();
            }
        });

        imageButton5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển sang màn hình chính");
                saveUserActivityToFirebase("movement_navigation_clicked");
                Intent intent = new Intent(UserNav.this, Movement.class);
                startActivity(intent);
                finish();
            }
        });

        imageButton6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Trợ giúp và phản hồi được chọn");
                saveUserActivityToFirebase("help_feedback_clicked");
                openHelpAndFeedback();
            }
        });

        item1Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở thông tin người dùng");
                saveUserActivityToFirebase("user_info_layout_clicked");
                openUserProfile();
            }
        });

        item2Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở cài đặt chung");
                saveUserActivityToFirebase("general_settings_layout_clicked");
                Intent intent = new Intent(UserNav.this, Setting.class);
                startActivity(intent);
                finish();
            }
        });

        item3Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở hồ sơ của bạn");
                saveUserActivityToFirebase("profile_settings_layout_clicked");
                openProfileSettings();
            }
        });

        item4Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở đề xuất địa điểm");
                saveUserActivityToFirebase("saved_locations_layout_clicked");
                Intent intent = new Intent(UserNav.this, NewPlaceList.class);
                startActivity(intent);
                finish();
            }
        });

        item5Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở nhật ký hành trình");
                saveUserActivityToFirebase("travel_journal_clicked");
                openTravelJournal();
            }
        });

        item6Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở trợ giúp và phản hồi");
                saveUserActivityToFirebase("help_feedback_layout_clicked");
                openHelpAndFeedback();
            }
        });

        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Màn hình chính");
                saveUserActivityToFirebase("nav_home_clicked");
                Intent intent = new Intent(UserNav.this, Movement.class);
                startActivity(intent);
                finish();
            }
        });

        navHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Lịch sử tìm kiếm");
                saveUserActivityToFirebase("nav_history_clicked");
                Intent intent = new Intent(UserNav.this, SearchHistory.class);
                startActivity(intent);
                finish();
            }
        });

        navRating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Đánh giá sao");
                saveUserActivityToFirebase("nav_rating_clicked");
                Intent intent = new Intent(UserNav.this, Rating.class);
                startActivity(intent);
                finish();
            }
        });

        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Đã ở trang người dùng");
                saveUserActivityToFirebase("nav_profile_clicked");
                updateNavSelection(v);
            }
        });
    }

    private void saveUserActivityToFirebase(String activityType) {
        Map<String, Object> activity = new HashMap<>();
        activity.put("activityType", activityType);
        activity.put("timestamp", System.currentTimeMillis());
        activity.put("userId", getCurrentUserId());
        activity.put("screen", "UserNav");

        firestore.collection("user_activities")
                .add(activity)
                .addOnSuccessListener(documentReference -> {})
                .addOnFailureListener(e -> {});
    }

    private String getCurrentUserId() {
        return "anonymous_user";
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void openUserProfile() {
        showToast("Mở trang thông tin người dùng");
    }

    private void openGeneralSettings() {
        showToast("Mở cài đặt chung");
    }

    private void openProfileSettings() {
        showToast("Mở cài đặt hồ sơ");
        Intent intent = new Intent(UserNav.this, Profile.class);
        startActivity(intent);
        finish();
    }

    private void openSavedLocations() {
        showToast("Mở đề xuất địa điểm");
    }

    private void openTravelJournal() {
        showToast("Mở nhật ký hành trình");
        if (checkLocationPermission()) {
            Intent intent = new Intent(UserNav.this, Movement.class);
            startActivity(intent);
        }
    }

    private void openHelpAndFeedback() {
        showToast("Mở trợ giúp và phản hồi");
    }

    private void updateNavSelection(View selectedView) {
        resetNavColors();

        if (selectedView instanceof TextView) {
            TextView selectedTextView = (TextView) selectedView;
            selectedTextView.setTextColor(getResources().getColor(android.R.color.white));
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
            navProfile.setTypeface(null, android.graphics.Typeface.BOLD);
        }
    }

    private boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION_REQUEST_CODE);
            return false;
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showToast("Quyền truy cập vị trí đã được cấp");
                saveUserActivityToFirebase("location_permission_granted");
            } else {
                showToast("Cần quyền truy cập vị trí để sử dụng nhật ký hành trình");
                saveUserActivityToFirebase("location_permission_denied");
            }
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        saveUserActivityToFirebase("back_pressed_from_usernav");
        Intent intent = new Intent(UserNav.this, Movement.class);
        startActivity(intent);
        finish();
    }
}
