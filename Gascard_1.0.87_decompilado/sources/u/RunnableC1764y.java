package u;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1764y implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final Executor f13412H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f13413L = false;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C1765z f13414M;

    public RunnableC1764y(C1765z c1765z, J.i iVar) {
        this.f13414M = c1765z;
        this.f13412H = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13412H.execute(new androidx.lifecycle.G(27, this));
    }
}
