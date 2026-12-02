package u1;

import n4.C1488c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1774i {
    public static final synchronized void a(C1488c c1488c) {
        synchronized (AbstractC1774i.class) {
            if (R1.a.b(AbstractC1774i.class)) {
                return;
            }
            try {
                G5.i.f("eventsToPersist", c1488c);
                C1787v a6 = AbstractC1771f.a();
                for (C1767b c1767b : c1488c.e()) {
                    C1788w b6 = c1488c.b(c1767b);
                    if (b6 != null) {
                        a6.a(c1767b, b6.b());
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                AbstractC1771f.b(a6);
            } catch (Throwable th) {
                R1.a.a(th, AbstractC1774i.class);
            }
        }
    }

    public static final synchronized void b(C1767b c1767b, C1788w c1788w) {
        synchronized (AbstractC1774i.class) {
            if (R1.a.b(AbstractC1774i.class)) {
                return;
            }
            try {
                C1787v a6 = AbstractC1771f.a();
                a6.a(c1767b, c1788w.b());
                AbstractC1771f.b(a6);
            } catch (Throwable th) {
                R1.a.a(th, AbstractC1774i.class);
            }
        }
    }
}
