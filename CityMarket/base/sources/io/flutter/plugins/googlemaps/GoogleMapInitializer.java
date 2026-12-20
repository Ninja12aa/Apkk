package io.flutter.plugins.googlemaps;

import O5.C0978d;
import Q5.C1037z;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.MapsInitializer;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Result;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
final class GoogleMapInitializer implements com.google.android.gms.maps.a, MapsInitializerApi {
    private static final String TAG = "GoogleMapInitializer";
    private static Function1<? super Result<? extends PlatformRendererType>, Unit> initializationCallback;
    private final Context context;
    private boolean rendererInitialized = false;

    /* JADX INFO: renamed from: io.flutter.plugins.googlemaps.GoogleMapInitializer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer;

        static {
            int[] iArr = new int[MapsInitializer.Renderer.values().length];
            $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer = iArr;
            try {
                iArr[MapsInitializer.Renderer.LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer[MapsInitializer.Renderer.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public GoogleMapInitializer(Context context, BinaryMessenger binaryMessenger) {
        this.context = context;
        MapsInitializerApi.INSTANCE.setUp(binaryMessenger, this);
    }

    @Override // io.flutter.plugins.googlemaps.MapsInitializerApi
    public void initializeWithPreferredRenderer(PlatformRendererType platformRendererType, @NonNull Function1<? super Result<? extends PlatformRendererType>, Unit> function1) {
        if (this.rendererInitialized || initializationCallback != null) {
            ResultUtilsKt.completeWithError(function1, new FlutterError("Renderer already initialized", "Renderer initialization called multiple times", null));
        } else {
            initializationCallback = function1;
            initializeWithRendererRequest(Convert.toMapRendererType(platformRendererType));
        }
    }

    public void initializeWithRendererRequest(MapsInitializer.Renderer renderer) {
        MapsInitializer.a(this.context, renderer, this);
    }

    @Override // com.google.android.gms.maps.a
    public void onMapsSdkInitialized(@NonNull MapsInitializer.Renderer renderer) {
        this.rendererInitialized = true;
        if (initializationCallback != null) {
            int i10 = AnonymousClass1.$SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer[renderer.ordinal()];
            if (i10 == 1) {
                ResultUtilsKt.completeWithValue(initializationCallback, PlatformRendererType.LATEST);
            } else if (i10 != 2) {
                ResultUtilsKt.completeWithError(initializationCallback, new FlutterError("Unknown renderer type", "Initialized with unknown renderer type", renderer.name()));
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
            C0978d c0978d = new C0978d(this.context);
            O5.p pVar = c0978d.f5487a;
            c0978d.a(null);
            pVar.getClass();
            pVar.d(null, new A5.h(pVar));
            O5.o oVar = pVar.f123a;
            if (oVar != null) {
                try {
                    oVar.f5496b.t1();
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            } else {
                pVar.c(5);
            }
            O5.o oVar2 = pVar.f123a;
            if (oVar2 != null) {
                try {
                    oVar2.f5496b.L1();
                } catch (RemoteException e11) {
                    throw new C1037z(e11);
                }
            } else {
                pVar.c(1);
            }
            Log.i(TAG, "Maps warmup complete.");
        } catch (Exception e12) {
            throw new FlutterError("Could not warm up", e12.toString(), null);
        }
    }
}
