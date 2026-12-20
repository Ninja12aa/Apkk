package O7;

import W5.C1246k;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f5527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1246k<h> f5528b;

    public f(k kVar, C1246k<h> c1246k) {
        this.f5527a = kVar;
        this.f5528b = c1246k;
    }

    @Override // O7.j
    public final boolean a(Exception exc) {
        this.f5528b.c(exc);
        return true;
    }

    @Override // O7.j
    public final boolean b(com.google.firebase.installations.local.b bVar) {
        String str;
        if (!bVar.h() || this.f5527a.b(bVar)) {
            return false;
        }
        a.b bVar2 = new a.b();
        String strA = bVar.a();
        if (strA == null) {
            throw new NullPointerException("Null token");
        }
        bVar2.f5519a = strA;
        bVar2.f5520b = bVar.b();
        bVar2.f5521c = (byte) (bVar2.f5521c | 1);
        long jG = bVar.g();
        byte b10 = (byte) (bVar2.f5521c | 2);
        bVar2.f5521c = b10;
        if (b10 == 3 && (str = bVar2.f5519a) != null) {
            this.f5528b.b(new a(str, bVar2.f5520b, jG));
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        if (bVar2.f5519a == null) {
            sb2.append(" token");
        }
        if ((bVar2.f5521c & 1) == 0) {
            sb2.append(" tokenExpirationTimestamp");
        }
        if ((bVar2.f5521c & 2) == 0) {
            sb2.append(" tokenCreationTimestamp");
        }
        throw new IllegalStateException(p183l7.i.i(sb2, "Missing required properties:"));
    }
}
