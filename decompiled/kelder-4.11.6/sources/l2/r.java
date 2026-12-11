package l2;

/* loaded from: classes.dex */
public final class r extends AbstractC1518D {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10675a;

    public r(Integer num) {
        this.f10675a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1518D)) {
            return false;
        }
        Integer num = this.f10675a;
        r rVar = (r) ((AbstractC1518D) obj);
        return num == null ? rVar.f10675a == null : num.equals(rVar.f10675a);
    }

    public final int hashCode() {
        Integer num = this.f10675a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f10675a + "}";
    }
}
