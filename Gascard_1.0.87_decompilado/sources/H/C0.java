package H;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C0 implements D0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1143a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final D0 f1144b;

    public C0(D0 d02) {
        this.f1144b = d02;
    }

    @Override // H.D0
    public final void a(G0 g02, E0 e02) {
        if (!this.f1143a.get()) {
            this.f1144b.a(g02, e02);
        }
    }

    public final void b() {
        this.f1143a.set(true);
    }
}
