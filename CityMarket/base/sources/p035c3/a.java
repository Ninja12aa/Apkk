package p035c3;

import java.util.Arrays;
import java.util.List;
import p051d3.b;
import p051d3.c;

/* JADX INFO: compiled from: FilterByShardIds.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends C2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f16452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16453b;

    public a(List<p019b3.a> list) {
        b.b(list, "ShardModels must not be null!");
        String[] strArr = new String[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            strArr[i10] = list.get(i10).f16219a;
        }
        this.f16452a = strArr;
        this.f16453b = c.a("shard_id", strArr);
    }

    @Override // C2.a, C2.d
    public final String c() {
        return this.f16453b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!Arrays.equals(this.f16452a, aVar.f16452a)) {
            return false;
        }
        String str = aVar.f16453b;
        String str2 = this.f16453b;
        if (str2 != null) {
            return str2.equals(str);
        }
        return str == null;
    }

    @Override // C2.a, C2.d
    public final String[] f() {
        return this.f16452a;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.f16452a) * 31;
        String str = this.f16453b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
