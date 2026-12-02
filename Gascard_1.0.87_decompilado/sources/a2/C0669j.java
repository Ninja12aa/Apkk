package a2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0669j extends q {

    /* renamed from: a, reason: collision with root package name */
    public final p f5440a;

    /* renamed from: b, reason: collision with root package name */
    public final C0667h f5441b;

    public C0669j(p pVar, C0667h c0667h) {
        this.f5440a = pVar;
        this.f5441b = c0667h;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof q) {
                q qVar = (q) obj;
                p pVar = this.f5440a;
                if (pVar == null) {
                    if (((C0669j) qVar).f5440a != null) {
                        return false;
                    }
                } else if (!pVar.equals(((C0669j) qVar).f5440a)) {
                    return false;
                }
                if (this.f5441b.equals(((C0669j) qVar).f5441b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        p pVar = this.f5440a;
        if (pVar == null) {
            hashCode = 0;
        } else {
            hashCode = pVar.hashCode();
        }
        return ((hashCode ^ 1000003) * 1000003) ^ this.f5441b.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f5440a + ", androidClientInfo=" + this.f5441b + "}";
    }
}
