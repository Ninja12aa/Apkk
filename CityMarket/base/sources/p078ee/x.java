package p078ee;

import java.util.Set;
import p174kotlin.collections.O;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: loaded from: classes3.dex */
public class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f27097a;

    public x(y yVar) {
        this.f27097a = yVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = y.f27098f;
        y yVar = this.f27097a;
        Set<f> setN = yVar.n();
        if (setN == null) {
            return null;
        }
        return O.f(O.f(yVar.m(), yVar.f27100c.e()), setN);
    }
}
