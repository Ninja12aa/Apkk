package l4;

import java.util.Arrays;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public int f14071a;

    /* renamed from: b, reason: collision with root package name */
    public int f14072b;

    /* renamed from: c, reason: collision with root package name */
    public Cloneable f14073c = new long[10];

    /* renamed from: d, reason: collision with root package name */
    public Object f14074d = new Object[10];

    public synchronized void a(Object obj, long j9) {
        if (this.f14072b > 0) {
            if (j9 <= ((long[]) this.f14073c)[((this.f14071a + r0) - 1) % ((Object[]) this.f14074d).length]) {
                synchronized (this) {
                    this.f14071a = 0;
                    this.f14072b = 0;
                    Arrays.fill((Object[]) this.f14074d, (Object) null);
                }
            }
        }
        b();
        int i9 = this.f14071a;
        int i10 = this.f14072b;
        Object[] objArr = (Object[]) this.f14074d;
        int length = (i9 + i10) % objArr.length;
        ((long[]) this.f14073c)[length] = j9;
        objArr[length] = obj;
        this.f14072b = i10 + 1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Cloneable, java.lang.Object, long[]] */
    public void b() {
        int length = ((Object[]) this.f14074d).length;
        if (this.f14072b < length) {
            return;
        }
        int i9 = length * 2;
        ?? r22 = new long[i9];
        Object[] objArr = new Object[i9];
        int i10 = this.f14071a;
        int i11 = length - i10;
        System.arraycopy((long[]) this.f14073c, i10, r22, 0, i11);
        System.arraycopy((Object[]) this.f14074d, this.f14071a, objArr, 0, i11);
        int i12 = this.f14071a;
        if (i12 > 0) {
            System.arraycopy((long[]) this.f14073c, 0, r22, i11, i12);
            System.arraycopy((Object[]) this.f14074d, 0, objArr, i11, this.f14071a);
        }
        this.f14073c = r22;
        this.f14074d = objArr;
        this.f14071a = 0;
    }

    public synchronized Object c() {
        return this.f14072b == 0 ? null : e();
    }

    public synchronized Object d(long j9) {
        Object obj;
        obj = null;
        while (this.f14072b > 0 && j9 - ((long[]) this.f14073c)[this.f14071a] >= 0) {
            obj = e();
        }
        return obj;
    }

    public Object e() {
        AbstractC1506a.i(this.f14072b > 0);
        Object[] objArr = (Object[]) this.f14074d;
        int i9 = this.f14071a;
        Object obj = objArr[i9];
        objArr[i9] = null;
        this.f14071a = (i9 + 1) % objArr.length;
        this.f14072b--;
        return obj;
    }

    public synchronized int f() {
        return this.f14072b;
    }
}
