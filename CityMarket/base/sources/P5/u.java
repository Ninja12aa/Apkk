package P5;

import Q5.C1037z;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.MapsInitializer;
import java.util.concurrent.ConcurrentLinkedQueue;
import p227o5.C3130g;
import p227o5.C3131h;
import p227o5.C3132i;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f5916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile w f5917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f5918c = new ConcurrentLinkedQueue();

    public static w a(Context context, MapsInitializer.Renderer renderer) throws C3130g {
        C3247p.h(context);
        Log.d("u", "preferredRenderer: ".concat(String.valueOf(renderer)));
        if (f5917b == null) {
            int i10 = C3131h.f33905e;
            int iB = C3132i.b(context, 13400000);
            if (iB != 0) {
                throw new C3130g(iB);
            }
            f5917b = c(context, renderer);
            try {
                int iZzd = f5917b.zzd();
                String packageName = context.getPackageName();
                if (iZzd != 2 || packageName.equals("com.google.android.apps.photos")) {
                    Log.d("u", "not early loading native code");
                } else {
                    Log.d("u", "early loading native code");
                    try {
                        f5917b.h1(A5.c.U3(b(context, renderer)));
                    } catch (RemoteException e10) {
                        throw new C1037z(e10);
                    } catch (UnsatisfiedLinkError unused) {
                        Log.w("u", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                        f5916a = null;
                        f5917b = c(context, MapsInitializer.Renderer.LEGACY);
                    }
                }
                try {
                    f5917b.h2(A5.c.U3(b(context, renderer).getResources()));
                    while (true) {
                        ConcurrentLinkedQueue concurrentLinkedQueue = f5918c;
                        if (concurrentLinkedQueue.isEmpty()) {
                            break;
                        }
                        try {
                            O5.q qVar = (O5.q) concurrentLinkedQueue.poll();
                            C3247p.h(qVar);
                            f5917b.G2(A5.c.U3(qVar.f5503a), qVar.f5504b);
                        } catch (RemoteException e11) {
                            throw new C1037z(e11);
                        }
                    }
                } catch (RemoteException e12) {
                    throw new C1037z(e12);
                }
            } catch (RemoteException e13) {
                throw new C1037z(e13);
            }
        }
        return f5917b;
    }

    public static Context b(Context context, MapsInitializer.Renderer renderer) {
        Context contextCreatePackageContext;
        Context context2 = f5916a;
        if (context2 != null) {
            return context2;
        }
        String str = renderer == MapsInitializer.Renderer.LEGACY ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
        try {
            contextCreatePackageContext = DynamiteModule.c(context, DynamiteModule.f17138b, str).f17152a;
        } catch (Exception e10) {
            try {
                if (str.equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("u", "Failed to load maps module, use pre-Chimera", e10);
                    int i10 = C3131h.f33905e;
                    contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("u", "Attempting to load maps_dynamite again.");
                        contextCreatePackageContext = DynamiteModule.c(context, DynamiteModule.f17138b, "com.google.android.gms.maps_dynamite").f17152a;
                    } catch (Exception e11) {
                        Log.e("u", "Failed to load maps module, use pre-Chimera", e11);
                        int i11 = C3131h.f33905e;
                        contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
        }
        f5916a = contextCreatePackageContext;
        if (contextCreatePackageContext != null) {
            return contextCreatePackageContext;
        }
        throw new RuntimeException("Unable to load maps module, maps container context is null");
    }

    public static w c(Context context, MapsInitializer.Renderer renderer) {
        Log.i("u", "Making Creator dynamically");
        ClassLoader classLoader = b(context, renderer).getClassLoader();
        try {
            C3247p.h(classLoader);
            Class<?> clsLoadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                IBinder iBinder = (IBinder) clsLoadClass.newInstance();
                if (iBinder == null) {
                    throw new RuntimeException("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                return iInterfaceQueryLocalInterface instanceof w ? (w) iInterfaceQueryLocalInterface : new v(iBinder);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(clsLoadClass.getName()), e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(clsLoadClass.getName()), e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e12);
        }
    }
}
