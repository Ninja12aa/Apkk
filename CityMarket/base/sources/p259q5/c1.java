package p259q5;

import H5.p;
import android.os.Bundle;
import android.os.Looper;
import java.util.Collections;
import java.util.Map;
import p080f0.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f35077a = Collections.synchronizedMap(new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35078b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f35079c;

    public final void a(String str, R0 r10) {
        Map map = this.f35077a;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException(Dc.a.m(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
        }
        map.put(str, r10);
        if (this.f35078b > 0) {
            new p(Looper.getMainLooper()).post(new b1(this, r10, str));
        }
    }

    public final void b(Bundle bundle) {
        this.f35078b = 1;
        this.f35079c = bundle;
        for (Map.Entry entry : this.f35077a.entrySet()) {
            ((C3197i) entry.getValue()).e(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f35077a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((C3197i) entry.getValue()).g(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }
}
