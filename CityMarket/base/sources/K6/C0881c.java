package K6;

import W5.C1246k;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* JADX INFO: renamed from: K6.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0881c implements IntegrityManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4201a;

    public C0881c(k kVar) {
        this.f4201a = kVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<IntegrityTokenResponse> requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        k kVar = this.f4201a;
        P6.f fVar = kVar.f4216d;
        if (fVar == null) {
            return W5.m.d(new C0879a(-2, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.b(), 10);
            Long lA = integrityTokenRequest.a();
            if (integrityTokenRequest instanceof o) {
            }
            kVar.f4213a.a("requestIntegrityToken(%s)", integrityTokenRequest);
            C1246k c1246k = new C1246k();
            h hVar = new h(kVar, c1246k, bArrDecode, lA, null, c1246k, integrityTokenRequest);
            fVar.a().post(new P6.y(fVar, hVar.f5950a, c1246k, hVar));
            return c1246k.f8920a;
        } catch (IllegalArgumentException e10) {
            return W5.m.d(new C0879a(-13, e10));
        }
    }
}
