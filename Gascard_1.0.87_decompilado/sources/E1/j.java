package E1;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f809a;

    public j(Runnable runnable) {
        this.f809a = runnable;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        AtomicBoolean atomicBoolean;
        Object obj2;
        Method g6;
        AtomicBoolean atomicBoolean2;
        if (!R1.a.b(this)) {
            try {
                G5.i.f("proxy", obj);
                G5.i.f("m", method);
                if (G5.i.a(method.getName(), "onBillingSetupFinished")) {
                    if (objArr != null) {
                        obj2 = AbstractC1728g.h(0, objArr);
                    } else {
                        obj2 = null;
                    }
                    Class e5 = x.e("com.android.billingclient.api.BillingResult");
                    if (e5 != null && (g6 = x.g(e5, "getResponseCode", new Class[0])) != null && G5.i.a(x.i(e5, g6, obj2, new Object[0]), 0)) {
                        r rVar = n.f817l;
                        if (!R1.a.b(n.class)) {
                            try {
                                atomicBoolean2 = n.f819n;
                            } catch (Throwable th) {
                                R1.a.a(th, n.class);
                            }
                            atomicBoolean2.set(true);
                            this.f809a.run();
                        }
                        atomicBoolean2 = null;
                        atomicBoolean2.set(true);
                        this.f809a.run();
                    }
                } else {
                    String name = method.getName();
                    G5.i.e("m.name", name);
                    if (name.endsWith("onBillingServiceDisconnected")) {
                        r rVar2 = n.f817l;
                        if (!R1.a.b(n.class)) {
                            try {
                                atomicBoolean = n.f819n;
                            } catch (Throwable th2) {
                                R1.a.a(th2, n.class);
                            }
                            atomicBoolean.set(false);
                        }
                        atomicBoolean = null;
                        atomicBoolean.set(false);
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, this);
                return null;
            }
        }
        return null;
    }
}
