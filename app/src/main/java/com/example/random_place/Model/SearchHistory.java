package com.example.random_place.Model;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.random_place.databinding.SearchHistoryBinding;
import com.example.random_place.R;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class SearchHistory extends AppCompatActivity {
    private LinearLayout item1Layout, item2Layout, item3Layout, item4Layout;
    private TextView loadMoreText;
    private TextView navHome, navHistory, navRating, navProfile;
    private ImageButton imageButton1, imageButton2, imageButton3, imageButton4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.search_history);
        // Tìm tất cả các view theo ID
        findViews();
        setupClickListeners();
        Toast.makeText(this, "Lịch sử tìm kiếm", Toast.LENGTH_SHORT).show();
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
        View.OnClickListener itemClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String placeName = "";
                if (v == item1Layout) {
                    placeName = "Tiệm Di Út";
                } else if (v == item2Layout) {
                    placeName = "SAKU - Cơm trà Nhật Bản";
                } else if (v == item3Layout) {
                    placeName = "Bún đậu - Bún riêu cua Lê Gia";
                } else if (v == item4Layout) {
                    placeName = "Seoul Deli Mỳ Cay";
                }

                Toast.makeText(SearchHistory.this,
                        "Đã chọn: " + placeName, Toast.LENGTH_SHORT).show();
            }
        };
        if (item1Layout != null) item1Layout.setOnClickListener(itemClickListener);
        if (item2Layout != null) item2Layout.setOnClickListener(itemClickListener);
        if (item3Layout != null) item3Layout.setOnClickListener(itemClickListener);
        if (item4Layout != null) item4Layout.setOnClickListener(itemClickListener);

        View.OnClickListener imageButtonClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SearchHistory.this, SearchDetail.class);

                if (v == imageButton1) {
                    intent.putExtra("place_name", "Tiệm Di Út");
                    intent.putExtra("address", "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội");
                    intent.putExtra("rating", "5 sao(6 đánh giá)");
                    intent.putExtra("image_resource", R.drawable.anh_1);
                } else if (v == imageButton2) {
                    intent.putExtra("place_name", "SAKU - Cơm trà Nhật Bản - Ao Sen");
                    intent.putExtra("address", "N. 6/9A P. Ao Sen, P. Mộ Lao");
                    intent.putExtra("rating", "4.7 sao(1112 đánh giá)");
                    intent.putExtra("image_resource", R.drawable.anh_2);
                } else if (v == imageButton3) {
                    intent.putExtra("place_name", "Bún đậu - Bún riêu cua Lê Gia");
                    intent.putExtra("address", "19 ngõ 2 Ao Sen - Hà Đông");
                    intent.putExtra("rating", "4.1 sao(81 đánh giá)");
                    intent.putExtra("image_resource", R.drawable.anh_3);
                } else if (v == imageButton4) {
                    intent.putExtra("place_name", "Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen");
                    intent.putExtra("address", "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao");
                    intent.putExtra("rating", "4.3 sao(185 đánh giá)");
                    intent.putExtra("image_resource", R.drawable.anh_4);
                }

                startActivity(intent);
                Toast.makeText(SearchHistory.this, "Đang mở chi tiết...", Toast.LENGTH_SHORT).show();
            }
        };

        if (imageButton1 != null) imageButton1.setOnClickListener(imageButtonClickListener);
        if (imageButton2 != null) imageButton2.setOnClickListener(imageButtonClickListener);
        if (imageButton3 != null) imageButton3.setOnClickListener(imageButtonClickListener);
        if (imageButton4 != null) imageButton4.setOnClickListener(imageButtonClickListener);
        if (loadMoreText != null) {
            loadMoreText.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(SearchHistory.this,
                            "Đang tải thêm lịch sử...", Toast.LENGTH_SHORT).show();
                }
            });
        }

        View.OnClickListener navClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetNavColors();

                if (v == navHome) {
                    navHome.setTextColor(getResources().getColor(android.R.color.black));
                    Intent intent = new Intent(SearchHistory.this, Movement.class);
                    startActivity(intent);
                    finish();
                } else if (v == navHistory) {
                    navHistory.setTextColor(getResources().getColor(android.R.color.black));
                    Toast.makeText(SearchHistory.this, "Lịch sử tìm kiếm", Toast.LENGTH_SHORT).show();
                } else if (v == navRating) {
                    navRating.setTextColor(getResources().getColor(android.R.color.black));
                    Toast.makeText(SearchHistory.this, "Đang chuyển sang đánh giá sao...", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(SearchHistory.this, Rating.class);
                    startActivity(intent);
                    finish();
                } else if (v == navProfile) {
                    navProfile.setTextColor(getResources().getColor(android.R.color.black));
                    Toast.makeText(SearchHistory.this, "Người dùng", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(SearchHistory.this, UserNav.class);
                    startActivity(intent);
                    finish();
                }
            }
        };

        if (navHome != null) navHome.setOnClickListener(navClickListener);
        if (navHistory != null) navHistory.setOnClickListener(navClickListener);
        if (navRating != null) navRating.setOnClickListener(navClickListener);
        if (navProfile != null) navProfile.setOnClickListener(navClickListener);
    }

    private void resetNavColors() {
        if (navHome != null) {
            navHome.setTextColor(getResources().getColor(android.R.color.black));
        }
        if (navHistory != null) {
            navHistory.setTextColor(getResources().getColor(android.R.color.black));
        }
        if (navRating != null) {
            navRating.setTextColor(getResources().getColor(android.R.color.black));
        }
        if (navProfile != null) {
            navProfile.setTextColor(getResources().getColor(android.R.color.black));
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(SearchHistory.this, Movement.class);
        startActivity(intent);
        finish();
    }
}