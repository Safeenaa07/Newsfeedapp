package com.example.newsapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<News> newsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        newsList = new ArrayList<>();

        newsList.add(new News(
                "Phillies Fire Rob Thomson",
                "MLB manager removed after poor season",
                "https://images.unsplash.com/photo-1546519638-68e109498ffc"
        ));

        newsList.add(new News(
                "Soldier accused of betting",
                "Winning $400000 from raid incident",
                "https://images.unsplash.com/photo-1504711434969-e33886168f5c"
        ));

        newsList.add(new News(
                "Technology Updates",
                "AI and Android latest news",
                "https://images.unsplash.com/photo-1516321318423-f06f85e504b3"
        ));

        recyclerView.setAdapter(new NewsAdapter());
    }

    // ==========================
    // NEWS MODEL CLASS
    // ==========================

    class News {

        String title, description, image;

        public News(String title,
                    String description,
                    String image) {

            this.title = title;
            this.description = description;
            this.image = image;
        }
    }

    // ==========================
    // ADAPTER CLASS
    // ==========================

    class NewsAdapter extends
            RecyclerView.Adapter<NewsAdapter.ViewHolder> {

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent,
                int viewType) {

            CardView card = new CardView(parent.getContext());

            RecyclerView.LayoutParams params =
                    new RecyclerView.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT);

            params.setMargins(20,20,20,20);

            card.setLayoutParams(params);
            card.setRadius(20);
            card.setCardElevation(10);

            LinearLayout layout =
                    new LinearLayout(parent.getContext());

            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(20,20,20,20);

            ImageView imageView =
                    new ImageView(parent.getContext());

            imageView.setLayoutParams(
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            500));

            imageView.setScaleType(
                    ImageView.ScaleType.CENTER_CROP);

            TextView title = new TextView(parent.getContext());

            title.setTextSize(20);
            title.setPadding(0,20,0,10);

            TextView desc = new TextView(parent.getContext());

            desc.setTextSize(16);

            layout.addView(imageView);
            layout.addView(title);
            layout.addView(desc);

            card.addView(layout);

            return new ViewHolder(card,
                    imageView,
                    title,
                    desc);
        }

        @Override
        public void onBindViewHolder(
                @NonNull ViewHolder holder,
                int position) {

            News news = newsList.get(position);

            holder.title.setText(news.title);
            holder.desc.setText(news.description);

            Picasso.get()
                    .load(news.image)
                    .into(holder.imageView);

            holder.itemView.setOnClickListener(v -> {

                Intent intent = new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.cnn.com"));

                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return newsList.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {

            ImageView imageView;
            TextView title, desc;

            public ViewHolder(@NonNull CardView itemView,
                              ImageView imageView,
                              TextView title,
                              TextView desc) {

                super(itemView);

                this.imageView = imageView;
                this.title = title;
                this.desc = desc;
            }
        }
    }
}