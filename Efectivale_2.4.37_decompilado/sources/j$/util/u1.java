package j$.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public class u1 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f12937a;

    /* renamed from: b, reason: collision with root package name */
    public Iterator f12938b = null;

    /* renamed from: c, reason: collision with root package name */
    public final int f12939c;

    /* renamed from: d, reason: collision with root package name */
    public long f12940d;

    /* renamed from: e, reason: collision with root package name */
    public int f12941e;

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return c.e(this, i6);
    }

    public u1(int i6, Collection collection) {
        this.f12937a = collection;
        this.f12939c = i6 | 16448;
    }

    @Override // j$.util.i1
    public final i1 trySplit() {
        long j6;
        Iterator it = this.f12938b;
        if (it == null) {
            it = this.f12937a.iterator();
            this.f12938b = it;
            j6 = this.f12937a.size();
            this.f12940d = j6;
        } else {
            j6 = this.f12940d;
        }
        if (j6 <= 1 || !it.hasNext()) {
            return null;
        }
        int i6 = this.f12941e + 1024;
        if (i6 > j6) {
            i6 = (int) j6;
        }
        if (i6 > 33554432) {
            i6 = 33554432;
        }
        Object[] objArr = new Object[i6];
        int i7 = 0;
        do {
            objArr[i7] = it.next();
            i7++;
            if (i7 >= i6) {
                break;
            }
        } while (it.hasNext());
        this.f12941e = i7;
        long j7 = this.f12940d;
        if (j7 != Long.MAX_VALUE) {
            this.f12940d = j7 - i7;
        }
        return new n1(objArr, 0, i7, this.f12939c);
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        Iterator it = this.f12938b;
        if (it == null) {
            it = this.f12937a.iterator();
            this.f12938b = it;
            this.f12940d = this.f12937a.size();
        }
        c.u(it, consumer);
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        if (this.f12938b == null) {
            this.f12938b = this.f12937a.iterator();
            this.f12940d = this.f12937a.size();
        }
        if (!this.f12938b.hasNext()) {
            return false;
        }
        consumer.accept(this.f12938b.next());
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        if (this.f12938b == null) {
            this.f12938b = this.f12937a.iterator();
            long size = this.f12937a.size();
            this.f12940d = size;
            return size;
        }
        return this.f12940d;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12939c;
    }

    @Override // j$.util.i1
    public java.util.Comparator getComparator() {
        if (c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
