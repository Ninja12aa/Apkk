package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.g;
import androidx.core.provider.FontsContractCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static final TypefaceCompatBaseImpl f2758a;

    /* renamed from: b, reason: collision with root package name */
    private static final k.e f2759b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends FontsContractCompat.FontRequestCallback {

        /* renamed from: a, reason: collision with root package name */
        private g.e f2760a;

        public a(g.e eVar) {
            this.f2760a = eVar;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void a(int i6) {
            g.e eVar = this.f2760a;
            if (eVar != null) {
                eVar.f(i6);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void b(Typeface typeface) {
            g.e eVar = this.f2760a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            f2758a = new n();
        } else if (i6 >= 28) {
            f2758a = new m();
        } else if (i6 >= 26) {
            f2758a = new l();
        } else if (i6 >= 24 && k.j()) {
            f2758a = new k();
        } else {
            f2758a = new j();
        }
        f2759b = new k.e(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i6) {
        if (context != null) {
            return Typeface.create(typeface, i6);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.b[] bVarArr, int i6) {
        return f2758a.b(context, cancellationSignal, bVarArr, i6);
    }

    public static Typeface c(Context context, FontResourcesParserCompat.FamilyResourceEntry familyResourceEntry, Resources resources, int i6, String str, int i7, int i8, g.e eVar, Handler handler, boolean z6) {
        Typeface a7;
        boolean z7;
        int i9;
        if (familyResourceEntry instanceof FontResourcesParserCompat.d) {
            FontResourcesParserCompat.d dVar = (FontResourcesParserCompat.d) familyResourceEntry;
            Typeface g6 = g(dVar.c());
            if (g6 != null) {
                if (eVar != null) {
                    eVar.d(g6, handler);
                }
                return g6;
            }
            if (!z6 ? eVar == null : dVar.a() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6) {
                i9 = dVar.d();
            } else {
                i9 = -1;
            }
            a7 = FontsContractCompat.c(context, dVar.b(), i8, z7, i9, g.e.e(handler), new a(eVar));
        } else {
            a7 = f2758a.a(context, (FontResourcesParserCompat.b) familyResourceEntry, resources, i8);
            if (eVar != null) {
                if (a7 != null) {
                    eVar.d(a7, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (a7 != null) {
            f2759b.d(e(resources, i6, str, i7, i8), a7);
        }
        return a7;
    }

    public static Typeface d(Context context, Resources resources, int i6, String str, int i7, int i8) {
        Typeface d6 = f2758a.d(context, resources, i6, str, i8);
        if (d6 != null) {
            f2759b.d(e(resources, i6, str, i7, i8), d6);
        }
        return d6;
    }

    private static String e(Resources resources, int i6, String str, int i7, int i8) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i7 + '-' + i6 + '-' + i8;
    }

    public static Typeface f(Resources resources, int i6, String str, int i7, int i8) {
        return (Typeface) f2759b.c(e(resources, i6, str, i7, i8));
    }

    private static Typeface g(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }
}
