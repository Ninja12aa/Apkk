package u2;

import android.os.Looper;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13536a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f13537b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f13538c;

    public l(Looper looper, Object obj, String str) {
        this.f13536a = new J.e(looper);
        v2.v.h("Listener must not be null", obj);
        this.f13537b = obj;
        v2.v.d(str);
        this.f13538c = new C1811j(str, obj);
    }

    public void a(InterfaceC1812k interfaceC1812k) {
        ((J.e) this.f13536a).execute(new K.h(this, 11, interfaceC1812k));
    }

    public l(C1863i c1863i) {
        this.f13536a = c1863i;
    }
}
