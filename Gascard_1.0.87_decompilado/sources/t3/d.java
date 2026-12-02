package t3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import u2.InterfaceC1804c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements InterfaceC1804c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f13046a = new AtomicReference();

    @Override // u2.InterfaceC1804c
    public final void a(boolean z3) {
        synchronized (f.f13049k) {
            try {
                Iterator it = new ArrayList(f.f13050l.values()).iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    if (fVar.f13055e.get()) {
                        fVar.j(z3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
