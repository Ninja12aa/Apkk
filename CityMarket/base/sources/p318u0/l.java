package p318u0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import p302t0.e;

/* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public final ConcurrentHashMap<Long, e.c> f36499a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    public interface a<T> {
        int a(T t10);

        boolean b(T t10);
    }

    public static <T> T e(T[] tArr, int i10, a<T> aVar) {
        int i11 = (i10 & 1) == 0 ? 400 : 700;
        boolean z10 = (i10 & 2) != 0;
        T t10 = null;
        int i12 = Integer.MAX_VALUE;
        for (T t11 : tArr) {
            int iAbs = (Math.abs(aVar.a(t11) - i11) * 2) + (aVar.b(t11) == z10 ? 0 : 1);
            if (t10 == null || i12 > iAbs) {
                t10 = t11;
                i12 = iAbs;
            }
        }
        return t10;
    }

    public Typeface a(Context context, e.c cVar, Resources resources, int i10) {
        long jLongValue;
        e.d dVar = (e.d) e(cVar.f35989a, i10, new k(this));
        if (dVar == null) {
            return null;
        }
        l lVar = e.f36484a;
        int i11 = dVar.f35995f;
        String str = dVar.f35990a;
        Typeface typefaceD = lVar.d(context, resources, i11, str, i10);
        if (typefaceD != null) {
            e.f36485b.c(e.b(resources, i11, str, 0, i10), typefaceD);
        }
        if (typefaceD == null) {
            jLongValue = 0;
        } else {
            try {
                Field declaredField = Typeface.class.getDeclaredField("native_instance");
                declaredField.setAccessible(true);
                jLongValue = ((Number) declaredField.get(typefaceD)).longValue();
            } catch (IllegalAccessException e10) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e10);
                jLongValue = 0;
            } catch (NoSuchFieldException e11) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e11);
                jLongValue = 0;
            }
        }
        if (jLongValue != 0) {
            this.f36499a.put(Long.valueOf(jLongValue), cVar);
        }
        return typefaceD;
    }

    public Typeface b(Context context, @NonNull B0.l[] lVarArr, int i10) {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (lVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(f(i10, lVarArr).f344a);
            try {
                Typeface typefaceC = c(context, inputStreamOpenInputStream);
                m.a(inputStreamOpenInputStream);
                return typefaceC;
            } catch (IOException unused) {
                m.a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                m.a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface c(Context context, InputStream inputStream) {
        File fileD = m.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (m.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i10, String str, int i11) {
        File fileD = m.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (m.b(fileD, resources, i10)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public B0.l f(int i10, B0.l[] lVarArr) {
        return (B0.l) e(lVarArr, i10, new j(this));
    }
}
