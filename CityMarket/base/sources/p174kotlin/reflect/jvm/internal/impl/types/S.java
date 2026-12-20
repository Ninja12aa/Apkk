package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: loaded from: classes3.dex */
public class S implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f32714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f32715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f32716c;

    public S(p0 p0Var, List list, o0 o0Var, boolean z10, l lVar) {
        this.f32714a = p0Var;
        this.f32715b = list;
        this.f32716c = lVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g kotlinTypeRefiner = (g) obj;
        T t10 = T.f32717a;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        T.f32717a.getClass();
        T.c(this.f32714a, kotlinTypeRefiner, this.f32715b);
        return null;
    }
}
