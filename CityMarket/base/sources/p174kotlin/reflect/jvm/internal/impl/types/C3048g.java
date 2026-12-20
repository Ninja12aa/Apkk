package p174kotlin.reflect.jvm.internal.impl.types;

import p125he.f;
import p125he.h;
import p125he.l;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3048g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeCheckerState f32798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f32799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f32800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f32801d;

    public C3048g(TypeCheckerState typeCheckerState, l lVar, f fVar, f fVar2) {
        this.f32798a = typeCheckerState;
        this.f32799b = lVar;
        this.f32800c = fVar;
        this.f32801d = fVar2;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C3050h c3050h = C3050h.f32803a;
        h hVarU = this.f32799b.U(this.f32800c);
        c3050h.getClass();
        return Boolean.valueOf(C3050h.h(this.f32798a, hVarU, this.f32801d));
    }
}
