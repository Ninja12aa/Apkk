package L;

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

/* loaded from: classes.dex */
public class g extends t2.c {

    /* renamed from: j, reason: collision with root package name */
    public static Class f4130j = null;

    /* renamed from: k, reason: collision with root package name */
    public static Constructor f4131k = null;
    public static Method l = null;
    public static Method m = null;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f4132n = false;

    public static boolean G(Object obj, String str, int i9, boolean z8) {
        H();
        try {
            return ((Boolean) l.invoke(obj, str, Integer.valueOf(i9), Boolean.valueOf(z8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    public static void H() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f4132n) {
            return;
        }
        f4132n = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi21Impl", e9.getClass().getName(), e9);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f4131k = constructor;
        f4130j = cls;
        l = method2;
        m = method;
    }

    @Override // t2.c
    public Typeface b(Context context, K.e eVar, Resources resources, int i9) {
        H();
        try {
            Object newInstance = f4131k.newInstance(new Object[0]);
            for (K.f fVar : eVar.f3996a) {
                File v9 = u2.i.v(context);
                if (v9 == null) {
                    return null;
                }
                try {
                    if (!u2.i.p(v9, resources, fVar.f4002f)) {
                        return null;
                    }
                    if (!G(newInstance, v9.getPath(), fVar.f3998b, fVar.f3999c)) {
                        return null;
                    }
                    v9.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    v9.delete();
                }
            }
            H();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) f4130j, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) m.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e9) {
                throw new RuntimeException(e9);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // t2.c
    public Typeface c(Context context, R.i[] iVarArr, int i9) {
        File file;
        String readlink;
        if (iVarArr.length >= 1) {
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(j(iVarArr, i9).f5652a, "r", null);
                if (openFileDescriptor != null) {
                    try {
                        try {
                            readlink = Os.readlink("/proc/self/fd/" + openFileDescriptor.getFd());
                        } finally {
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
                            Typeface e9 = e(context, fileInputStream);
                            fileInputStream.close();
                            openFileDescriptor.close();
                            return e9;
                        }
                        Typeface e92 = e(context, fileInputStream);
                        fileInputStream.close();
                        openFileDescriptor.close();
                        return e92;
                    } finally {
                    }
                    file = null;
                    if (file != null) {
                        Typeface createFromFile2 = Typeface.createFromFile(file);
                        openFileDescriptor.close();
                        return createFromFile2;
                    }
                    FileInputStream fileInputStream2 = new FileInputStream(openFileDescriptor.getFileDescriptor());
                } else if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
