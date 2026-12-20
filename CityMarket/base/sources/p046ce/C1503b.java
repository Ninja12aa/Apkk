package p046ce;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: renamed from: ce.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1503b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1504c f16778a;

    public C1503b(AbstractC1504c abstractC1504c) {
        this.f16778a = abstractC1504c;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c fqName = (c) obj;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        AbstractC1504c abstractC1504c = this.f16778a;
        p062de.c cVarD = abstractC1504c.d(fqName);
        if (cVarD == null) {
            return null;
        }
        C1514m c1514m = abstractC1504c.f16782d;
        if (c1514m != null) {
            cVarD.K0(c1514m);
            return cVarD;
        }
        Intrinsics.l("components");
        throw null;
    }
}
