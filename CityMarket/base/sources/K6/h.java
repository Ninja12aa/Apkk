package K6;

import W5.C1246k;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends P6.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f4205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f4206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1246k f4207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IntegrityTokenRequest f4208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f4209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, C1246k c1246k, byte[] bArr, Long l9, Parcelable parcelable, C1246k c1246k2, IntegrityTokenRequest integrityTokenRequest) {
        super(c1246k);
        this.f4209f = kVar;
        this.f4205b = bArr;
        this.f4206c = l9;
        this.f4207d = c1246k2;
        this.f4208e = integrityTokenRequest;
    }

    @Override // P6.v
    public final void a(Exception exc) {
        if (exc instanceof P6.g) {
            super.a(new C0879a(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // P6.v
    public final void b() {
        C1246k c1246k = this.f4207d;
        k kVar = this.f4209f;
        try {
            kVar.f4216d.f5939n.w3(k.a(kVar, this.f4205b, this.f4206c), new j(kVar, c1246k));
        } catch (RemoteException e10) {
            P6.u uVar = kVar.f4213a;
            Object[] objArr = {this.f4208e};
            uVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", P6.u.b(uVar.f5949a, "requestIntegrityToken(%s)", objArr), e10);
            }
            c1246k.c(new C0879a(-100, e10));
        }
    }
}
