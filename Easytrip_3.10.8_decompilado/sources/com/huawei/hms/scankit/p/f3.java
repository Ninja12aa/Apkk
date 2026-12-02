package com.huawei.hms.scankit.p;

/* compiled from: FinderPattern.java */
/* loaded from: classes5.dex */
public final class f3 extends u6 {
    private final float e;
    private final int f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f3(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    @Override // com.huawei.hms.scankit.p.u6
    public int a() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(float f, float f2, float f3) {
        if (Math.abs(f2 - c()) > f || Math.abs(f3 - b()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.e);
        return abs <= 1.0f || abs <= this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f3 c(float f, float f2, float f3) {
        int i = this.f;
        int i2 = i + 1;
        float b = (i * b()) + f2;
        float f4 = i2;
        return new f3(b / f4, ((this.f * c()) + f) / f4, ((this.f * this.e) + f3) / f4, i2);
    }

    public float e() {
        return this.e;
    }

    private f3(float f, float f2, float f3, int i) {
        super(f, f2);
        this.e = f3;
        this.f = i;
    }
}
