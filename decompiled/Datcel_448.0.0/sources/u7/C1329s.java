package u7;

import android.webkit.JavascriptInterface;

/* renamed from: u7.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1329s {

    /* renamed from: a, reason: collision with root package name */
    public final String f16702a;

    /* renamed from: b, reason: collision with root package name */
    public final C1326p f16703b;

    public C1329s(String str, C1326p c1326p) {
        this.f16702a = str;
        this.f16703b = c1326p;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        C1326p c1326p = this.f16703b;
        c1326p.f16692a.v(new s2.d(5, this, str));
    }
}
