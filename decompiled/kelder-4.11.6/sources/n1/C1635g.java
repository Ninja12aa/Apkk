package n1;

import X2.AbstractC0317s;
import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.v;
import o1.InterfaceC1660a;

/* renamed from: n1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1635g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1635g f11296a = new C1635g();

    /* renamed from: b, reason: collision with root package name */
    public static final F4.l f11297b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1629a f11298c;

    static {
        v.a(InterfaceC1636h.class).b();
        f11297b = AbstractC0317s.b(C1634f.f11295S);
        f11298c = C1629a.f11277a;
    }

    public static C1630b a(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        InterfaceC1660a interfaceC1660a = (InterfaceC1660a) f11297b.getValue();
        if (interfaceC1660a == null) {
            q1.k kVar = q1.k.f11539c;
            if (q1.k.f11539c == null) {
                ReentrantLock reentrantLock = q1.k.f11540d;
                reentrantLock.lock();
                try {
                    if (q1.k.f11539c == null) {
                        q1.i iVar = null;
                        try {
                            k1.h b2 = q1.g.b();
                            if (b2 != null) {
                                k1.h other = k1.h.f10473X;
                                kotlin.jvm.internal.l.f(other, "other");
                                Object value = b2.f10478W.getValue();
                                kotlin.jvm.internal.l.e(value, "<get-bigInteger>(...)");
                                Object value2 = other.f10478W.getValue();
                                kotlin.jvm.internal.l.e(value2, "<get-bigInteger>(...)");
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    q1.i iVar2 = new q1.i(context);
                                    if (iVar2.e()) {
                                        iVar = iVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        q1.k.f11539c = new q1.k(iVar);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            interfaceC1660a = q1.k.f11539c;
            kotlin.jvm.internal.l.c(interfaceC1660a);
        }
        int i5 = C1641m.f11308b;
        C1630b c1630b = new C1630b(interfaceC1660a);
        f11298c.getClass();
        return c1630b;
    }
}
