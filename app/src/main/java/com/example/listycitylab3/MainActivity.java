package com.example.listycitylab3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import android.app.AlertDialog;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;

/**
 * The main activity of the application, which displays a list of cities and allows adding and editing them.
 */
public class MainActivity extends AppCompatActivity implements
        AddCityFragment.AddCityDialogListener {

    /** The list of city data objects. */
    private ArrayList<City> dataList;

    /** The ListView component that displays the cities. */
    private ListView cityList;

    /** The adapter that bridges the city data with the ListView. */
    private CityArrayAdapter cityAdapter;

    /**
     * Implements the AddCityDialogListener interface to add a new city to the list.
     * @param city The city that was added from the dialog.
     */
    @Override
    public void addCity(City city) {
        cityAdapter.add(city);
        cityAdapter.notifyDataSetChanged();
    }

    /**
     * Initializes the activity and sets up the list view, adapter, and click listeners.
     * @param savedInstanceState The saved instance state.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        String[] cities = { "Edmonton", "Vancouver", "Toronto" };
        String[] provinces = { "AB", "BC", "ON" };
        dataList = new ArrayList<>();
        for (int i = 0; i < cities.length; i++) {
            dataList.add(new City(cities[i], provinces[i]));
        }
        cityList = findViewById(R.id.city_list);
        cityAdapter = new CityArrayAdapter(this, dataList);
        cityList.setAdapter(cityAdapter);
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            City selected = cityAdapter.getItem(position);
            if (selected == null) return;

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            int pad = (int) (16 * getResources().getDisplayMetrics().density);
            layout.setPadding(pad, pad, pad, pad);

            EditText nameInput = new EditText(this);
            nameInput.setHint("City name");
            nameInput.setInputType(InputType.TYPE_CLASS_TEXT);
            nameInput.setText(selected.getCityName());

            EditText provinceInput = new EditText(this);
            provinceInput.setHint("Province (e.g., AB)");
            provinceInput.setInputType(InputType.TYPE_CLASS_TEXT);
            provinceInput.setText(selected.getProvinceName());

            layout.addView(nameInput);
            layout.addView(provinceInput);

            new AlertDialog.Builder(this)
                    .setTitle("Edit City")
                    .setView(layout)
                    .setNegativeButton("Cancel", (d, which) -> d.dismiss())
                    .setPositiveButton("Save", (d, which) -> {
                        String newName = nameInput.getText().toString().trim();
                        String newProvince = provinceInput.getText().toString().trim();

                        if (newName.isEmpty() || newProvince.isEmpty()) {
                        }

                        City updated = new City(newName, newProvince);
                        City old = cityAdapter.getItem(position);
                        if (old != null) {
                            cityAdapter.remove(old);
                            cityAdapter.insert(updated, position);
                            cityAdapter.notifyDataSetChanged();
                        }
                    })
                    .show();
        });
        FloatingActionButton fab = findViewById(R.id.button_add_city);
        fab.setOnClickListener(v -> {
            new AddCityFragment().show(getSupportFragmentManager(), "Add City");
        });
    }
}
