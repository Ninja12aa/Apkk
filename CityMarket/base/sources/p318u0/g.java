package p318u0;

import B0.l;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p302t0.e;

/* JADX INFO: compiled from: TypefaceCompatApi26Impl.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f36492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Constructor<?> f36493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f36494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f36495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f36496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f36497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f36498m;

    public g() throws NoSuchMethodException {
        Method methodP;
        Constructor<?> constructor;
        Method methodO;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodO = o(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodP = p(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e10.getClass().getName()), e10);
            methodP = null;
            constructor = null;
            methodO = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f36492g = cls;
        this.f36493h = constructor;
        this.f36494i = methodO;
        this.f36495j = method;
        this.f36496k = method2;
        this.f36497l = method3;
        this.f36498m = methodP;
    }

    public static Method o(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    @Override // p318u0.f, p318u0.l
    public final Typeface a(Context context, e.c cVar, Resources resources, int i10) {
        if (!m()) {
            return super.a(context, cVar, resources, i10);
        }
        Object objN = n();
        if (objN == null) {
            return null;
        }
        for (e.d dVar : cVar.f35989a) {
            if (!j(context, objN, dVar.f35990a, dVar.f35994e, dVar.f35991b, dVar.f35992c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.f35993d))) {
                i(objN);
                return null;
            }
        }
        if (l(objN)) {
            return k(objN);
        }
        return null;
    }

    @Override // p318u0.f, p318u0.l
    public final Typeface b(Context context, @NonNull l[] lVarArr, int i10) {
        Typeface typefaceK;
        boolean zBooleanValue;
        if (lVarArr.length < 1) {
            return null;
        }
        if (!m()) {
            l lVarF = f(i10, lVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(lVarF.f344a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(lVarF.f346c).setItalic(lVarF.f347d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (l lVar : lVarArr) {
            if (lVar.f348e == 0) {
                Uri uri = lVar.f344a;
                if (!map.containsKey(uri)) {
                    map.put(uri, m.e(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objN = n();
        if (objN == null) {
            return null;
        }
        int length = lVarArr.length;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            l lVar2 = lVarArr[i11];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(lVar2.f344a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f36495j.invoke(objN, byteBuffer, Integer.valueOf(lVar2.f345b), null, Integer.valueOf(lVar2.f346c), Integer.valueOf(lVar2.f347d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    i(objN);
                    return null;
                }
                z10 = true;
            }
            i11++;
            z10 = z10;
        }
        if (!z10) {
            i(objN);
            return null;
        }
        if (l(objN) && (typefaceK = k(objN)) != null) {
            return Typeface.create(typefaceK, i10);
        }
        return null;
    }

    @Override // p318u0.l
    public final Typeface d(Context context, Resources resources, int i10, String str, int i11) {
        if (!m()) {
            return super.d(context, resources, i10, str, i11);
        }
        Object objN = n();
        if (objN == null) {
            return null;
        }
        if (!j(context, objN, str, 0, -1, -1, null)) {
            i(objN);
            return null;
        }
        if (l(objN)) {
            return k(objN);
        }
        return null;
    }

    public final void i(Object obj) {
        try {
            this.f36497l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean j(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f36494i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface k(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f36492g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f36498m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean l(Object obj) {
        try {
            return ((Boolean) this.f36496k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean m() {
        Method method = this.f36494i;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object n() {
        try {
            return this.f36493h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method p(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
