package o;

import O2.AbstractC0312p7;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1490a extends AbstractC0312p7 {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C1490a f12163b;

    /* renamed from: a, reason: collision with root package name */
    public final b f12164a = new b();

    public static C1490a a() {
        if (f12163b != null) {
            return f12163b;
        }
        synchronized (C1490a.class) {
            try {
                if (f12163b == null) {
                    f12163b = new C1490a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f12163b;
    }
}
