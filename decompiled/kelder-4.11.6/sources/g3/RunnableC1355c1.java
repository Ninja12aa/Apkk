package g3;

import java.util.Objects;

/* renamed from: g3.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1355c1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1352b1 f9502S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1352b1 f9503T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f9504U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ boolean f9505V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ C1361e1 f9506W;

    public RunnableC1355c1(C1361e1 c1361e1, C1352b1 c1352b1, C1352b1 c1352b12, long j, boolean z2) {
        this.f9502S = c1352b1;
        this.f9503T = c1352b12;
        this.f9504U = j;
        this.f9505V = z2;
        Objects.requireNonNull(c1361e1);
        this.f9506W = c1361e1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9506W.I(this.f9502S, this.f9503T, this.f9504U, this.f9505V, null);
    }
}
