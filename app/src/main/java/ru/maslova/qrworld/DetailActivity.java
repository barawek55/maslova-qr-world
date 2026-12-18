package ru.maslova.qrworld;
import android.app.Activity; import android.os.Bundle; import android.graphics.Color; import android.view.Gravity; import android.widget.*;
public class DetailActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state); String word=getIntent().getStringExtra("word"); if(word==null) { finish(); return; } String title=""; String description=""; int image=0;
 switch(word) { case "дом": title="Дом"; description="Уютный дом — место, куда приятно возвращаться."; image=R.drawable.house; break;
case "дерево": title="Дерево"; description="Деревья очищают воздух и украшают нашу планету."; image=R.drawable.tree; break;
case "солнце": title="Солнце"; description="Солнце дарит Земле свет и тепло."; image=R.drawable.sun; break; default: finish(); return; }
 LinearLayout page=new LinearLayout(this); page.setOrientation(1); page.setGravity(Gravity.CENTER); page.setPadding(32,32,32,32); page.setBackgroundColor(Color.parseColor("#FFF5EF"));
 ImageView illustration=new ImageView(this); illustration.setImageResource(image); illustration.setContentDescription(title); page.addView(illustration,new LinearLayout.LayoutParams(400,400));
 TextView name=new TextView(this); name.setText(title); name.setTextSize(32); name.setTextColor(Color.parseColor("#A33A4A")); name.setPadding(0,25,0,15); page.addView(name);
 TextView text=new TextView(this); text.setText(description); text.setTextSize(18); text.setGravity(Gravity.CENTER); page.addView(text);
 Button back=new Button(this); back.setText("Назад к сканеру"); back.setOnClickListener(v -> finish()); page.addView(back); setContentView(page); }
}