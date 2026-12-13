package L;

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

/* loaded from: classes.dex */
public class i extends g {

    /* renamed from: o, reason: collision with root package name */
    public final Class f4135o;

    /* renamed from: p, reason: collision with root package name */
    public final Constructor f4136p;

    /* renamed from: q, reason: collision with root package name */
    public final Method f4137q;

    /* renamed from: r, reason: collision with root package name */
    public final Method f4138r;

    /* renamed from: s, reason: collision with root package name */
    public final Method f4139s;

    /* renamed from: t, reason: collision with root package name */
    public final Method f4140t;

    /* renamed from: u, reason: collision with root package name */
    public final Method f4141u;

    public i() {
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
            method2 = N(cls);
            Class cls2 = Integer.TYPE;
            method3 = cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
            method4 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            method5 = O(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e9.getClass().getName()), e9);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f4135o = cls;
        this.f4136p = constructor;
        this.f4137q = method2;
        this.f4138r = method3;
        this.f4139s = method4;
        this.f4140t = method;
        this.f4141u = method5;
    }

    public static Method N(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void I(Object obj) {
        try {
            this.f4140t.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean J(Context context, Object obj, String str, int i9, int i10, int i11, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f4137q.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface K(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f4135o, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f4141u.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean L(Object obj) {
        try {
            return ((Boolean) this.f4139s.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object M() {
        try {
            return this.f4136p.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method O(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // L.g, t2.c
    public final Typeface b(Context context, K.e eVar, Resources resources, int i9) {
        Method method = this.f4137q;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.b(context, eVar, resources, i9);
        }
        Object M8 = M();
        if (M8 != null) {
            K.f[] fVarArr = eVar.f3996a;
            int length = fVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                K.f fVar = fVarArr[i10];
                String str = fVar.f3997a;
                FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(fVar.f4000d);
                Context context2 = context;
                if (!J(context2, M8, str, fVar.f4001e, fVar.f3998b, fVar.f3999c ? 1 : 0, fromFontVariationSettings)) {
                    I(M8);
                    return null;
                }
                i10++;
                context = context2;
            }
            if (L(M8)) {
                return K(M8);
            }
        }
        return null;
    }

    @Override // L.g, t2.c
    public final Typeface c(Context context, R.i[] iVarArr, int i9) {
        Typeface K8;
        boolean z8;
        if (iVarArr.length >= 1) {
            Method method = this.f4137q;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            if (method != null) {
                HashMap hashMap = new HashMap();
                for (R.i iVar : iVarArr) {
                    if (iVar.f5657f == 0) {
                        Uri uri = iVar.f5652a;
                        if (!hashMap.containsKey(uri)) {
                            hashMap.put(uri, u2.i.z(context, uri));
                        }
                    }
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Object M8 = M();
                if (M8 != null) {
                    int length = iVarArr.length;
                    int i10 = 0;
                    boolean z9 = false;
                    while (i10 < length) {
                        R.i iVar2 = iVarArr[i10];
                        ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(iVar2.f5652a);
                        if (byteBuffer != null) {
                            try {
                                z8 = ((Boolean) this.f4138r.invoke(M8, byteBuffer, Integer.valueOf(iVar2.f5653b), null, Integer.valueOf(iVar2.f5654c), Integer.valueOf(iVar2.f5655d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                z8 = false;
                            }
                            if (!z8) {
                                I(M8);
                                return null;
                            }
                            z9 = true;
                        }
                        i10++;
                        z9 = z9;
                    }
                    if (!z9) {
                        I(M8);
                        return null;
                    }
                    if (L(M8) && (K8 = K(M8)) != null) {
                        return Typeface.create(K8, i9);
                    }
                }
            } else {
                R.i j9 = j(iVarArr, i9);
                try {
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(j9.f5652a, "r", null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(j9.f5654c).setItalic(j9.f5655d).build();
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

    @Override // t2.c
    public final Typeface f(Context context, Resources resources, int i9, String str, int i10) {
        Method method = this.f4137q;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.f(context, resources, i9, str, i10);
        }
        Object M8 = M();
        if (M8 != null) {
            if (!J(context, M8, str, 0, -1, -1, null)) {
                I(M8);
                return null;
            }
            if (L(M8)) {
                return K(M8);
            }
        }
        return null;
    }
}
