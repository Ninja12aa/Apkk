package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.FlashControl", f = "FlashControl.kt", l = {260}, m = "stopScreenFlashCaptureTasks", v = 1)
public final class C1331o0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1335q0 f12290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12291c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1331o0(C1335q0 c1335q0, p045cd.b<? super C1331o0> bVar) {
        super(bVar);
        this.f12290b = c1335q0;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12289a = obj;
        this.f12291c |= Integer.MIN_VALUE;
        return this.f12290b.g(this);
    }
}
