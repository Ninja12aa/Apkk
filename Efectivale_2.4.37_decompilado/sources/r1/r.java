package r1;

import com.google.android.gms.signin.internal.zak;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class r implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zak f14506b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ s f14507e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(s sVar, zak zakVar) {
        this.f14507e = sVar;
        this.f14506b = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.F0(this.f14507e, this.f14506b);
    }
}
