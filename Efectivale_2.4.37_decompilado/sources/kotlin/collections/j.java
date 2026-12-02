package kotlin.collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j extends i {
    public static List c(Object[] objArr) {
        s5.h.f(objArr, "<this>");
        List a7 = l.a(objArr);
        s5.h.e(a7, "asList(...)");
        return a7;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, int i6, int i7, int i8) {
        s5.h.f(bArr, "<this>");
        s5.h.f(bArr2, "destination");
        System.arraycopy(bArr, i7, bArr2, i6, i8 - i7);
        return bArr2;
    }

    public static Object[] e(Object[] objArr, Object[] objArr2, int i6, int i7, int i8) {
        s5.h.f(objArr, "<this>");
        s5.h.f(objArr2, "destination");
        System.arraycopy(objArr, i7, objArr2, i6, i8 - i7);
        return objArr2;
    }

    public static /* synthetic */ byte[] f(byte[] bArr, byte[] bArr2, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = bArr.length;
        }
        return d(bArr, bArr2, i6, i7, i8);
    }

    public static /* synthetic */ Object[] g(Object[] objArr, Object[] objArr2, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = objArr.length;
        }
        return e(objArr, objArr2, i6, i7, i8);
    }

    public static byte[] h(byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "<this>");
        h.b(i7, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i6, i7);
        s5.h.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static Object[] i(Object[] objArr, int i6, int i7) {
        s5.h.f(objArr, "<this>");
        h.b(i7, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i6, i7);
        s5.h.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static void j(byte[] bArr, byte b7, int i6, int i7) {
        s5.h.f(bArr, "<this>");
        Arrays.fill(bArr, i6, i7, b7);
    }

    public static final void k(int[] iArr, int i6, int i7, int i8) {
        s5.h.f(iArr, "<this>");
        Arrays.fill(iArr, i7, i8, i6);
    }

    public static void l(Object[] objArr, Object obj, int i6, int i7) {
        s5.h.f(objArr, "<this>");
        Arrays.fill(objArr, i6, i7, obj);
    }

    public static /* synthetic */ void m(int[] iArr, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = iArr.length;
        }
        k(iArr, i6, i7, i8);
    }

    public static /* synthetic */ void n(Object[] objArr, Object obj, int i6, int i7, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = objArr.length;
        }
        l(objArr, obj, i6, i7);
    }

    public static final void o(Object[] objArr, Comparator comparator) {
        s5.h.f(objArr, "<this>");
        s5.h.f(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }
}
