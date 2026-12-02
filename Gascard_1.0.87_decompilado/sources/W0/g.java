package W0;

import G5.q;
import O2.I7;
import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import s5.C1682j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ g f4803a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final C1682j f4804b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f4805c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, W0.g] */
    static {
        q.a(h.class).b();
        f4804b = I7.b(f.f4802H);
        f4805c = a.f4784a;
    }

    public static b a(Context context) {
        G5.i.f("context", context);
        X0.a aVar = (X0.a) f4804b.getValue();
        if (aVar == null) {
            Z0.k kVar = Z0.k.f5316c;
            if (Z0.k.f5316c == null) {
                ReentrantLock reentrantLock = Z0.k.f5317d;
                reentrantLock.lock();
                try {
                    if (Z0.k.f5316c == null) {
                        Z0.i iVar = null;
                        try {
                            T0.k b6 = Z0.h.b();
                            if (b6 != null) {
                                T0.k kVar2 = T0.k.f4223Y;
                                G5.i.f("other", kVar2);
                                Object value = b6.f4228X.getValue();
                                G5.i.e("<get-bigInteger>(...)", value);
                                Object value2 = kVar2.f4228X.getValue();
                                G5.i.e("<get-bigInteger>(...)", value2);
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    Z0.i iVar2 = new Z0.i(context);
                                    if (iVar2.e()) {
                                        iVar = iVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        Z0.k.f5316c = new Z0.k(iVar);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            aVar = Z0.k.f5316c;
            G5.i.c(aVar);
        }
        int i6 = m.f4813b;
        b bVar = new b(aVar);
        f4805c.getClass();
        return bVar;
    }
}
