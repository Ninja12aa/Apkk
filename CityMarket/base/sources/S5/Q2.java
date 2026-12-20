package S5;

import java.util.Map;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P2 f7039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f7041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f7042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f7044f;

    public /* synthetic */ Q2(String str, P2 p10, int i10, Throwable th, byte[] bArr, Map map, byte[] bArr2) {
        C3247p.h(p10);
        this.f7039a = p10;
        this.f7040b = i10;
        this.f7041c = th;
        this.f7042d = bArr;
        this.f7043e = str;
        this.f7044f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7039a.a(this.f7043e, this.f7040b, this.f7041c, this.f7042d, this.f7044f);
    }
}
