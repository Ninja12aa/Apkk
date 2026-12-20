package p035c3;

import C2.a;

/* JADX INFO: compiled from: FilterByShardType.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16454a;

    public b(String str) {
        p051d3.b.b(str, "Type must not be null!");
        this.f16454a = str;
    }

    @Override // C2.a, C2.d
    public final String c() {
        return "type LIKE ?";
    }

    @Override // C2.a, C2.d
    public final String d() {
        return "ROWID ASC";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = ((b) obj).f16454a;
        String str2 = this.f16454a;
        if (str2 != null) {
            return str2.equals(str);
        }
        return str == null;
    }

    @Override // C2.a, C2.d
    public final String[] f() {
        return new String[]{this.f16454a};
    }

    public final int hashCode() {
        String str = this.f16454a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
