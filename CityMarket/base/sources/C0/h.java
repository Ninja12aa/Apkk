package C0;

import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f937a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f938b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f940d;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f941b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f942a;

        private a(boolean z10) {
            this.f942a = z10;
        }

        @Override // C0.h.c
        public final int a(int i10, CharSequence charSequence) {
            int i11 = 0;
            boolean z10 = false;
            while (true) {
                char c10 = 2;
                boolean z11 = this.f942a;
                if (i11 >= i10) {
                    if (z10) {
                        return z11 ? 1 : 0;
                    }
                    return 2;
                }
                byte directionality = Character.getDirectionality(charSequence.charAt(i11));
                e eVar = h.f937a;
                if (directionality == 0) {
                    c10 = 1;
                } else if (directionality == 1 || directionality == 2) {
                    c10 = 0;
                }
                if (c10 != 0) {
                    if (c10 != 1) {
                        continue;
                    } else if (!z11) {
                        return 1;
                    }
                    i11++;
                    z10 = z10;
                } else if (z11) {
                    return 0;
                }
                z10 = true;
                i11++;
                z10 = z10;
            }
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f943a = new b();

        private b() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        @Override // C0.h.c
        public final int a(int i10, CharSequence charSequence) {
            int i11 = 0;
            i11 = 2;
            for (int i12 = 0; i12 < i10 && i11 == 2; i12++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i12));
                e eVar = h.f937a;
                if (directionality == 0) {
                    i11 = 1;
                    continue;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            i11 = 1;
                            continue;
                        case 16:
                        case 17:
                            break;
                        default:
                            i11 = 2;
                            continue;
                    }
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public interface c {
        int a(int i10, CharSequence charSequence);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static abstract class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f944a;

        public d(c cVar) {
            this.f944a = cVar;
        }

        public abstract boolean a();

        public final boolean b(int i10, CharSequence charSequence) {
            if (charSequence == null || i10 < 0 || charSequence.length() - i10 < 0) {
                throw new IllegalArgumentException();
            }
            c cVar = this.f944a;
            if (cVar == null) {
                return a();
            }
            int iA = cVar.a(i10, charSequence);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f945b;

        public e(c cVar, boolean z10) {
            super(cVar);
            this.f945b = z10;
        }

        @Override // C0.h.d
        public final boolean a() {
            return this.f945b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f946b = 0;

        static {
            new f();
        }

        public f() {
            super(null);
        }

        @Override // C0.h.d
        public final boolean a() {
            return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f943a;
        f939c = new e(bVar, false);
        f940d = new e(bVar, true);
        new e(a.f941b, false);
        int i10 = f.f946b;
    }

    private h() {
    }
}
