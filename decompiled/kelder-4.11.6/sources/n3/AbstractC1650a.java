package n3;

import Y2.Q;
import Y2.W;
import java.util.Arrays;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1650a {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f11343a;

    /* renamed from: b, reason: collision with root package name */
    public int f11344b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11345c;

    public AbstractC1650a(int i5) {
        Q.b(i5, "initialCapacity");
        this.f11343a = new Object[i5];
        this.f11344b = 0;
    }

    public static int d(int i5, int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i6 <= i5) {
            return i5;
        }
        int i7 = i5 + (i5 >> 1) + 1;
        if (i7 < i6) {
            i7 = Integer.highestOneBit(i6 - 1) << 1;
        }
        if (i7 < 0) {
            return Integer.MAX_VALUE;
        }
        return i7;
    }

    public final void a(Object obj) {
        obj.getClass();
        c(1);
        Object[] objArr = this.f11343a;
        int i5 = this.f11344b;
        this.f11344b = i5 + 1;
        objArr[i5] = obj;
    }

    public final void b(Object... objArr) {
        int length = objArr.length;
        W.a(length, objArr);
        c(length);
        System.arraycopy(objArr, 0, this.f11343a, this.f11344b, length);
        this.f11344b += length;
    }

    public final void c(int i5) {
        Object[] objArr = this.f11343a;
        int d4 = d(objArr.length, this.f11344b + i5);
        if (d4 > objArr.length || this.f11345c) {
            this.f11343a = Arrays.copyOf(this.f11343a, d4);
            this.f11345c = false;
        }
    }
}
