package g3;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes.dex */
public final class L0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ String f9196S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f9197T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f9198U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ long f9199V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Bundle f9200W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ boolean f9201X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ boolean f9202Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ boolean f9203Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ T0 f9204a0;

    public L0(T0 t02, String str, String str2, long j, long j6, Bundle bundle, boolean z2, boolean z6, boolean z7) {
        this.f9196S = str;
        this.f9197T = str2;
        this.f9198U = j;
        this.f9199V = j6;
        this.f9200W = bundle;
        this.f9201X = z2;
        this.f9202Y = z6;
        this.f9203Z = z7;
        Objects.requireNonNull(t02);
        this.f9204a0 = t02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9204a0.L(this.f9196S, this.f9197T, this.f9198U, this.f9199V, this.f9200W, this.f9201X, this.f9202Y, this.f9203Z);
    }
}
