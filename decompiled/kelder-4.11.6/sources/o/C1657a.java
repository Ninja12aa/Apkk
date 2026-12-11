package o;

import Y2.AbstractC0366a0;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1657a extends AbstractC0366a0 {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C1657a f11389b;

    /* renamed from: a, reason: collision with root package name */
    public final C1658b f11390a = new C1658b();

    public static C1657a a() {
        if (f11389b != null) {
            return f11389b;
        }
        synchronized (C1657a.class) {
            try {
                if (f11389b == null) {
                    f11389b = new C1657a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11389b;
    }
}
