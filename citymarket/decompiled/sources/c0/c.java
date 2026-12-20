package c0;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f5688a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f5689b;

    /* renamed from: c, reason: collision with root package name */
    private int f5690c;

    /* renamed from: d, reason: collision with root package name */
    private int f5691d;

    /* renamed from: e, reason: collision with root package name */
    d f5692e = d.a();

    protected int a(int i10) {
        return i10 + this.f5689b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f5691d) {
            return this.f5689b.getShort(this.f5690c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        short s10;
        this.f5689b = byteBuffer;
        if (byteBuffer != null) {
            this.f5688a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f5690c = i11;
            s10 = this.f5689b.getShort(i11);
        } else {
            s10 = 0;
            this.f5688a = 0;
            this.f5690c = 0;
        }
        this.f5691d = s10;
    }

    protected int d(int i10) {
        int i11 = i10 + this.f5688a;
        return i11 + this.f5689b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f5688a;
        return this.f5689b.getInt(i11 + this.f5689b.getInt(i11));
    }
}
