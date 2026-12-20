package p046ce;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;

/* JADX INFO: loaded from: classes3.dex */
public class G implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f16726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f16727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f16728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnnotatedCallableKind f16729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f16731f;

    public G(J j10, M m10, p pVar, AnnotatedCallableKind annotatedCallableKind, int i10, k kVar) {
        this.f16726a = j10;
        this.f16727b = m10;
        this.f16728c = pVar;
        this.f16729d = annotatedCallableKind;
        this.f16730e = i10;
        this.f16731f = kVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CollectionsKt.i0(this.f16726a.f16738a.f16823a.f16806e.f(this.f16727b, this.f16728c, this.f16729d, this.f16730e, this.f16731f));
    }
}
