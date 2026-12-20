package S5;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: S5.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1123k4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f7406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f7407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f7408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f7409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f7410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f7411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f7412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ R4 f7413j;

    public RunnableC1123k4(R4 r10, String str, String str2, long j10, long j11, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        this.f7404a = str;
        this.f7405b = str2;
        this.f7406c = j10;
        this.f7407d = j11;
        this.f7408e = bundle;
        this.f7409f = z10;
        this.f7410g = z11;
        this.f7411h = z12;
        this.f7412i = str3;
        Objects.requireNonNull(r10);
        this.f7413j = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7413j.t(this.f7404a, this.f7405b, this.f7406c, this.f7407d, this.f7408e, this.f7409f, this.f7410g, this.f7411h, this.f7412i);
    }
}
