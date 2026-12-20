package O;

import java.util.List;

/* JADX INFO: renamed from: O.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_ImmutableEncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0956g extends N.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<N.a> f5354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<N.c> f5355d;

    public C0956g(int i10, int i11, List<N.a> list, List<N.c> list2) {
        this.f5352a = i10;
        this.f5353b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f5354c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f5355d = list2;
    }

    @Override // O.N
    public final List<N.c> a() {
        return this.f5355d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N.b)) {
            return false;
        }
        N.b bVar = (N.b) obj;
        if (this.f5352a == ((C0956g) bVar).f5352a) {
            C0956g c0956g = (C0956g) bVar;
            if (this.f5353b == c0956g.f5353b && this.f5354c.equals(c0956g.f5354c) && this.f5355d.equals(c0956g.f5355d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f5352a ^ 1000003) * 1000003) ^ this.f5353b) * 1000003) ^ this.f5354c.hashCode()) * 1000003) ^ this.f5355d.hashCode();
    }

    public final String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.f5352a + ", recommendedFileFormat=" + this.f5353b + ", audioProfiles=" + this.f5354c + ", videoProfiles=" + this.f5355d + "}";
    }
}
