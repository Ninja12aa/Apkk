package h0;

import i0.AbstractC1450a;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.l;

/* renamed from: h0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1437h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f9889a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f9890b = new Object();

    public static final void a(C1435f c1435f, int i5) {
        l.f(c1435f, "<this>");
        c1435f.f9882S = new int[i5];
        c1435f.f9883T = new Object[i5];
    }

    public static final int b(C1435f c1435f, Object obj, int i5) {
        l.f(c1435f, "<this>");
        int i6 = c1435f.f9884U;
        if (i6 == 0) {
            return -1;
        }
        try {
            int a3 = AbstractC1450a.a(c1435f.f9884U, i5, c1435f.f9882S);
            if (a3 < 0 || l.a(obj, c1435f.f9883T[a3])) {
                return a3;
            }
            int i7 = a3 + 1;
            while (i7 < i6 && c1435f.f9882S[i7] == i5) {
                if (l.a(obj, c1435f.f9883T[i7])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = a3 - 1; i8 >= 0 && c1435f.f9882S[i8] == i5; i8--) {
                if (l.a(obj, c1435f.f9883T[i8])) {
                    return i8;
                }
            }
            return ~i7;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
