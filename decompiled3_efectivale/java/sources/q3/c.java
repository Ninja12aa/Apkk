package q3;

import q3.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c extends f.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f14392a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14393b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14394c;

    /* renamed from: d, reason: collision with root package name */
    private final long f14395d;

    /* renamed from: e, reason: collision with root package name */
    private final long f14396e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14397f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14398g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14399h;

    /* renamed from: i, reason: collision with root package name */
    private final String f14400i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
        this.f14392a = i6;
        if (str != null) {
            this.f14393b = str;
            this.f14394c = i7;
            this.f14395d = j6;
            this.f14396e = j7;
            this.f14397f = z6;
            this.f14398g = i8;
            if (str2 != null) {
                this.f14399h = str2;
                if (str3 != null) {
                    this.f14400i = str3;
                    return;
                }
                throw new NullPointerException("Null modelClass");
            }
            throw new NullPointerException("Null manufacturer");
        }
        throw new NullPointerException("Null model");
    }

    @Override // q3.f.b
    public int a() {
        return this.f14392a;
    }

    @Override // q3.f.b
    public int b() {
        return this.f14394c;
    }

    @Override // q3.f.b
    public long d() {
        return this.f14396e;
    }

    @Override // q3.f.b
    public boolean e() {
        return this.f14397f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f14392a == bVar.a() && this.f14393b.equals(bVar.g()) && this.f14394c == bVar.b() && this.f14395d == bVar.j() && this.f14396e == bVar.d() && this.f14397f == bVar.e() && this.f14398g == bVar.i() && this.f14399h.equals(bVar.f()) && this.f14400i.equals(bVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // q3.f.b
    public String f() {
        return this.f14399h;
    }

    @Override // q3.f.b
    public String g() {
        return this.f14393b;
    }

    @Override // q3.f.b
    public String h() {
        return this.f14400i;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((((this.f14392a ^ 1000003) * 1000003) ^ this.f14393b.hashCode()) * 1000003) ^ this.f14394c) * 1000003;
        long j6 = this.f14395d;
        int i7 = (hashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f14396e;
        int i8 = (i7 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        if (this.f14397f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((i8 ^ i6) * 1000003) ^ this.f14398g) * 1000003) ^ this.f14399h.hashCode()) * 1000003) ^ this.f14400i.hashCode();
    }

    @Override // q3.f.b
    public int i() {
        return this.f14398g;
    }

    @Override // q3.f.b
    public long j() {
        return this.f14395d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f14392a + ", model=" + this.f14393b + ", availableProcessors=" + this.f14394c + ", totalRam=" + this.f14395d + ", diskSpace=" + this.f14396e + ", isEmulator=" + this.f14397f + ", state=" + this.f14398g + ", manufacturer=" + this.f14399h + ", modelClass=" + this.f14400i + "}";
    }
}
