package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class k extends TypefaceCompatBaseImpl {

    /* renamed from: b, reason: collision with root package name */
    private static final Class f2766b;

    /* renamed from: c, reason: collision with root package name */
    private static final Constructor f2767c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f2768d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f2769e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi24Impl", e6.getClass().getName(), e6);
            cls = null;
            method = null;
            method2 = null;
        }
        f2767c = constructor;
        f2766b = cls;
        f2768d = method2;
        f2769e = method;
    }

    private static boolean h(Object obj, ByteBuffer byteBuffer, int i6, int i7, boolean z6) {
        try {
            return ((Boolean) f2768d.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Boolean.valueOf(z6))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface i(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f2766b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f2769e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean j() {
        Method method = f2768d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        if (method != null) {
            return true;
        }
        return false;
    }

    private static Object k() {
        try {
            return f2767c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface a(Context context, FontResourcesParserCompat.b bVar, Resources resources, int i6) {
        Object k6 = k();
        if (k6 == null) {
            return null;
        }
        for (FontResourcesParserCompat.c cVar : bVar.a()) {
            ByteBuffer b7 = o.b(context, resources, cVar.b());
            if (b7 == null || !h(k6, b7, cVar.c(), cVar.e(), cVar.f())) {
                return null;
            }
        }
        return i(k6);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.b[] bVarArr, int i6) {
        Object k6 = k();
        if (k6 == null) {
            return null;
        }
        k.g gVar = new k.g();
        for (FontsContractCompat.b bVar : bVarArr) {
            Uri d6 = bVar.d();
            ByteBuffer byteBuffer = (ByteBuffer) gVar.get(d6);
            if (byteBuffer == null) {
                byteBuffer = o.f(context, cancellationSignal, d6);
                gVar.put(d6, byteBuffer);
            }
            if (byteBuffer == null || !h(k6, byteBuffer, bVar.c(), bVar.e(), bVar.f())) {
                return null;
            }
        }
        Typeface i7 = i(k6);
        if (i7 == null) {
            return null;
        }
        return Typeface.create(i7, i6);
    }
}
