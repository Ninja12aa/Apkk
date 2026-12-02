package j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.e3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1245e3 extends R2 {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f11155d;

    /* renamed from: e, reason: collision with root package name */
    public int f11156e;

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void f(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11155d = new Object[(int) j];
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void end() {
        int i6 = 0;
        Arrays.sort(this.f11155d, 0, this.f11156e, this.f11035b);
        this.f11343a.f(this.f11156e);
        if (!this.f11036c) {
            while (i6 < this.f11156e) {
                this.f11343a.accept((D2) this.f11155d[i6]);
                i6++;
            }
        } else {
            while (i6 < this.f11156e && !this.f11343a.h()) {
                this.f11343a.accept((D2) this.f11155d[i6]);
                i6++;
            }
        }
        this.f11343a.end();
        this.f11155d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.f11155d;
        int i6 = this.f11156e;
        this.f11156e = i6 + 1;
        objArr[i6] = obj;
    }
}
