package X4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f9357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f9358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f9361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f9362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f9364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f9365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<byte[]> f9366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f9367l;

    /* JADX INFO: renamed from: X4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    public static final class C0127b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f9369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f9370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f9371d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f9372e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap f9373f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f9374g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f9375h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f9376i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f9377j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<byte[]> f9378k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f9379l;

        @Override // X4.i.a
        public final Map<String, String> b() {
            HashMap map = this.f9373f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        public final b c() {
            String strL = this.f9368a == null ? " transportName" : "";
            if (this.f9370c == null) {
                strL = strL.concat(" encodedPayload");
            }
            if (this.f9371d == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " eventMillis");
            }
            if (this.f9372e == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " uptimeMillis");
            }
            if (this.f9373f == null) {
                strL = androidx.camera.camera2.pipe.internal.j.l(strL, " autoMetadata");
            }
            if (strL.isEmpty()) {
                return new b(this.f9368a, this.f9369b, this.f9370c, this.f9371d.longValue(), this.f9372e.longValue(), this.f9373f, this.f9374g, this.f9375h, this.f9376i, this.f9377j, this.f9378k, this.f9379l);
            }
            throw new IllegalStateException("Missing required properties:".concat(strL));
        }
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map<String, String> map, Integer num2, String str2, byte[] bArr, byte[] bArr2, List<byte[]> list, String str3) {
        this.f9356a = str;
        this.f9357b = num;
        this.f9358c = hVar;
        this.f9359d = j10;
        this.f9360e = j11;
        this.f9361f = map;
        this.f9362g = num2;
        this.f9363h = str2;
        this.f9364i = bArr;
        this.f9365j = bArr2;
        this.f9366k = list;
        this.f9367l = str3;
    }

    @Override // X4.i
    public final Map<String, String> b() {
        return this.f9361f;
    }

    @Override // X4.i
    public final Integer c() {
        return this.f9357b;
    }

    @Override // X4.i
    public final h d() {
        return this.f9358c;
    }

    @Override // X4.i
    public final long e() {
        return this.f9359d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        List<byte[]> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f9356a.equals(iVar.m()) && ((num = this.f9357b) != null ? num.equals(iVar.c()) : iVar.c() == null) && this.f9358c.equals(iVar.d()) && this.f9359d == iVar.e() && this.f9360e == iVar.n() && this.f9361f.equals(iVar.b()) && ((num2 = this.f9362g) != null ? num2.equals(iVar.j()) : iVar.j() == null) && ((str = this.f9363h) != null ? str.equals(iVar.k()) : iVar.k() == null)) {
            boolean z10 = iVar instanceof b;
            if (Arrays.equals(this.f9364i, z10 ? ((b) iVar).f9364i : iVar.f())) {
                if (Arrays.equals(this.f9365j, z10 ? ((b) iVar).f9365j : iVar.g()) && ((list = this.f9366k) != null ? list.equals(iVar.h()) : iVar.h() == null)) {
                    String str2 = this.f9367l;
                    if (str2 == null) {
                        if (iVar.l() == null) {
                            return true;
                        }
                    } else if (str2.equals(iVar.l())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X4.i
    public final byte[] f() {
        return this.f9364i;
    }

    @Override // X4.i
    public final byte[] g() {
        return this.f9365j;
    }

    @Override // X4.i
    public final List<byte[]> h() {
        return this.f9366k;
    }

    public final int hashCode() {
        int iHashCode = (this.f9356a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f9357b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f9358c.hashCode()) * 1000003;
        long j10 = this.f9359d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f9360e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f9361f.hashCode()) * 1000003;
        Integer num2 = this.f9362g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f9363h;
        int iHashCode5 = (((((iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ Arrays.hashCode(this.f9364i)) * 1000003) ^ Arrays.hashCode(this.f9365j)) * 1000003;
        List<byte[]> list = this.f9366k;
        int iHashCode6 = (iHashCode5 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        String str2 = this.f9367l;
        return iHashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // X4.i
    public final Integer j() {
        return this.f9362g;
    }

    @Override // X4.i
    public final String k() {
        return this.f9363h;
    }

    @Override // X4.i
    public final String l() {
        return this.f9367l;
    }

    @Override // X4.i
    public final String m() {
        return this.f9356a;
    }

    @Override // X4.i
    public final long n() {
        return this.f9360e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventInternal{transportName=");
        sb2.append(this.f9356a);
        sb2.append(", code=");
        sb2.append(this.f9357b);
        sb2.append(", encodedPayload=");
        sb2.append(this.f9358c);
        sb2.append(", eventMillis=");
        sb2.append(this.f9359d);
        sb2.append(", uptimeMillis=");
        sb2.append(this.f9360e);
        sb2.append(", autoMetadata=");
        sb2.append(this.f9361f);
        sb2.append(", productId=");
        sb2.append(this.f9362g);
        sb2.append(", pseudonymousId=");
        sb2.append(this.f9363h);
        sb2.append(", experimentIdsClear=");
        sb2.append(Arrays.toString(this.f9364i));
        sb2.append(", experimentIdsEncrypted=");
        sb2.append(Arrays.toString(this.f9365j));
        sb2.append(", experimentIdsEncryptedList=");
        sb2.append(this.f9366k);
        sb2.append(", pseudonymousIdUpdateReceiverClassName=");
        return p246p8.a.h(this.f9367l, "}", sb2);
    }
}
