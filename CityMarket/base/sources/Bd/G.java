package Bd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class G implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f641a;

    public G(I i10) {
        this.f641a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.c fqName = (p174kotlin.reflect.jvm.internal.impl.name.c) obj;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        I i10 = this.f641a;
        return i10.f646f.a(i10, fqName, i10.f643c);
    }
}
