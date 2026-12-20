package K6;

import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends IntegrityTokenResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4223a;

    public q(String str, B b10) {
        this.f4223a = str;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String token() {
        return this.f4223a;
    }
}
