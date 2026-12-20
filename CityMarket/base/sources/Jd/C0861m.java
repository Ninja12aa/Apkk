package Jd;

import java.util.ArrayList;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: Jd.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0861m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0862n f3999a;

    public C0861m(C0862n c0862n) {
        this.f3999a = c0862n;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0862n c0862n = this.f3999a;
        ArrayList<Md.x> typeParameters = c0862n.f4002j.getTypeParameters();
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(typeParameters, 10));
        for (Md.x xVar : typeParameters) {
            p394yd.Y yA = c0862n.f4004l.f3237b.a(xVar);
            if (yA == null) {
                throw new AssertionError("Parameter " + xVar + " surely belongs to class " + c0862n.f4002j + ", so it must be resolved");
            }
            arrayList.add(yA);
        }
        return arrayList;
    }
}
