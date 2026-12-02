package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l extends j {

    /* renamed from: g, reason: collision with root package name */
    protected final Class f2770g;

    /* renamed from: h, reason: collision with root package name */
    protected final Constructor f2771h;

    /* renamed from: i, reason: collision with root package name */
    protected final Method f2772i;

    /* renamed from: j, reason: collision with root package name */
    protected final Method f2773j;

    /* renamed from: k, reason: collision with root package name */
    protected final Method f2774k;

    /* renamed from: l, reason: collision with root package name */
    protected final Method f2775l;

    /* renamed from: m, reason: collision with root package name */
    protected final Method f2776m;

    public l() {
        Class cls;
        Constructor constructor;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = v();
            constructor = w(cls);
            method = s(cls);
            method2 = t(cls);
            method3 = x(cls);
            method4 = r(cls);
            method5 = u(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e6.getClass().getName(), e6);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f2770g = cls;
        this.f2771h = constructor;
        this.f2772i = method;
        this.f2773j = method2;
        this.f2774k = method3;
        this.f2775l = method4;
        this.f2776m = method5;
    }

    private Object l() {
        try {
            return this.f2771h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void m(Object obj) {
        try {
            this.f2775l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean n(Context context, Object obj, String str, int i6, int i7, int i8, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2772i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean o(Object obj, ByteBuffer byteBuffer, int i6, int i7, int i8) {
        try {
            return ((Boolean) this.f2773j.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Integer.valueOf(i8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean p(Object obj) {
        try {
            return ((Boolean) this.f2774k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean q() {
        if (this.f2772i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (this.f2772i != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.graphics.j, androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface a(Context context, FontResourcesParserCompat.b bVar, Resources resources, int i6) {
        if (!q()) {
            return super.a(context, bVar, resources, i6);
        }
        Object l6 = l();
        if (l6 == null) {
            return null;
        }
        FontResourcesParserCompat.c[] a7 = bVar.a();
        int length = a7.length;
        int i7 = 0;
        while (i7 < length) {
            FontResourcesParserCompat.c cVar = a7[i7];
            Context context2 = context;
            if (!n(context2, l6, cVar.a(), cVar.c(), cVar.e(), cVar.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.d()))) {
                m(l6);
                return null;
            }
            i7++;
            context = context2;
        }
        if (!p(l6)) {
            return null;
        }
        return i(l6);
    }

    @Override // androidx.core.graphics.j, androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.b[] bVarArr, int i6) {
        Typeface i7;
        Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!q()) {
            FontsContractCompat.b g6 = g(bVarArr, i6);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(g6.d(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(g6.e()).setItalic(g6.f()).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map h6 = o.h(context, bVarArr, cancellationSignal);
            Object l6 = l();
            if (l6 == null) {
                return null;
            }
            int length = bVarArr.length;
            int i8 = 0;
            boolean z6 = false;
            while (i8 < length) {
                FontsContractCompat.b bVar = bVarArr[i8];
                ByteBuffer byteBuffer = (ByteBuffer) h6.get(bVar.d());
                if (byteBuffer == null) {
                    obj = l6;
                } else {
                    boolean o6 = o(l6, byteBuffer, bVar.c(), bVar.e(), bVar.f() ? 1 : 0);
                    obj = l6;
                    if (!o6) {
                        m(obj);
                        return null;
                    }
                    z6 = true;
                }
                i8++;
                l6 = obj;
                z6 = z6;
            }
            Object obj2 = l6;
            if (!z6) {
                m(obj2);
                return null;
            }
            if (!p(obj2) || (i7 = i(obj2)) == null) {
                return null;
            }
            return Typeface.create(i7, i6);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        if (!q()) {
            return super.d(context, resources, i6, str, i7);
        }
        Object l6 = l();
        if (l6 == null) {
            return null;
        }
        if (!n(context, l6, str, 0, -1, -1, null)) {
            m(l6);
            return null;
        }
        if (!p(l6)) {
            return null;
        }
        return i(l6);
    }

    protected Typeface i(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f2770g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f2776m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method r(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    protected Method s(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method t(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method u(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class v() {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor w(Class cls) {
        return cls.getConstructor(null);
    }

    protected Method x(Class cls) {
        return cls.getMethod("freeze", null);
    }
}
