package androidx.core.text;

import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class TextDirectionHeuristicsCompat {

    /* renamed from: a, reason: collision with root package name */
    public static final TextDirectionHeuristicCompat f2852a = new d(null, false);

    /* renamed from: b, reason: collision with root package name */
    public static final TextDirectionHeuristicCompat f2853b = new d(null, true);

    /* renamed from: c, reason: collision with root package name */
    public static final TextDirectionHeuristicCompat f2854c;

    /* renamed from: d, reason: collision with root package name */
    public static final TextDirectionHeuristicCompat f2855d;

    /* renamed from: e, reason: collision with root package name */
    public static final TextDirectionHeuristicCompat f2856e;

    /* renamed from: f, reason: collision with root package name */
    public static final TextDirectionHeuristicCompat f2857f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface TextDirectionAlgorithm {
        int a(CharSequence charSequence, int i6, int i7);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements TextDirectionAlgorithm {

        /* renamed from: b, reason: collision with root package name */
        static final a f2858b = new a(true);

        /* renamed from: a, reason: collision with root package name */
        private final boolean f2859a;

        private a(boolean z6) {
            this.f2859a = z6;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            boolean z6 = false;
            while (i6 < i8) {
                int a7 = TextDirectionHeuristicsCompat.a(Character.getDirectionality(charSequence.charAt(i6)));
                if (a7 != 0) {
                    if (a7 == 1) {
                        if (!this.f2859a) {
                            return 1;
                        }
                    } else {
                        continue;
                        i6++;
                        z6 = z6;
                    }
                } else if (this.f2859a) {
                    return 0;
                }
                z6 = true;
                i6++;
                z6 = z6;
            }
            if (z6) {
                return this.f2859a ? 1 : 0;
            }
            return 2;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b implements TextDirectionAlgorithm {

        /* renamed from: a, reason: collision with root package name */
        static final b f2860a = new b();

        private b() {
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            int i9 = 2;
            while (i6 < i8 && i9 == 2) {
                i9 = TextDirectionHeuristicsCompat.b(Character.getDirectionality(charSequence.charAt(i6)));
                i6++;
            }
            return i9;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static abstract class c implements TextDirectionHeuristicCompat {

        /* renamed from: a, reason: collision with root package name */
        private final TextDirectionAlgorithm f2861a;

        c(TextDirectionAlgorithm textDirectionAlgorithm) {
            this.f2861a = textDirectionAlgorithm;
        }

        private boolean b(CharSequence charSequence, int i6, int i7) {
            int a7 = this.f2861a.a(charSequence, i6, i7);
            if (a7 == 0) {
                return true;
            }
            if (a7 != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        public boolean isRtl(CharSequence charSequence, int i6, int i7) {
            if (charSequence != null && i6 >= 0 && i7 >= 0 && charSequence.length() - i7 >= i6) {
                if (this.f2861a == null) {
                    return a();
                }
                return b(charSequence, i6, i7);
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class d extends c {

        /* renamed from: b, reason: collision with root package name */
        private final boolean f2862b;

        d(TextDirectionAlgorithm textDirectionAlgorithm, boolean z6) {
            super(textDirectionAlgorithm);
            this.f2862b = z6;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.c
        protected boolean a() {
            return this.f2862b;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class e extends c {

        /* renamed from: b, reason: collision with root package name */
        static final e f2863b = new e();

        e() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.c
        protected boolean a() {
            if (androidx.core.text.e.a(Locale.getDefault()) == 1) {
                return true;
            }
            return false;
        }
    }

    static {
        b bVar = b.f2860a;
        f2854c = new d(bVar, false);
        f2855d = new d(bVar, true);
        f2856e = new d(a.f2858b, false);
        f2857f = e.f2863b;
    }

    static int a(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 != 1 && i6 != 2) {
            return 2;
        }
        return 0;
    }

    static int b(int i6) {
        if (i6 != 0) {
            if (i6 == 1 || i6 == 2) {
                return 0;
            }
            switch (i6) {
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
