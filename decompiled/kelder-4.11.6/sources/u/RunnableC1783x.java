package u;

/* renamed from: u.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1783x implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final G.k f12147S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f12148T = false;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1784y f12149U;

    public RunnableC1783x(C1784y c1784y, G.k kVar) {
        this.f12149U = c1784y;
        this.f12147S = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12147S.execute(new com.facebook.appevents.b(14, this));
    }
}
