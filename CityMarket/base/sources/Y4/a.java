package Y4;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterable<X4.i> f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9883b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    public static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f9884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f9885b;
    }

    private a(Iterable<X4.i> iterable, byte[] bArr) {
        this.f9882a = iterable;
        this.f9883b = bArr;
    }

    @Override // Y4.e
    public final Iterable<X4.i> a() {
        return this.f9882a;
    }

    @Override // Y4.e
    public final byte[] b() {
        return this.f9883b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f9882a.equals(eVar.a())) {
            if (Arrays.equals(this.f9883b, eVar instanceof a ? ((a) eVar).f9883b : eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f9882a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9883b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f9882a + ", extras=" + Arrays.toString(this.f9883b) + "}";
    }
}
