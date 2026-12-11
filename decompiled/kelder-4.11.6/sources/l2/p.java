package l2;

/* loaded from: classes.dex */
public final class p extends AbstractC1516B {

    /* renamed from: a, reason: collision with root package name */
    public final s f10672a;

    public p(s sVar) {
        EnumC1515A enumC1515A = EnumC1515A.f10603S;
        this.f10672a = sVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1516B)) {
            return false;
        }
        AbstractC1516B abstractC1516B = (AbstractC1516B) obj;
        if (!this.f10672a.equals(((p) abstractC1516B).f10672a)) {
            return false;
        }
        Object obj2 = EnumC1515A.f10603S;
        ((p) abstractC1516B).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.f10672a.hashCode() ^ 1000003) * 1000003) ^ EnumC1515A.f10603S.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f10672a + ", productIdOrigin=" + EnumC1515A.f10603S + "}";
    }
}
