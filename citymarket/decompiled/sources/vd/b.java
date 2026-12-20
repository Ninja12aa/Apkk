package vd;

import java.security.spec.KeySpec;

/* loaded from: classes3.dex */
public class b implements KeySpec {

    /* renamed from: a, reason: collision with root package name */
    private short[][] f35303a;

    /* renamed from: b, reason: collision with root package name */
    private short[][] f35304b;

    /* renamed from: c, reason: collision with root package name */
    private short[] f35305c;

    /* renamed from: d, reason: collision with root package name */
    private int f35306d;

    public b(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f35306d = i10;
        this.f35303a = sArr;
        this.f35304b = sArr2;
        this.f35305c = sArr3;
    }

    public short[][] a() {
        return this.f35303a;
    }

    public short[] b() {
        return this.f35305c;
    }

    public short[][] c() {
        return this.f35304b;
    }

    public int d() {
        return this.f35306d;
    }
}
