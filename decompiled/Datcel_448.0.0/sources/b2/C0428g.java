package b2;

import android.content.Context;
import c2.InterfaceC0519a;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.s;
import o4.AbstractC1032b;
import x7.C1499h;

/* renamed from: b2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0428g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0428g f9378a = new C0428g();

    /* renamed from: b, reason: collision with root package name */
    public static final C1499h f9379b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0422a f9380c;

    static {
        s.a(InterfaceC0429h.class).c();
        f9379b = AbstractC1032b.D(C0427f.f9377a);
        f9380c = C0422a.f9359a;
    }

    public static C0423b a(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        InterfaceC0519a interfaceC0519a = (InterfaceC0519a) f9379b.getValue();
        if (interfaceC0519a == null) {
            e2.l lVar = e2.l.f11531c;
            if (e2.l.f11531c == null) {
                ReentrantLock reentrantLock = e2.l.f11532d;
                reentrantLock.lock();
                try {
                    if (e2.l.f11531c == null) {
                        e2.j jVar = null;
                        try {
                            Y1.h b9 = e2.h.b();
                            if (b9 != null) {
                                Y1.h other = Y1.h.f7832f;
                                kotlin.jvm.internal.k.f(other, "other");
                                Object value = b9.f7837e.getValue();
                                kotlin.jvm.internal.k.e(value, "<get-bigInteger>(...)");
                                Object value2 = other.f7837e.getValue();
                                kotlin.jvm.internal.k.e(value2, "<get-bigInteger>(...)");
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    e2.j jVar2 = new e2.j(context);
                                    if (jVar2.e()) {
                                        jVar = jVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        e2.l.f11531c = new e2.l(jVar);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            interfaceC0519a = e2.l.f11531c;
            kotlin.jvm.internal.k.c(interfaceC0519a);
        }
        int i9 = C0435n.f9392b;
        C0423b c0423b = new C0423b(interfaceC0519a);
        f9380c.getClass();
        return c0423b;
    }
}
