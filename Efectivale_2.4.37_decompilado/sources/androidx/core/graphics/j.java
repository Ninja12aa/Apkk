package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class j extends TypefaceCompatBaseImpl {

    /* renamed from: b, reason: collision with root package name */
    private static Class f2761b = null;

    /* renamed from: c, reason: collision with root package name */
    private static Constructor f2762c = null;

    /* renamed from: d, reason: collision with root package name */
    private static Method f2763d = null;

    /* renamed from: e, reason: collision with root package name */
    private static Method f2764e = null;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f2765f = false;

    private static boolean h(Object obj, String str, int i6, boolean z6) {
        k();
        try {
            try {
                return ((Boolean) f2763d.invoke(obj, str, Integer.valueOf(i6), Boolean.valueOf(z6))).booleanValue();
            } catch (InvocationTargetException e6) {
                e = e6;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e7) {
            e = e7;
        }
    }

    private static Typeface i(Object obj) {
        k();
        try {
            Object newInstance = Array.newInstance((Class<?>) f2761b, 1);
            Array.set(newInstance, 0, obj);
            try {
                return (Typeface) f2764e.invoke(null, newInstance);
            } catch (InvocationTargetException e6) {
                e = e6;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e7) {
            e = e7;
        }
    }

    private File j(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void k() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f2765f) {
            return;
        }
        f2765f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi21Impl", e6.getClass().getName(), e6);
            method = null;
            cls = null;
            method2 = null;
        }
        f2762c = constructor;
        f2761b = cls;
        f2763d = method2;
        f2764e = method;
    }

    private static Object l() {
        k();
        try {
            return f2762c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface a(Context context, FontResourcesParserCompat.b bVar, Resources resources, int i6) {
        Object l6 = l();
        for (FontResourcesParserCompat.c cVar : bVar.a()) {
            File e6 = o.e(context);
            if (e6 == null) {
                return null;
            }
            try {
                if (!o.c(e6, resources, cVar.b())) {
                    return null;
                }
                if (!h(l6, e6.getPath(), cVar.e(), cVar.f())) {
                    return null;
                }
                e6.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                e6.delete();
            }
        }
        return i(l6);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.b[] bVarArr, int i6) {
        FileInputStream fileInputStream;
        Typeface c7;
        if (bVarArr.length < 1) {
            return null;
        }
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
                File j6 = j(openFileDescriptor);
                try {
                    if (j6 != null && j6.canRead()) {
                        c7 = Typeface.createFromFile(j6);
                        openFileDescriptor.close();
                        return c7;
                    }
                    c7 = super.c(context, fileInputStream);
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return c7;
                } finally {
                }
                fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            } catch (Throwable th) {
                try {
                    openFileDescriptor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
