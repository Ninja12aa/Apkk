package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.maps.internal.zzf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7862a = "a";

    /* renamed from: b, reason: collision with root package name */
    private static boolean f7863b = false;

    /* renamed from: c, reason: collision with root package name */
    private static EnumC0093a f7864c = EnumC0093a.LEGACY;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.android.gms.maps.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0093a {
        LEGACY,
        LATEST
    }

    public static synchronized int a(Context context) {
        int b7;
        synchronized (a.class) {
            b7 = b(context, null, null);
        }
        return b7;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:14|15|16|17|(10:19|(1:(1:22))|23|24|(1:26)|27|28|(1:30)|31|32)|37|23|24|(0)|27|28|(0)|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0050, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005a, code lost:
    
        android.util.Log.e(com.google.android.gms.maps.a.f7862a, "Failed to retrieve renderer type or log initialization.", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[Catch: all -> 0x001e, RemoteException -> 0x0050, TryCatch #0 {RemoteException -> 0x0050, blocks: (B:24:0x0045, B:26:0x004b, B:27:0x0052), top: B:23:0x0045, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:7:0x0018, B:12:0x0022, B:15:0x0026, B:17:0x0035, B:19:0x003a, B:24:0x0045, B:26:0x004b, B:27:0x0052, B:28:0x0061, B:30:0x006e, B:36:0x005a, B:40:0x0076, B:41:0x007b, B:43:0x007d), top: B:3:0x0003, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized int b(Context context, EnumC0093a enumC0093a, OnMapsSdkInitializedCallback onMapsSdkInitializedCallback) {
        synchronized (a.class) {
            t1.e.n(context, "Context is null");
            "preferredRenderer: ".concat(String.valueOf(enumC0093a));
            if (f7863b) {
                if (onMapsSdkInitializedCallback != null) {
                    onMapsSdkInitializedCallback.a(f7864c);
                }
                return 0;
            }
            try {
                zzf a7 = o2.i.a(context, enumC0093a);
                try {
                    n2.b.c(a7.zze());
                    p2.b.b(a7.zzj());
                    int i6 = 1;
                    f7863b = true;
                    if (enumC0093a != null) {
                        int ordinal = enumC0093a.ordinal();
                        if (ordinal != 0) {
                            if (ordinal == 1) {
                                i6 = 2;
                            }
                        }
                        if (a7.zzd() == 2) {
                            f7864c = EnumC0093a.LATEST;
                        }
                        a7.x(com.google.android.gms.dynamic.b.F0(context), i6);
                        "loadedRenderer: ".concat(String.valueOf(f7864c));
                        if (onMapsSdkInitializedCallback != null) {
                            onMapsSdkInitializedCallback.a(f7864c);
                        }
                        return 0;
                    }
                    i6 = 0;
                    if (a7.zzd() == 2) {
                    }
                    a7.x(com.google.android.gms.dynamic.b.F0(context), i6);
                    "loadedRenderer: ".concat(String.valueOf(f7864c));
                    if (onMapsSdkInitializedCallback != null) {
                    }
                    return 0;
                } catch (RemoteException e6) {
                    throw new p2.d(e6);
                }
            } catch (p1.d e7) {
                return e7.f14330b;
            }
        }
    }
}
