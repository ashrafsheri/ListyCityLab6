package com.example.listycitylab3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

/**
 * An adapter for the ListView that displays a list of cities.
 */
public class CityArrayAdapter extends ArrayAdapter<City> {

    /**
     * Constructs a new CityArrayAdapter.
     * @param context The context of the application or activity.
     * @param cities The list of cities to display.
     */
    public CityArrayAdapter(Context context, ArrayList<City> cities) {
        super(context, 0, cities);
    }

    /**
     * Returns the view for a city in the list.
     * @param position The position of the item in the list.
     * @param convertView The recycled view, if any.
     * @param parent The parent view group.
     * @return The view for the city at the specified position.
     */
    @NonNull
    @Override
    public View getView(int position, @NonNull View convertView, @NonNull ViewGroup parent) {
        View view;
        if (convertView == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.content,
                    parent, false);
        } else {
            view = convertView;
        }
        City city = getItem(position);
        TextView cityName = view.findViewById(R.id.city_text);
        TextView provinceName = view.findViewById(R.id.province_text);
        if (city != null) {
            cityName.setText(city.getCityName());
            provinceName.setText(city.getProvinceName());
        }
        return view;
    }
}
