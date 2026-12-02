package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public class p6 extends t6 implements IntConsumer {
    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.t6
    public final void p(Object obj, int i6, int i7, Object obj2) {
        int[] iArr = (int[]) obj;
        IntConsumer intConsumer = (IntConsumer) obj2;
        while (i6 < i7) {
            intConsumer.accept(iArr[i6]);
            i6++;
        }
    }

    @Override // j$.util.stream.t6
    public final int q(Object obj) {
        return ((int[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            g((IntConsumer) consumer);
        } else {
            if (h8.f12648a) {
                h8.a(getClass(), "{0} calling SpinedBuffer.OfInt.forEach(Consumer)");
                throw null;
            }
            j$.util.c.b((o6) spliterator(), consumer);
        }
    }

    @Override // j$.util.stream.t6
    public final Object[] t() {
        return new int[8];
    }

    @Override // j$.util.stream.t6
    public final Object newArray(int i6) {
        return new int[i6];
    }

    @Override // java.util.function.IntConsumer
    public void accept(int i6) {
        u();
        int[] iArr = (int[]) this.f12823e;
        int i7 = this.f12572b;
        this.f12572b = i7 + 1;
        iArr[i7] = i6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        j$.util.z0 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.k1(spliterator);
    }

    @Override // j$.util.stream.t6, java.lang.Iterable, j$.util.stream.d2, j$.util.stream.e2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public j$.util.z0 spliterator() {
        return new o6(this, 0, this.f12573c, 0, this.f12572b);
    }

    public final String toString() {
        int[] iArr = (int[]) b();
        if (iArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.f12573c), Arrays.toString(iArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.f12573c), Arrays.toString(Arrays.copyOf(iArr, 200)));
    }
}
