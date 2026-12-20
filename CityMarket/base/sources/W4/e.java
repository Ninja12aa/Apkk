package W4;

/* JADX INFO: compiled from: AutoValue_ExternalPRequestContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f8858a;

    /* JADX INFO: compiled from: AutoValue_ExternalPRequestContext.java */
    public static final class b extends l.a {
    }

    private e(Integer num) {
        this.f8858a = num;
    }

    @Override // W4.l
    public final Integer a() {
        return this.f8858a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        Integer num = this.f8858a;
        Integer numA = ((l) obj).a();
        if (num == null) {
            return numA == null;
        }
        return num.equals(numA);
    }

    public final int hashCode() {
        Integer num = this.f8858a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f8858a + "}";
    }
}
