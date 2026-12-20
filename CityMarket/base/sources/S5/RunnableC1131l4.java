package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1131l4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f7428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R4 f7429e;

    public RunnableC1131l4(R4 r10, String str, String str2, Object obj, long j10) {
        this.f7425a = str;
        this.f7426b = str2;
        this.f7427c = obj;
        this.f7428d = j10;
        Objects.requireNonNull(r10);
        this.f7429e = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f7427c;
        this.f7429e.v(this.f7425a, this.f7428d, obj, this.f7426b);
    }
}
