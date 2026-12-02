package Y;

import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f5249a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f5250b = new Object();

    public static final void a(g gVar, int i6) {
        gVar.f5242H = new int[i6];
        gVar.f5243L = new Object[i6];
    }

    public static final int b(g gVar, Object obj, int i6) {
        int i7 = gVar.f5244M;
        if (i7 == 0) {
            return -1;
        }
        try {
            int a6 = Z.a.a(i7, i6, gVar.f5242H);
            if (a6 < 0 || G5.i.a(obj, gVar.f5243L[a6])) {
                return a6;
            }
            int i8 = a6 + 1;
            while (i8 < i7 && gVar.f5242H[i8] == i6) {
                if (G5.i.a(obj, gVar.f5243L[i8])) {
                    return i8;
                }
                i8++;
            }
            for (int i9 = a6 - 1; i9 >= 0 && gVar.f5242H[i9] == i6; i9--) {
                if (G5.i.a(obj, gVar.f5243L[i9])) {
                    return i9;
                }
            }
            return ~i8;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
