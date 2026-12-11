package Y2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.google.firebase.perf.util.Constants;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import n0.C1626e;

/* renamed from: Y2.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0375b0 {
    public AbstractC0375b0() {
        new ConcurrentHashMap();
    }

    public static t0.g e(t0.g[] gVarArr, int i5) {
        int i6 = (i5 & 1) == 0 ? 400 : Constants.FROZEN_FRAME_TIME;
        boolean z2 = (i5 & 2) != 0;
        t0.g gVar = null;
        int i7 = Integer.MAX_VALUE;
        for (t0.g gVar2 : gVarArr) {
            int abs = (Math.abs(gVar2.f11804c - i6) * 2) + (gVar2.f11805d == z2 ? 0 : 1);
            if (gVar == null || i7 > abs) {
                gVar = gVar2;
                i7 = abs;
            }
        }
        return gVar;
    }

    public abstract Typeface a(Context context, C1626e c1626e, Resources resources, int i5);

    public abstract Typeface b(Context context, t0.g[] gVarArr, int i5);

    public Typeface c(Context context, List list, int i5) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i5, String str, int i6) {
        File c6 = AbstractC0384c0.c(context);
        if (c6 == null) {
            return null;
        }
        try {
            if (AbstractC0384c0.a(c6, resources, i5)) {
                return Typeface.createFromFile(c6.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            c6.delete();
        }
    }
}
