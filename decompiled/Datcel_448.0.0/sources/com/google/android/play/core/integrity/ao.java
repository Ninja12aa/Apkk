package com.google.android.play.core.integrity;

/* loaded from: classes.dex */
final class ao extends IntegrityTokenRequest {

    /* renamed from: a, reason: collision with root package name */
    private final String f10650a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f10651b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f10652c = null;

    public /* synthetic */ ao(String str, Long l, Object obj, an anVar) {
        this.f10650a = str;
        this.f10651b = l;
    }

    private static boolean a() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f10651b;
    }

    public final boolean equals(Object obj) {
        boolean z8;
        Long l;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (this.f10650a.equals(integrityTokenRequest.nonce()) && ((l = this.f10651b) != null ? l.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() == null)) {
                z8 = true;
                if ((obj instanceof ao) || !a()) {
                    return z8;
                }
                ao aoVar = (ao) obj;
                if (!z8) {
                    return false;
                }
                Object obj2 = aoVar.f10652c;
                return true;
            }
        }
        z8 = false;
        if (obj instanceof ao) {
        }
        return z8;
    }

    public final int hashCode() {
        int hashCode = this.f10650a.hashCode() ^ 1000003;
        Long l = this.f10651b;
        int hashCode2 = (hashCode * 1000003) ^ (l == null ? 0 : l.hashCode());
        return a() ? hashCode2 * 1000003 : hashCode2;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f10650a;
    }

    public final String toString() {
        String str = "IntegrityTokenRequest{nonce=" + this.f10650a + ", cloudProjectNumber=" + this.f10651b;
        if (a()) {
            str = str.concat(", network=null");
        }
        return str.concat("}");
    }
}
