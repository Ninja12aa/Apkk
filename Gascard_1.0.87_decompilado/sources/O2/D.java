package O2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f2343a = new Object[4];

    /* renamed from: b, reason: collision with root package name */
    public int f2344b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2345c;

    public final void a(Object obj) {
        obj.getClass();
        b(this.f2344b + 1);
        Object[] objArr = this.f2343a;
        int i6 = this.f2344b;
        this.f2344b = i6 + 1;
        objArr[i6] = obj;
    }

    public final void b(int i6) {
        Object[] objArr = this.f2343a;
        int length = objArr.length;
        if (length < i6) {
            int i7 = length + (length >> 1) + 1;
            if (i7 < i6) {
                int highestOneBit = Integer.highestOneBit(i6 - 1);
                i7 = highestOneBit + highestOneBit;
            }
            if (i7 < 0) {
                i7 = Integer.MAX_VALUE;
            }
            this.f2343a = Arrays.copyOf(objArr, i7);
            this.f2345c = false;
            return;
        }
        if (this.f2345c) {
            this.f2343a = (Object[]) objArr.clone();
            this.f2345c = false;
        }
    }

    public final K c() {
        this.f2345c = true;
        Object[] objArr = this.f2343a;
        int i6 = this.f2344b;
        E e5 = G.f2389L;
        if (i6 == 0) {
            return K.f2453X;
        }
        return new K(i6, objArr);
    }
}
