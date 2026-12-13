package Z5;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final float f8191a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8192b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8193c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8194d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8195e;

    /* renamed from: f, reason: collision with root package name */
    public final float f8196f;

    /* renamed from: g, reason: collision with root package name */
    public final float f8197g;

    /* renamed from: h, reason: collision with root package name */
    public final float f8198h;

    /* renamed from: i, reason: collision with root package name */
    public final float f8199i;

    public e(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f8191a = f9;
        this.f8192b = f12;
        this.f8193c = f15;
        this.f8194d = f10;
        this.f8195e = f13;
        this.f8196f = f16;
        this.f8197g = f11;
        this.f8198h = f14;
        this.f8199i = f17;
    }

    public static e a(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24) {
        e b9 = b(f9, f10, f11, f12, f13, f14, f15, f16);
        float f25 = b9.f8195e;
        float f26 = b9.f8199i;
        float f27 = b9.f8196f;
        float f28 = b9.f8198h;
        float f29 = (f25 * f26) - (f27 * f28);
        float f30 = b9.f8197g;
        float f31 = b9.f8194d;
        float f32 = (f27 * f30) - (f31 * f26);
        float f33 = (f31 * f28) - (f25 * f30);
        float f34 = b9.f8193c;
        float f35 = b9.f8192b;
        float f36 = (f34 * f28) - (f35 * f26);
        float f37 = b9.f8191a;
        float f38 = (f26 * f37) - (f34 * f30);
        float f39 = (f30 * f35) - (f28 * f37);
        float f40 = (f35 * f27) - (f34 * f25);
        float f41 = (f34 * f31) - (f27 * f37);
        float f42 = (f37 * f25) - (f35 * f31);
        e b10 = b(f17, f18, f19, f20, f21, f22, f23, f24);
        float f43 = b10.f8191a;
        float f44 = b10.f8194d;
        float f45 = b10.f8197g;
        float f46 = (f45 * f40) + (f44 * f36) + (f43 * f29);
        float f47 = (f45 * f41) + (f44 * f38) + (f43 * f32);
        float f48 = f45 * f42;
        float f49 = f48 + (f44 * f39) + (f43 * f33);
        float f50 = b10.f8192b;
        float f51 = b10.f8195e;
        float f52 = b10.f8198h;
        float f53 = (f52 * f40) + (f51 * f36) + (f50 * f29);
        float f54 = (f52 * f41) + (f51 * f38) + (f50 * f32);
        float f55 = f52 * f42;
        float f56 = f55 + (f51 * f39) + (f50 * f33);
        float f57 = b10.f8193c;
        float f58 = b10.f8196f;
        float f59 = f36 * f58;
        float f60 = b10.f8199i;
        return new e(f46, f47, f49, f53, f54, f56, (f40 * f60) + f59 + (f29 * f57), (f41 * f60) + (f38 * f58) + (f32 * f57), (f60 * f42) + (f58 * f39) + (f57 * f33));
    }

    public static e b(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float f17 = ((f9 - f11) + f13) - f15;
        float f18 = ((f10 - f12) + f14) - f16;
        if (f17 == 0.0f && f18 == 0.0f) {
            return new e(f11 - f9, f13 - f11, f9, f12 - f10, f14 - f12, f10, 0.0f, 0.0f, 1.0f);
        }
        float f19 = f11 - f13;
        float f20 = f15 - f13;
        float f21 = f12 - f14;
        float f22 = f16 - f14;
        float f23 = (f19 * f22) - (f20 * f21);
        float f24 = ((f22 * f17) - (f20 * f18)) / f23;
        float f25 = ((f19 * f18) - (f17 * f21)) / f23;
        return new e((f24 * f11) + (f11 - f9), (f25 * f15) + (f15 - f9), f9, (f24 * f12) + (f12 - f10), (f25 * f16) + (f16 - f10), f10, f24, f25, 1.0f);
    }
}
