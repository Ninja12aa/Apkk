package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.res.e;
import androidx.core.content.res.h;
import androidx.core.provider.g;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final n f2861a;

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.collection.e f2862b;

    public static class a extends g.c {

        /* renamed from: a, reason: collision with root package name */
        private h.e f2863a;

        public a(h.e eVar) {
            this.f2863a = eVar;
        }

        @Override // androidx.core.provider.g.c
        public void a(int i10) {
            h.e eVar = this.f2863a;
            if (eVar != null) {
                eVar.c(i10);
            }
        }

        @Override // androidx.core.provider.g.c
        public void b(Typeface typeface) {
            h.e eVar = this.f2863a;
            if (eVar != null) {
                eVar.d(typeface);
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f2861a = i10 >= 29 ? new m() : i10 >= 28 ? new l() : i10 >= 26 ? new k() : (i10 < 24 || !j.j()) ? new i() : new j();
        f2862b = new androidx.collection.e(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i10) {
        return f2861a.b(context, cancellationSignal, bVarArr, i10);
    }

    public static Typeface c(Context context, e.b bVar, Resources resources, int i10, String str, int i11, int i12, h.e eVar, Handler handler, boolean z10) {
        Typeface a10;
        if (bVar instanceof e.C0028e) {
            e.C0028e c0028e = (e.C0028e) bVar;
            Typeface g10 = g(c0028e.c());
            if (g10 != null) {
                if (eVar != null) {
                    eVar.callbackSuccessAsync(g10, handler);
                }
                return g10;
            }
            a10 = androidx.core.provider.g.c(context, c0028e.b(), i12, !z10 ? eVar != null : c0028e.a() != 0, z10 ? c0028e.d() : -1, h.e.getHandler(handler), new a(eVar));
        } else {
            a10 = f2861a.a(context, (e.c) bVar, resources, i12);
            if (eVar != null) {
                if (a10 != null) {
                    eVar.callbackSuccessAsync(a10, handler);
                } else {
                    eVar.callbackFailAsync(-3, handler);
                }
            }
        }
        if (a10 != null) {
            f2862b.put(e(resources, i10, str, i11, i12), a10);
        }
        return a10;
    }

    public static Typeface d(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface d10 = f2861a.d(context, resources, i10, str, i12);
        if (d10 != null) {
            f2862b.put(e(resources, i10, str, i11, i12), d10);
        }
        return d10;
    }

    private static String e(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + Soundex.SILENT_MARKER + str + Soundex.SILENT_MARKER + i11 + Soundex.SILENT_MARKER + i10 + Soundex.SILENT_MARKER + i12;
    }

    public static Typeface f(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) f2862b.get(e(resources, i10, str, i11, i12));
    }

    private static Typeface g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
