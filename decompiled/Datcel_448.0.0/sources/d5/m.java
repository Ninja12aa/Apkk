package d5;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class m implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final long f11460a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11461b;

    public m(int i9) {
        int i10 = i9 + 1;
        int floor = (int) Math.floor(Math.log(i10) / Math.log(2.0d));
        this.f11461b = floor;
        this.f11460a = (((long) Math.pow(2.0d, floor)) - 1) & i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new l(this);
    }
}
