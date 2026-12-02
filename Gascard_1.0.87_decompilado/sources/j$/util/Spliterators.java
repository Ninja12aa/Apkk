package j$.util;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Spliterators {

    /* renamed from: a, reason: collision with root package name */
    public static final P f10799a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final N f10800b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final O f10801c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final M f10802d = new Object();

    public static void a(int i6, int i7, int i8) {
        if (i7 <= i8) {
            if (i7 < 0) {
                throw new ArrayIndexOutOfBoundsException(i7);
            }
            if (i8 > i6) {
                throw new ArrayIndexOutOfBoundsException(i8);
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException("origin(" + i7 + ") > fence(" + i8 + ")");
    }

    public static <T> Spliterator<T> spliterator(Collection<? extends T> collection, int i6) {
        Objects.requireNonNull(collection);
        return new S(collection, i6);
    }
}
