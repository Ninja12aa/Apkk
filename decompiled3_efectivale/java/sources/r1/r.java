package r1;

import com.google.android.gms.signin.internal.zak;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class r implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zak f14503b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ s f14504e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(s sVar, zak zakVar) {
        this.f14504e = sVar;
        this.f14503b = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.F0(this.f14504e, this.f14503b);
    }
}
