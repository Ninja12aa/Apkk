package q3;

import q3.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c extends f.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f14395a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14396b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14397c;

    /* renamed from: d, reason: collision with root package name */
    private final long f14398d;

    /* renamed from: e, reason: collision with root package name */
    private final long f14399e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14400f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14401g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14402h;

    /* renamed from: i, reason: collision with root package name */
    private final String f14403i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
        this.f14395a = i6;
        if (str != null) {
            this.f14396b = str;
            this.f14397c = i7;
            this.f14398d = j6;
            this.f14399e = j7;
            this.f14400f = z6;
            this.f14401g = i8;
            if (str2 != null) {
                this.f14402h = str2;
                if (str3 != null) {
                    this.f14403i = str3;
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
        return this.f14395a;
    }

    @Override // q3.f.b
    public int b() {
        return this.f14397c;
    }

    @Override // q3.f.b
    public long d() {
        return this.f14399e;
    }

    @Override // q3.f.b
    public boolean e() {
        return this.f14400f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f14395a == bVar.a() && this.f14396b.equals(bVar.g()) && this.f14397c == bVar.b() && this.f14398d == bVar.j() && this.f14399e == bVar.d() && this.f14400f == bVar.e() && this.f14401g == bVar.i() && this.f14402h.equals(bVar.f()) && this.f14403i.equals(bVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // q3.f.b
    public String f() {
        return this.f14402h;
    }

    @Override // q3.f.b
    public String g() {
        return this.f14396b;
    }

    @Override // q3.f.b
    public String h() {
        return this.f14403i;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((((this.f14395a ^ 1000003) * 1000003) ^ this.f14396b.hashCode()) * 1000003) ^ this.f14397c) * 1000003;
        long j6 = this.f14398d;
        int i7 = (hashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f14399e;
        int i8 = (i7 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        if (this.f14400f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((i8 ^ i6) * 1000003) ^ this.f14401g) * 1000003) ^ this.f14402h.hashCode()) * 1000003) ^ this.f14403i.hashCode();
    }

    @Override // q3.f.b
    public int i() {
        return this.f14401g;
    }

    @Override // q3.f.b
    public long j() {
        return this.f14398d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f14395a + ", model=" + this.f14396b + ", availableProcessors=" + this.f14397c + ", totalRam=" + this.f14398d + ", diskSpace=" + this.f14399e + ", isEmulator=" + this.f14400f + ", state=" + this.f14401g + ", manufacturer=" + this.f14402h + ", modelClass=" + this.f14403i + "}";
    }
}
