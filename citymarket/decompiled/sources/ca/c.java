package ca;

import aa.g;
import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5887a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final c f5888b = u9.b.f34533a.b();

    public static final class a extends c implements Serializable {
        private a() {
        }

        @Override // ca.c
        public int b(int i10) {
            return c.f5888b.b(i10);
        }

        @Override // ca.c
        public int c() {
            return c.f5888b.c();
        }

        @Override // ca.c
        public int d(int i10, int i11) {
            return c.f5888b.d(i10, i11);
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public abstract int b(int i10);

    public abstract int c();

    public int d(int i10, int i11) {
        int c10;
        int i12;
        int i13;
        d.b(i10, i11);
        int i14 = i11 - i10;
        if (i14 > 0 || i14 == Integer.MIN_VALUE) {
            if (((-i14) & i14) == i14) {
                i13 = b(d.c(i14));
            } else {
                do {
                    c10 = c() >>> 1;
                    i12 = c10 % i14;
                } while ((c10 - i12) + (i14 - 1) < 0);
                i13 = i12;
            }
            return i10 + i13;
        }
        while (true) {
            int c11 = c();
            if (i10 <= c11 && c11 < i11) {
                return c11;
            }
        }
    }
}
