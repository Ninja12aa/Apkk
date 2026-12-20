package p046ce;

import java.util.List;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import p409zd.c;

/* JADX INFO: loaded from: classes3.dex */
public class F implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f16723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f16724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnnotatedCallableKind f16725c;

    public F(J j10, p pVar, AnnotatedCallableKind annotatedCallableKind) {
        this.f16723a = j10;
        this.f16724b = pVar;
        this.f16725c = annotatedCallableKind;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        J j10 = this.f16723a;
        M mA = j10.a(j10.f16738a.f16825c);
        List<c> listJ = mA != null ? j10.f16738a.f16823a.f16806e.j(mA, this.f16724b, this.f16725c) : null;
        return listJ == null ? EmptyList.f31207a : listJ;
    }
}
