package g3;

import java.util.Objects;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final int f9345a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9346b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9347c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f9348d;

    public V(X x6, int i5, boolean z2, boolean z6) {
        Objects.requireNonNull(x6);
        this.f9348d = x6;
        this.f9345a = i5;
        this.f9346b = z2;
        this.f9347c = z6;
    }

    public final void a(String str) {
        this.f9348d.L(this.f9345a, this.f9346b, this.f9347c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.f9348d.L(this.f9345a, this.f9346b, this.f9347c, str, obj, null, null);
    }

    public final void c(Object obj, String str, Object obj2) {
        this.f9348d.L(this.f9345a, this.f9346b, this.f9347c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f9348d.L(this.f9345a, this.f9346b, this.f9347c, str, obj, obj2, obj3);
    }
}
