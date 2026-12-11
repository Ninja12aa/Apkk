package z3;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12757a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12758b = new HashMap();

    public final void a(e3.o oVar) {
        HashMap hashMap = this.f12758b;
        Object obj = hashMap.get(oVar);
        hashMap.remove(oVar);
        this.f12757a.remove(obj);
    }
}
