package f0;

import O2.E6;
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

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class h extends f {

    /* renamed from: f, reason: collision with root package name */
    public final Class f7384f;

    /* renamed from: g, reason: collision with root package name */
    public final Constructor f7385g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f7386h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f7387i;
    public final Method j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f7388k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f7389l;

    public h() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = l(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = m(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e5.getClass().getName()), e5);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f7384f = cls;
        this.f7385g = constructor;
        this.f7386h = method2;
        this.f7387i = method3;
        this.j = method4;
        this.f7388k = method5;
        this.f7389l = method;
    }

    public static Method l(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // f0.f, O2.D6
    public final Typeface a(Context context, e0.e eVar, Resources resources, int i6) {
        Object obj;
        Method method = this.f7386h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                obj = this.f7385g.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                obj = null;
            }
            if (obj != null) {
                e0.f[] fVarArr = eVar.f7272a;
                int length = fVarArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        e0.f fVar = fVarArr[i7];
                        Context context2 = context;
                        if (!i(context2, obj, fVar.f7273a, fVar.f7277e, fVar.f7274b, fVar.f7275c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fVar.f7276d))) {
                            try {
                                this.f7388k.invoke(obj, null);
                                break;
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        } else {
                            i7++;
                            context = context2;
                        }
                    } else if (k(obj)) {
                        return j(obj);
                    }
                }
            }
            return null;
        }
        return super.a(context, eVar, resources, i6);
    }

    @Override // f0.f, O2.D6
    public final Typeface b(Context context, k0.g[] gVarArr, int i6) {
        Object obj;
        Typeface j;
        boolean z3;
        if (gVarArr.length >= 1) {
            Method method = this.f7386h;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap hashMap = new HashMap();
                    for (k0.g gVar : gVarArr) {
                        if (gVar.f11413f == 0) {
                            Uri uri = gVar.f11408a;
                            if (!hashMap.containsKey(uri)) {
                                hashMap.put(uri, E6.e(context, uri));
                            }
                        }
                    }
                    Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                    try {
                        obj = this.f7385g.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        obj = null;
                    }
                    if (obj != null) {
                        int length = gVarArr.length;
                        int i7 = 0;
                        boolean z4 = false;
                        while (true) {
                            Method method2 = this.f7388k;
                            if (i7 < length) {
                                k0.g gVar2 = gVarArr[i7];
                                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(gVar2.f11408a);
                                if (byteBuffer != null) {
                                    try {
                                        z3 = ((Boolean) this.f7387i.invoke(obj, byteBuffer, Integer.valueOf(gVar2.f11409b), null, Integer.valueOf(gVar2.f11410c), Integer.valueOf(gVar2.f11411d ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        method2.invoke(obj, null);
                                        break;
                                    }
                                    z4 = true;
                                }
                                i7++;
                                z4 = z4;
                            } else if (!z4) {
                                method2.invoke(obj, null);
                            } else if (k(obj) && (j = j(obj)) != null) {
                                return Typeface.create(j, i6);
                            }
                        }
                    }
                } else {
                    k0.g f2 = f(gVarArr, i6);
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(f2.f11408a, "r", null);
                    if (openFileDescriptor == null) {
                        if (openFileDescriptor != null) {
                            openFileDescriptor.close();
                            return null;
                        }
                    } else {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(f2.f11410c).setItalic(f2.f11411d).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // O2.D6
    public final Typeface e(Context context, Resources resources, int i6, String str, int i7) {
        Object obj;
        Method method = this.f7386h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                obj = this.f7385g.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                obj = null;
            }
            if (obj != null) {
                if (!i(context, obj, str, 0, -1, -1, null)) {
                    try {
                        this.f7388k.invoke(obj, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else if (k(obj)) {
                    return j(obj);
                }
            }
            return null;
        }
        return super.e(context, resources, i6, str, i7);
    }

    public final boolean i(Context context, Object obj, String str, int i6, int i7, int i8, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f7386h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f7384f, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f7389l.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k(Object obj) {
        try {
            return ((Boolean) this.j.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method m(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
