package H;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0092o0 {

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f1359b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f1358a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public int f1360c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1361d = false;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f1362e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f1363f = new CopyOnWriteArraySet();

    public C0092o0(Object obj) {
        this.f1359b = new AtomicReference(obj);
    }

    public final void a(Executor executor, InterfaceC0096q0 interfaceC0096q0) {
        I0 i02;
        synchronized (this.f1358a) {
            I0 i03 = (I0) this.f1362e.remove((A2.f) interfaceC0096q0);
            if (i03 != null) {
                i03.f1177M.set(false);
                this.f1363f.remove(i03);
            }
            i02 = new I0(this.f1359b, executor, (A2.f) interfaceC0096q0);
            this.f1362e.put(interfaceC0096q0, i02);
            this.f1363f.add(i02);
        }
        i02.a(0);
    }
}
