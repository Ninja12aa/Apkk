package z3;

import java.util.HashMap;

/* renamed from: z3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1904f {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12721a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12722b = new HashMap();

    public final void a(e3.o oVar) {
        HashMap hashMap = this.f12722b;
        Object obj = hashMap.get(oVar);
        hashMap.remove(oVar);
        this.f12721a.remove(obj);
    }
}
