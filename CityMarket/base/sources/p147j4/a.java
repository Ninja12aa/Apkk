package p147j4;

import java.util.Arrays;

/* JADX INFO: compiled from: FilterByCampaignId.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends C2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f30532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30533b;

    public a(String... strArr) {
        this.f30532a = strArr;
        StringBuilder sb2 = new StringBuilder("campaign_id IN (?");
        for (int i10 = 1; i10 < strArr.length; i10++) {
            sb2.append(", ?");
        }
        sb2.append(")");
        this.f30533b = sb2.toString();
    }

    @Override // C2.a, C2.d
    public final String c() {
        return this.f30533b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f30532a, ((a) obj).f30532a);
    }

    @Override // C2.a, C2.d
    public final String[] f() {
        return this.f30532a;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f30532a);
    }
}
