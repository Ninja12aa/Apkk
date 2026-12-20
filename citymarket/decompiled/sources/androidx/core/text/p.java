package androidx.core.text;

import java.util.Locale;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final o f2984a = new e(null, false);

    /* renamed from: b, reason: collision with root package name */
    public static final o f2985b = new e(null, true);

    /* renamed from: c, reason: collision with root package name */
    public static final o f2986c;

    /* renamed from: d, reason: collision with root package name */
    public static final o f2987d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f2988e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f2989f;

    private static class a implements c {

        /* renamed from: b, reason: collision with root package name */
        static final a f2990b = new a(true);

        /* renamed from: a, reason: collision with root package name */
        private final boolean f2991a;

        private a(boolean z10) {
            this.f2991a = z10;
        }

        @Override // androidx.core.text.p.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int a10 = p.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (a10 != 0) {
                    if (a10 != 1) {
                        continue;
                        i10++;
                    } else if (!this.f2991a) {
                        return 1;
                    }
                } else if (this.f2991a) {
                    return 0;
                }
                z10 = true;
                i10++;
            }
            if (z10) {
                return this.f2991a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* renamed from: a, reason: collision with root package name */
        static final b f2992a = new b();

        private b() {
        }

        @Override // androidx.core.text.p.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int i13 = 2;
            while (i10 < i12 && i13 == 2) {
                i13 = p.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return i13;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    private static abstract class d implements o {

        /* renamed from: a, reason: collision with root package name */
        private final c f2993a;

        d(c cVar) {
            this.f2993a = cVar;
        }

        private boolean c(CharSequence charSequence, int i10, int i11) {
            int a10 = this.f2993a.a(charSequence, i10, i11);
            if (a10 == 0) {
                return true;
            }
            if (a10 != 1) {
                return b();
            }
            return false;
        }

        @Override // androidx.core.text.o
        public boolean a(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f2993a == null ? b() : c(charSequence, i10, i11);
        }

        protected abstract boolean b();
    }

    private static class e extends d {

        /* renamed from: b, reason: collision with root package name */
        private final boolean f2994b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f2994b = z10;
        }

        @Override // androidx.core.text.p.d
        protected boolean b() {
            return this.f2994b;
        }
    }

    private static class f extends d {

        /* renamed from: b, reason: collision with root package name */
        static final f f2995b = new f();

        f() {
            super(null);
        }

        @Override // androidx.core.text.p.d
        protected boolean b() {
            return q.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f2992a;
        f2986c = new e(bVar, false);
        f2987d = new e(bVar, true);
        f2988e = new e(a.f2990b, false);
        f2989f = f.f2995b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
