package in.lakehousechilika.areyouarobot;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.*;
import android.webkit.*;
import java.io.*;
public class MainActivity extends Activity {
 static final String HOME="https://appassets.androidplatform.net/index.html";
 @Override public void onCreate(Bundle state){
  super.onCreate(state);
  WebView view=new WebView(this);
  view.setOnApplyWindowInsetsListener((v,i)->{
   v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom());
   return i;
  });
  WebSettings s=view.getSettings();
  s.setAllowFileAccess(false);s.setAllowContentAccess(false);
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
  view.setWebViewClient(new WebViewClient(){
   @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r){
    String url=r.getUrl().toString();
    if(url.equals(HOME))try{
     return new WebResourceResponse("text/html","UTF-8",getAssets().open("index.html"));
    }catch(IOException error){throw new IllegalStateException(error);}
    if(url.startsWith("https://raw.githubusercontent.com/WolfeusMishra/are-you-a-robot/main/"))return null;
    return new WebResourceResponse("text/plain","UTF-8",new ByteArrayInputStream(new byte[0]));
   }
   @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){
    if(r.getUrl().toString().startsWith("https://github.com/WolfeusMishra/are-you-a-robot/")){
     try{startActivity(new Intent(Intent.ACTION_VIEW,r.getUrl()));}catch(android.content.ActivityNotFoundException ignored){}
    }
    return true;
   }
  });
  setContentView(view);view.loadUrl(HOME);
 }
}
