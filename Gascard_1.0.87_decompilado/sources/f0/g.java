package f0;

import O2.D6;
import O2.E6;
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

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends D6 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f7380a;

    /* renamed from: b, reason: collision with root package name */
    public static final Constructor f7381b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f7382c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f7383d;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi24Impl", e5.getClass().getName(), e5);
            cls = null;
            method = null;
            method2 = null;
        }
        f7381b = constructor;
        f7380a = cls;
        f7382c = method2;
        f7383d = method;
    }

    public static boolean g(Object obj, ByteBuffer byteBuffer, int i6, int i7, boolean z3) {
        try {
            return ((Boolean) f7382c.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface h(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f7380a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f7383d.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // O2.D6
    public final Typeface a(Context context, e0.e eVar, Resources resources, int i6) {
        Object obj;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = f7381b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            for (e0.f fVar : eVar.f7272a) {
                int i7 = fVar.f7278f;
                File d6 = E6.d(context);
                if (d6 != null) {
                    try {
                        if (E6.b(d6, resources, i7)) {
                            try {
                                fileInputStream = new FileInputStream(d6);
                            } catch (IOException unused2) {
                                mappedByteBuffer = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                if (mappedByteBuffer != null && g(obj, mappedByteBuffer, fVar.f7277e, fVar.f7274b, fVar.f7275c)) {
                                }
                            } finally {
                                break;
                            }
                        }
                    } finally {
                        d6.delete();
                    }
                }
                mappedByteBuffer = null;
                if (mappedByteBuffer != null) {
                }
            }
            return h(obj);
        }
        return null;
    }

    @Override // O2.D6
    public final Typeface b(Context context, k0.g[] gVarArr, int i6) {
        Object obj;
        try {
            obj = f7381b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            int i7 = 0;
            Y.k kVar = new Y.k(0);
            int length = gVarArr.length;
            while (true) {
                if (i7 < length) {
                    k0.g gVar = gVarArr[i7];
                    Uri uri = gVar.f11408a;
                    ByteBuffer byteBuffer = (ByteBuffer) kVar.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = E6.e(context, uri);
                        kVar.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null || !g(obj, byteBuffer, gVar.f11409b, gVar.f11410c, gVar.f11411d)) {
                        break;
                    }
                    i7++;
                } else {
                    Typeface h6 = h(obj);
                    if (h6 != null) {
                        return Typeface.create(h6, i6);
                    }
                }
            }
        }
        return null;
    }
}
