package Me;

import android.util.Log;
import android.webkit.WebView;

/* JADX INFO: compiled from: DeviceCollectorDefaultImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebView f4710d;

    public b(String str, String str2) {
        this.f4707a = str;
        this.f4708b = str2;
    }

    public static void a(String str, String str2) {
        if (str2.length() <= 4000) {
            Log.e(str, str2);
        } else {
            Log.e(str, str2.substring(0, 4000));
            a(str, str2.substring(4000));
        }
    }
}
