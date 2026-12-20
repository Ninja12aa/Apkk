package Jd;

import java.util.Collection;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0873z extends C2986p implements Function1<p174kotlin.reflect.jvm.internal.impl.name.f, Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g>> {
    public C0873z(Object obj) {
        super(1, obj, B.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> invoke(p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        p174kotlin.reflect.jvm.internal.impl.name.f p10 = fVar;
        Intrinsics.checkNotNullParameter(p10, "p0");
        B b10 = (B) this.receiver;
        int i10 = B.f3887v;
        return b10.N(p10);
    }
}
