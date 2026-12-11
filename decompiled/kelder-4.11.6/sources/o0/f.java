package o0;

import Y2.AbstractC0375b0;
import Y2.AbstractC0384c0;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n0.C1626e;
import n0.C1627f;

/* loaded from: classes.dex */
public class f extends d {

    /* renamed from: f, reason: collision with root package name */
    public final Class f11412f;

    /* renamed from: g, reason: collision with root package name */
    public final Constructor f11413g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f11414h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f11415i;
    public final Method j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f11416k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f11417l;

    public f() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = m(cls);
            Class cls2 = Integer.TYPE;
            method3 = cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
            method4 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            method5 = n(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e6.getClass().getName()), e6);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f11412f = cls;
        this.f11413g = constructor;
        this.f11414h = method2;
        this.f11415i = method3;
        this.j = method4;
        this.f11416k = method;
        this.f11417l = method5;
    }

    public static Method m(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    @Override // o0.d, Y2.AbstractC0375b0
    public final Typeface a(Context context, C1626e c1626e, Resources resources, int i5) {
        Method method = this.f11414h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.a(context, c1626e, resources, i5);
        }
        Object l6 = l();
        if (l6 != null) {
            C1627f[] c1627fArr = c1626e.f11248a;
            int length = c1627fArr.length;
            int i6 = 0;
            while (i6 < length) {
                C1627f c1627f = c1627fArr[i6];
                String str = c1627f.f11249a;
                FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(c1627f.f11252d);
                Context context2 = context;
                if (!i(context2, l6, str, c1627f.f11253e, c1627f.f11250b, c1627f.f11251c ? 1 : 0, fromFontVariationSettings)) {
                    h(l6);
                    return null;
                }
                i6++;
                context = context2;
            }
            if (k(l6)) {
                return j(l6);
            }
        }
        return null;
    }

    @Override // o0.d, Y2.AbstractC0375b0
    public final Typeface b(Context context, t0.g[] gVarArr, int i5) {
        Typeface j;
        boolean z2;
        if (gVarArr.length >= 1) {
            Method method = this.f11414h;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            if (method != null) {
                HashMap hashMap = new HashMap();
                for (t0.g gVar : gVarArr) {
                    if (gVar.f11807f == 0) {
                        Uri uri = gVar.f11802a;
                        if (!hashMap.containsKey(uri)) {
                            hashMap.put(uri, AbstractC0384c0.d(context, uri));
                        }
                    }
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Object l6 = l();
                if (l6 != null) {
                    int length = gVarArr.length;
                    int i6 = 0;
                    boolean z6 = false;
                    while (i6 < length) {
                        t0.g gVar2 = gVarArr[i6];
                        ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(gVar2.f11802a);
                        if (byteBuffer != null) {
                            try {
                                z2 = ((Boolean) this.f11415i.invoke(l6, byteBuffer, Integer.valueOf(gVar2.f11803b), null, Integer.valueOf(gVar2.f11804c), Integer.valueOf(gVar2.f11805d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                z2 = false;
                            }
                            if (!z2) {
                                h(l6);
                                return null;
                            }
                            z6 = true;
                        }
                        i6++;
                        z6 = z6;
                    }
                    if (!z6) {
                        h(l6);
                        return null;
                    }
                    if (k(l6) && (j = j(l6)) != null) {
                        return Typeface.create(j, i5);
                    }
                }
            } else {
                t0.g e6 = AbstractC0375b0.e(gVarArr, i5);
                try {
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(e6.f11802a, "r", null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(e6.f11804c).setItalic(e6.f11805d).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return null;
    }

    @Override // Y2.AbstractC0375b0
    public final Typeface d(Context context, Resources resources, int i5, String str, int i6) {
        Method method = this.f11414h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.d(context, resources, i5, str, i6);
        }
        Object l6 = l();
        if (l6 != null) {
            if (!i(context, l6, str, 0, -1, -1, null)) {
                h(l6);
                return null;
            }
            if (k(l6)) {
                return j(l6);
            }
        }
        return null;
    }

    public final void h(Object obj) {
        try {
            this.f11416k.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean i(Context context, Object obj, String str, int i5, int i6, int i7, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f11414h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f11412f, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f11417l.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k(Object obj) {
        try {
            return ((Boolean) this.j.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object l() {
        try {
            return this.f11413g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method n(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
