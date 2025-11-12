package amit.palti.learnlistview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Car> cars;
    ListView lvCars;

    ArrayAdapter<Car> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        lvCars = findViewById(R.id.lvCars);
        cars = new ArrayList<>();
        int i;
        for (i = 0; i < 100; i++) {
            cars.add(new Car("Code" + i, "Company" + i, "Model" + i,
                    2000 + i, 10000 + i));
        }

        adapter = new ArrayAdapter<Car>(getApplicationContext(),
                android.R.layout.simple_list_item_1, cars);
        lvCars.setAdapter(adapter);
    }
}