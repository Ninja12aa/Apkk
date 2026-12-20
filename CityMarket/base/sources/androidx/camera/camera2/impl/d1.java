package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: UseCaseCameraState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraState", f = "UseCaseCameraState.kt", l = {150}, m = "updateAsync-Tp9XwKQ", v = 1)
public final class d1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b1 f12128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(b1 b1Var, p045cd.b<? super d1> bVar) {
        super(bVar);
        this.f12128c = b1Var;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12127b = obj;
        this.f12129d |= Integer.MIN_VALUE;
        return this.f12128c.c(null, null, null, null, null, this);
    }
}
