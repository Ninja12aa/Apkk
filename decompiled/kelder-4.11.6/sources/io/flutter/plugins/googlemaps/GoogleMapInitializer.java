package io.flutter.plugins.googlemaps;

import B.B0;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import c0.C0714c;
import c3.p;
import c3.q;
import c3.r;
import c3.t;
import e3.x;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes.dex */
final class GoogleMapInitializer implements t, MapsInitializerApi {
    private static final String TAG = "GoogleMapInitializer";
    private static R4.l initializationCallback;
    private final Context context;
    private boolean rendererInitialized = false;

    /* renamed from: io.flutter.plugins.googlemaps.GoogleMapInitializer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer;

        static {
            int[] iArr = new int[q.values().length];
            $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public GoogleMapInitializer(Context context, BinaryMessenger binaryMessenger) {
        this.context = context;
        MapsInitializerApi.Companion.setUp(binaryMessenger, this);
    }

    @Override // io.flutter.plugins.googlemaps.MapsInitializerApi
    public void initializeWithPreferredRenderer(PlatformRendererType platformRendererType, R4.l lVar) {
        if (this.rendererInitialized || initializationCallback != null) {
            ResultUtilsKt.completeWithError(lVar, new FlutterError("Renderer already initialized", "Renderer initialization called multiple times", null));
        } else {
            initializationCallback = lVar;
            initializeWithRendererRequest(Convert.toMapRendererType(platformRendererType));
        }
    }

    public void initializeWithRendererRequest(q qVar) {
        r.a(this.context, qVar, this);
    }

    @Override // c3.t
    public void onMapsSdkInitialized(q qVar) {
        this.rendererInitialized = true;
        if (initializationCallback != null) {
            int i5 = AnonymousClass1.$SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer[qVar.ordinal()];
            if (i5 == 1) {
                ResultUtilsKt.completeWithValue(initializationCallback, PlatformRendererType.LATEST);
            } else if (i5 != 2) {
                ResultUtilsKt.completeWithError(initializationCallback, new FlutterError("Unknown renderer type", "Initialized with unknown renderer type", qVar.name()));
            } else {
                ResultUtilsKt.completeWithValue(initializationCallback, PlatformRendererType.LEGACY);
            }
            initializationCallback = null;
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInitializerApi
    public void warmup() {
        Log.i(TAG, "Google Maps warmup started.");
        try {
            p pVar = new p(this.context);
            C0714c c0714c = pVar.f6538S;
            pVar.a(null);
            c0714c.getClass();
            c0714c.d(null, new O2.e(c0714c, 1));
            B0 b02 = (B0) c0714c.f6411a;
            if (b02 != null) {
                try {
                    d3.h hVar = (d3.h) b02.f64U;
                    hVar.M(hVar.K(), 4);
                } catch (RemoteException e6) {
                    throw new x(e6);
                }
            } else {
                c0714c.c(5);
            }
            pVar.b();
            Log.i(TAG, "Maps warmup complete.");
        } catch (Exception e7) {
            throw new FlutterError("Could not warm up", e7.toString(), null);
        }
    }
}
