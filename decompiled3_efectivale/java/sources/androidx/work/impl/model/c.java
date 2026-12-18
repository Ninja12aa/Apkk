package androidx.work.impl.model;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f5142a;

    /* renamed from: b, reason: collision with root package name */
    public Long f5143b;

    public c(String str, boolean z6) {
        this(str, z6 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f5142a.equals(cVar.f5142a)) {
            return false;
        }
        Long l6 = this.f5143b;
        Long l7 = cVar.f5143b;
        if (l6 != null) {
            return l6.equals(l7);
        }
        if (l7 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int hashCode = this.f5142a.hashCode() * 31;
        Long l6 = this.f5143b;
        if (l6 != null) {
            i6 = l6.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public c(String str, long j6) {
        this.f5142a = str;
        this.f5143b = Long.valueOf(j6);
    }
}
