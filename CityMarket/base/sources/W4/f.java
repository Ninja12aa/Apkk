package W4;

/* JADX INFO: compiled from: AutoValue_ExternalPrivacyContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f8859a;

    /* JADX INFO: compiled from: AutoValue_ExternalPrivacyContext.java */
    public static final class b extends m.a {
    }

    private f(l lVar) {
        this.f8859a = lVar;
    }

    @Override // W4.m
    public final l a() {
        return this.f8859a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        l lVar = this.f8859a;
        l lVarA = ((m) obj).a();
        if (lVar == null) {
            return lVarA == null;
        }
        return lVar.equals(lVarA);
    }

    public final int hashCode() {
        l lVar = this.f8859a;
        return (lVar == null ? 0 : lVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f8859a + "}";
    }
}
