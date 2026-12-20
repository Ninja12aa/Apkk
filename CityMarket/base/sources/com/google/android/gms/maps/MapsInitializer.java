package com.google.android.gms.maps;

import A5.c;
import I5.x;
import O5.C0976b;
import P5.InterfaceC1006a;
import P5.u;
import P5.w;
import Q5.C1016d;
import Q5.C1037z;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import p227o5.C3130g;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class MapsInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f19438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Renderer f19439b = Renderer.LEGACY;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public enum Renderer {
        LEGACY,
        LATEST
    }

    private MapsInitializer() {
    }

    public static synchronized int a(@NonNull Context context, Renderer renderer, a aVar) {
        C3247p.i(context, "Context is null");
        Log.d("MapsInitializer", "preferredRenderer: ".concat(String.valueOf(renderer)));
        if (!f19438a) {
            try {
                w wVarA = u.a(context, renderer);
                try {
                    InterfaceC1006a interfaceC1006aZze = wVarA.zze();
                    C3247p.h(interfaceC1006aZze);
                    C0976b.f5483a = interfaceC1006aZze;
                    x xVarI = wVarA.i();
                    if (C1016d.f6228a == null) {
                        C3247p.i(xVarI, "delegate must not be null");
                        C1016d.f6228a = xVarI;
                    }
                    int i10 = 1;
                    f19438a = true;
                    if (renderer != null) {
                        int iOrdinal = renderer.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new RuntimeException(null, null);
                            }
                            i10 = 2;
                        }
                    } else {
                        i10 = 0;
                    }
                    try {
                        if (wVarA.zzd() == 2) {
                            f19439b = Renderer.LATEST;
                        }
                        wVarA.X1(c.U3(context), i10);
                    } catch (RemoteException e10) {
                        Log.e("MapsInitializer", "Failed to retrieve renderer type or log initialization.", e10);
                    }
                    Log.d("MapsInitializer", "loadedRenderer: ".concat(String.valueOf(f19439b)));
                    if (aVar != null) {
                        aVar.onMapsSdkInitialized(f19439b);
                    }
                } catch (RemoteException e11) {
                    throw new C1037z(e11);
                }
            } catch (C3130g e12) {
                return e12.f33904a;
            }
        } else if (aVar != null) {
            aVar.onMapsSdkInitialized(f19439b);
        }
        return 0;
    }
}
