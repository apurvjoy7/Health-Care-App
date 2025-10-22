package com.example.careme;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import java.util.ArrayList;
import java.util.HashMap;

public class LabTestActivity extends AppCompatActivity {
    private String[][] packages =
            {
                    {"package 1 : Full Brain Checkup", "", "", "", "1500"},
                    {"package 2 : Covid 19 Antibody - IgG", "", "", "", "1000"},
                    {"package 3 : Immunity Checkup", "", "", "", "400"},
                    {"package 4 : Full Body Checkup", "", "", "", "500"},
                    {"package 5 : Blood pressure checkup", "", "", "", "200"},
            };
    private String[] package_details = {
            "Blood Glucose Fasting\n" +
                    "Complete Hemogram\n" +
                    "Depression Screening\n" +
                    "Bipolar Disorder Screening\n" +
                    "Obsessive- Compulsive disorder\n" +
                    "Personality Disorder Evaluation\n" +
                    "Liver Function Test\n" +
                    "Lipid Profile",
            "Blood Glucose Fasting",
            "Covid-19 Antibody IgG",
            "Thyroid Profile-Total",
            "Complete Hemogram\n" +
                    "Kidney Function Test\n" +
                    " Iron Studies\n" +
                    "Vitamin D\n" +
                    "Liver Function Test\n" +
                    "Lipid Profile"

    };
    HashMap<String,String> item;
    ArrayList list;
    SimpleAdapter sa;
    Button btnGoToCart,btnBAck;
    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab_test);

        btnGoToCart = findViewById(R.id.buttonBMGotocart);
        btnBAck = findViewById(R.id.buttonBMBack);
        listView = findViewById(R.id.listViewBM);

        btnBAck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LabTestActivity.this,HomeActivity.class));

            }
        });
        list = new ArrayList();
        for (int i=0;i<packages.length;i++){
            item = new HashMap<String,String>();
            item.put("line1", packages[i][0]);
            item.put("line2", packages[i][1]);
            item.put("line3", packages[i][2]);
            item.put("line4", packages[i][3]);
            item.put("line5", "Total Cost:"+packages[i][4]+"/-");
            list.add( item );
        }
        sa = new SimpleAdapter(this,list,
                R.layout.multi_lines,
                new String[] {"line1","line2","line3","line4","line5"},
                new int[] {R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e});
        listView.setAdapter(sa);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(LabTestActivity.this,LabTestDetailsActivity.class);
                it.putExtra("text1",packages[i][0]);
                it.putExtra("text2",package_details[i]);
                it.putExtra("text3",packages[i][4]);
                startActivity(it);

            }
        });
        btnGoToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LabTestActivity.this,CartLabActivity.class));
            }
        });
    }
}