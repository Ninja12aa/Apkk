package o0;

import Y2.AbstractC0375b0;
import Y2.AbstractC0384c0;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import h0.C1439j;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public final class e extends AbstractC0375b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f11408a;

    /* renamed from: b, reason: collision with root package name */
    public static final Constructor f11409b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f11410c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f11411d;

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
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi24Impl", e6.getClass().getName(), e6);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
        }
        f11409b = constructor;
        f11408a = cls;
        f11410c = method;
        f11411d = method2;
    }

    public static boolean f(Object obj, ByteBuffer byteBuffer, int i5, int i6, boolean z2) {
        try {
            return ((Boolean) f11410c.invoke(obj, byteBuffer, Integer.valueOf(i5), null, Integer.valueOf(i6), Boolean.valueOf(z2))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface g(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f11408a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f11411d.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068 A[SYNTHETIC] */
    @Override // Y2.AbstractC0375b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Typeface a(android.content.Context r17, n0.C1626e r18, android.content.res.Resources r19, int r20) {
        /*
            r16 = this;
            r1 = 0
            r0 = 0
            java.lang.reflect.Constructor r2 = o0.e.f11409b     // Catch: java.lang.Throwable -> Lb
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Lb
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Throwable -> Lb
            goto Lc
        Lb:
            r2 = r1
        Lc:
            if (r2 != 0) goto Lf
            goto L68
        Lf:
            r3 = r18
            n0.f[] r3 = r3.f11248a
            int r4 = r3.length
            r5 = r0
        L15:
            if (r5 >= r4) goto L71
            r6 = r3[r5]
            int r0 = r6.f11254f
            java.io.File r7 = Y2.AbstractC0384c0.c(r17)
            if (r7 != 0) goto L25
            r8 = r19
        L23:
            r0 = r1
            goto L59
        L25:
            r8 = r19
            boolean r0 = Y2.AbstractC0384c0.a(r7, r8, r0)     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L31
            r7.delete()
            goto L23
        L31:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
            r9.<init>(r7)     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
            java.nio.channels.FileChannel r10 = r9.getChannel()     // Catch: java.lang.Throwable -> L4a
            long r14 = r10.size()     // Catch: java.lang.Throwable -> L4a
            java.nio.channels.FileChannel$MapMode r11 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L4a
            r12 = 0
            java.nio.MappedByteBuffer r0 = r10.map(r11, r12, r14)     // Catch: java.lang.Throwable -> L4a
            r9.close()     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
            goto L56
        L4a:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch: java.lang.Throwable -> L50
            goto L54
        L50:
            r0 = move-exception
            r10.addSuppressed(r0)     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
        L54:
            throw r10     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
        L55:
            r0 = r1
        L56:
            r7.delete()
        L59:
            if (r0 != 0) goto L5c
            goto L68
        L5c:
            int r7 = r6.f11250b
            boolean r9 = r6.f11251c
            int r6 = r6.f11253e
            boolean r0 = f(r2, r0, r6, r7, r9)
            if (r0 != 0) goto L69
        L68:
            return r1
        L69:
            int r5 = r5 + 1
            goto L15
        L6c:
            r0 = move-exception
            r7.delete()
            throw r0
        L71:
            android.graphics.Typeface r0 = g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.e.a(android.content.Context, n0.e, android.content.res.Resources, int):android.graphics.Typeface");
    }

    @Override // Y2.AbstractC0375b0
    public final Typeface b(Context context, t0.g[] gVarArr, int i5) {
        Object obj;
        int i6 = 0;
        try {
            obj = f11409b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            C1439j c1439j = new C1439j(0);
            int length = gVarArr.length;
            while (true) {
                if (i6 >= length) {
                    Typeface g2 = g(obj);
                    if (g2 != null) {
                        return Typeface.create(g2, i5);
                    }
                } else {
                    t0.g gVar = gVarArr[i6];
                    Uri uri = gVar.f11802a;
                    ByteBuffer byteBuffer = (ByteBuffer) c1439j.get(uri);
                    if (byteBuffer == null) {
                        byteBuffer = AbstractC0384c0.d(context, uri);
                        c1439j.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null) {
                        break;
                    }
                    if (!f(obj, byteBuffer, gVar.f11803b, gVar.f11804c, gVar.f11805d)) {
                        break;
                    }
                    i6++;
                }
            }
        }
        return null;
    }
}
