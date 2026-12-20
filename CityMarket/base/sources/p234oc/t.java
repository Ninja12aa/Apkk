package p234oc;

import A.C0520e;
import B.q;
import B.r;
import D7.a;
import D7.b;
import Ee.e;
import Je.z;
import O.C0952c;
import O.C0953d;
import O.P;
import W5.C1247l;
import W5.K;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import androidx.camera.core.C1435w;
import androidx.camera.core.CameraX;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.InterfaceC1431s;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.L;
import androidx.camera.core.O;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.s;
import androidx.camera.core.l0;
import androidx.camera.core.n0;
import androidx.datastore.preferences.protobuf.C1443e;
import androidx.lifecycle.AbstractC1499w;
import androidx.lifecycle.InterfaceC1494q;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.common.A;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.ZoomSuggestionOptions;
import com.google.mlkit.vision.common.InputImage;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import dev.steenbakker.mobile_scanner.objects.BarcodeFormats;
import dev.steenbakker.mobile_scanner.objects.DetectionSpeed;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.view.TextureRegistry;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p032c0.c;
import p032c0.d;
import p032c0.f;
import p032c0.g;
import p079f.l;
import p155jc.h;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.o;
import p238p0.C3144a;

/* JADX INFO: compiled from: MobileScannerHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020@J\u0018\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0017J\u0018\u0010E\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0003J\u0018\u0010F\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002J\u0018\u0010G\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002J\u0018\u0010H\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002J\u0010\u0010I\u001a\u00020\r2\u0006\u0010D\u001a\u00020%H\u0002J\u0018\u0010J\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002J\u0010\u0010K\u001a\u00020\r2\u0006\u0010D\u001a\u00020%H\u0002J\u0018\u0010L\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002J\u0010\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020PH\u0002J\u0010\u0010Q\u001a\u00020\r2\u0006\u0010D\u001a\u00020%H\u0002J\u0018\u0010R\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002J\"\u0010S\u001a\u0004\u0018\u00010T2\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001f2\u0006\u0010V\u001a\u00020NH\u0002J\b\u0010W\u001a\u00020PH\u0002J\u0018\u0010X\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R-\u0010\u0018\u001a!\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000RA\u0010\u001e\u001a5\u0012'\u0012%\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010!0 0\u001f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\r0\u000bj\u0002`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0086\u0001\u0010&\u001az\u0012'\u0012%\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010!0 0\u001f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010(¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b()\u0012\u0015\u0012\u0013\u0018\u00010*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\r0'j\u0002`-X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010.\u001a!\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\r0\u000bj\u0002`0X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R-\u00107\u001a!\u0012\u0013\u0012\u00110*¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\r0\u000bj\u0002`9X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010:\u001a!\u0012\u0013\u0012\u00110;¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\r0\u000bj\u0002`=X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Ldev/steenbakker/mobile_scanner/MobileScannerHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "activity", "Landroid/app/Activity;", "barcodeHandler", "Ldev/steenbakker/mobile_scanner/BarcodeHandler;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "permissions", "Ldev/steenbakker/mobile_scanner/MobileScannerPermissions;", "addPermissionListener", "Lkotlin/Function1;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "", "textureRegistry", "Lio/flutter/view/TextureRegistry;", "<init>", "(Landroid/app/Activity;Ldev/steenbakker/mobile_scanner/BarcodeHandler;Lio/flutter/plugin/common/BinaryMessenger;Ldev/steenbakker/mobile_scanner/MobileScannerPermissions;Lkotlin/jvm/functions/Function1;Lio/flutter/view/TextureRegistry;)V", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "getCameraManager", "()Landroid/hardware/camera2/CameraManager;", "cameraManager$delegate", "Lkotlin/Lazy;", "analyzeImageErrorCallback", "", "Lkotlin/ParameterName;", Constants.NAME, "message", "Ldev/steenbakker/mobile_scanner/AnalyzerErrorCallback;", "analyzeImageSuccessCallback", "", "", "", "barcodes", "Ldev/steenbakker/mobile_scanner/AnalyzerSuccessCallback;", "analyzerResult", "Lio/flutter/plugin/common/MethodChannel$Result;", "callback", "Lkotlin/Function4;", "", "image", "", "width", "height", "Ldev/steenbakker/mobile_scanner/MobileScannerCallback;", "errorCallback", "error", "Ldev/steenbakker/mobile_scanner/MobileScannerErrorCallback;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "deviceOrientationChannel", "Lio/flutter/plugin/common/EventChannel;", "mobileScanner", "Ldev/steenbakker/mobile_scanner/MobileScanner;", "torchStateCallback", "state", "Ldev/steenbakker/mobile_scanner/TorchStateCallback;", "zoomScaleStateCallback", "", "zoomScale", "Ldev/steenbakker/mobile_scanner/ZoomScaleStateCallback;", "dispose", "activityPluginBinding", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "start", "pause", "stop", "analyzeImage", "toggleTorch", "getSupportedLenses", "getBestCloseRangeScanningLens", "setScale", "setZoomRatio", "", "scale", "", "resetScale", "updateScanWindow", "buildBarcodeScannerOptions", "Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;", "formats", "autoZoom", "getMaxZoomRatio", "setFocus", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class t implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f34084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f34085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final u f34086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function1<PluginRegistry.RequestPermissionsResultListener, Unit> f34087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f34088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final q f34089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final r f34090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public MethodChannel.Result f34091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public MethodChannel f34092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public EventChannel f34093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public m f34094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final r f34095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final b f34096m;

    /* JADX INFO: compiled from: MobileScannerHandler.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"dev/steenbakker/mobile_scanner/MobileScannerHandler$onMethodCall$1", "Ldev/steenbakker/mobile_scanner/MobileScannerPermissions$ResultCallback;", "onResult", "", "errorCode", "", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a implements u.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f34097a;

        public a(MethodChannel.Result result) {
            this.f34097a = result;
        }

        @Override // oc.u.b
        public final void a(String str) {
            MethodChannel.Result result = this.f34097a;
            if (str == null) {
                result.success(Boolean.TRUE);
                return;
            }
            if (str.equals("MOBILE_SCANNER_CAMERA_PERMISSION_DENIED")) {
                result.success(Boolean.FALSE);
            } else if (str.equals("MOBILE_SCANNER_CAMERA_PERMISSION_REQUEST_PENDING")) {
                result.error("MOBILE_SCANNER_CAMERA_PERMISSION_REQUEST_PENDING", "Another request is ongoing and multiple requests cannot be handled at once.", null);
            } else {
                result.error("MOBILE_SCANNER_GENERIC_ERROR", "An unknown error occurred.", null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(@NotNull Activity activity, @NotNull f barcodeHandler, @NotNull BinaryMessenger binaryMessenger, @NotNull u permissions, @NotNull Function1<? super PluginRegistry.RequestPermissionsResultListener, Unit> addPermissionListener, @NotNull TextureRegistry textureRegistry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(barcodeHandler, "barcodeHandler");
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(addPermissionListener, "addPermissionListener");
        Intrinsics.checkNotNullParameter(textureRegistry, "textureRegistry");
        this.f34084a = activity;
        this.f34085b = barcodeHandler;
        this.f34086c = permissions;
        this.f34087d = addPermissionListener;
        this.f34088e = m.b(new C0520e(this, 16));
        int i10 = 0;
        this.f34089f = new q(this, i10);
        this.f34090g = new r(this, i10);
        o oVar = new o() { // from class: oc.s
            @Override // p203md.o
            public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
                List barcodes = (List) obj;
                Integer num = (Integer) obj3;
                Integer num2 = (Integer) obj4;
                Intrinsics.checkNotNullParameter(barcodes, "barcodes");
                this.f34083a.f34085b.a(I.h(new Pair(Constants.NAME, OptionalModuleUtils.BARCODE), new Pair("data", barcodes), new Pair("image", I.h(new Pair("bytes", (byte[]) obj2), new Pair("width", num != null ? Double.valueOf(num.intValue()) : null), new Pair("height", num2 != null ? Double.valueOf(num2.intValue()) : null)))));
                return Unit.f31176a;
            }
        };
        q qVar = new q(this, 1);
        this.f34095l = new r(this, 1);
        this.f34096m = new b(this, 12);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "dev.steenbakker.mobile_scanner/scanner/method");
        this.f34092i = methodChannel;
        methodChannel.setMethodCallHandler(this);
        h hVar = new h(activity);
        EventChannel eventChannel = new EventChannel(binaryMessenger, "dev.steenbakker.mobile_scanner/scanner/deviceOrientation");
        this.f34093j = eventChannel;
        eventChannel.setStreamHandler(hVar);
        this.f34094k = new m(activity, textureRegistry, oVar, qVar, hVar, null, null, 96, null);
    }

    public final BarcodeScannerOptions a(List<Integer> list, boolean z10) {
        BarcodeScannerOptions.Builder barcodeFormats;
        BarcodeFormats barcodeFormats2;
        SynchronizedLazyImpl synchronizedLazyImpl = this.f34088e;
        if (list == null) {
            barcodeFormats = new BarcodeScannerOptions.Builder();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                BarcodeFormats.INSTANCE.getClass();
                if (iIntValue == -1) {
                    barcodeFormats2 = BarcodeFormats.UNKNOWN;
                } else if (iIntValue == 0) {
                    barcodeFormats2 = BarcodeFormats.ALL_FORMATS;
                } else if (iIntValue == 1) {
                    barcodeFormats2 = BarcodeFormats.CODE_128;
                } else if (iIntValue == 2) {
                    barcodeFormats2 = BarcodeFormats.CODE_39;
                } else if (iIntValue == 4) {
                    barcodeFormats2 = BarcodeFormats.CODE_93;
                } else if (iIntValue == 8) {
                    barcodeFormats2 = BarcodeFormats.CODABAR;
                } else if (iIntValue == 16) {
                    barcodeFormats2 = BarcodeFormats.DATA_MATRIX;
                } else if (iIntValue == 32) {
                    barcodeFormats2 = BarcodeFormats.EAN_13;
                } else if (iIntValue == 64) {
                    barcodeFormats2 = BarcodeFormats.EAN_8;
                } else if (iIntValue == 256) {
                    barcodeFormats2 = BarcodeFormats.QR_CODE;
                } else if (iIntValue == 512) {
                    barcodeFormats2 = BarcodeFormats.UPC_A;
                } else if (iIntValue == 1024) {
                    barcodeFormats2 = BarcodeFormats.UPC_E;
                } else if (iIntValue == 2048) {
                    barcodeFormats2 = BarcodeFormats.PDF417;
                } else if (iIntValue != 4096) {
                    switch (iIntValue) {
                        case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        case 127:
                        case 128:
                            barcodeFormats2 = BarcodeFormats.ITF;
                            break;
                        default:
                            barcodeFormats2 = BarcodeFormats.UNKNOWN;
                            break;
                    }
                } else {
                    barcodeFormats2 = BarcodeFormats.AZTEC;
                }
                arrayList.add(Integer.valueOf(barcodeFormats2.getIntValue()));
            }
            if (arrayList.size() == 1) {
                barcodeFormats = new BarcodeScannerOptions.Builder().setBarcodeFormats(((Number) CollectionsKt.I(arrayList)).intValue(), new int[0]);
            } else {
                BarcodeScannerOptions.Builder builder = new BarcodeScannerOptions.Builder();
                int iIntValue2 = ((Number) CollectionsKt.I(arrayList)).intValue();
                int[] iArrH0 = CollectionsKt.h0(arrayList.subList(1, arrayList.size()));
                barcodeFormats = builder.setBarcodeFormats(iIntValue2, Arrays.copyOf(iArrH0, iArrH0.length));
            }
        }
        if (z10) {
            ZoomSuggestionOptions.Builder builder2 = new ZoomSuggestionOptions.Builder(new h(this, 4));
            float fFloatValue = 1.0f;
            try {
                String[] cameraIdList = ((CameraManager) synchronizedLazyImpl.getValue()).getCameraIdList();
                Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
                for (String str : cameraIdList) {
                    CameraCharacteristics cameraCharacteristics = ((CameraManager) synchronizedLazyImpl.getValue()).getCameraCharacteristics(str);
                    Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
                    Float f10 = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                    if (f10 != null && f10.floatValue() > fFloatValue) {
                        fFloatValue = f10.floatValue();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            barcodeFormats.setZoomSuggestionOptions(builder2.setMaxSupportedZoomRatio(fFloatValue).build());
        }
        return barcodeFormats.build();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) throws Exception {
        p032c0.b bVar;
        Object obj;
        C1435w c1435w;
        g gVar;
        ListenableFuture listenableFutureD;
        String str;
        Integer num;
        int i10 = 2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str2 = call.method;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1688013509:
                    if (str2.equals("resetScale")) {
                        try {
                            m mVar = this.f34094k;
                            Intrinsics.c(mVar);
                            p032c0.b bVar2 = mVar.f34050i;
                            if (bVar2 == null) {
                                throw new B();
                            }
                            InterfaceC1427n interfaceC1427nF = bVar2.f();
                            if (interfaceC1427nF != null) {
                                ((C0952c) interfaceC1427nF).e(1.0f);
                            }
                            result.success(null);
                            return;
                        } catch (B unused) {
                            result.error("MOBILE_SCANNER_SET_SCALE_WHEN_STOPPED_ERROR", "The zoom scale cannot be changed when the camera is stopped.", null);
                            return;
                        }
                    }
                    break;
                case -655811320:
                    if (str2.equals("toggleTorch")) {
                        m mVar2 = this.f34094k;
                        if (mVar2 != null && (bVar = mVar2.f34050i) != null && ((C0953d) bVar.a()).A()) {
                            e eVar = mVar2.f34058q;
                            boolean z10 = eVar != null;
                            if (eVar != null && eVar.f34004c) {
                                SensorManager sensorManager = eVar.f34002a;
                                if (sensorManager != null) {
                                    sensorManager.unregisterListener(eVar);
                                }
                                eVar.f34004c = false;
                            }
                            mVar2.f34058q = null;
                            Integer numD = ((C0953d) bVar.a()).h().d();
                            ListenableFuture<Void> listenableFutureH = (numD != null && numD.intValue() == 0) ? ((C0952c) bVar.f()).h(true) : (numD != null && numD.intValue() == 1) ? ((C0952c) bVar.f()).h(false) : null;
                            if (z10) {
                                e eVar2 = new e(i10, mVar2, bVar);
                                if (listenableFutureH == null) {
                                    eVar2.invoke();
                                } else {
                                    listenableFutureH.c(new l(8, listenableFutureH, eVar2), p270r0.a.c(mVar2.f34042a));
                                }
                            }
                        }
                        result.success(null);
                        return;
                    }
                    break;
                case -411812284:
                    if (str2.equals("getSupportedLenses")) {
                        Integer num2 = (Integer) call.argument("facing");
                        try {
                            p pVar = p.f34078a;
                            CameraManager cameraManager = (CameraManager) this.f34088e.getValue();
                            pVar.getClass();
                            result.success(CollectionsKt.i0(p.b(cameraManager, num2)));
                            return;
                        } catch (Exception e10) {
                            String localizedMessage = e10.getLocalizedMessage();
                            if (localizedMessage == null) {
                                localizedMessage = "An unknown error occurred.";
                            }
                            result.error("MOBILE_SCANNER_GENERIC_ERROR", localizedMessage, null);
                            return;
                        }
                    }
                    break;
                case 3540994:
                    if (str2.equals("stop")) {
                        Boolean bool = (Boolean) call.argument("force");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        try {
                            m mVar3 = this.f34094k;
                            Intrinsics.c(mVar3);
                            mVar3.e(zBooleanValue);
                            obj = null;
                            try {
                                result.success(null);
                                return;
                            } catch (c unused2) {
                                result.success(obj);
                                return;
                            }
                        } catch (c unused3) {
                            obj = null;
                        }
                    }
                    break;
                case 16698223:
                    if (str2.equals("analyzeImage")) {
                        this.f34091h = result;
                        List<Integer> list = (List) call.argument("formats");
                        Object objArgument = call.argument("filePath");
                        Intrinsics.c(objArgument);
                        m mVar4 = this.f34094k;
                        Intrinsics.c(mVar4);
                        Uri image = Uri.fromFile(new File((String) objArgument));
                        Intrinsics.checkNotNullExpressionValue(image, "fromFile(...)");
                        BarcodeScannerOptions barcodeScannerOptionsA = a(list, false);
                        r onSuccess = this.f34090g;
                        q onError = this.f34089f;
                        Intrinsics.checkNotNullParameter(image, "image");
                        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                        Intrinsics.checkNotNullParameter(onError, "onError");
                        try {
                            InputImage inputImageFromFilePath = InputImage.fromFilePath(mVar4.f34042a, image);
                            Intrinsics.checkNotNullExpressionValue(inputImageFromFilePath, "fromFilePath(...)");
                            BarcodeScanner barcodeScannerInvoke = mVar4.f34047f.invoke(barcodeScannerOptionsA);
                            K kE = barcodeScannerInvoke.process(inputImageFromFilePath).e(new h(new b(onSuccess, 11), 3));
                            kE.d(C1247l.f8921a, new r(onError, 29));
                            kE.addOnCompleteListener(new I9.a(barcodeScannerInvoke, 21));
                            return;
                        } catch (IOException unused4) {
                            onError.invoke("The provided file is not an image.");
                            return;
                        }
                    }
                    break;
                case 106440182:
                    if (str2.equals("pause")) {
                        Boolean bool2 = (Boolean) call.argument("force");
                        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                        try {
                            m mVar5 = this.f34094k;
                            Intrinsics.c(mVar5);
                            if (!zBooleanValue2) {
                                if (mVar5.f34065x) {
                                    throw new C3134a();
                                }
                                if (mVar5.f34050i == null && mVar5.f34051j == null) {
                                    throw new c();
                                }
                            }
                            mVar5.f34046e.d();
                            e eVar3 = mVar5.f34058q;
                            if (eVar3 != null && eVar3.f34004c) {
                                SensorManager sensorManager2 = eVar3.f34002a;
                                if (sensorManager2 != null) {
                                    sensorManager2.unregisterListener(eVar3);
                                }
                                eVar3.f34004c = false;
                            }
                            mVar5.f34058q = null;
                            p032c0.h hVar = mVar5.f34049h;
                            if (hVar != null) {
                                hVar.f16446a.h();
                            }
                            mVar5.f34065x = true;
                            result.success(null);
                            return;
                        } catch (Exception e11) {
                            if (!(e11 instanceof C3134a) && !(e11 instanceof c)) {
                                throw e11;
                            }
                            result.success(null);
                            return;
                        }
                    }
                    break;
                case 109757538:
                    if (str2.equals("start")) {
                        Boolean bool3 = (Boolean) call.argument("torch");
                        final boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                        Boolean bool4 = (Boolean) call.argument("autoTorch");
                        final boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                        Integer num3 = (Integer) call.argument("facing");
                        int iIntValue = num3 != null ? num3.intValue() : 0;
                        Integer num4 = (Integer) call.argument("lensType");
                        final int iIntValue2 = num4 != null ? num4.intValue() : -1;
                        List<Integer> list2 = (List) call.argument("formats");
                        Boolean bool5 = (Boolean) call.argument("returnImage");
                        boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
                        Integer num5 = (Integer) call.argument("speed");
                        int iIntValue3 = num5 != null ? num5.intValue() : 1;
                        Integer num6 = (Integer) call.argument("timeout");
                        int iIntValue4 = num6 != null ? num6.intValue() : 250;
                        List list3 = (List) call.argument("cameraResolution");
                        Boolean bool6 = (Boolean) call.argument("autoZoom");
                        boolean zBooleanValue6 = bool6 != null ? bool6.booleanValue() : false;
                        final Size size = list3 != null ? new Size(((Number) list3.get(0)).intValue(), ((Number) list3.get(1)).intValue()) : null;
                        Boolean bool7 = (Boolean) call.argument("invertImage");
                        boolean zBooleanValue7 = bool7 != null ? bool7.booleanValue() : false;
                        final Double d10 = (Double) call.argument("initialZoom");
                        BarcodeScannerOptions barcodeScannerOptionsA2 = a(list2, zBooleanValue6);
                        p pVar2 = p.f34078a;
                        final CameraManager cameraManager2 = (CameraManager) this.f34088e.getValue();
                        pVar2.getClass();
                        Intrinsics.checkNotNullParameter(cameraManager2, "cameraManager");
                        int i11 = iIntValue == 0 ? 0 : 1;
                        if (iIntValue2 == -1) {
                            if (iIntValue == 0) {
                                c1435w = C1435w.f13968c;
                                str = "DEFAULT_FRONT_CAMERA";
                            } else {
                                c1435w = C1435w.f13969d;
                                str = "DEFAULT_BACK_CAMERA";
                            }
                            Intrinsics.checkNotNullExpressionValue(c1435w, str);
                        } else {
                            C1435w.a aVar = new C1435w.a();
                            aVar.a(i11);
                            aVar.f13972a.add(new InterfaceC1431s() { // from class: oc.o
                                @Override // androidx.camera.core.InterfaceC1431s
                                public final ArrayList a(List cameraInfos) {
                                    p pVar3;
                                    int i12;
                                    String str3;
                                    CameraManager cameraManager3 = cameraManager2;
                                    p pVar4 = p.f34078a;
                                    Intrinsics.checkNotNullParameter(cameraInfos, "cameraInfos");
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = cameraInfos.iterator();
                                    while (true) {
                                        boolean zHasNext = it.hasNext();
                                        pVar3 = p.f34078a;
                                        int i13 = 2;
                                        i12 = iIntValue2;
                                        if (!zHasNext) {
                                            break;
                                        }
                                        Object next = it.next();
                                        InterfaceC1433u interfaceC1433u = (InterfaceC1433u) next;
                                        try {
                                            D.b.a aVar2 = D.b.f1116d;
                                            Intrinsics.c(interfaceC1433u);
                                            aVar2.getClass();
                                            CameraCharacteristics cameraCharacteristics = cameraManager3.getCameraCharacteristics(D.b.a.a(interfaceC1433u).f1119c);
                                            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
                                            float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                                            SizeF sensorSize = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
                                            if (fArr != null && fArr.length != 0 && sensorSize != null) {
                                                float f10 = fArr[0];
                                                pVar3.getClass();
                                                Intrinsics.checkNotNullParameter(sensorSize, "sensorSize");
                                                if (i12 != -1) {
                                                    int iA = p.a(f10, sensorSize);
                                                    if (iA >= 0) {
                                                        if (iA < 20) {
                                                            i13 = 1;
                                                        } else if (iA <= 35) {
                                                            i13 = 0;
                                                        }
                                                        if (i13 == i12) {
                                                        }
                                                    }
                                                }
                                                arrayList.add(next);
                                            }
                                        } catch (Exception e12) {
                                            Log.w("MobileScannerLensSelector", "Failed to get camera characteristics", e12);
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        pVar3.getClass();
                                        if (i12 == -1) {
                                            str3 = "ANY";
                                        } else if (i12 == 0) {
                                            str3 = "NORMAL";
                                        } else if (i12 != 1) {
                                            str3 = i12 != 2 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "ZOOM";
                                        } else {
                                            str3 = "WIDE";
                                        }
                                        Log.w("MobileScannerLensSelector", "Requested lens type " + str3 + " not available");
                                    }
                                    return arrayList;
                                }
                            });
                            c1435w = new C1435w(aVar.f13972a, null);
                            Intrinsics.checkNotNullExpressionValue(c1435w, "build(...)");
                        }
                        final C1435w cameraPosition = c1435w;
                        DetectionSpeed detectionSpeed = iIntValue3 != 0 ? iIntValue3 != 1 ? DetectionSpeed.UNRESTRICTED : DetectionSpeed.NORMAL : DetectionSpeed.NO_DUPLICATES;
                        final m mVar6 = this.f34094k;
                        Intrinsics.c(mVar6);
                        final r torchStateCallback = this.f34095l;
                        final b zoomScaleStateCallback = this.f34096m;
                        final A3.g mobileScannerStartedCallback = new A3.g(result, 12);
                        final D7.a mobileScannerErrorCallback = new D7.a(result, 10);
                        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
                        Intrinsics.checkNotNullParameter(detectionSpeed, "detectionSpeed");
                        Intrinsics.checkNotNullParameter(torchStateCallback, "torchStateCallback");
                        Intrinsics.checkNotNullParameter(zoomScaleStateCallback, "zoomScaleStateCallback");
                        Intrinsics.checkNotNullParameter(mobileScannerStartedCallback, "mobileScannerStartedCallback");
                        Intrinsics.checkNotNullParameter(mobileScannerErrorCallback, "mobileScannerErrorCallback");
                        mVar6.f34062u = detectionSpeed;
                        mVar6.f34063v = iIntValue4;
                        mVar6.f34059r = torchStateCallback;
                        mVar6.f34064w = zBooleanValue5;
                        mVar6.f34061t = zBooleanValue7;
                        p032c0.b bVar3 = mVar6.f34050i;
                        if ((bVar3 != null ? bVar3.a() : null) != null && mVar6.f34051j != null && mVar6.f34052k != null && !mVar6.f34065x) {
                            mobileScannerErrorCallback.invoke(new C3135b());
                            return;
                        }
                        mVar6.f34065x = false;
                        mVar6.f34054m = null;
                        mVar6.f34053l = mVar6.f34047f.invoke(barcodeScannerOptionsA2);
                        c0.h.a aVar2 = p032c0.h.f16444b;
                        Activity context = mVar6.f34042a;
                        aVar2.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.getClass();
                        d dVar = p032c0.h.f16445c.f16446a;
                        dVar.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        synchronized (dVar.f16425a) {
                            Object obj2 = Q.e.f6074a;
                            int iB = Build.VERSION.SDK_INT >= 34 ? Q.e.b.b(context) : 0;
                            LinkedHashMap linkedHashMap = f.f16436a;
                            synchronized (linkedHashMap) {
                                try {
                                    Integer numValueOf = Integer.valueOf(iB);
                                    Object gVar2 = linkedHashMap.get(numValueOf);
                                    if (gVar2 == null) {
                                        gVar2 = new g(iB);
                                        linkedHashMap.put(numValueOf, gVar2);
                                    }
                                    gVar = (g) gVar2;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            dVar.f16430f = gVar;
                            listenableFutureD = dVar.f16427c;
                            if (listenableFutureD == null) {
                                CameraX cameraX = new CameraX(context, dVar.f16426b);
                                ListenableFuture<Void> listenableFuture = dVar.f16428d;
                                R.d dVar2 = listenableFuture instanceof R.d ? (R.d) listenableFuture : new R.d(listenableFuture);
                                r rVar = new r(new A3.g(cameraX, 8), 13);
                                androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
                                dVar2.getClass();
                                R.b bVarF = R.g.f(R.g.f(dVar2, rVar, bVarA), new R.f(new q(new c(0, dVar, cameraX, context), 17)), androidx.camera.core.impl.utils.executor.a.a());
                                Intrinsics.checkNotNullExpressionValue(bVarF, "transform(...)");
                                dVar.f16427c = bVarF;
                                bVarF.c(new R.g.b(bVarF, new p032c0.e(dVar)), androidx.camera.core.impl.utils.executor.a.a());
                                listenableFutureD = R.g.d(bVarF);
                                Intrinsics.checkNotNullExpressionValue(listenableFutureD, "nonCancellationPropagating(...)");
                            }
                        }
                        C1443e c1443e = new C1443e(new z(4));
                        androidx.camera.core.impl.utils.executor.b bVarA2 = androidx.camera.core.impl.utils.executor.a.a();
                        R.g.a aVar3 = R.g.f6424a;
                        final R.b bVarF2 = R.g.f(listenableFutureD, new R.f(c1443e), bVarA2);
                        Intrinsics.checkNotNullExpressionValue(bVarF2, "transform(...)");
                        Executor executorC = p270r0.a.c(mVar6.f34042a);
                        Intrinsics.checkNotNullExpressionValue(executorC, "getMainExecutor(...)");
                        bVarF2.c(new Runnable() { // from class: oc.l
                            /* JADX WARN: Code duplicated, block: B:148:0x0362  */
                            /* JADX WARN: Code duplicated, block: B:156:0x037d  */
                            /* JADX WARN: Code duplicated, block: B:159:0x03a3  */
                            /* JADX WARN: Code duplicated, block: B:162:0x03b0  */
                            /* JADX WARN: Code duplicated, block: B:165:0x03b7  */
                            /* JADX WARN: Code duplicated, block: B:168:0x03c5  */
                            /* JADX WARN: Code duplicated, block: B:169:0x03c8  */
                            /* JADX WARN: Code duplicated, block: B:171:0x03cc  */
                            /* JADX WARN: Code duplicated, block: B:172:0x03cf  */
                            /* JADX WARN: Code duplicated, block: B:175:0x03d7  */
                            /* JADX WARN: Code duplicated, block: B:178:0x03f3  */
                            /* JADX WARN: Code duplicated, block: B:179:0x03fa  */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                Integer numValueOf2;
                                p032c0.b bVarA3;
                                n0 n0Var;
                                int i12;
                                Integer num7;
                                int i13;
                                p032c0.b bVar4;
                                int i14;
                                h hVar2;
                                Activity activity;
                                Handler handler;
                                i iVar;
                                PlatformChannel.DeviceOrientation deviceOrientation;
                                double d11;
                                double d12;
                                h hVar3;
                                PlatformChannel.DeviceOrientation deviceOrientationC;
                                int iIntValue5;
                                InterfaceC1433u interfaceC1433uA;
                                int iIntValue6;
                                InterfaceC1433u interfaceC1433uA2;
                                InterfaceC1433u interfaceC1433uA3;
                                boolean z11;
                                boolean zRegisterListener;
                                Sensor defaultSensor;
                                m mVar7 = mVar6;
                                R.b bVar5 = bVarF2;
                                a aVar4 = mobileScannerErrorCallback;
                                Size size2 = size;
                                C1435w c1435w2 = cameraPosition;
                                A3.g gVar3 = mobileScannerStartedCallback;
                                boolean z12 = zBooleanValue4;
                                boolean z13 = zBooleanValue3;
                                Double d13 = d10;
                                r rVar2 = torchStateCallback;
                                b bVar6 = zoomScaleStateCallback;
                                m.c cVar = m.f34041z;
                                try {
                                    p032c0.h hVar4 = (p032c0.h) bVar5.get();
                                    mVar7.f34049h = hVar4;
                                    if (hVar4 != null) {
                                        d dVar3 = hVar4.f16446a;
                                        dVar3.getClass();
                                        p366x1.a.a("CX:getAvailableCameraInfos");
                                        try {
                                            ArrayList arrayList = new ArrayList();
                                            CameraX cameraX2 = dVar3.f16429e;
                                            Intrinsics.c(cameraX2);
                                            LinkedHashSet<CameraInternal> linkedHashSetH = cameraX2.f13437a.h();
                                            Intrinsics.checkNotNullExpressionValue(linkedHashSetH, "getCameras(...)");
                                            Iterator<CameraInternal> it = linkedHashSetH.iterator();
                                            while (it.hasNext()) {
                                                InterfaceC1433u interfaceC1433uA4 = it.next().a();
                                                Intrinsics.checkNotNullExpressionValue(interfaceC1433uA4, "getCameraInfo(...)");
                                                arrayList.add(interfaceC1433uA4);
                                            }
                                            Trace.endSection();
                                            numValueOf2 = Integer.valueOf(arrayList.size());
                                        } catch (Throwable th2) {
                                            Trace.endSection();
                                            throw th2;
                                        }
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    p032c0.h hVar5 = mVar7.f34049h;
                                    if (hVar5 == null) {
                                        aVar4.invoke(new g());
                                        return;
                                    }
                                    hVar5.f16446a.h();
                                    TextureRegistry.SurfaceProducer surfaceProducer = mVar7.f34052k;
                                    if (surfaceProducer == null) {
                                        surfaceProducer = mVar7.f34043b.createSurfaceProducer();
                                        Intrinsics.checkNotNullExpressionValue(surfaceProducer, "createSurfaceProducer(...)");
                                    }
                                    mVar7.f34052k = surfaceProducer;
                                    Intrinsics.c(surfaceProducer);
                                    Intrinsics.checkNotNullParameter(surfaceProducer, "surfaceProducer");
                                    Cc.a aVar5 = new Cc.a(7, mVar7, surfaceProducer);
                                    s sVar = new s(androidx.camera.core.impl.r.V(new l0.a().f13888a));
                                    androidx.camera.core.impl.o.A(sVar);
                                    l0 l0Var = new l0(sVar);
                                    l0Var.L(aVar5);
                                    mVar7.f34051j = l0Var;
                                    L.c cVar2 = new L.c();
                                    cVar2.f13499a.s(androidx.camera.core.impl.l.f13751Q, 0);
                                    cVar2.f13499a.s(androidx.camera.core.impl.l.f13754T, 1);
                                    Intrinsics.checkNotNullExpressionValue(cVar2, "setOutputImageFormat(...)");
                                    if (size2 == null) {
                                        size2 = new Size(1920, 1080);
                                    }
                                    Z.c.a aVar6 = new Z.c.a();
                                    aVar6.f10142b = new Z.d(size2, 1);
                                    cVar2.f13499a.s(androidx.camera.core.impl.o.f13781w, aVar6.a());
                                    androidx.camera.core.impl.l lVar = new androidx.camera.core.impl.l(androidx.camera.core.impl.r.V(cVar2.f13499a));
                                    androidx.camera.core.impl.o.A(lVar);
                                    new L(lVar);
                                    mVar7.f34046e.f34013d = new A3.g(mVar7, 11);
                                    androidx.camera.core.impl.l lVar2 = new androidx.camera.core.impl.l(androidx.camera.core.impl.r.V(cVar2.f13499a));
                                    androidx.camera.core.impl.o.A(lVar2);
                                    L l9 = new L(lVar2);
                                    ExecutorService executorService = mVar7.f34057p;
                                    h hVar6 = mVar7.f34066y;
                                    synchronized (l9.f13490r) {
                                        try {
                                            O o10 = l9.f13491s;
                                            if (o10 != null) {
                                                I9.a aVar7 = new I9.a(hVar6, 5);
                                                synchronized (o10.f13534t) {
                                                    o10.f13515a = aVar7;
                                                    o10.f13521g = executorService;
                                                }
                                            }
                                            if (l9.f13493u == null) {
                                                l9.s();
                                            }
                                            l9.f13492t = executorService;
                                            l9.f13493u = hVar6;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    Intrinsics.checkNotNullExpressionValue(l9, "apply(...)");
                                    mVar7.f34056o = l9;
                                    try {
                                        p032c0.h hVar7 = mVar7.f34049h;
                                        if (hVar7 != null) {
                                            ComponentCallbacks2 componentCallbacks2 = mVar7.f34042a;
                                            Intrinsics.d(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                            bVarA3 = hVar7.a((InterfaceC1494q) componentCallbacks2, c1435w2, mVar7.f34051j, l9);
                                        } else {
                                            bVarA3 = null;
                                        }
                                        mVar7.f34050i = bVarA3;
                                        if (bVarA3 != null) {
                                            if (z12 && !z13 && ((C0953d) bVarA3.a()).A()) {
                                                Activity activity2 = mVar7.f34042a;
                                                Object systemService = activity2.getSystemService("sensor");
                                                e eVar4 = new e(systemService instanceof SensorManager ? (SensorManager) systemService : null, new p193m3.h(mVar7, 1));
                                                if (eVar4.f34004c) {
                                                    zRegisterListener = true;
                                                } else {
                                                    SensorManager sensorManager3 = eVar4.f34002a;
                                                    if (sensorManager3 == null || (defaultSensor = sensorManager3.getDefaultSensor(5)) == null) {
                                                        zRegisterListener = false;
                                                    } else {
                                                        zRegisterListener = sensorManager3.registerListener(eVar4, defaultSensor, 3);
                                                        eVar4.f34004c = zRegisterListener;
                                                    }
                                                }
                                                if (zRegisterListener) {
                                                    mVar7.f34058q = eVar4;
                                                    ((P) bVarA3.a()).f5308a.q().e((InterfaceC1494q) activity2, new m.f(new a(mVar7, 9)));
                                                }
                                            }
                                            AbstractC1499w<Integer> abstractC1499wH = ((C0953d) bVarA3.a()).h();
                                            ComponentCallbacks2 componentCallbacks3 = mVar7.f34042a;
                                            Intrinsics.d(componentCallbacks3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                            abstractC1499wH.e((InterfaceC1494q) componentCallbacks3, new m.f(new Ce.c(5, rVar2, mVar7)));
                                            ((C0953d) bVarA3.a()).G().e((InterfaceC1494q) mVar7.f34042a, new m.f(new a(bVar6, 8)));
                                            if (((C0953d) bVarA3.a()).A()) {
                                                ((C0952c) bVarA3.f()).h(z13);
                                            }
                                            if (d13 != null) {
                                                try {
                                                    double dDoubleValue = d13.doubleValue();
                                                    if (0.0d > dDoubleValue || dDoubleValue > 1.0d) {
                                                        ((C0952c) bVarA3.f()).e((float) d13.doubleValue());
                                                    } else {
                                                        ((C0952c) bVarA3.f()).c((float) d13.doubleValue());
                                                    }
                                                } catch (Exception unused5) {
                                                    e eVar5 = mVar7.f34058q;
                                                    if (eVar5 != null && eVar5.f34004c) {
                                                        SensorManager sensorManager4 = eVar5.f34002a;
                                                        if (sensorManager4 != null) {
                                                            sensorManager4.unregisterListener(eVar5);
                                                        }
                                                        eVar5.f34004c = false;
                                                    }
                                                    mVar7.f34058q = null;
                                                    aVar4.invoke(new A());
                                                    return;
                                                }
                                            }
                                        }
                                        Integer num8 = null;
                                        CameraInternal cameraInternalD = l9.d();
                                        Size sizeC = l9.c();
                                        if (cameraInternalD == null || sizeC == null) {
                                            n0Var = null;
                                        } else {
                                            Rect rect = l9.f13578k;
                                            if (rect == null) {
                                                z11 = false;
                                                rect = new Rect(0, 0, sizeC.getWidth(), sizeC.getHeight());
                                            } else {
                                                z11 = false;
                                            }
                                            n0Var = new n0(sizeC, rect, l9.i(cameraInternalD, z11));
                                        }
                                        Intrinsics.c(n0Var);
                                        Size size3 = n0Var.f13890a.f13619a;
                                        Intrinsics.checkNotNullExpressionValue(size3, "getResolution(...)");
                                        double width = size3.getWidth();
                                        double height = size3.getHeight();
                                        p032c0.b bVar7 = mVar7.f34050i;
                                        int iD = (bVar7 == null || (interfaceC1433uA3 = bVar7.a()) == null) ? 0 : ((P) interfaceC1433uA3).d();
                                        boolean z14 = iD % 180 == 0;
                                        p032c0.b bVar8 = mVar7.f34050i;
                                        Integer numValueOf3 = (bVar8 == null || (interfaceC1433uA2 = bVar8.a()) == null) ? null : Integer.valueOf(((P) interfaceC1433uA2).f5308a.s());
                                        if (numValueOf3 == null || numValueOf3.intValue() != 1) {
                                            if (numValueOf3 != null && numValueOf3.intValue() == 0) {
                                                i12 = 0;
                                                num7 = 0;
                                            } else {
                                                i12 = 0;
                                                if (numValueOf3 == null) {
                                                    i13 = 2;
                                                } else {
                                                    i13 = 2;
                                                    if (numValueOf3.intValue() == 2) {
                                                        num8 = 2;
                                                    }
                                                    num7 = num8;
                                                }
                                                if (numValueOf3 != null) {
                                                    numValueOf3.intValue();
                                                }
                                                num7 = num8;
                                            }
                                            bVar4 = mVar7.f34050i;
                                            if (bVar4 != null || (interfaceC1433uA = bVar4.a()) == null) {
                                                i14 = -1;
                                            } else {
                                                C0953d c0953d = (C0953d) interfaceC1433uA;
                                                if (!c0953d.A()) {
                                                    iIntValue6 = -1;
                                                } else if (mVar7.f34058q != null) {
                                                    iIntValue6 = i13;
                                                } else {
                                                    Integer numD2 = c0953d.h().d();
                                                    if (numD2 != null) {
                                                        iIntValue6 = numD2.intValue();
                                                    } else {
                                                        iIntValue6 = -1;
                                                    }
                                                }
                                                i14 = iIntValue6;
                                            }
                                            hVar2 = mVar7.f34046e;
                                            hVar2.f34012c = hVar2.c();
                                            hVar2.f34016g = -1;
                                            activity = hVar2.f34010a;
                                            Object systemService2 = activity.getSystemService("display");
                                            Intrinsics.d(systemService2, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
                                            handler = hVar2.f34014e;
                                            ((DisplayManager) systemService2).registerDisplayListener(hVar2.f34017h, handler);
                                            iVar = hVar2.f34018i;
                                            if (iVar == null) {
                                                iVar = new i(hVar2, activity);
                                                hVar2.f34018i = iVar;
                                            }
                                            if (iVar.canDetectOrientation()) {
                                                iVar.enable();
                                            }
                                            deviceOrientation = hVar2.f34012c;
                                            if (deviceOrientation != null) {
                                                handler.post(new A(11, hVar2, deviceOrientation));
                                            }
                                            if (z14) {
                                                d11 = width;
                                            } else {
                                                d11 = height;
                                            }
                                            if (z14) {
                                                d12 = height;
                                            } else {
                                                d12 = width;
                                            }
                                            hVar3 = mVar7.f34046e;
                                            deviceOrientationC = hVar3.f34012c;
                                            if (deviceOrientationC == null) {
                                                deviceOrientationC = hVar3.c();
                                            }
                                            String strA = p266qc.b.a(deviceOrientationC);
                                            TextureRegistry.SurfaceProducer surfaceProducer2 = mVar7.f34052k;
                                            Intrinsics.c(surfaceProducer2);
                                            boolean zHandlesCropAndRotation = surfaceProducer2.handlesCropAndRotation();
                                            TextureRegistry.SurfaceProducer surfaceProducer3 = mVar7.f34052k;
                                            Intrinsics.c(surfaceProducer3);
                                            long jId = surfaceProducer3.id();
                                            if (numValueOf2 != null) {
                                                iIntValue5 = numValueOf2.intValue();
                                            } else {
                                                iIntValue5 = i12;
                                            }
                                            gVar3.invoke(new p250pc.a(d11, d12, strA, iD, zHandlesCropAndRotation, i14, jId, iIntValue5, num7));
                                        }
                                        num7 = 1;
                                        i12 = 0;
                                        i13 = 2;
                                        bVar4 = mVar7.f34050i;
                                        if (bVar4 != null) {
                                            i14 = -1;
                                        } else {
                                            i14 = -1;
                                        }
                                        hVar2 = mVar7.f34046e;
                                        hVar2.f34012c = hVar2.c();
                                        hVar2.f34016g = -1;
                                        activity = hVar2.f34010a;
                                        Object systemService3 = activity.getSystemService("display");
                                        Intrinsics.d(systemService3, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
                                        handler = hVar2.f34014e;
                                        ((DisplayManager) systemService3).registerDisplayListener(hVar2.f34017h, handler);
                                        iVar = hVar2.f34018i;
                                        if (iVar == null) {
                                            iVar = new i(hVar2, activity);
                                            hVar2.f34018i = iVar;
                                        }
                                        if (iVar.canDetectOrientation()) {
                                            iVar.enable();
                                        }
                                        deviceOrientation = hVar2.f34012c;
                                        if (deviceOrientation != null) {
                                            handler.post(new A(11, hVar2, deviceOrientation));
                                        }
                                        if (z14) {
                                            d11 = width;
                                        } else {
                                            d11 = height;
                                        }
                                        if (z14) {
                                            d12 = height;
                                        } else {
                                            d12 = width;
                                        }
                                        hVar3 = mVar7.f34046e;
                                        deviceOrientationC = hVar3.f34012c;
                                        if (deviceOrientationC == null) {
                                            deviceOrientationC = hVar3.c();
                                        }
                                        String strA2 = p266qc.b.a(deviceOrientationC);
                                        TextureRegistry.SurfaceProducer surfaceProducer4 = mVar7.f34052k;
                                        Intrinsics.c(surfaceProducer4);
                                        boolean zHandlesCropAndRotation2 = surfaceProducer4.handlesCropAndRotation();
                                        TextureRegistry.SurfaceProducer surfaceProducer5 = mVar7.f34052k;
                                        Intrinsics.c(surfaceProducer5);
                                        long jId2 = surfaceProducer5.id();
                                        if (numValueOf2 != null) {
                                            iIntValue5 = numValueOf2.intValue();
                                        } else {
                                            iIntValue5 = i12;
                                        }
                                        gVar3.invoke(new p250pc.a(d11, d12, strA2, iD, zHandlesCropAndRotation2, i14, jId2, iIntValue5, num7));
                                    } catch (Exception unused6) {
                                        aVar4.invoke(new z());
                                    }
                                } catch (Exception unused7) {
                                    aVar4.invoke(new z());
                                }
                            }
                        }, executorC);
                        return;
                    }
                    break;
                case 109757585:
                    if (str2.equals("state")) {
                        u uVar = this.f34086c;
                        Activity activity = this.f34084a;
                        uVar.getClass();
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        result.success(Integer.valueOf(p270r0.a.a(activity, "android.permission.CAMERA") == 0 ? 1 : 2));
                        return;
                    }
                    break;
                case 1095692943:
                    if (str2.equals("request")) {
                        u uVar2 = this.f34086c;
                        Activity activity2 = this.f34084a;
                        Function1<PluginRegistry.RequestPermissionsResultListener, Unit> addPermissionListener = this.f34087d;
                        a callback = new a(result);
                        uVar2.getClass();
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter(addPermissionListener, "addPermissionListener");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (uVar2.f34099b) {
                            callback.a("MOBILE_SCANNER_CAMERA_PERMISSION_REQUEST_PENDING");
                            return;
                        }
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        if ((p270r0.a.a(activity2, "android.permission.CAMERA") == 0 ? 1 : 2) == 1) {
                            callback.a(null);
                            return;
                        }
                        if (uVar2.f34098a == null) {
                            w wVar = new w(new v(uVar2, callback));
                            uVar2.f34098a = wVar;
                            addPermissionListener.invoke(wVar);
                        }
                        uVar2.f34099b = true;
                        C3144a.e(activity2, new String[]{"android.permission.CAMERA"}, 1926);
                        return;
                    }
                    break;
                case 1212375822:
                    if (str2.equals("getBestCloseRangeScanningLens")) {
                        try {
                            p pVar3 = p.f34078a;
                            CameraManager cameraManager3 = (CameraManager) this.f34088e.getValue();
                            pVar3.getClass();
                            Intrinsics.checkNotNullParameter(cameraManager3, "cameraManager");
                            try {
                                String[] cameraIdList = cameraManager3.getCameraIdList();
                                Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
                                num = cameraIdList.length != 0 ? 0 : null;
                                break;
                            } catch (Exception e12) {
                                Log.e("MobileScannerLensSelector", "Failed to enumerate cameras", e12);
                            }
                            result.success(num);
                            return;
                        } catch (Exception e13) {
                            String localizedMessage2 = e13.getLocalizedMessage();
                            if (localizedMessage2 == null) {
                                localizedMessage2 = "An unknown error occurred.";
                            }
                            result.error("MOBILE_SCANNER_GENERIC_ERROR", localizedMessage2, null);
                            return;
                        }
                    }
                    break;
                case 1392317846:
                    if (str2.equals("setFocus")) {
                        Double d11 = (Double) call.argument("dx");
                        Float fValueOf = d11 != null ? Float.valueOf((float) d11.doubleValue()) : null;
                        Double d12 = (Double) call.argument("dy");
                        Float fValueOf2 = d12 != null ? Float.valueOf((float) d12.doubleValue()) : null;
                        if (fValueOf != null && fValueOf2 != null) {
                            float fFloatValue = fValueOf.floatValue();
                            if (0.0f <= fFloatValue && fFloatValue <= 1.0f) {
                                float fFloatValue2 = fValueOf2.floatValue();
                                if (0.0f <= fFloatValue2 && fFloatValue2 <= 1.0f) {
                                    try {
                                        m mVar7 = this.f34094k;
                                        if (mVar7 != null) {
                                            mVar7.c(fValueOf.floatValue(), fValueOf2.floatValue());
                                        }
                                        result.success(null);
                                        return;
                                    } catch (B unused5) {
                                        result.error("MOBILE_SCANNER_GENERIC_ERROR", "Cannot set focus when camera is stopped.", null);
                                        return;
                                    } catch (Exception e14) {
                                        result.error("MOBILE_SCANNER_GENERIC_ERROR", "An unknown error occurred.", e14.getLocalizedMessage());
                                        return;
                                    }
                                }
                            }
                        }
                        result.error("MOBILE_SCANNER_INVALID_FOCUS_POINT", "The focus coordinates are not valid.", null);
                        return;
                    }
                    break;
                case 1403963912:
                    if (str2.equals("setScale")) {
                        try {
                            m mVar8 = this.f34094k;
                            Intrinsics.c(mVar8);
                            Object obj3 = call.arguments;
                            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Double");
                            mVar8.d(((Double) obj3).doubleValue());
                            result.success(null);
                            return;
                        } catch (A unused6) {
                            result.error("MOBILE_SCANNER_GENERIC_ERROR", "The zoom scale should be between 0 and 1 (both inclusive)", null);
                            return;
                        } catch (B unused7) {
                            result.error("MOBILE_SCANNER_SET_SCALE_WHEN_STOPPED_ERROR", "The zoom scale cannot be changed when the camera is stopped.", null);
                            return;
                        }
                    }
                    break;
                case 2023844470:
                    if (str2.equals("updateScanWindow")) {
                        m mVar9 = this.f34094k;
                        if (mVar9 != null) {
                            mVar9.f34060s = (List) call.argument("rect");
                        }
                        result.success(null);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
