package Hd;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3032b;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2899a;

    public n(o oVar) {
        this.f2899a = oVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C3032b c3032bA;
        p174kotlin.reflect.j<Object>[] jVarArr = o.f2900h;
        Md.b bVar = this.f2899a.f2880d;
        Map mapD = null;
        if (bVar instanceof Md.e) {
            g gVar = g.f2888a;
            ArrayList arrayListE = ((Md.e) bVar).e();
            gVar.getClass();
            c3032bA = g.a(arrayListE);
        } else if (bVar instanceof Md.m) {
            g gVar2 = g.f2888a;
            List listC = C2979o.c(bVar);
            gVar2.getClass();
            c3032bA = g.a(listC);
        } else {
            c3032bA = null;
        }
        if (c3032bA != null) {
            e.f2882a.getClass();
            mapD = H.d(new Pair(e.f2884c, c3032bA));
        }
        return mapD == null ? I.f() : mapD;
    }
}
