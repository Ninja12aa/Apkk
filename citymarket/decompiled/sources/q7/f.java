package q7;

import aa.k;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import o9.w;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
final class f implements m7.e {

    /* renamed from: a, reason: collision with root package name */
    private final WebView f33004a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f33005b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f33006c;

    public f(WebView webView) {
        k.f(webView, "webView");
        this.f33004a = webView;
        this.f33005b = new Handler(Looper.getMainLooper());
        this.f33006c = new LinkedHashSet();
    }

    private final void k(final WebView webView, final String str, Object... objArr) {
        String obj;
        final ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj2 : objArr) {
            if (obj2 instanceof String) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('\'');
                sb2.append(obj2);
                sb2.append('\'');
                obj = sb2.toString();
            } else {
                obj = obj2.toString();
            }
            arrayList.add(obj);
        }
        this.f33005b.post(new Runnable() { // from class: q7.e
            @Override // java.lang.Runnable
            public final void run() {
                f.l(webView, str, arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(WebView webView, String str, List list) {
        String H;
        k.f(webView, "$this_invoke");
        k.f(str, "$function");
        k.f(list, "$stringArgs");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("javascript:");
        sb2.append(str);
        sb2.append(PolyshapeWriter.KEY_ARG_START);
        H = w.H(list, ",", null, null, 0, null, null, 62, null);
        sb2.append(H);
        sb2.append(PolyshapeWriter.KEY_ARG_END);
        webView.loadUrl(sb2.toString());
    }

    @Override // m7.e
    public boolean a(n7.c cVar) {
        k.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return this.f33006c.add(cVar);
    }

    @Override // m7.e
    public void b() {
        k(this.f33004a, "pauseVideo", new Object[0]);
    }

    @Override // m7.e
    public void c() {
        k(this.f33004a, "toggleFullscreen", new Object[0]);
    }

    @Override // m7.e
    public void d(String str, float f10) {
        k.f(str, "videoId");
        k(this.f33004a, "cueVideo", str, Float.valueOf(f10));
    }

    @Override // m7.e
    public void e(float f10) {
        k(this.f33004a, "seekTo", Float.valueOf(f10));
    }

    @Override // m7.e
    public void f() {
        k(this.f33004a, "playVideo", new Object[0]);
    }

    @Override // m7.e
    public void g(String str, float f10) {
        k.f(str, "videoId");
        k(this.f33004a, "loadVideo", str, Float.valueOf(f10));
    }

    @Override // m7.e
    public boolean h(n7.c cVar) {
        k.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return this.f33006c.remove(cVar);
    }

    public final Set j() {
        return this.f33006c;
    }

    public final void m() {
        this.f33006c.clear();
        this.f33005b.removeCallbacksAndMessages(null);
    }
}
