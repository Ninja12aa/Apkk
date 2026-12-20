package W4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_ExperimentIds.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f8854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f8855b;

    /* JADX INFO: compiled from: AutoValue_ExperimentIds.java */
    public static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f8856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f8857b;
    }

    private d(byte[] bArr, List<String> list) {
        this.f8854a = bArr;
        this.f8855b = list;
    }

    @Override // W4.k
    public final byte[] a() {
        return this.f8854a;
    }

    @Override // W4.k
    public final List<String> b() {
        return this.f8855b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Arrays.equals(this.f8854a, kVar instanceof d ? ((d) kVar).f8854a : kVar.a())) {
            List<String> list = this.f8855b;
            if (list == null) {
                if (kVar.b() == null) {
                    return true;
                }
            } else if (list.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f8854a) ^ 1000003) * 1000003;
        List<String> list = this.f8855b;
        return iHashCode ^ (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f8854a) + ", encryptedBlob=" + this.f8855b + "}";
    }
}
