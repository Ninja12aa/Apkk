package I1;

import java.util.NoSuchElementException;
import u1.InterfaceC1280c;
import y0.C1521p;

/* loaded from: classes.dex */
public final class e implements InterfaceC1280c {

    /* renamed from: a, reason: collision with root package name */
    public int f3229a;

    /* renamed from: b, reason: collision with root package name */
    public int f3230b;

    /* renamed from: c, reason: collision with root package name */
    public int f3231c;

    /* renamed from: d, reason: collision with root package name */
    public int f3232d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3233e;

    @Override // u1.InterfaceC1280c
    public int a() {
        return -1;
    }

    @Override // u1.InterfaceC1280c
    public int b() {
        return this.f3229a;
    }

    @Override // u1.InterfaceC1280c
    public int c() {
        C1521p c1521p = (C1521p) this.f3233e;
        int i9 = this.f3230b;
        if (i9 == 8) {
            return c1521p.x();
        }
        if (i9 == 16) {
            return c1521p.D();
        }
        int i10 = this.f3231c;
        this.f3231c = i10 + 1;
        if (i10 % 2 != 0) {
            return this.f3232d & 15;
        }
        int x8 = c1521p.x();
        this.f3232d = x8;
        return (x8 & 240) >> 4;
    }

    public long d() {
        int i9 = this.f3231c;
        if (i9 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.f3233e;
        int i10 = this.f3229a;
        long j9 = jArr[i10];
        this.f3229a = this.f3232d & (i10 + 1);
        this.f3231c = i9 - 1;
        return j9;
    }
}
