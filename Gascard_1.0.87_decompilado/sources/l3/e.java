package l3;

import B0.AbstractC0050m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import f3.C0955g;
import f5.C0984g;
import i3.EnumC1053c;
import io.sentry.android.replay.z;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import q3.EnumC1613v0;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11503a;

    /* renamed from: b, reason: collision with root package name */
    public final Serializable f11504b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11505c;

    public e() {
        this.f11504b = new AtomicInteger(0);
        this.f11505c = new AtomicBoolean(false);
        this.f11503a = new C0984g(2);
    }

    public b3.o a(final Executor executor, Callable callable, final Q3.c cVar) {
        boolean z3;
        if (((AtomicInteger) this.f11504b).get() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        v2.v.j(z3);
        if (((b3.o) cVar.f3867L).f()) {
            b3.o oVar = new b3.o();
            oVar.q();
            return oVar;
        }
        final Q3.c cVar2 = new Q3.c(24);
        final b3.j jVar = new b3.j((Q3.c) cVar2.f3867L);
        ((C0984g) this.f11503a).c(new z(this, cVar, cVar2, callable, jVar), new Executor() { // from class: o4.o
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e5) {
                    if (((b3.o) cVar.f3867L).f()) {
                        cVar2.m();
                    } else {
                        jVar.a(e5);
                    }
                    throw e5;
                }
            }
        });
        return jVar.f6233a;
    }

    public EnumC1053c b() {
        return EnumC1053c.ALGORITHM_NOT_FIPS;
    }

    public abstract String c();

    public Object d(AbstractC0873a abstractC0873a, Class cls) {
        C0955g c0955g = (C0955g) ((Map) this.f11505c).get(cls);
        if (c0955g != null) {
            return c0955g.a(abstractC0873a);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract AbstractC0050m e();

    public abstract EnumC1613v0 f();

    public abstract AbstractC0873a g(AbstractC0880h abstractC0880h);

    public abstract List h(C1853a c1853a);

    public abstract void i(AbstractC0873a abstractC0873a);

    public e(Class cls, C0955g... c0955gArr) {
        this.f11503a = cls;
        HashMap hashMap = new HashMap();
        for (C0955g c0955g : c0955gArr) {
            Class cls2 = c0955g.f7425a;
            if (!hashMap.containsKey(cls2)) {
                hashMap.put(cls2, c0955g);
            } else {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
            }
        }
        if (c0955gArr.length > 0) {
            this.f11504b = c0955gArr[0].f7425a;
        } else {
            this.f11504b = Void.class;
        }
        this.f11505c = Collections.unmodifiableMap(hashMap);
    }
}
