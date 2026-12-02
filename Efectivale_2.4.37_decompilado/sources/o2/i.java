package o2;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.internal.zzf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14017a = "i";

    /* renamed from: b, reason: collision with root package name */
    private static Context f14018b;

    /* renamed from: c, reason: collision with root package name */
    private static zzf f14019c;

    public static zzf a(Context context, a.EnumC0093a enumC0093a) {
        zzf jVar;
        t1.e.m(context);
        String str = f14017a;
        "preferredRenderer: ".concat(String.valueOf(enumC0093a));
        zzf zzfVar = f14019c;
        if (zzfVar == null) {
            int g6 = com.google.android.gms.common.c.g(context, 13400000);
            if (g6 == 0) {
                Log.i(str, "Making Creator dynamically");
                try {
                    IBinder iBinder = (IBinder) d(((ClassLoader) t1.e.m(c(context, enumC0093a).getClassLoader())).loadClass("com.google.android.gms.maps.internal.CreatorImpl"));
                    if (iBinder == null) {
                        jVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        if (queryLocalInterface instanceof zzf) {
                            jVar = (zzf) queryLocalInterface;
                        } else {
                            jVar = new j(iBinder);
                        }
                    }
                    f14019c = jVar;
                    try {
                        Context c7 = c(context, enumC0093a);
                        c7.getClass();
                        jVar.h(com.google.android.gms.dynamic.b.F0(c7.getResources()), com.google.android.gms.common.c.f7321f);
                        return f14019c;
                    } catch (RemoteException e6) {
                        throw new p2.d(e6);
                    }
                } catch (ClassNotFoundException unused) {
                    throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                }
            }
            throw new p1.d(g6);
        }
        return zzfVar;
    }

    private static Context b(Exception exc, Context context) {
        Log.e(f14017a, "Failed to load maps module, use pre-Chimera", exc);
        return com.google.android.gms.common.c.d(context);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:3|(6:5|(2:7|(1:9))(1:25)|10|11|12|13)|26|10|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
    
        if (r3.equals("com.google.android.gms.maps_dynamite") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r2 = b(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
    
        r2 = com.google.android.gms.dynamite.DynamiteModule.e(r2, com.google.android.gms.dynamite.DynamiteModule.f7610b, "com.google.android.gms.maps_dynamite").b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003a, code lost:
    
        r2 = b(r3, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Context c(Context context, a.EnumC0093a enumC0093a) {
        String str;
        Context context2 = f14018b;
        if (context2 == null) {
            context.getApplicationContext();
            if (enumC0093a != null) {
                int ordinal = enumC0093a.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        str = "com.google.android.gms.maps_core_dynamite";
                    }
                } else {
                    str = "com.google.android.gms.maps_legacy_dynamite";
                }
                Context b7 = DynamiteModule.e(context, DynamiteModule.f7610b, str).b();
                f14018b = b7;
                return b7;
            }
            str = "com.google.android.gms.maps_dynamite";
            Context b72 = DynamiteModule.e(context, DynamiteModule.f7610b, str).b();
            f14018b = b72;
            return b72;
        }
        return context2;
    }

    private static Object d(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException unused) {
            throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
        } catch (InstantiationException unused2) {
            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls.getName()));
        }
    }
}
