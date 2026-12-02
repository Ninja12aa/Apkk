package G5;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c implements M5.a, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public transient M5.a f1115H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f1116L;

    /* renamed from: M, reason: collision with root package name */
    public final Class f1117M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f1118Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f1119X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f1120Y;

    public c(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f1116L = obj;
        this.f1117M = cls;
        this.f1118Q = str;
        this.f1119X = str2;
        this.f1120Y = z3;
    }

    public abstract M5.a c();

    public final d d() {
        boolean z3 = this.f1120Y;
        Class cls = this.f1117M;
        if (z3) {
            q.f1132a.getClass();
            return new l(cls);
        }
        return q.a(cls);
    }
}
