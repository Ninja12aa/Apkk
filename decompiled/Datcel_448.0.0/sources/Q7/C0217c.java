package Q7;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: Q7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0217c extends l0 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5552u = AtomicReferenceFieldUpdater.newUpdater(C0217c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final C0234m f5553e;

    /* renamed from: f, reason: collision with root package name */
    public O f5554f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0221e f5555t;

    public C0217c(C0221e c0221e, C0234m c0234m) {
        this.f5555t = c0221e;
        this.f5553e = c0234m;
    }

    @Override // Q7.InterfaceC0222e0
    public final void b(Throwable th) {
        C0234m c0234m = this.f5553e;
        if (th != null) {
            c0234m.getClass();
            V7.v C8 = c0234m.C(new C0242v(th, false), null);
            if (C8 != null) {
                c0234m.e(C8);
                C0219d c0219d = (C0219d) f5552u.get(this);
                if (c0219d != null) {
                    c0219d.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0221e.f5559b;
        C0221e c0221e = this.f5555t;
        if (atomicIntegerFieldUpdater.decrementAndGet(c0221e) == 0) {
            H[] hArr = c0221e.f5560a;
            ArrayList arrayList = new ArrayList(hArr.length);
            for (H h9 : hArr) {
                arrayList.add(h9.getCompleted());
            }
            c0234m.resumeWith(arrayList);
        }
    }
}
