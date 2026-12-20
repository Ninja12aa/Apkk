package K6;

import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f4222b;

    public /* synthetic */ o(String str, Long l9, Object obj, n nVar) {
        this.f4221a = str;
        this.f4222b = l9;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long a() {
        return this.f4222b;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String b() {
        return this.f4221a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final boolean equals(Object obj) {
        boolean z10;
        Long l9;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (!this.f4221a.equals(integrityTokenRequest.b()) || ((l9 = this.f4222b) != null ? !l9.equals(integrityTokenRequest.a()) : integrityTokenRequest.a() != null)) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (!(obj instanceof o)) {
            return z10;
        }
        o oVar = (o) obj;
        if (!z10) {
            return false;
        }
        oVar.getClass();
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f4221a.hashCode() ^ 1000003;
        Long l9 = this.f4222b;
        return ((iHashCode * 1000003) ^ (l9 == null ? 0 : l9.hashCode())) * 1000003;
    }

    public final String toString() {
        return ("IntegrityTokenRequest{nonce=" + this.f4221a + ", cloudProjectNumber=" + this.f4222b).concat(", network=null").concat("}");
    }
}
