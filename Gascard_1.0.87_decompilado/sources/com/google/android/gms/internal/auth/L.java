package com.google.android.gms.internal.auth;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class L extends A {
    private static final Map zzb = new ConcurrentHashMap();
    protected n0 zzc;
    private int zzd;

    public L() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = n0.f6648e;
    }

    public static L a(Class cls) {
        Map map = zzb;
        L l4 = (L) map.get(cls);
        if (l4 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                l4 = (L) map.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (l4 == null) {
            L l6 = (L) ((L) w0.c(cls)).h(6);
            if (l6 != null) {
                map.put(cls, l6);
                return l6;
            }
            throw new IllegalStateException();
        }
        return l4;
    }

    public static Object c(Method method, L l4, Object... objArr) {
        try {
            return method.invoke(l4, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(z0 z0Var) {
        z0Var.d();
        zzb.put(z0.class, z0Var);
    }

    public final L b() {
        return (L) h(4);
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C0799h0.f6619c.a(getClass()).a(this, (L) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public abstract Object h(int i6);

    public final int hashCode() {
        if (!g()) {
            int i6 = this.zza;
            if (i6 == 0) {
                int b6 = C0799h0.f6619c.a(getClass()).b(this);
                this.zza = b6;
                return b6;
            }
            return i6;
        }
        return C0799h0.f6619c.a(getClass()).b(this);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC0789c0.f6590a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC0789c0.c(this, sb, 0);
        return sb.toString();
    }
}
