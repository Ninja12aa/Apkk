package p046ce;

import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;

/* JADX INFO: loaded from: classes3.dex */
public class D implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f16717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f16718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnnotatedCallableKind f16719c;

    public D(J j10, p pVar, AnnotatedCallableKind annotatedCallableKind) {
        this.f16717a = j10;
        this.f16718b = pVar;
        this.f16719c = annotatedCallableKind;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        J j10 = this.f16717a;
        M mA = j10.a(j10.f16738a.f16825c);
        List listI0 = mA != null ? CollectionsKt.i0(j10.f16738a.f16823a.f16806e.h(mA, this.f16718b, this.f16719c)) : null;
        return listI0 == null ? EmptyList.f31207a : listI0;
    }
}
