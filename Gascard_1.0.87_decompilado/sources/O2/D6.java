package O2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.InputStream;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class D6 {
    public D6() {
        new ConcurrentHashMap();
    }

    public abstract Typeface a(Context context, e0.e eVar, Resources resources, int i6);

    public abstract Typeface b(Context context, k0.g[] gVarArr, int i6);

    public Typeface c(Context context, List list, int i6) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, InputStream inputStream) {
        File d6 = E6.d(context);
        if (d6 == null) {
            return null;
        }
        try {
            if (!E6.c(d6, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(d6.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            d6.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i6, String str, int i7) {
        File d6 = E6.d(context);
        if (d6 == null) {
            return null;
        }
        try {
            if (!E6.b(d6, resources, i6)) {
                return null;
            }
            return Typeface.createFromFile(d6.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            d6.delete();
        }
    }

    public k0.g f(k0.g[] gVarArr, int i6) {
        int i7;
        boolean z3;
        int i8;
        if ((i6 & 1) == 0) {
            i7 = 400;
        } else {
            i7 = 700;
        }
        if ((i6 & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        k0.g gVar = null;
        int i9 = Integer.MAX_VALUE;
        for (k0.g gVar2 : gVarArr) {
            int abs = Math.abs(gVar2.f11410c - i7) * 2;
            if (gVar2.f11411d == z3) {
                i8 = 0;
            } else {
                i8 = 1;
            }
            int i10 = abs + i8;
            if (gVar == null || i9 > i10) {
                gVar = gVar2;
                i9 = i10;
            }
        }
        return gVar;
    }
}
