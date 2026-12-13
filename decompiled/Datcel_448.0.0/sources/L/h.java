package L;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import x.C1432j;

/* loaded from: classes.dex */
public final class h extends t2.c {

    /* renamed from: j, reason: collision with root package name */
    public static final Class f4133j;

    /* renamed from: k, reason: collision with root package name */
    public static final Constructor f4134k;
    public static final Method l;
    public static final Method m;

    static {
        Class<?> cls;
        Constructor<?> constructor;
        Method method;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class cls2 = Integer.TYPE;
            method = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi24Impl", e9.getClass().getName(), e9);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
        }
        f4134k = constructor;
        f4133j = cls;
        l = method;
        m = method2;
    }

    public static boolean G(Object obj, ByteBuffer byteBuffer, int i9, int i10, boolean z8) {
        try {
            return ((Boolean) l.invoke(obj, byteBuffer, Integer.valueOf(i9), null, Integer.valueOf(i10), Boolean.valueOf(z8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface H(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f4133j, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) m.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068 A[SYNTHETIC] */
    @Override // t2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface b(Context context, K.e eVar, Resources resources, int i9) {
        Object obj;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = f4134k.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            for (K.f fVar : eVar.f3996a) {
                int i10 = fVar.f4002f;
                File v9 = u2.i.v(context);
                if (v9 != null) {
                    try {
                        if (u2.i.p(v9, resources, i10)) {
                            try {
                                fileInputStream = new FileInputStream(v9);
                            } catch (IOException unused2) {
                                mappedByteBuffer = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                if (mappedByteBuffer == null) {
                                    if (G(obj, mappedByteBuffer, fVar.f4001e, fVar.f3998b, fVar.f3999c)) {
                                    }
                                }
                            } finally {
                            }
                        }
                    } finally {
                        v9.delete();
                    }
                }
                mappedByteBuffer = null;
                if (mappedByteBuffer == null) {
                }
            }
            return H(obj);
        }
        return null;
    }

    @Override // t2.c
    public final Typeface c(Context context, R.i[] iVarArr, int i9) {
        Object obj;
        int i10 = 0;
        try {
            obj = f4134k.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            C1432j c1432j = new C1432j(0);
            int length = iVarArr.length;
            while (true) {
                if (i10 >= length) {
                    Typeface H8 = H(obj);
                    if (H8 != null) {
                        return Typeface.create(H8, i9);
                    }
                } else {
                    R.i iVar = iVarArr[i10];
                    Uri uri = iVar.f5652a;
                    ByteBuffer byteBuffer = (ByteBuffer) c1432j.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = u2.i.z(context, uri);
                        c1432j.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null) {
                        break;
                    }
                    if (!G(obj, byteBuffer, iVar.f5653b, iVar.f5654c, iVar.f5655d)) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return null;
    }
}
