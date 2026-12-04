package com.railplus.hsn;
import android.app.Activity; import android.os.Bundle; import android.webkit.*; import android.content.Intent; import android.net.Uri;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b){ super.onCreate(b); web=new WebView(this); web.setFitsSystemWindows(true); setContentView(web); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false); web.setWebViewClient(new WebViewClient(){
 @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ Uri u=r.getUrl(); if("https".equals(u.getScheme()) && "appassets.androidplatform.net".equals(u.getHost())) return false; if("https".equals(u.getScheme())) {try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception ignored){}} return true; }
 @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){ Uri u=r.getUrl(); if("https".equals(u.getScheme()) && "appassets.androidplatform.net".equals(u.getHost()) && "/index.html".equals(u.getPath())){try{return new WebResourceResponse("text/html","UTF-8",getAssets().open("index.html"));}catch(Exception ignored){}} return super.shouldInterceptRequest(v,r); }
 }); web.loadUrl("https://appassets.androidplatform.net/index.html"); }
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
