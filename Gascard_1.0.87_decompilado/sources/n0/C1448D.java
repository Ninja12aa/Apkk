package n0;

import android.view.WindowInsets;
import f0.C0929b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1448D extends AbstractC1452H {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f12042a;

    public C1448D() {
        this.f12042a = io.flutter.plugin.platform.r.b();
    }

    @Override // n0.AbstractC1452H
    public T b() {
        a();
        T c6 = T.c(null, this.f12042a.build());
        c6.f12062a.o(null);
        return c6;
    }

    @Override // n0.AbstractC1452H
    public void c(C0929b c0929b) {
        this.f12042a.setStableInsets(c0929b.c());
    }

    @Override // n0.AbstractC1452H
    public void d(C0929b c0929b) {
        this.f12042a.setSystemWindowInsets(c0929b.c());
    }

    public C1448D(T t6) {
        super(t6);
        WindowInsets.Builder b6;
        WindowInsets b7 = t6.b();
        if (b7 != null) {
            b6 = io.flutter.plugin.platform.r.c(b7);
        } else {
            b6 = io.flutter.plugin.platform.r.b();
        }
        this.f12042a = b6;
    }
}
