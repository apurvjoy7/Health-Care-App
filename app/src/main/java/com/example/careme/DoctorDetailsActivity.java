package com.example.careme;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class DoctorDetailsActivity extends AppCompatActivity {
    private String[][] doctor_details1 =
            {
                    {"Doctor Name : Dr. Ranjan Kumar", "Hospital Address : Sector 75", "Exp : 13yrs", "Mobile No: 9898989898", "700"},
                    {"Doctor Name : Dr. Yogesh Valecha", "Hospital Address : Sector 26", "Exp : 22yrs", "Mobile No: 7878656578", "1000"},
                    {"Doctor Name : Dr. Bhimlesh Dhar", "Hospital Address : Sector 62", "Exp : 22yrs", "Mobile No: 6898989898", "1400"},
                    {"Doctor Name : Dr. S S Kalsi", "Hospital Address : Sector 41", "Exp : 51yrs", "Mobile No: 8898989898", "500"},
                    {"Doctor Name : Dr. Amit Agrawal", "Hospital Address : Sector 78", "Exp : 19yrs", "Mobile No: 7798989898", "800"},
            };
    private String[][] doctor_details2 =
            {
                    {"Doctor Name : Dr. Malti Kumar", "Hospital Address : Sector 75", "Exp : 13yrs", "Mobile No: 9898989898", "700"},
                    {"Doctor Name : Dr. Amit Valecha", "Hospital Address : Sector 26", "Exp : 22yrs", "Mobile No: 7878656578", "1000"},
                    {"Doctor Name : Dr. Sunil Dhar", "Hospital Address : Sector 62", "Exp : 22yrs", "Mobile No: 6898989898", "1400"},
                    {"Doctor Name : Dr. Priya Kalsi", "Hospital Address : Sector 41", "Exp : 51yrs", "Mobile No: 8898989898", "500"},
                    {"Doctor Name : Dr. Kunal Agrawal", "Hospital Address : Sector 78", "Exp : 19yrs", "Mobile No: 7798989898", "800"},
            };
    private String[][] doctor_details3 =
            {
                    {"Doctor Name : Dr. Hari Kumar", "Hospital Address : Sector 75", "Exp : 13yrs", "Mobile No: 9898989898", "700"},
                    {"Doctor Name : Dr. Manisha Valecha", "Hospital Address : Sector 26", "Exp : 22yrs", "Mobile No: 7878656578", "1000"},
                    {"Doctor Name : Dr. Aman Dhar", "Hospital Address : Sector 62", "Exp : 22yrs", "Mobile No: 6898989898", "1400"},
                    {"Doctor Name : Dr. Shivam Kalsi", "Hospital Address : Sector 41", "Exp : 51yrs", "Mobile No: 8898989898", "500"},
                    {"Doctor Name : Dr. Kiran Agrawal", "Hospital Address : Sector 78", "Exp : 19yrs", "Mobile No: 7798989898", "800"},
            };
    private String[][] doctor_details4 =
            {
                    {"Doctor Name : Dr. Manju Kumar", "Hospital Address : Sector 75", "Exp : 13yrs", "Mobile No: 9898989898", "700"},
                    {"Doctor Name : Dr. Kapil Valecha", "Hospital Address : Sector 26", "Exp : 22yrs", "Mobile No: 7878656578", "1000"},
                    {"Doctor Name : Dr. Vikas Dhar", "Hospital Address : Sector 62", "Exp : 22yrs", "Mobile No: 6898989898", "1400"},
                    {"Doctor Name : Dr. Sanju Kalsi", "Hospital Address : Sector 41", "Exp : 51yrs", "Mobile No: 8898989898", "500"},
                    {"Doctor Name : Dr. Astha Agrawal", "Hospital Address : Sector 78", "Exp : 19yrs", "Mobile No: 7798989898", "800"},
            };
    private String[][] doctor_details5 =
            {
                    {"Doctor Name : Dr. Ramesh Kumar", "Hospital Address : Sector 75", "Exp : 13yrs", "Mobile No: 9898989898", "700"},
                    {"Doctor Name : Dr. Yatin Valecha", "Hospital Address : Sector 26", "Exp : 22yrs", "Mobile No: 7878656578", "1000"},
                    {"Doctor Name : Dr. Bhanu Dhar", "Hospital Address : Sector 62", "Exp : 22yrs", "Mobile No: 6898989898", "1400"},
                    {"Doctor Name : Dr. Suraj Kalsi", "Hospital Address : Sector 41", "Exp : 51yrs", "Mobile No: 8898989898", "500"},
                    {"Doctor Name : Dr. Abhishek Agrawal", "Hospital Address : Sector 78", "Exp : 19yrs", "Mobile No: 7798989898", "800"},
            };
    TextView tv;
    Button btn;
    String[][] doctor_details = {};
    HashMap<String,String> item;
    ArrayList list;
    SimpleAdapter sa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_details);
        tv = findViewById(R.id.textViewODTitle);
        btn = findViewById(R.id.buttonBMGotocart);
        Intent it = getIntent();
        String title = it.getStringExtra("title");
        tv.setText(title);
        if (title.compareTo("Family Physicians")==0)
            doctor_details = doctor_details1;
        else
        if (title.compareTo("Dietician")==0)
            doctor_details = doctor_details2;
        else
        if (title.compareTo("Dentist")==0)
            doctor_details = doctor_details3;
        else
        if (title.compareTo("Surgeon")==0)
            doctor_details = doctor_details4;
        else
            doctor_details = doctor_details5;

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DoctorDetailsActivity.this,FindDoctor.class));

            }
        });
        list = new ArrayList();
        for (int i=0;i<doctor_details.length;i++){
            item = new HashMap<String,String>();
            item.put("line1",doctor_details[i][0]);
            item.put("line2",doctor_details[i][1]);
            item.put("line3",doctor_details[i][2]);
            item.put("line4",doctor_details[i][3]);
            item.put("line5","Cons Fees:"+doctor_details[i][4]+"/-");
            list.add(item);
        }
        sa = new SimpleAdapter(this,list,
                R.layout.multi_lines,
                new String[]{"line1","line2","line3","line4","line5"},
                new int[]{R.id.line_a,R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e}
                );
        ListView lst = findViewById(R.id.listViewBM);
        lst.setAdapter(sa);

        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(DoctorDetailsActivity.this,BookAppointmentActivity.class);
                it.putExtra("text1",title);
                it.putExtra("text2",doctor_details[i][0]);
                it.putExtra("text3",doctor_details[i][1]);
                it.putExtra("text4",doctor_details[i][3]);
                it.putExtra("text5",doctor_details[i][4]);
                startActivity(it);
            }
        });
    }
}