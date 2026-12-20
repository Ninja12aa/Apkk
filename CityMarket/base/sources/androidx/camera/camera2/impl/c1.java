package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: UseCaseCameraState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraState", f = "UseCaseCameraState.kt", l = {400}, m = "submitLatest", v = 1)
public final class c1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b1 f12116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12117d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(b1 b1Var, p045cd.b<? super c1> bVar) {
        super(bVar);
        this.f12116c = b1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12115b = obj;
        this.f12117d |= Integer.MIN_VALUE;
        return this.f12116c.a(this);
    }
}
