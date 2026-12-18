package ru.maslova.qrworld;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.graphics.Color; import android.view.Gravity; import android.widget.*;
import com.google.zxing.integration.android.IntentIntegrator; import com.google.zxing.integration.android.IntentResult;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state);
 LinearLayout screen=new LinearLayout(this); screen.setOrientation(1); screen.setPadding(32,64,32,32); screen.setGravity(Gravity.START); screen.setBackgroundColor(Color.parseColor("#FFF5EF"));
 TextView caption=new TextView(this); caption.setText("КОЛЛЕКЦИЯ ВПЕЧАТЛЕНИЙ"); caption.setTextColor(Color.parseColor("#A33A4A")); caption.setTextSize(15); screen.addView(caption);
 TextView headline=new TextView(this); headline.setText("Мир в QR"); headline.setTextSize(32); headline.setTextColor(Color.parseColor("#A33A4A")); headline.setPadding(0,30,0,20); screen.addView(headline);
 TextView instructions=new TextView(this); instructions.setText("Наведите камеру на QR-код со словом: дом, дерево или солнце."); instructions.setTextSize(18); instructions.setPadding(0,0,0,32); screen.addView(instructions);
 Button scan=new Button(this); scan.setText("Открыть сканер →"); scan.setTextColor(Color.WHITE); scan.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#A33A4A"))); screen.addView(scan,new LinearLayout.LayoutParams(-1,-2));
 TextView studentInfo=new TextView(this); studentInfo.setText("Маслова Ксения Сергеевна\nТ-433901-НТ"); studentInfo.setTextSize(16); studentInfo.setPadding(0,45,0,0); screen.addView(studentInfo); setContentView(screen);
 scan.setOnClickListener(v -> { IntentIntegrator scanner=new IntentIntegrator(this); scanner.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE); scanner.setPrompt("Наведите камеру на QR-код"); scanner.setBeepEnabled(false); scanner.setOrientationLocked(false); scanner.initiateScan(); });
 }
 @Override protected void onActivityResult(int requestCode,int resultCode,Intent data) { super.onActivityResult(requestCode,resultCode,data); IntentResult result=IntentIntegrator.parseActivityResult(requestCode,resultCode,data); if(result==null || result.getContents()==null) return; String scannedText=result.getContents().trim().toLowerCase(java.util.Locale.ROOT); if(scannedText.equals("дом") || scannedText.equals("дерево") || scannedText.equals("солнце")) { Intent next=new Intent(this,DetailActivity.class); next.putExtra("word",scannedText); startActivity(next); } else Toast.makeText(this,"Этот QR-код не входит в коллекцию",Toast.LENGTH_LONG).show(); }
}

