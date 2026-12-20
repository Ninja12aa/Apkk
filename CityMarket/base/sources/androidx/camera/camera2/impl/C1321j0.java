package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.FlashControl", f = "FlashControl.kt", l = {171}, m = "applyScreenFlash", v = 1)
public final class C1321j0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3304t f12221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1335q0 f12223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1321j0(C1335q0 c1335q0, p045cd.b<? super C1321j0> bVar) {
        super(bVar);
        this.f12223d = c1335q0;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12222c = obj;
        this.f12224e |= Integer.MIN_VALUE;
        return this.f12223d.b(0L, this);
    }
}
