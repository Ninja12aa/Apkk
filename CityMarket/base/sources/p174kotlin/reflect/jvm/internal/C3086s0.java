package p174kotlin.reflect.jvm.internal;

import Dd.f;
import Rd.h;
import kotlin.Triple;
import p174kotlin.Pair;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.metadata.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3086s0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3090u0.a f32899a;

    public C3086s0(C3090u0.a aVar) {
        this.f32899a = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() throws j {
        KotlinClassHeader kotlinClassHeader;
        String[] strArr;
        String[] strArr2;
        p174kotlin.reflect.j<Object>[] jVarArr = C3090u0.a.f32907g;
        C3090u0.a aVar = this.f32899a;
        aVar.getClass();
        p174kotlin.reflect.j<Object> jVar = C3090u0.a.f32907g[0];
        f fVar = (f) aVar.f32908c.invoke();
        if (fVar == null || (kotlinClassHeader = fVar.f1305b) == null || (strArr = kotlinClassHeader.f31751c) == null || (strArr2 = kotlinClassHeader.f31753e) == null) {
            return null;
        }
        Pair<Rd.f, e> pairH = h.h(strArr, strArr2);
        return new Triple(pairH.f31174a, pairH.f31175b, kotlinClassHeader.f31750b);
    }
}
