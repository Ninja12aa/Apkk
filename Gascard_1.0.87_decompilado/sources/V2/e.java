package V2;

import M2.o;
import U2.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import s2.i;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static Context f4561a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile f f4562b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f4563c = new ConcurrentLinkedQueue();

    public static f a(Context context, U2.g gVar) {
        v.g(context);
        Log.d("e", "preferredRenderer: ".concat(String.valueOf(gVar)));
        if (f4562b == null) {
            AtomicBoolean atomicBoolean = i.f12781a;
            int b6 = i.b(context, 13400000);
            if (b6 == 0) {
                f4562b = c(context, gVar);
                try {
                    f fVar = f4562b;
                    Parcel n6 = fVar.n(fVar.o(), 9);
                    int readInt = n6.readInt();
                    n6.recycle();
                    String packageName = context.getPackageName();
                    if (readInt == 2 && !packageName.equals("com.google.android.apps.photos")) {
                        Log.d("e", "early loading native code");
                        try {
                            f fVar2 = f4562b;
                            F2.b bVar = new F2.b(b(context, gVar));
                            Parcel o6 = fVar2.o();
                            o.d(o6, bVar);
                            fVar2.r(o6, 11);
                        } catch (RemoteException e5) {
                            throw new RuntimeException(e5);
                        } catch (UnsatisfiedLinkError unused) {
                            Log.w("e", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                            f4561a = null;
                            f4562b = c(context, U2.g.LEGACY);
                        }
                    } else {
                        Log.d("e", "not early loading native code");
                    }
                    try {
                        f fVar3 = f4562b;
                        F2.b bVar2 = new F2.b(b(context, gVar).getResources());
                        Parcel o7 = fVar3.o();
                        o.d(o7, bVar2);
                        o7.writeInt(20000000);
                        fVar3.r(o7, 6);
                        while (true) {
                            ConcurrentLinkedQueue concurrentLinkedQueue = f4563c;
                            if (concurrentLinkedQueue.isEmpty()) {
                                break;
                            }
                            try {
                                k kVar = (k) concurrentLinkedQueue.poll();
                                v.g(kVar);
                                f fVar4 = f4562b;
                                F2.b bVar3 = new F2.b(kVar.f4432a);
                                Parcel o8 = fVar4.o();
                                o.d(o8, bVar3);
                                o8.writeString("gmp_git_androidmapsutils_v4.0.0");
                                fVar4.r(o8, 12);
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        }
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            } else {
                throw new s2.g(b6);
            }
        }
        return f4562b;
    }

    public static Context b(Context context, U2.g gVar) {
        String str;
        Context context2;
        Context context3 = f4561a;
        if (context3 == null) {
            if (gVar == U2.g.LEGACY) {
                str = "com.google.android.gms.maps_legacy_dynamite";
            } else {
                str = "com.google.android.gms.maps_core_dynamite";
            }
            try {
                context2 = G2.f.c(context, G2.f.f1093b, str).f1104a;
            } catch (Exception e5) {
                try {
                    if (!str.equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("e", "Attempting to load maps_dynamite again.");
                            context2 = G2.f.c(context, G2.f.f1093b, "com.google.android.gms.maps_dynamite").f1104a;
                        } catch (Exception e6) {
                            Log.e("e", "Failed to load maps module, use pre-Chimera", e6);
                            AtomicBoolean atomicBoolean = i.f12781a;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("e", "Failed to load maps module, use pre-Chimera", e5);
                        AtomicBoolean atomicBoolean2 = i.f12781a;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
            }
            f4561a = context2;
            if (context2 != null) {
                return context2;
            }
            throw new RuntimeException("Unable to load maps module, maps container context is null");
        }
        return context3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [V2.f, H2.a] */
    public static f c(Context context, U2.g gVar) {
        Log.i("e", "Making Creator dynamically");
        ClassLoader classLoader = b(context, gVar).getClassLoader();
        try {
            v.g(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                IBinder iBinder = (IBinder) loadClass.newInstance();
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                    if (queryLocalInterface instanceof f) {
                        return (f) queryLocalInterface;
                    }
                    return new H2.a(iBinder, "com.google.android.gms.maps.internal.ICreator", 4);
                }
                throw new RuntimeException("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()), e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()), e6);
            }
        } catch (ClassNotFoundException e7) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e7);
        }
    }
}
