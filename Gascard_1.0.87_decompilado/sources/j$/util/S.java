package j$.util;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class S implements Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f10793a;

    /* renamed from: b, reason: collision with root package name */
    public Iterator f10794b = null;

    /* renamed from: c, reason: collision with root package name */
    public final int f10795c;

    /* renamed from: d, reason: collision with root package name */
    public long f10796d;

    /* renamed from: e, reason: collision with root package name */
    public int f10797e;

    public S(Collection collection, int i6) {
        this.f10793a = collection;
        this.f10795c = (i6 & RecognitionOptions.AZTEC) == 0 ? i6 | 16448 : i6;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        long j;
        Iterator it = this.f10794b;
        if (it == null) {
            it = this.f10793a.iterator();
            this.f10794b = it;
            j = this.f10793a.size();
            this.f10796d = j;
        } else {
            j = this.f10796d;
        }
        if (j <= 1 || !it.hasNext()) {
            return null;
        }
        int i6 = this.f10797e + RecognitionOptions.UPC_E;
        if (i6 > j) {
            i6 = (int) j;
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
        this.f10797e = i7;
        long j6 = this.f10796d;
        if (j6 != Long.MAX_VALUE) {
            this.f10796d = j6 - i7;
        }
        return new K(objArr, 0, i7, this.f10795c);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        Iterator it = this.f10794b;
        if (it == null) {
            it = this.f10793a.iterator();
            this.f10794b = it;
            this.f10796d = this.f10793a.size();
        }
        it.forEachRemaining(consumer);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        if (this.f10794b == null) {
            this.f10794b = this.f10793a.iterator();
            this.f10796d = this.f10793a.size();
        }
        if (!this.f10794b.hasNext()) {
            return false;
        }
        consumer.accept(this.f10794b.next());
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        if (this.f10794b == null) {
            this.f10794b = this.f10793a.iterator();
            long size = this.f10793a.size();
            this.f10796d = size;
            return size;
        }
        return this.f10796d;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f10795c;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
