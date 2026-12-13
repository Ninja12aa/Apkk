package B2;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class k implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f335a;

    public k(Runnable runnable) {
        this.f335a = runnable;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method m, Object[] objArr) {
        AtomicBoolean atomicBoolean;
        Method n2;
        AtomicBoolean atomicBoolean2;
        if (!O2.a.b(this)) {
            try {
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(m, "m");
                if (kotlin.jvm.internal.k.a(m.getName(), "onBillingSetupFinished")) {
                    Object F5 = objArr != null ? y7.f.F(0, objArr) : null;
                    Class j9 = x.j("com.android.billingclient.api.BillingResult");
                    if (j9 != null && (n2 = x.n(j9, "getResponseCode", new Class[0])) != null && kotlin.jvm.internal.k.a(x.p(j9, n2, F5, new Object[0]), 0)) {
                        s sVar = o.l;
                        if (!O2.a.b(o.class)) {
                            try {
                                atomicBoolean2 = o.f343n;
                            } catch (Throwable th) {
                                O2.a.a(th, o.class);
                            }
                            atomicBoolean2.set(true);
                            this.f335a.run();
                        }
                        atomicBoolean2 = null;
                        atomicBoolean2.set(true);
                        this.f335a.run();
                    }
                } else {
                    String name = m.getName();
                    kotlin.jvm.internal.k.e(name, "m.name");
                    if (name.endsWith("onBillingServiceDisconnected")) {
                        s sVar2 = o.l;
                        if (!O2.a.b(o.class)) {
                            try {
                                atomicBoolean = o.f343n;
                            } catch (Throwable th2) {
                                O2.a.a(th2, o.class);
                            }
                            atomicBoolean.set(false);
                        }
                        atomicBoolean = null;
                        atomicBoolean.set(false);
                    }
                }
            } catch (Throwable th3) {
                O2.a.a(th3, this);
                return null;
            }
        }
        return null;
    }
}
