package d3;

import C2.i;
import F2.C;
import V2.r;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import c3.q;
import c3.v;
import e3.x;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static Context f8448a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile f f8449b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f8450c = new ConcurrentLinkedQueue();

    public static f a(Context context, q qVar) {
        C.h(context);
        Log.d("e", "preferredRenderer: ".concat(String.valueOf(qVar)));
        if (f8449b == null) {
            int i5 = i.f828e;
            int b2 = i.b(context, 13400000);
            if (b2 != 0) {
                throw new C2.h(b2);
            }
            f8449b = c(context, qVar);
            try {
                f fVar = f8449b;
                Parcel f6 = fVar.f(fVar.K(), 9);
                int readInt = f6.readInt();
                f6.recycle();
                String packageName = context.getPackageName();
                if (readInt != 2 || packageName.equals("com.google.android.apps.photos")) {
                    Log.d("e", "not early loading native code");
                } else {
                    Log.d("e", "early loading native code");
                    try {
                        f fVar2 = f8449b;
                        O2.b bVar = new O2.b(b(context, qVar));
                        Parcel K5 = fVar2.K();
                        r.d(K5, bVar);
                        fVar2.M(K5, 11);
                    } catch (RemoteException e6) {
                        throw new x(e6);
                    } catch (UnsatisfiedLinkError unused) {
                        Log.w("e", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                        f8448a = null;
                        f8449b = c(context, q.f6539S);
                    }
                }
                try {
                    f fVar3 = f8449b;
                    O2.b bVar2 = new O2.b(b(context, qVar).getResources());
                    Parcel K6 = fVar3.K();
                    r.d(K6, bVar2);
                    K6.writeInt(20000000);
                    fVar3.M(K6, 6);
                    while (true) {
                        ConcurrentLinkedQueue concurrentLinkedQueue = f8450c;
                        if (concurrentLinkedQueue.isEmpty()) {
                            break;
                        }
                        try {
                            v vVar = (v) concurrentLinkedQueue.poll();
                            C.h(vVar);
                            f fVar4 = f8449b;
                            O2.b bVar3 = new O2.b(vVar.f6548a);
                            Parcel K7 = fVar4.K();
                            r.d(K7, bVar3);
                            K7.writeString("gmp_git_androidmapsutils_v4.1.0");
                            fVar4.M(K7, 12);
                        } catch (RemoteException e7) {
                            throw new x(e7);
                        }
                    }
                } catch (RemoteException e8) {
                    throw new x(e8);
                }
            } catch (RemoteException e9) {
                throw new x(e9);
            }
        }
        return f8449b;
    }

    public static Context b(Context context, q qVar) {
        Context context2;
        Context context3 = f8448a;
        if (context3 != null) {
            return context3;
        }
        String str = qVar == q.f6539S ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
        try {
            context2 = P2.f.c(context, P2.f.f2858b, str).f2871a;
        } catch (Exception e6) {
            try {
                if (str.equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("e", "Failed to load maps module, use pre-Chimera", e6);
                    int i5 = i.f828e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("e", "Attempting to load maps_dynamite again.");
                        context2 = P2.f.c(context, P2.f.f2858b, "com.google.android.gms.maps_dynamite").f2871a;
                    } catch (Exception e7) {
                        Log.e("e", "Failed to load maps module, use pre-Chimera", e7);
                        int i6 = i.f828e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                context2 = null;
            }
        }
        f8448a = context2;
        if (context2 != null) {
            return context2;
        }
        throw new RuntimeException("Unable to load maps module, maps container context is null");
    }

    public static f c(Context context, q qVar) {
        Log.i("e", "Making Creator dynamically");
        ClassLoader classLoader = b(context, qVar).getClassLoader();
        try {
            C.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                IBinder iBinder = (IBinder) loadClass.newInstance();
                if (iBinder == null) {
                    throw new RuntimeException("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                return queryLocalInterface instanceof f ? (f) queryLocalInterface : new f(iBinder, "com.google.android.gms.maps.internal.ICreator", 3);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()), e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()), e7);
            }
        } catch (ClassNotFoundException e8) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e8);
        }
    }
}
