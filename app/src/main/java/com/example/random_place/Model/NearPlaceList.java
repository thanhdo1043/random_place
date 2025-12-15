package com.example.random_place.Model;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.random_place.R;
import android.view.View;
import android.widget.*;
import android.content.Intent;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.graphics.Color;

public class NearPlaceList extends AppCompatActivity {

    private TextView newPlaceText, nearPlaceText;
    private LinearLayout item1Layout, item2Layout, item3Layout, item4Layout;
    private ImageButton imageButton6, imageButton5, imageButton2, imageButton4;
    private TextView loadMoreText;
    private FloatingActionButton floatingActionButton;
    private TextView navHome, navHistory, navRating, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.near_place_list);

        // Ánh xạ các view
        initViews();
        setupClickListeners();
        setupInitialState();
    }

    private void initViews() {
        newPlaceText = findViewById(R.id.newplace);
        nearPlaceText = findViewById(R.id.nearplace);
        item1Layout = findViewById(R.id.item1Layout);
        item2Layout = findViewById(R.id.item2Layout);
        item3Layout = findViewById(R.id.item3Layout);
        item4Layout = findViewById(R.id.item4Layout);
        imageButton6 = findViewById(R.id.imageButton6);
        imageButton5 = findViewById(R.id.imageButton5);
        imageButton2 = findViewById(R.id.imageButton2);
        imageButton4 = findViewById(R.id.imageButton4);
        loadMoreText = findViewById(R.id.loadMoreText);
        floatingActionButton = findViewById(R.id.floatingActionButton);
        navHome = findViewById(R.id.navHome);
        navHistory = findViewById(R.id.navHistory);
        navRating = findViewById(R.id.navRating);
        navProfile = findViewById(R.id.navProfile);
    }

    private void setupInitialState() {
        updateHeaderSelection(false);
        updateNavSelection(3);
    }

    private void setupClickListeners() {
        // Header click listeners
        newPlaceText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NearPlaceList.this, NewPlaceList.class);
                startActivity(intent);
            }
        });

        nearPlaceText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Đã chọn: Gần tôi");
                updateHeaderSelection(false);
                loadNearbyRestaurants();
            }
        });

        View.OnClickListener restaurantClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String restaurantName = "";
                String rating = "";
                String address = "";
                int imageResId = 0;

                int viewId = v.getId();
                if (viewId == R.id.item1Layout) {
                    restaurantName = "Tiệm Di Út";
                    rating = "5 sao(6 đánh giá)";
                    address = "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội";
                    imageResId = R.drawable.anh_11;
                } else if (viewId == R.id.item2Layout) {
                    restaurantName = "SAKU - Cơm trà Nhật Bản - Ao Sen";
                    rating = "4.7 sao(1112 đánh giá)";
                    address = "N. 6/9A P. Ao Sen, P. Mộ Lao";
                    imageResId = R.drawable.anh_12;
                } else if (viewId == R.id.item3Layout) {
                    restaurantName = "Bún đậu - Bún riêu cua Lê Gia";
                    rating = "4.1 sao(81 đánh giá)";
                    address = "19 ngõ 2 Ao Sen - Hà Đông";
                    imageResId = R.drawable.anh_13;
                } else if (viewId == R.id.item4Layout) {
                    restaurantName = "Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen";
                    rating = "4.3 sao(185 đánh giá)";
                    address = "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao";
                    imageResId = R.drawable.anh_14;
                }

                openPlaceListDetail(restaurantName, rating, address, imageResId);
            }
        };

        item1Layout.setOnClickListener(restaurantClickListener);
        item2Layout.setOnClickListener(restaurantClickListener);
        item3Layout.setOnClickListener(restaurantClickListener);
        item4Layout.setOnClickListener(restaurantClickListener);

        imageButton6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPlaceListDetail("Tiệm Di Út", "5 sao(6 đánh giá)",
                        "22 Ngõ 1 Ao Sen, P. Mộ Lao, Hà Đông, Hà Nội", R.drawable.anh_11);
            }
        });

        imageButton5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPlaceListDetail("SAKU - Cơm trà Nhật Bản - Ao Sen", "4.7 sao(1112 đánh giá)",
                        "N. 6/9A P. Ao Sen, P. Mộ Lao", R.drawable.anh_12);
            }
        });

        imageButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPlaceListDetail("Bún đậu - Bún riêu cua Lê Gia", "4.1 sao(81 đánh giá)",
                        "19 ngõ 2 Ao Sen - Hà Đông", R.drawable.anh_13);
            }
        });

        imageButton4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPlaceListDetail("Seoul Deli Mỳ Cay - Lẫu 22 Ao Sen", "4.3 sao(185 đánh giá)",
                        "P. Ao Sen/22 Đ. Quang Trung, P. Mộ Lao", R.drawable.anh_14);
            }
        });

        loadMoreText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Đang tải thêm nhà hàng...");
                loadMoreRestaurants();
            }
        });

        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Mở bộ lọc tìm kiếm");
                openSearchFilter();
            }
        });

        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Chuyển đến màn hình chính");
                updateNavSelection(0);
                navigateToHome();
            }
        });

        navHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NearPlaceList.this, SearchHistory.class);
                startActivity(intent);
            }
        });

        navRating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NearPlaceList.this, Rating.class);
                startActivity(intent);
            }
        });

        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NearPlaceList.this, UserNav.class);
                startActivity(intent);
            }
        });
    }

    private void updateHeaderSelection(boolean isNewPlaceSelected) {
        if (isNewPlaceSelected) {
            newPlaceText.setBackgroundColor(Color.parseColor("#4CAF50"));
            newPlaceText.setTextColor(Color.WHITE);
            nearPlaceText.setBackgroundColor(Color.TRANSPARENT);
            nearPlaceText.setTextColor(Color.BLACK);
        } else {
            newPlaceText.setBackgroundColor(Color.TRANSPARENT);
            newPlaceText.setTextColor(Color.BLACK);
            nearPlaceText.setBackgroundColor(Color.parseColor("#4CAF50"));
            nearPlaceText.setTextColor(Color.WHITE);
        }
    }

    private void updateNavSelection(int selectedIndex) {
        navHome.setTextColor(Color.BLACK);
        navHistory.setTextColor(Color.BLACK);
        navRating.setTextColor(Color.BLACK);
        navProfile.setTextColor(Color.BLACK);

        if (selectedIndex == 0) {
            navHome.setTextColor(Color.WHITE);
        } else if (selectedIndex == 1) {
            navHistory.setTextColor(Color.WHITE);
        } else if (selectedIndex == 2) {
            navRating.setTextColor(Color.WHITE);
        } else if (selectedIndex == 3) {
            navProfile.setTextColor(Color.WHITE);
        }
    }

    private void openPlaceListDetail(String name, String rating, String address, int imageResId) {
        Intent intent = new Intent(NearPlaceList.this, PlaceListDetail.class);
        intent.putExtra("RESTAURANT_NAME", name);
        intent.putExtra("RESTAURANT_RATING", rating);
        intent.putExtra("RESTAURANT_ADDRESS", address);
        intent.putExtra("IMAGE_RES_ID", imageResId);
        startActivity(intent);
    }

    private void openRestaurantDetail(String name, String rating, String address) {
        showToast("Mở chi tiết: " + name + "\n" + rating + "\n" + address);
    }

    private void openImageFullscreen(String restaurantName, int imageResId) {
        showToast("Mở ảnh lớn: " + restaurantName);
    }

    private void loadNewRestaurants() {
        showToast("Đang tải nhà hàng mới...");
    }

    private void loadNearbyRestaurants() {
        showToast("Đang tải nhà hàng gần bạn...");
    }

    private void loadMoreRestaurants() {
        showToast("Đang tải thêm nhà hàng...");
    }

    private void openSearchFilter() {
        showToast("Mở bộ lọc tìm kiếm");
    }

    private void navigateToHome() {
    }

    private void navigateToHistory() {
    }

    private void navigateToRating() {
    }

    private void navigateToProfile() {
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
