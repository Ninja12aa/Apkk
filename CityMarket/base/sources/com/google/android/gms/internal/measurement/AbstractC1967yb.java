package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.google.common.base.C2364a;
import java.util.logging.Level;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.yb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1967yb implements Ub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1833qc f18497b;

    public AbstractC1967yb(String str, String str2, InterfaceC1833qc interfaceC1833qc) {
        this.f18496a = str2;
        this.f18497b = interfaceC1833qc;
    }

    public Object a() {
        return null;
    }

    public abstract Object b(C1898ua c1898ua);

    public abstract Object c(String str);

    public abstract Object d(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.A
    public final Object get() {
        boolean z10;
        Object obj;
        if (Ca.f17323c == null) {
            Object obj2 = C1898ua.f18411j;
            Ca.f17323c = new Ba(null);
        }
        Context context = (Context) C1898ua.f18412k.get();
        if (context == null) {
            synchronized (Ca.f17321a) {
            }
            throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
        }
        C1898ua c1898ua = C1898ua.f18413l;
        if (c1898ua == null) {
            Context context2 = context.getApplicationContext();
            try {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(InterfaceC1881ta.class, "singletonEntryPoint");
                Context applicationContext = context2.getApplicationContext();
                if (applicationContext instanceof Application) {
                    obj = (Application) applicationContext;
                } else {
                    Context baseContext = applicationContext;
                    do {
                        if (!(baseContext instanceof ContextWrapper)) {
                            throw new IllegalStateException("Could not find an Application in the given context: ".concat(String.valueOf(applicationContext)));
                        }
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    } while (!(baseContext instanceof Application));
                    obj = (Application) baseContext;
                }
                Intrinsics.checkNotNullExpressionValue(obj, "getApplication(...)");
                if (!(obj instanceof W2)) {
                    Class<?> cls = obj.getClass();
                    new StringBuilder(String.valueOf(cls).length() + 72);
                    cls.toString();
                    throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
                }
                try {
                    Object objCast = InterfaceC1881ta.class.cast(((W2) obj).zza());
                    Intrinsics.c(objCast);
                    com.google.common.base.m mVarZza = ((InterfaceC1881ta) objCast).zza();
                    z10 = true;
                    try {
                        if (mVarZza.b()) {
                            c1898ua = (C1898ua) mVarZza.a();
                        }
                    } catch (IllegalStateException unused) {
                    }
                } catch (ClassCastException e10) {
                    throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e10);
                }
            } catch (IllegalStateException unused2) {
                z10 = false;
            }
            synchronized (C1898ua.f18411j) {
                try {
                    if (C1898ua.f18413l != null) {
                        c1898ua = C1898ua.f18413l;
                    } else {
                        com.google.common.base.m mVarZza2 = C2364a.f20516a;
                        boolean z11 = context2 instanceof InterfaceC1881ta;
                        if (z11) {
                            mVarZza2 = ((InterfaceC1881ta) context2).zza();
                        }
                        C1898ua c1898ua2 = (C1898ua) mVarZza2.c(new C1915va(context2));
                        C1898ua.f18413l = c1898ua2;
                        if (!z10 && !z11) {
                            Ka.a(Level.CONFIG, c1898ua2.a(), null, "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                        }
                        c1898ua = c1898ua2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Object objB = b(c1898ua);
        objB.getClass();
        return objB;
    }
}
