package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import p125he.f;
import p125he.l;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3046f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f32792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypeCheckerState f32793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f32794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f32795d;

    public C3046f(Collection collection, TypeCheckerState typeCheckerState, l lVar, f fVar) {
        this.f32792a = collection;
        this.f32793b = typeCheckerState;
        this.f32794c = lVar;
        this.f32795d = fVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TypeCheckerState.a runForkingPoint = (TypeCheckerState.a) obj;
        C3050h c3050h = C3050h.f32803a;
        Intrinsics.checkNotNullParameter(runForkingPoint, "$this$runForkingPoint");
        for (f fVar : this.f32792a) {
            runForkingPoint.a(new C3048g(this.f32793b, this.f32794c, fVar, this.f32795d));
        }
        return Unit.f31176a;
    }
}
