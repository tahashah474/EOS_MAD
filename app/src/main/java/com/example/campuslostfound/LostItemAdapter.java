package com.example.campuslostfound;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class LostItemAdapter extends BaseAdapter {

    private final Context context;
    private final List<LostItem> itemList;
    private final LayoutInflater inflater;

    public LostItemAdapter(Context context, List<LostItem> itemList) {
        this.context = context;
        this.itemList = itemList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return itemList.size();
    }

    @Override
    public Object getItem(int position) {
        return itemList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return itemList.get(position).getId();
    }

    @Override
    public View getView(int position, View v, ViewGroup parent) {
        ViewHolder holder;
        if (v == null) {
            v = inflater.inflate(R.layout.item_lost_found, parent, false);
            holder = new ViewHolder();
            holder.ivItemIcon = v.findViewById(R.id.ivItemIcon);
            holder.tvItemTitle = v.findViewById(R.id.tvItemTitle);
            holder.tvItemDesc = v.findViewById(R.id.tvItemDesc);
            holder.tvItemLocationDate = v.findViewById(R.id.tvItemLocationDate);
            holder.btnPopupMenu = v.findViewById(R.id.btnPopupMenu);
            v.setTag(holder);
        } else {
            holder = (ViewHolder) v.getTag();
        }

        LostItem item = itemList.get(position);
        holder.tvItemTitle.setText(item.getTitle() + " (" + item.getType() + ")");
        holder.tvItemDesc.setText(item.getDescription());
        holder.tvItemLocationDate.setText(item.getLocation() + " • " + item.getDate());

        // Popup Menu implementation on each item
        holder.btnPopupMenu.setOnClickListener(view -> {
            PopupMenu popupMenu = new PopupMenu(context, view);
            popupMenu.inflate(R.menu.popup_menu);
            popupMenu.setOnMenuItemClickListener(menuItem -> {
                int id = menuItem.getItemId();
                if (id == R.id.popup_view) {
                    Toast.makeText(context, "Viewing: " + item.getTitle(), Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == R.id.popup_resolve) {
                    Toast.makeText(context, "Marked resolved: " + item.getTitle(), Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == R.id.popup_contact) {
                    Toast.makeText(context, "Contacting reporter for " + item.getTitle(), Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });

        return v;
    }

    static class ViewHolder {
        ImageView ivItemIcon;
        TextView tvItemTitle;
        TextView tvItemDesc;
        TextView tvItemLocationDate;
        ImageButton btnPopupMenu;
    }
}
