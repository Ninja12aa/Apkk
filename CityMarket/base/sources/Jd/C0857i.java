package Jd;

import java.util.ArrayList;
import p174kotlin.Pair;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: Jd.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0857i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0858j f3987a;

    public C0857i(C0858j c0858j) {
        this.f3987a = c0858j;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0858j c0858j = this.f3987a;
        ArrayList<Md.b> arrayListE = c0858j.f3990b.e();
        ArrayList arrayList = new ArrayList();
        for (Md.b bVar : arrayListE) {
            p174kotlin.reflect.jvm.internal.impl.name.f name = bVar.getName();
            if (name == null) {
                name = p174kotlin.reflect.jvm.internal.impl.load.java.F.f31593b;
            }
            p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVarC = c0858j.c(bVar);
            Pair pair = gVarC != null ? new Pair(name, gVarC) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return p174kotlin.collections.I.n(arrayList);
    }
}
