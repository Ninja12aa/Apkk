package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.FlashControl", f = "FlashControl.kt", l = {284}, m = "awaitFlashModeUpdate", v = 1)
public final class C1327m0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1335q0 f12268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1327m0(C1335q0 c1335q0, p045cd.b<? super C1327m0> bVar) {
        super(bVar);
        this.f12268c = c1335q0;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12267b = obj;
        this.f12269d |= Integer.MIN_VALUE;
        return this.f12268c.d(this);
    }
}
