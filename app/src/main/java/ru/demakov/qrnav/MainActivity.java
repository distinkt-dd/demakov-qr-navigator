package ru.demakov.qrnav;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.graphics.Color; import android.view.Gravity; import android.widget.*;
import com.google.zxing.integration.android.IntentIntegrator; import com.google.zxing.integration.android.IntentResult;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state);
 LinearLayout page=new LinearLayout(this); page.setOrientation(1); page.setPadding(32,64,32,32); page.setGravity(Gravity.CENTER); page.setBackgroundColor(Color.parseColor("#F2F6FB"));
 TextView badge=new TextView(this); badge.setText("УЧЕБНЫЙ ПРОЕКТ  /  01"); badge.setTextColor(Color.parseColor("#244D78")); badge.setTextSize(15); page.addView(badge);
 TextView heading=new TextView(this); heading.setText("QR Навигатор"); heading.setTextSize(32); heading.setTextColor(Color.parseColor("#244D78")); heading.setPadding(0,30,0,20); page.addView(heading);
 TextView hint=new TextView(this); hint.setText("Наведите камеру на QR-код со словом: дом, дерево или солнце."); hint.setTextSize(18); hint.setPadding(0,0,0,32); page.addView(hint);
 Button scan=new Button(this); scan.setText("СКАНИРОВАТЬ QR-КОД"); scan.setTextColor(Color.WHITE); scan.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#244D78"))); page.addView(scan,new LinearLayout.LayoutParams(-1,-2));
 TextView author=new TextView(this); author.setText("Демаков Дмитрий Максимович\nТ-433901-НТ"); author.setTextSize(16); author.setPadding(0,45,0,0); page.addView(author); setContentView(page);
 scan.setOnClickListener(v -> { IntentIntegrator integrator=new IntentIntegrator(this); integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE); integrator.setPrompt("Наведите камеру на QR-код"); integrator.setBeepEnabled(false); integrator.setOrientationLocked(false); integrator.initiateScan(); });
 }
 @Override protected void onActivityResult(int requestCode,int resultCode,Intent data) { super.onActivityResult(requestCode,resultCode,data); IntentResult result=IntentIntegrator.parseActivityResult(requestCode,resultCode,data); if(result==null || result.getContents()==null) return; String value=result.getContents().trim().toLowerCase(java.util.Locale.ROOT); if(value.equals("дом") || value.equals("дерево") || value.equals("солнце")) { Intent next=new Intent(this,DetailActivity.class); next.putExtra("word",value); startActivity(next); } else Toast.makeText(this,"Этот QR-код не входит в коллекцию",Toast.LENGTH_LONG).show(); }
}
