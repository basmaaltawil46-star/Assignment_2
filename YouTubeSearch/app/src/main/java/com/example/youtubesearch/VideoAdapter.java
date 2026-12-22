package com.example.youtubesearch;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;
import com.example.youtubesearch.databinding.ItemVideoBinding;
import java.util.ArrayList;
import com.bumptech.glide.Glide;
public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoHolder> {

    ArrayList<Video> videos;

    public VideoAdapter(ArrayList<Video> videos) {
        this.videos = videos;
    }

    public class VideoHolder extends RecyclerView.ViewHolder {

        ItemVideoBinding binding;

        public VideoHolder(ItemVideoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    @Override
    public VideoHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        ItemVideoBinding binding = ItemVideoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);

        return new VideoHolder(binding);
    }

    @Override
    public void onBindViewHolder(VideoHolder holder, int position) {

        Video video = videos.get(position);

        holder.binding.tvTitle.setText(video.title);
        holder.binding.tvDescription.setText(video.description);
        holder.binding.tvPublishTime.setText(video.publishTime);
        holder.binding.tvChannelTitle.setText(video.channelTitle);

        Glide.with(holder.itemView)
                .load(video.thumbnail)
                .into(holder.binding.imgThumbnail);
    }

    @Override
    public int getItemCount() {
        return videos.size();
    }
}
