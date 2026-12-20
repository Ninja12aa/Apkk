package M4;

import Me.c;
import android.app.Activity;
import android.util.Log;
import android.webkit.WebView;
import java.util.UUID;

/* JADX INFO: compiled from: OpenpayBbva.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4652a;

    public a(c cVar) {
        this.f4652a = cVar;
    }

    public final String a(Activity activity) {
        c cVar = this.f4652a;
        Me.b bVar = cVar.f4711a;
        bVar.getClass();
        try {
            char[] charArray = UUID.randomUUID().toString().replace("-", "").toCharArray();
            charArray[12] = 'A';
            String strValueOf = String.valueOf(charArray);
            Log.i("OpenpaySDK", "buildedDeviceId: " + strValueOf);
            WebView webView = new WebView(activity);
            bVar.f4710d = webView;
            webView.setWebViewClient(new Me.a(bVar));
            bVar.f4710d.getSettings().setJavaScriptEnabled(true);
            bVar.f4710d.loadUrl(bVar.f4707a + "/oa/logo.htm?m=" + bVar.f4708b + "&s=" + strValueOf);
            return strValueOf == null ? cVar.f4711a.f4709c : strValueOf;
        } catch (Exception e10) {
            System.out.println(e10.getMessage());
            e10.printStackTrace();
            Me.b.a(bVar.getClass().getName(), e10.getMessage());
            bVar.f4709c = e10.getMessage();
            throw new RuntimeException(e10);
        }
    }
}
