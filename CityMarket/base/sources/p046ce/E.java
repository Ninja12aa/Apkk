package p046ce;

import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;

/* JADX INFO: loaded from: classes3.dex */
public class E implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f16720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f16722c;

    public E(J j10, boolean z10, g gVar) {
        this.f16720a = j10;
        this.f16721b = z10;
        this.f16722c = gVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listI0;
        J j10 = this.f16720a;
        M mA = j10.a(j10.f16738a.f16825c);
        if (mA != null) {
            boolean z10 = this.f16721b;
            g gVar = this.f16722c;
            C1516o c1516o = j10.f16738a;
            listI0 = z10 ? CollectionsKt.i0(c1516o.f16823a.f16806e.e(mA, gVar)) : CollectionsKt.i0(c1516o.f16823a.f16806e.b(mA, gVar));
        } else {
            listI0 = null;
        }
        return listI0 == null ? EmptyList.f31207a : listI0;
    }
}
