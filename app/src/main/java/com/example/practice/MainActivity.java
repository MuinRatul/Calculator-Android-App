package com.example.practice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    TextView textView;
    Button btn_0,btn_1,btn_2,btn_3,btn_4,btn_5,btn_6,btn_7,btn_8,btn_9;
    Button btn_dot,btn_del, btn_equal;
    Button btn_plus, btn_minus, btn_multiply, btn_divide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textView = findViewById(R.id.textView);
        textView.setOnClickListener(this);

        AssignId(btn_0,R.id.btn_0);
        AssignId(btn_1,R.id.btn_1);
        AssignId(btn_2,R.id.btn_2);
        AssignId(btn_3,R.id.btn_3);
        AssignId(btn_4,R.id.btn_4);
        AssignId(btn_5,R.id.btn_5);
        AssignId(btn_6,R.id.btn_6);
        AssignId(btn_7,R.id.btn_7);
        AssignId(btn_8,R.id.btn_8);
        AssignId(btn_9,R.id.btn_9);


        AssignId(btn_dot,R.id.btn_dot);
        AssignId(btn_del,R.id.btn_del);
        AssignId(btn_equal,R.id.btn_equal);

        AssignId(btn_plus,R.id.btn_plus);
        AssignId(btn_minus,R.id.btn_minus);
        AssignId(btn_divide,R.id.btn_devide);
        AssignId(btn_multiply,R.id.btn_multiply);
    }
    void AssignId(Button b, int id){
        b=findViewById(id);
        b.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Button b = (Button) v;
        String text = b.getText().toString();
        String result = textView.getText().toString();

        if(text.equals("=")){
            if(result.length()==0)
                result= "0";
            else{
                String res = get_result(result);
                result = res;
            }
        }
        else if(text.equalsIgnoreCase("del")){
            if(result.length()!=0)
                result = result.substring(0,result.length()-1);
            else
                result="";
        }
        else{
            if(result.equals("0") || result.equals("0.0"))
                result="";
            if(text.equals(".") && result.indexOf(".")!=-1)
                text="";
            result = result + text;
        }
        if(!result.equals("Error"))
            textView.setText(result);
    }
    String get_result(String data){
        try {
            Context context = Context.enter();
            context.setOptimizationLevel(-1);
            Scriptable scriptable = context.initStandardObjects();
            String result = context.evaluateString(scriptable, data, "Javascript", 1, null ).toString();
            return result;
        }catch (Exception ex){
            return "Error";
        }
    }
}