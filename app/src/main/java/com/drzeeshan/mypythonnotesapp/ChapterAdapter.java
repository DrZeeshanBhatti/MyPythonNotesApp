package com.drzeeshan.mypythonnotesapp;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/*
 * Adapter for chapters RecyclerView.
 * Clicking a chapter opens ChapterTopicsActivity passing chapter id & name.
 */
public class ChapterAdapter extends RecyclerView.Adapter<ChapterAdapter.ViewHolder> {

    private Context context;
    private List<Chapter> chapters;

    public ChapterAdapter(Context ctx, List<Chapter> chapters) {
        this.context = ctx;
        this.chapters = chapters;
    }

    @Override
    public ChapterAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ChapterAdapter.ViewHolder holder, int position) {
        final Chapter ch = chapters.get(position);
        holder.tvName.setText(ch.getName());
        // optional: set different images per chapter
        holder.img.setImageResource(R.drawable.notes);

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, ChapterTopicsActivity.class);
            i.putExtra("chapter_id", ch.getId());
            i.putExtra("chapter_name", ch.getName());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return chapters.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvName;
        public ViewHolder(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.img_chapter);
            tvName = itemView.findViewById(R.id.tv_chapter_name);
        }
    }
}
