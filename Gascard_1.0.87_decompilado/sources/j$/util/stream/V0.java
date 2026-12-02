package j$.util.stream;

import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public interface V0 extends W0 {
    Object e();

    void i(Object obj, int i6);

    void j(Object obj);

    Object newArray(int i6);

    @Override // j$.util.stream.W0
    j$.util.E spliterator();

    @Override // j$.util.stream.W0
    default V0 c(int i6) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.W0
    default Object[] d(IntFunction intFunction) {
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Node.OfPrimitive.asArray");
            throw null;
        }
        if (count() >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count());
        b(objArr, 0);
        return objArr;
    }
}
