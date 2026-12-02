package f0;

import O2.D6;
import O2.E6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class f extends D6 {

    /* renamed from: a, reason: collision with root package name */
    public static Class f7375a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Constructor f7376b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Method f7377c = null;

    /* renamed from: d, reason: collision with root package name */
    public static Method f7378d = null;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f7379e = false;

    public static boolean g(Object obj, String str, int i6, boolean z3) {
        h();
        try {
            return ((Boolean) f7377c.invoke(obj, str, Integer.valueOf(i6), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static void h() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f7379e) {
            return;
        }
        f7379e = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi21Impl", e5.getClass().getName(), e5);
            method = null;
            cls = null;
            method2 = null;
        }
        f7376b = constructor;
        f7375a = cls;
        f7377c = method2;
        f7378d = method;
    }

    @Override // O2.D6
    public Typeface a(Context context, e0.e eVar, Resources resources, int i6) {
        h();
        try {
            Object newInstance = f7376b.newInstance(null);
            for (e0.f fVar : eVar.f7272a) {
                File d6 = E6.d(context);
                if (d6 == null) {
                    return null;
                }
                try {
                    if (!E6.b(d6, resources, fVar.f7278f)) {
                        return null;
                    }
                    if (!g(newInstance, d6.getPath(), fVar.f7274b, fVar.f7275c)) {
                        return null;
                    }
                    d6.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    d6.delete();
                }
            }
            h();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) f7375a, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f7378d.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // O2.D6
    public Typeface b(Context context, k0.g[] gVarArr, int i6) {
        File file;
        String readlink;
        if (gVarArr.length >= 1) {
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(f(gVarArr, i6).f11408a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                } else {
                    try {
                        try {
                            readlink = Os.readlink("/proc/self/fd/" + openFileDescriptor.getFd());
                        } catch (Throwable th) {
                            try {
                                openFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    try {
                        if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                            file = new File(readlink);
                            if (file != null && file.canRead()) {
                                Typeface createFromFile = Typeface.createFromFile(file);
                                openFileDescriptor.close();
                                return createFromFile;
                            }
                            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                            Typeface d6 = d(context, fileInputStream);
                            fileInputStream.close();
                            openFileDescriptor.close();
                            return d6;
                        }
                        Typeface d62 = d(context, fileInputStream);
                        fileInputStream.close();
                        openFileDescriptor.close();
                        return d62;
                    } finally {
                    }
                    file = null;
                    if (file != null) {
                        Typeface createFromFile2 = Typeface.createFromFile(file);
                        openFileDescriptor.close();
                        return createFromFile2;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(openFileDescriptor.getFileDescriptor());
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
