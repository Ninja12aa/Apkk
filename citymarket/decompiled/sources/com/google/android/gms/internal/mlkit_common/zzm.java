package com.google.android.gms.internal.mlkit_common;

import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzm {
    private static final Method zza;
    private static final Method zzb;
    private static final Method zzc;
    private static final Field zzd;
    private static final Field zze;
    private static final Field zzf;
    private static final Object zzg;
    private static final Throwable zzh;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    static {
        Throwable th;
        Object obj;
        Field field;
        Method method;
        Method method2;
        Method method3;
        ?? r72;
        Field field2;
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        try {
            cls = Class.forName("libcore.io.Libcore");
            cls2 = Class.forName("libcore.io.StructStat");
            Class<?> cls4 = Class.forName("libcore.io.OsConstants");
            cls3 = Class.forName("libcore.io.ForwardingOs");
            method = cls4.getDeclaredMethod("S_ISLNK", Integer.TYPE);
        } catch (Throwable th2) {
            th = th2;
            obj = null;
            field = null;
            method = null;
            method2 = null;
        }
        try {
            method.setAccessible(true);
            method3 = cls3.getDeclaredMethod("lstat", String.class);
            try {
                method2 = cls3.getDeclaredMethod("fstat", FileDescriptor.class);
                try {
                    Field declaredField = cls.getDeclaredField("os");
                    declaredField.setAccessible(true);
                    obj = declaredField.get(cls);
                    try {
                        r72 = cls2.getField("st_dev");
                        try {
                            field2 = cls2.getField("st_ino");
                            try {
                                field = cls2.getField("st_mode");
                                try {
                                    r72.setAccessible(true);
                                    field2.setAccessible(true);
                                    field.setAccessible(true);
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        Log.d("StructStatHelper", "Reflection failed", th);
                                        zza = method;
                                        zzb = method3;
                                        zzc = method2;
                                        zzd = r72;
                                        zze = field2;
                                        zzf = field;
                                        zzg = obj;
                                        zzh = th;
                                    } finally {
                                        zza = method;
                                        zzb = method3;
                                        zzc = method2;
                                        zzd = r72;
                                        zze = field2;
                                        zzf = field;
                                        zzg = obj;
                                        zzh = null;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                field = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            field = null;
                            field2 = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        field = null;
                        r72 = field;
                        field2 = r72;
                        Log.d("StructStatHelper", "Reflection failed", th);
                        zza = method;
                        zzb = method3;
                        zzc = method2;
                        zzd = r72;
                        zze = field2;
                        zzf = field;
                        zzg = obj;
                        zzh = th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    obj = null;
                    field = null;
                }
            } catch (Throwable th8) {
                th = th8;
                obj = null;
                field = null;
                method2 = null;
                r72 = 0;
            }
        } catch (Throwable th9) {
            th = th9;
            obj = null;
            field = null;
            method2 = null;
            method3 = method2;
            r72 = method3;
            field2 = r72;
            Log.d("StructStatHelper", "Reflection failed", th);
            zza = method;
            zzb = method3;
            zzc = method2;
            zzd = r72;
            zze = field2;
            zzf = field;
            zzg = obj;
            zzh = th;
        }
    }

    static zzn zza(final String str) {
        return (zzn) zzf(new Callable(str) { // from class: com.google.android.gms.internal.mlkit_common.zzk
            private final String zza;

            {
                this.zza = str;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzn zze2;
                zze2 = zzm.zze(zzm.zzb.invoke(zzm.zzg, this.zza));
                return zze2;
            }
        });
    }

    static zzn zzb(final FileDescriptor fileDescriptor) {
        return (zzn) zzf(new Callable(fileDescriptor) { // from class: com.google.android.gms.internal.mlkit_common.zzl
            private final FileDescriptor zza;

            {
                this.zza = fileDescriptor;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzn zze2;
                zze2 = zzm.zze(zzm.zzc.invoke(zzm.zzg, this.zza));
                return zze2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzn zze(Object obj) {
        return new zzn(((Long) zzd.get(obj)).longValue(), ((Long) zze.get(obj)).longValue(), ((Boolean) zza.invoke(null, Integer.valueOf(((Integer) zzf.get(obj)).intValue()))).booleanValue());
    }

    private static <T> T zzf(Callable<T> callable) {
        try {
            Throwable th = zzh;
            if (th == null) {
                return callable.call();
            }
            throw new IOException(th);
        } catch (Throwable th2) {
            throw new IOException(th2);
        }
    }
}
