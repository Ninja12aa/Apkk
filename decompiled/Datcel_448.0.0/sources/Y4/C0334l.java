package Y4;

import I.RunnableC0054c;
import com.google.android.gms.internal.p002firebaseauthapi.zze;
import x3.C1439a;

/* renamed from: Y4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0334l {

    /* renamed from: f, reason: collision with root package name */
    public static final C1439a f7992f = new C1439a("TokenRefresher", "FirebaseAuth:");

    /* renamed from: a, reason: collision with root package name */
    public volatile long f7993a;

    /* renamed from: b, reason: collision with root package name */
    public volatile long f7994b;

    /* renamed from: c, reason: collision with root package name */
    public long f7995c;

    /* renamed from: d, reason: collision with root package name */
    public zze f7996d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC0054c f7997e;

    public final void a() {
        f7992f.e("Scheduling refresh for " + (this.f7993a - this.f7995c), new Object[0]);
        this.f7996d.removeCallbacks(this.f7997e);
        this.f7994b = Math.max((this.f7993a - System.currentTimeMillis()) - this.f7995c, 0L) / 1000;
        this.f7996d.postDelayed(this.f7997e, this.f7994b * 1000);
    }
}
