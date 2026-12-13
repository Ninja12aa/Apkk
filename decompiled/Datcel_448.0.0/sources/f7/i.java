package f7;

import J5.B;

/* loaded from: classes.dex */
public interface i {
    static void b(Z6.f fVar, d dVar) {
        k kVar = k.f12040d;
        Object obj = null;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", (Object) kVar, obj, 16);
        if (dVar != null) {
            b9.F(new h(dVar, 0));
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", (Object) kVar, obj, 16);
        if (dVar != null) {
            b10.F(new h(dVar, 1));
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.delete", (Object) kVar, obj, 16);
        if (dVar != null) {
            b11.F(new h(dVar, 2));
        } else {
            b11.F(null);
        }
    }
}
