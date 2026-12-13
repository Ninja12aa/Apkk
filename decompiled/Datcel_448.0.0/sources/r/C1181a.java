package r;

import r2.AbstractC1195i;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1181a extends AbstractC1195i {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C1181a f15651b;

    /* renamed from: a, reason: collision with root package name */
    public final C1182b f15652a = new C1182b();

    public static C1181a y() {
        if (f15651b != null) {
            return f15651b;
        }
        synchronized (C1181a.class) {
            try {
                if (f15651b == null) {
                    f15651b = new C1181a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f15651b;
    }
}
