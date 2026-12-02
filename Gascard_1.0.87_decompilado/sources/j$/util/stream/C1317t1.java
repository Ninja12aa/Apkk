package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.t1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1317t1 implements S0 {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f11273a;

    /* renamed from: b, reason: collision with root package name */
    public int f11274b;

    @Override // j$.util.stream.V0
    public final void i(Object obj, int i6) {
        int i7 = this.f11274b;
        System.arraycopy(this.f11273a, 0, (int[]) obj, i6, i7);
    }

    @Override // j$.util.stream.V0
    public final void j(Object obj) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i6 = 0; i6 < this.f11274b; i6++) {
            intConsumer.accept(this.f11273a[i6]);
        }
    }

    public C1317t1(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11273a = new int[(int) j];
        this.f11274b = 0;
    }

    public C1317t1(int[] iArr) {
        this.f11273a = iArr;
        this.f11274b = iArr.length;
    }

    @Override // j$.util.stream.V0, j$.util.stream.W0
    public final j$.util.E spliterator() {
        int i6 = this.f11274b;
        int[] iArr = this.f11273a;
        Objects.requireNonNull(iArr);
        Spliterators.a(iArr.length, 0, i6);
        return new j$.util.Q(iArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        int i6 = this.f11274b;
        int[] iArr = this.f11273a;
        Objects.requireNonNull(iArr);
        Spliterators.a(iArr.length, 0, i6);
        return new j$.util.Q(iArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.V0
    public final Object e() {
        int[] iArr = this.f11273a;
        int length = iArr.length;
        int i6 = this.f11274b;
        return length == i6 ? iArr : Arrays.copyOf(iArr, i6);
    }

    @Override // j$.util.stream.W0
    public final long count() {
        return this.f11274b;
    }

    public String toString() {
        int[] iArr = this.f11273a;
        return String.format("IntArrayNode[%d][%s]", Integer.valueOf(iArr.length - this.f11274b), Arrays.toString(iArr));
    }
}
