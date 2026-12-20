package p234oc;

import O.C0952c;
import O.C0953d;
import O.P;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.SensorManager;
import android.media.Image;
import android.os.Trace;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.B;
import androidx.camera.core.CameraState;
import androidx.camera.core.H;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.L;
import androidx.camera.core.impl.r;
import androidx.camera.core.j0;
import androidx.camera.core.l0;
import androidx.camera.core.t0;
import androidx.camera.core.v0;
import androidx.lifecycle.A;
import androidx.lifecycle.InterfaceC1494q;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import dev.steenbakker.mobile_scanner.objects.DetectionSpeed;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.view.TextureRegistry;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p032c0.h;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.o;
import p316te.G;

/* JADX INFO: compiled from: MobileScanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0099\u00012\u00020\u0001:\u0002\u0099\u0001B§\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012~\u0010\u0006\u001az\u0012'\u0012%\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t0\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u0007j\u0002`\u0014\u0012%\u0010\u0015\u001a!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00130\u0016j\u0002`\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0016\u00128\b\u0003\u0010\u001f\u001a2\u0012\u0013\u0012\u00110!¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020#0 ¢\u0006\u0004\b$\u0010%J\u0010\u0010]\u001a\u00020^2\u0006\u00100\u001a\u000201H\u0007J\u0019\u0010_\u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0002\u0010`J&\u0010a\u001a\u00020@2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\b2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020eH\u0007Jÿ\u0001\u0010f\u001a\u00020\u00132\b\u0010g\u001a\u0004\u0018\u00010\u001c2\u0006\u0010V\u001a\u00020@2\u0006\u0010h\u001a\u00020-2\u0006\u0010i\u001a\u00020@2\u0006\u0010j\u001a\u00020@2\u0006\u0010R\u001a\u00020S2%\u0010H\u001a!\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u00130\u0016j\u0002`J2%\u0010k\u001a!\u0012\u0013\u0012\u00110l¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(m\u0012\u0004\u0012\u00020\u00130\u0016j\u0002`n2%\u0010o\u001a!\u0012\u0013\u0012\u00110p¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(q\u0012\u0004\u0012\u00020\u00130\u0016j\u0002`r2%\u0010\u0015\u001a!\u0012\u0017\u0012\u00150sj\u0002`u¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(t\u0012\u0004\u0012\u00020\u00130\u00162\u0006\u0010T\u001a\u00020U2\b\u0010v\u001a\u0004\u0018\u00010w2\u0006\u0010Q\u001a\u00020@2\b\u0010x\u001a\u0004\u0018\u00010lH\u0007¢\u0006\u0002\u0010yJ\u0010\u0010z\u001a\u00020\u00132\b\b\u0002\u0010{\u001a\u00020@J\u0010\u0010|\u001a\u00020\u00132\b\b\u0002\u0010{\u001a\u00020@J\b\u0010}\u001a\u00020\u0013H\u0002J\b\u0010~\u001a\u00020\u0013H\u0002J\u0010\u0010\u007f\u001a\u00020\u00132\u0006\u0010*\u001a\u00020+H\u0002J\t\u0010\u0080\u0001\u001a\u00020\u0013H\u0002J%\u0010\u0081\u0001\u001a\u00020\u0013*\n\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u00012\u000e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0085\u0001H\u0002J\t\u0010\u0086\u0001\u001a\u00020@H\u0002J\u0007\u0010\u0087\u0001\u001a\u00020\u0013J\u0082\u0001\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u000f\u001a\u00030\u0089\u00012\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u001c2;\u0010\u008b\u0001\u001a6\u0012'\u0012%\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t0\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00130\u0016j\u0003`\u008c\u00012(\u0010\u008d\u0001\u001a#\u0012\u0014\u0012\u00120\n¢\u0006\r\b\u000b\u0012\t\b\f\u0012\u0005\b\b(\u008e\u0001\u0012\u0004\u0012\u00020\u00130\u0016j\u0003`\u008f\u0001J\u0010\u0010\u0090\u0001\u001a\u00020\u00132\u0007\u0010\u0091\u0001\u001a\u00020lJ\u0010\u0010\u0092\u0001\u001a\u00020\u00132\u0007\u0010\u0093\u0001\u001a\u00020lJ\u0007\u0010\u0094\u0001\u001a\u00020\u0013J\u0019\u0010\u0095\u0001\u001a\u00020\u00132\u0007\u0010\u0096\u0001\u001a\u00020L2\u0007\u0010\u0097\u0001\u001a\u00020LJ\u0007\u0010\u0098\u0001\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0086\u0001\u0010\u0006\u001az\u0012'\u0012%\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t0\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u0007j\u0002`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010\u0015\u001a!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00130\u0016j\u0002`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u001b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000RD\u0010\u001f\u001a2\u0012\u0013\u0012\u00110!¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020#0 X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R&\u00100\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R&\u00108\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b9\u00103\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010>\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010C\u001a\n E*\u0004\u0018\u00010D0DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010H\u001a%\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016j\u0004\u0018\u0001`JX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010K\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u000e\u0010Q\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010X\u001a\u00020Y8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bZ\u00103\u001a\u0004\b[\u0010\\¨\u0006\u009a\u0001"}, d2 = {"Ldev/steenbakker/mobile_scanner/MobileScanner;", "", "activity", "Landroid/app/Activity;", "textureRegistry", "Lio/flutter/view/TextureRegistry;", "mobileScannerCallback", "Lkotlin/Function4;", "", "", "", "Lkotlin/ParameterName;", Constants.NAME, "barcodes", "", "image", "", "width", "height", "", "Ldev/steenbakker/mobile_scanner/MobileScannerCallback;", "mobileScannerErrorCallback", "Lkotlin/Function1;", "error", "Ldev/steenbakker/mobile_scanner/MobileScannerErrorCallback;", "deviceOrientationListener", "Ldev/steenbakker/mobile_scanner/DeviceOrientationListener;", "barcodeScannerFactory", "Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;", "options", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "inputImageFactory", "Lkotlin/Function2;", "Landroid/media/Image;", "rotationDegrees", "Lcom/google/mlkit/vision/common/InputImage;", "<init>", "(Landroid/app/Activity;Lio/flutter/view/TextureRegistry;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Ldev/steenbakker/mobile_scanner/DeviceOrientationListener;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getInputImageFactory$mobile_scanner_release", "()Lkotlin/jvm/functions/Function2;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "camera", "Landroidx/camera/core/Camera;", "cameraSelector", "Landroidx/camera/core/CameraSelector;", "preview", "Landroidx/camera/core/Preview;", "surfaceProducer", "Lio/flutter/view/TextureRegistry$SurfaceProducer;", "getSurfaceProducer$mobile_scanner_release$annotations", "()V", "getSurfaceProducer$mobile_scanner_release", "()Lio/flutter/view/TextureRegistry$SurfaceProducer;", "setSurfaceProducer$mobile_scanner_release", "(Lio/flutter/view/TextureRegistry$SurfaceProducer;)V", "scanner", "getScanner$mobile_scanner_release$annotations", "getScanner$mobile_scanner_release", "()Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "setScanner$mobile_scanner_release", "(Lcom/google/mlkit/vision/barcode/BarcodeScanner;)V", "lastScanned", "scannerTimeout", "", "imageAnalysis", "Landroidx/camera/core/ImageAnalysis;", "analysisExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "autoTorch", "Ldev/steenbakker/mobile_scanner/AutoTorch;", "torchStateCallback", "state", "Ldev/steenbakker/mobile_scanner/TorchStateCallback;", "scanWindow", "", "getScanWindow", "()Ljava/util/List;", "setScanWindow", "(Ljava/util/List;)V", "invertImage", "detectionSpeed", "Ldev/steenbakker/mobile_scanner/objects/DetectionSpeed;", "detectionTimeout", "", "returnImage", "isPaused", "captureOutput", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "getCaptureOutput$annotations", "getCaptureOutput", "()Landroidx/camera/core/ImageAnalysis$Analyzer;", "createSurfaceProvider", "Landroidx/camera/core/Preview$SurfaceProvider;", "getCameraLensFacing", "(Landroidx/camera/core/Camera;)Ljava/lang/Integer;", "isBarcodeInScanWindow", OptionalModuleUtils.BARCODE, "Lcom/google/mlkit/vision/barcode/common/Barcode;", "inputImage", "Landroidx/camera/core/ImageProxy;", "start", "barcodeScannerOptions", "cameraPosition", "torch", "autoTorchEnabled", "zoomScaleStateCallback", "", "zoomScale", "Ldev/steenbakker/mobile_scanner/ZoomScaleStateCallback;", "mobileScannerStartedCallback", "Ldev/steenbakker/mobile_scanner/objects/MobileScannerStartParameters;", Constants.PARAMETERS, "Ldev/steenbakker/mobile_scanner/MobileScannerStartedCallback;", "Ljava/lang/Exception;", io.flutter.plugins.firebase.crashlytics.Constants.EXCEPTION, "Lkotlin/Exception;", "cameraResolutionWanted", "Landroid/util/Size;", "initialZoom", "(Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;ZLandroidx/camera/core/CameraSelector;ZZLdev/steenbakker/mobile_scanner/objects/DetectionSpeed;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JLandroid/util/Size;ZLjava/lang/Double;)V", "pause", "force", "stop", "pauseCamera", "releaseCamera", "startAutoTorch", "stopAutoTorch", "onFailure", "Lcom/google/common/util/concurrent/ListenableFuture;", "Ljava/lang/Void;", "block", "Lkotlin/Function0;", "isStopped", "toggleTorch", "analyzeImage", "Landroid/net/Uri;", "scannerOptions", "onSuccess", "Ldev/steenbakker/mobile_scanner/AnalyzerSuccessCallback;", "onError", "message", "Ldev/steenbakker/mobile_scanner/AnalyzerErrorCallback;", "setScale", "scale", "setZoomRatio", "zoomRatio", "resetScale", "setFocus", "x", "y", "dispose", "Companion", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public static final c f34041z = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f34042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TextureRegistry f34043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final o<List<? extends Map<String, ? extends Object>>, byte[], Integer, Integer, Unit> f34044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function1<String, Unit> f34045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f34046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Function1<BarcodeScannerOptions, BarcodeScanner> f34047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Function2<Image, Integer, InputImage> f34048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public h f34049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public p032c0.b f34050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public l0 f34051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public TextureRegistry.SurfaceProducer f34052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public BarcodeScanner f34053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public List<String> f34054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public L f34056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ExecutorService f34057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public p234oc.e f34058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public r f34059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public List<Float> f34060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f34061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public DetectionSpeed f34062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f34063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f34064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f34065x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final p155jc.h f34066y;

    /* JADX INFO: compiled from: MobileScanner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class a extends C2986p implements Function1<BarcodeScannerOptions, BarcodeScanner> {
        public a(Object obj) {
            super(1, obj, c.class, "defaultBarcodeScannerFactory", "defaultBarcodeScannerFactory(Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;)Lcom/google/mlkit/vision/barcode/BarcodeScanner;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final BarcodeScanner invoke(BarcodeScannerOptions barcodeScannerOptions) {
            BarcodeScannerOptions barcodeScannerOptions2 = barcodeScannerOptions;
            ((c) this.receiver).getClass();
            BarcodeScanner client = barcodeScannerOptions2 == null ? BarcodeScanning.getClient() : BarcodeScanning.getClient(barcodeScannerOptions2);
            Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
            return client;
        }
    }

    /* JADX INFO: compiled from: MobileScanner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class b extends C2986p implements Function2<Image, Integer, InputImage> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f34067a = new b();

        public b() {
            super(2, InputImage.class, "fromMediaImage", "fromMediaImage(Landroid/media/Image;I)Lcom/google/mlkit/vision/common/InputImage;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final InputImage invoke(Image image, Integer num) {
            Image p10 = image;
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(p10, "p0");
            return InputImage.fromMediaImage(p10, iIntValue);
        }
    }

    /* JADX INFO: compiled from: MobileScanner.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Ldev/steenbakker/mobile_scanner/MobileScanner$Companion;", "", "<init>", "()V", "configureCameraProcessProvider", "", "defaultBarcodeScannerFactory", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "options", "Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: MobileScanner.kt */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34068a;

        static {
            int[] iArr = new int[CameraState.Type.values().length];
            try {
                iArr[CameraState.Type.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraState.Type.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34068a = iArr;
        }
    }

    /* JADX INFO: compiled from: MobileScanner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "dev.steenbakker.mobile_scanner.MobileScanner$captureOutput$1$2$1", f = "MobileScanner.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class e extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I<Bitmap> f34069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1414b0 f34070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ m f34071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List<Map<String, Object>> f34072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f34073e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(I<Bitmap> i10, InterfaceC1414b0 interfaceC1414b0, m mVar, List<Map<String, Object>> list, AtomicBoolean atomicBoolean, p045cd.b<? super e> bVar) {
            super(2, bVar);
            this.f34069a = i10;
            this.f34070b = interfaceC1414b0;
            this.f34071c = mVar;
            this.f34072d = list;
            this.f34073e = atomicBoolean;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new e(this.f34069a, this.f34070b, this.f34071c, this.f34072d, this.f34073e, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Bitmap bitmapY0;
            Exception e10;
            InterfaceC1433u interfaceC1433uA;
            AtomicBoolean atomicBoolean = this.f34073e;
            m mVar = this.f34071c;
            InterfaceC1414b0 interfaceC1414b0 = this.f34070b;
            I<Bitmap> i10 = this.f34069a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Bitmap bitmapB = null;
            try {
                bitmapY0 = i10.f31220a;
                if (bitmapY0 == null) {
                    bitmapY0 = interfaceC1414b0.y0();
                    Intrinsics.checkNotNullExpressionValue(bitmapY0, "toBitmap(...)");
                }
                try {
                    try {
                        p032c0.b bVar = mVar.f34050i;
                        bitmapB = p266qc.a.b(bitmapY0, (bVar == null || (interfaceC1433uA = bVar.a()) == null) ? 90 : ((P) interfaceC1433uA).f5308a.d());
                        if (mVar.f34061t) {
                            Bitmap bitmapA = p266qc.a.a(bitmapB);
                            bitmapB.recycle();
                            bitmapB = bitmapA;
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapB.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                        mVar.f34044c.k(this.f34072d, byteArrayOutputStream.toByteArray(), new Integer(bitmapB.getWidth()), new Integer(bitmapB.getHeight()));
                        if (!bitmapB.isRecycled()) {
                            bitmapB.recycle();
                        }
                        if (!bitmapY0.isRecycled()) {
                            bitmapY0.recycle();
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        Function1<String, Unit> function1 = mVar.f34045d;
                        String localizedMessage = e10.getLocalizedMessage();
                        if (localizedMessage == null) {
                            localizedMessage = e10.toString();
                        }
                        function1.invoke(localizedMessage);
                        if (bitmapB != null && !bitmapB.isRecycled()) {
                            bitmapB.recycle();
                        }
                        if (bitmapY0 != null && !bitmapY0.isRecycled()) {
                        }
                        m.a(atomicBoolean, i10, interfaceC1414b0);
                        return Unit.f31176a;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (bitmapB != null && !bitmapB.isRecycled()) {
                        bitmapB.recycle();
                    }
                    if (bitmapY0 != null && !bitmapY0.isRecycled()) {
                        bitmapY0.recycle();
                    }
                    m.a(atomicBoolean, i10, interfaceC1414b0);
                    throw th;
                }
            } catch (Exception e12) {
                e10 = e12;
                bitmapY0 = null;
            } catch (Throwable th2) {
                th = th2;
                bitmapY0 = null;
                if (bitmapB != null) {
                    bitmapB.recycle();
                }
                if (bitmapY0 != null) {
                    bitmapY0.recycle();
                }
                m.a(atomicBoolean, i10, interfaceC1414b0);
                throw th;
            }
            m.a(atomicBoolean, i10, interfaceC1414b0);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: MobileScanner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class f implements A, p174kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f34074a;

        public f(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f34074a = function;
        }

        @Override // androidx.lifecycle.A
        public final /* synthetic */ void a(Object obj) {
            this.f34074a.invoke(obj);
        }

        @Override // p174kotlin.jvm.internal.m
        @NotNull
        public final kotlin.f<?> b() {
            return this.f34074a;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof A) && (obj instanceof p174kotlin.jvm.internal.m)) {
                return Intrinsics.a(b(), ((p174kotlin.jvm.internal.m) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull Activity activity, @NotNull TextureRegistry textureRegistry, @NotNull o<? super List<? extends Map<String, ? extends Object>>, ? super byte[], ? super Integer, ? super Integer, Unit> mobileScannerCallback, @NotNull Function1<? super String, Unit> mobileScannerErrorCallback, @NotNull h deviceOrientationListener, @NotNull Function1<? super BarcodeScannerOptions, ? extends BarcodeScanner> barcodeScannerFactory, @NotNull Function2<? super Image, ? super Integer, ? extends InputImage> inputImageFactory) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(textureRegistry, "textureRegistry");
        Intrinsics.checkNotNullParameter(mobileScannerCallback, "mobileScannerCallback");
        Intrinsics.checkNotNullParameter(mobileScannerErrorCallback, "mobileScannerErrorCallback");
        Intrinsics.checkNotNullParameter(deviceOrientationListener, "deviceOrientationListener");
        Intrinsics.checkNotNullParameter(barcodeScannerFactory, "barcodeScannerFactory");
        Intrinsics.checkNotNullParameter(inputImageFactory, "inputImageFactory");
        this.f34042a = activity;
        this.f34043b = textureRegistry;
        this.f34044c = mobileScannerCallback;
        this.f34045d = mobileScannerErrorCallback;
        this.f34046e = deviceOrientationListener;
        this.f34047f = barcodeScannerFactory;
        this.f34048g = inputImageFactory;
        f34041z.getClass();
        try {
            Camera2Config.f11541a.getClass();
            B.a aVarA = B.a.a(Camera2Config.a.a());
            androidx.camera.core.impl.q qVar = aVarA.f13429a;
            qVar.s(B.f13422V, 6);
            Intrinsics.checkNotNullExpressionValue(aVarA, "apply(...)");
            h.a aVar = h.f16444b;
            B cameraXConfig = new B(r.V(qVar));
            Intrinsics.checkNotNullExpressionValue(cameraXConfig, "build(...)");
            aVar.getClass();
            Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
            p366x1.a.a("CX:configureInstance");
            try {
                h.f16445c.f16446a.e(cameraXConfig);
                Unit unit = Unit.f31176a;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (IllegalStateException unused) {
        }
        this.f34057p = Executors.newSingleThreadExecutor();
        this.f34062u = DetectionSpeed.NO_DUPLICATES;
        this.f34063v = 250L;
        this.f34066y = new p155jc.h(this, 2);
    }

    public /* synthetic */ m(Activity activity, TextureRegistry textureRegistry, o oVar, Function1 function1, h hVar, Function1 function2, Function2 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, textureRegistry, oVar, function1, hVar, (i10 & 32) != 0 ? new a(f34041z) : function2, (i10 & 64) != 0 ? b.f34067a : function3);
    }

    public static final void a(AtomicBoolean atomicBoolean, I<Bitmap> i10, InterfaceC1414b0 interfaceC1414b0) throws Exception {
        if (atomicBoolean.compareAndSet(false, true)) {
            Bitmap bitmap = i10.f31220a;
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            interfaceC1414b0.close();
        }
    }

    public static boolean b(@NotNull List scanWindow, @NotNull Barcode barcode, @NotNull t0 inputImage) {
        Intrinsics.checkNotNullParameter(scanWindow, "scanWindow");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(inputImage, "inputImage");
        Point[] cornerPoints = barcode.getCornerPoints();
        if (cornerPoints == null) {
            return false;
        }
        try {
            int iB = inputImage.f13962e.b();
            int i10 = iB % 180;
            int i11 = inputImage.f13964g;
            int i12 = inputImage.f13963f;
            int i13 = i10 == 0 ? i12 : i11;
            if (iB % 180 != 0) {
                i11 = i12;
            }
            float f10 = i13;
            float f11 = i11;
            Rect rect = new Rect(p235od.b.a(((Number) scanWindow.get(0)).floatValue() * f10), p235od.b.a(((Number) scanWindow.get(1)).floatValue() * f11), p235od.b.a(((Number) scanWindow.get(2)).floatValue() * f10), p235od.b.a(((Number) scanWindow.get(3)).floatValue() * f11));
            for (Point point : cornerPoints) {
                if (!rect.contains(point.x, point.y)) {
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public final void c(float f10, float f11) throws B {
        p032c0.b bVar = this.f34050i;
        if (bVar == null) {
            throw new B();
        }
        if (0.0f > f10 || f10 > 1.0f || 0.0f > f11 || f11 > 1.0f) {
            throw new IllegalArgumentException("Focus coordinates must be between 0.0 and 1.0");
        }
        v0 v0Var = new v0(1.0f, 1.0f);
        PointF pointF = new PointF(f10 / v0Var.f13966b, f11 / v0Var.f13967c);
        j0 j0Var = new j0(pointF.x, pointF.y, 0.15f, v0Var.f13871a);
        Intrinsics.checkNotNullExpressionValue(j0Var, "createPoint(...)");
        H h10 = new H(new H.a(j0Var, 1));
        Intrinsics.checkNotNullExpressionValue(h10, "build(...)");
        ((C0952c) bVar.f()).l(h10);
    }

    public final void d(double d10) throws A, B {
        if (d10 > 1.0d || d10 < 0.0d) {
            throw new A();
        }
        p032c0.b bVar = this.f34050i;
        if (bVar == null) {
            throw new B();
        }
        InterfaceC1427n interfaceC1427nF = bVar.f();
        if (interfaceC1427nF != null) {
            ((C0952c) interfaceC1427nF).c((float) d10);
        }
    }

    public final void e(boolean z10) throws p234oc.c {
        InterfaceC1433u interfaceC1433uA;
        if (!z10 && !this.f34065x && this.f34050i == null && this.f34051j == null) {
            throw new p234oc.c();
        }
        this.f34046e.d();
        p234oc.e eVar = this.f34058q;
        if (eVar != null && eVar.f34004c) {
            SensorManager sensorManager = eVar.f34002a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(eVar);
            }
            eVar.f34004c = false;
        }
        this.f34058q = null;
        ComponentCallbacks2 componentCallbacks2 = this.f34042a;
        Intrinsics.d(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        InterfaceC1494q interfaceC1494q = (InterfaceC1494q) componentCallbacks2;
        p032c0.b bVar = this.f34050i;
        if (bVar != null && (interfaceC1433uA = bVar.a()) != null) {
            C0953d c0953d = (C0953d) interfaceC1433uA;
            c0953d.h().j(interfaceC1494q);
            c0953d.G().j(interfaceC1494q);
            ((P) interfaceC1433uA).f5308a.q().j(interfaceC1494q);
        }
        h hVar = this.f34049h;
        if (hVar != null) {
            hVar.f16446a.h();
        }
        this.f34056o = null;
        TextureRegistry.SurfaceProducer surfaceProducer = this.f34052k;
        if (surfaceProducer != null) {
            surfaceProducer.release();
        }
        this.f34052k = null;
        BarcodeScanner barcodeScanner = this.f34053l;
        if (barcodeScanner != null) {
            barcodeScanner.close();
        }
        this.f34053l = null;
        this.f34054m = null;
        this.f34057p.shutdown();
        this.f34057p = Executors.newSingleThreadExecutor();
    }
}
