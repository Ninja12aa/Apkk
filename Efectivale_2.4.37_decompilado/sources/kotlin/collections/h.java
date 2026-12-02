package kotlin.collections;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class h {
    public static final Object[] a(Object[] objArr, int i6) {
        s5.h.f(objArr, "reference");
        Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i6);
        s5.h.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (Object[]) newInstance;
    }

    public static final void b(int i6, int i7) {
        if (i6 <= i7) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + i7 + ").");
    }
}
