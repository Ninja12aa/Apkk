package p394yd;

import Bd.r;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: renamed from: yd.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3387z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f38066a;

    public C3387z(B b10) {
        this.f38066a = b10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c fqName = (c) obj;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new r(this.f38066a.f37997b, fqName);
    }
}
