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
 * Adapter for topics RecyclerView.
 * Click a topic to open PdfViewActivity with pdf resource name & title.
 */
public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.ViewHolder> {

    private Context context;
    private List<Topic> topics;

    public TopicAdapter(Context ctx, List<Topic> topics) {
        this.context = ctx;
        this.topics = topics;
    }

    @Override
    public TopicAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_topic, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TopicAdapter.ViewHolder holder, int position) {
        final Topic t = topics.get(position);
        holder.tvNum.setText(String.valueOf(t.getNumber()));
        holder.tvTitle.setText(t.getTitle());
        holder.imgTopic.setImageResource(R.drawable.notes);

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, ViewPdfActivity.class);
            i.putExtra("pdf_name", t.getPdfResName());
            i.putExtra("topic_title", t.getTitle());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return topics.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgTopic;
        TextView tvNum, tvTitle;
        public ViewHolder(View itemView) {
            super(itemView);
            imgTopic = itemView.findViewById(R.id.img_topic);
            tvNum = itemView.findViewById(R.id.tv_topic_number);
            tvTitle = itemView.findViewById(R.id.tv_topic_title);
        }
    }
}
