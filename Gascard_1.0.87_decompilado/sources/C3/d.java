package C3;

import A3.f;
import A3.g;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements B3.a {

    /* renamed from: Y, reason: collision with root package name */
    public static final b f702Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final b f703Z;

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f705H;

    /* renamed from: L, reason: collision with root package name */
    public final HashMap f706L;

    /* renamed from: M, reason: collision with root package name */
    public final a f707M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f708Q;

    /* renamed from: X, reason: collision with root package name */
    public static final a f701X = new a(0);

    /* renamed from: a0, reason: collision with root package name */
    public static final c f704a0 = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [C3.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [C3.b] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, C3.c] */
    static {
        final int i6 = 0;
        f702Y = new f() { // from class: C3.b
            @Override // A3.a
            public final void a(Object obj, Object obj2) {
                switch (i6) {
                    case 0:
                        ((g) obj2).b((String) obj);
                        return;
                    default:
                        ((g) obj2).c(((Boolean) obj).booleanValue());
                        return;
                }
            }
        };
        final int i7 = 1;
        f703Z = new f() { // from class: C3.b
            @Override // A3.a
            public final void a(Object obj, Object obj2) {
                switch (i7) {
                    case 0:
                        ((g) obj2).b((String) obj);
                        return;
                    default:
                        ((g) obj2).c(((Boolean) obj).booleanValue());
                        return;
                }
            }
        };
    }

    public d() {
        HashMap hashMap = new HashMap();
        this.f705H = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f706L = hashMap2;
        this.f707M = f701X;
        this.f708Q = false;
        hashMap2.put(String.class, f702Y);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, f703Z);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, f704a0);
        hashMap.remove(Date.class);
    }

    @Override // B3.a
    public final B3.a b(Class cls, A3.d dVar) {
        this.f705H.put(cls, dVar);
        this.f706L.remove(cls);
        return this;
    }
}
