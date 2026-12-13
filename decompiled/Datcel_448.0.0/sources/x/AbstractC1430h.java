package x;

import java.util.ConcurrentModificationException;
import y.AbstractC1503a;

/* renamed from: x.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1430h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f17360a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f17361b = new Object();

    public static final void a(C1428f c1428f, int i9) {
        kotlin.jvm.internal.k.f(c1428f, "<this>");
        c1428f.f17353a = new int[i9];
        c1428f.f17354b = new Object[i9];
    }

    public static final int b(C1428f c1428f, Object obj, int i9) {
        kotlin.jvm.internal.k.f(c1428f, "<this>");
        int i10 = c1428f.f17355c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int a2 = AbstractC1503a.a(c1428f.f17355c, i9, c1428f.f17353a);
            if (a2 < 0 || kotlin.jvm.internal.k.a(obj, c1428f.f17354b[a2])) {
                return a2;
            }
            int i11 = a2 + 1;
            while (i11 < i10 && c1428f.f17353a[i11] == i9) {
                if (kotlin.jvm.internal.k.a(obj, c1428f.f17354b[i11])) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = a2 - 1; i12 >= 0 && c1428f.f17353a[i12] == i9; i12--) {
                if (kotlin.jvm.internal.k.a(obj, c1428f.f17354b[i12])) {
                    return i12;
                }
            }
            return ~i11;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
