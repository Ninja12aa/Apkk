package io.flutter.embedding.engine;

import B.AbstractC0025m0;
import B.G;
import O2.X5;
import O3.y;
import V4.AbstractActivityC0630d;
import V4.C0638l;
import V4.EnumC0637k;
import V4.s;
import W4.b;
import W4.k;
import W4.l;
import W4.m;
import X4.e;
import X4.h;
import X4.i;
import Y4.a;
import Z4.c;
import Z4.d;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f5.C0968I;
import f5.C0970K;
import g5.C1024r;
import g5.InterfaceC1011e;
import h5.C1039a;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.embedding.engine.renderer.n;
import io.flutter.plugin.platform.C1055a;
import io.flutter.plugin.platform.C1058d;
import io.flutter.plugin.platform.t;
import io.flutter.plugin.platform.u;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.r;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.f;
import io.flutter.view.g;
import io.flutter.view.v;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import o4.C1501b;
import s2.j;
import z0.C1938g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static m asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private l accessibilityDelegate;
    private a deferredComponentManager;
    private C1039a localizationPlugin;
    private Long nativeShellHolderId;
    private i platformMessageHandler;
    private u platformViewsController;
    private t platformViewsController2;
    private C0970K settingsChannel;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<b> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<io.flutter.embedding.engine.renderer.m> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Set<n> flutterUiResizeListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    public static /* synthetic */ void a(String str) {
        lambda$loadLibrary$0(str);
    }

    private static void asyncWaitForVsync(long j) {
        m mVar = asyncWaitForVsyncDelegate;
        if (mVar != null) {
            r rVar = (r) mVar;
            rVar.getClass();
            Choreographer choreographer = Choreographer.getInstance();
            G g6 = (G) rVar.f8262H;
            v vVar = (v) g6.f124c;
            if (vVar != null) {
                vVar.f8463a = j;
                g6.f124c = null;
            } else {
                vVar = new v(g6, j);
            }
            choreographer.postFrameCallback(vVar);
            return;
        }
        throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [Z4.a] */
    /* JADX WARN: Type inference failed for: r2v3, types: [s2.j] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r9v1, types: [Z4.e, java.lang.Object] */
    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j) {
        c cVar;
        ?? r22 = 0;
        r22 = 0;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        k kVar = new k(j);
        ?? obj = new Object();
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
            obj.f5356d = options.outMimeType;
            obj.f5358f = options.outHeight;
            obj.f5359g = options.outWidth;
        } catch (Exception e5) {
            Log.e("BitmapMetadataReader", "Failed to decode image for mime type", e5);
        }
        if ("image/heif".equals(obj.f5356d)) {
            try {
                d dVar = new d(bArr);
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(dVar);
                X5.a(obj, mediaExtractor);
            } catch (Exception e6) {
                Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e6);
            }
            nativeImageHeaderCallback(kVar.f4985a, obj.f5353a, obj.f5354b);
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    obj.f5357e = new C1938g(byteArrayInputStream).c(1, "Orientation");
                    byteArrayInputStream.close();
                } finally {
                }
            } catch (IOException e7) {
                Log.e("ExifMetadataReader", "Failed to read EXIF metadata", e7);
            }
        }
        if ("image/heif".equals(obj.f5356d)) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 == 36) {
                cVar = new c(null, 0);
            } else if (i6 < 36) {
                cVar = new c(null, 1);
            }
            r22 = cVar;
        }
        if (r22 == 0) {
            r22 = new j(kVar);
        }
        return r22.a(byteBuffer, obj);
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId != null) {
        } else {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId == null) {
        } else {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i6, ByteBuffer byteBuffer) {
        InterfaceC1011e interfaceC1011e;
        i iVar = this.platformMessageHandler;
        if (iVar != null && (interfaceC1011e = (InterfaceC1011e) ((h) iVar).f5201Y.remove(Integer.valueOf(i6))) != null) {
            try {
                interfaceC1011e.a(byteBuffer);
                if (byteBuffer != null && byteBuffer.isDirect()) {
                    byteBuffer.limit(0);
                }
            } catch (Error e5) {
                Thread currentThread = Thread.currentThread();
                if (currentThread.getUncaughtExceptionHandler() != null) {
                    currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e5);
                    return;
                }
                throw e5;
            } catch (Exception e6) {
                Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e6);
            }
        }
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j);

    private native void nativeDeferredComponentInstallFailure(int i6, String str, boolean z3);

    private native void nativeDestroy(long j);

    private native void nativeDispatchEmptyPlatformMessage(long j, String str, int i6);

    private native void nativeDispatchPlatformMessage(long j, String str, ByteBuffer byteBuffer, int i6, int i7);

    private native void nativeDispatchPointerDataPacket(long j, ByteBuffer byteBuffer, int i6);

    private native void nativeDispatchSemanticsAction(long j, int i6, int i7, ByteBuffer byteBuffer, int i8);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i6);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i6);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i6);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i6);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i6);

    private native Bitmap nativeGetBitmap(long j);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j, int i6, int i7);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j, int i6);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j, int i6);

    private native void nativeInvokePlatformMessageResponseCallback(long j, int i6, ByteBuffer byteBuffer, int i7);

    private native boolean nativeIsSurfaceControlEnabled(long j);

    private native void nativeLoadDartDeferredLibrary(long j, int i6, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j);

    private native void nativeMarkTextureFrameAvailable(long j, long j6);

    private native void nativeNotifyLowMemoryWarning(long j);

    private native void nativeOnVsync(long j, long j6, long j7);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j, long j6, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z3);

    private native void nativeRegisterTexture(long j, long j6, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j6);

    private native void nativeScheduleFrame(long j);

    private native void nativeSetAccessibilityFeatures(long j, int i6);

    private native void nativeSetSemanticsEnabled(long j, boolean z3);

    private native void nativeSetViewportMetrics(long j, float f2, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr, int[] iArr2, int[] iArr3, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28);

    private native FlutterJNI nativeSpawn(long j, String str, String str2, String str3, List<String> list, long j6);

    private native void nativeSurfaceChanged(long j, int i6, int i7);

    private native void nativeSurfaceCreated(long j, Surface surface);

    private native void nativeSurfaceDestroyed(long j);

    private native void nativeSurfaceWindowChanged(long j, Surface surface);

    private native void nativeUnregisterTexture(long j, long j6);

    private native void nativeUpdateDisplayMetrics(long j);

    private native void nativeUpdateJavaAssetManager(long j, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f2);

    private void onPreEngineRestart() {
        Iterator<b> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null) {
            ((io.flutter.view.k) ((io.flutter.plugin.editing.a) lVar).f7823L).f8439m = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null) {
            io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) lVar;
            aVar.getClass();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            io.flutter.view.k kVar = (io.flutter.view.k) aVar.f7823L;
            kVar.getClass();
            while (byteBuffer.hasRemaining()) {
                g b6 = kVar.b(byteBuffer.getInt());
                b6.f8365c = byteBuffer.getInt();
                b6.f8366d = io.flutter.view.k.d(byteBuffer, strArr);
                b6.f8367e = io.flutter.view.k.d(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null) {
            io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) lVar;
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            for (ByteBuffer byteBuffer2 : byteBufferArr) {
                byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            }
            ((io.flutter.view.k) aVar.f7823L).l(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(bVar);
    }

    public void addIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.m mVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(mVar);
    }

    public void addResizingFlutterUiListener(n nVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.add(nVar);
    }

    public void applyTransactions() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            tVar.a();
            return;
        }
        throw new RuntimeException("");
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j) {
        nativeCleanupMessageData(j);
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < strArr.length; i6 += 3) {
            String str = strArr[i6];
            String str2 = strArr[i6 + 1];
            String str3 = strArr[i6 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        Locale b6 = this.localizationPlugin.b(arrayList);
        if (b6 == null) {
            return new String[0];
        }
        return new String[]{b6.getLanguage(), b6.getCountry(), b6.getScript()};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, V4.l, io.flutter.plugin.platform.d] */
    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        u uVar = this.platformViewsController;
        if (uVar != null) {
            uVar.getClass();
            Context context = uVar.f7966Q.getContext();
            int width = uVar.f7966Q.getWidth();
            int height = uVar.f7966Q.getHeight();
            C1055a c1055a = uVar.f7971b0;
            ?? c0638l = new C0638l(context, width, height, EnumC0637k.overlay);
            c0638l.f7910d0 = c1055a;
            int i6 = uVar.f7977i0;
            uVar.f7977i0 = i6 + 1;
            uVar.f7976g0.put(i6, c0638l);
            return new FlutterOverlaySurface(i6, c0638l.getSurface());
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public FlutterOverlaySurface createOverlaySurface2() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            return tVar.b();
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public SurfaceControl.Transaction createTransaction() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            SurfaceControl.Transaction a6 = io.flutter.plugin.platform.r.a();
            tVar.f7957e0.add(a6);
            return a6;
        }
        throw new RuntimeException("");
    }

    public void deferredComponentInstallFailure(int i6, String str, boolean z3) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i6, str, z3);
    }

    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            Surface surface = tVar.f7959g0;
            if (surface != null) {
                surface.release();
                tVar.f7959g0 = null;
                tVar.h0 = null;
                return;
            }
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        u uVar = this.platformViewsController;
        if (uVar != null) {
            uVar.d();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i6) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i6);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i6);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i6, int i7) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i6, i7);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i7);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i6) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i6);
    }

    public void dispatchSemanticsAction(int i6, f fVar) {
        dispatchSemanticsAction(i6, fVar, null);
    }

    public void endFrame2() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            tVar.g();
            return;
        }
        throw new RuntimeException("");
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float getScaledFontSize(float f2, int i6) {
        C0968I c0968i;
        C0970K c0970k = this.settingsChannel;
        DisplayMetrics displayMetrics = null;
        if (c0970k != null) {
            e3.m mVar = c0970k.f7513a;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) mVar.f7337M;
            if (((C0968I) mVar.f7338Q) == null) {
                mVar.f7338Q = (C0968I) concurrentLinkedQueue.poll();
            }
            while (true) {
                c0968i = (C0968I) mVar.f7338Q;
                if (c0968i == null || c0968i.f7511a >= i6) {
                    break;
                }
                mVar.f7338Q = (C0968I) concurrentLinkedQueue.poll();
            }
            if (c0968i == null) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i6 + ", after exhausting the queue.");
            } else {
                if (c0968i.f7511a != i6) {
                    StringBuilder p6 = AbstractC0025m0.p("Cannot find config with generation: ", i6, ", the oldest config is now: ");
                    p6.append(((C0968I) mVar.f7338Q).f7511a);
                    Log.e("SettingsChannel", p6.toString());
                }
                if (c0968i != null) {
                    displayMetrics = c0968i.f7512b;
                }
            }
            c0968i = null;
            if (c0968i != null) {
            }
        }
        if (displayMetrics == null) {
            Log.e(TAG, "getScaledFontSize called with configurationId " + i6 + ", which can't be found.");
            return -1.0f;
        }
        return TypedValue.applyDimension(2, f2, displayMetrics) / displayMetrics.density;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i6, long j) {
        e eVar;
        boolean z3;
        i iVar = this.platformMessageHandler;
        if (iVar != null) {
            h hVar = (h) iVar;
            synchronized (hVar.f5199Q) {
                try {
                    eVar = (e) hVar.f5197L.get(str);
                    if (hVar.f5200X.get() && eVar == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        if (!hVar.f5198M.containsKey(str)) {
                            hVar.f5198M.put(str, new LinkedList());
                        }
                        ((List) hVar.f5198M.get(str)).add(new X4.c(j, byteBuffer, i6));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z3) {
                hVar.b(str, eVar, byteBuffer, i6, j);
                return;
            }
            return;
        }
        nativeCleanupMessageData(j);
    }

    public void hideOverlaySurface2() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            tVar.d();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public void hidePlatformView2(int i6) {
        ensureRunningOnMainThread();
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            if (!tVar.e(i6)) {
                return;
            }
            ((b5.b) tVar.f7955c0.get(i6)).setVisibility(8);
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to hide a platform view");
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j, int i6) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j, i6);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i6) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i6);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i6);
            }
            this.shellHolderLock.readLock().unlock();
        } catch (Throwable th) {
            this.shellHolderLock.readLock().unlock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.flutter.embedding.engine.FlutterJNI] */
    public void invokePlatformMessageResponseCallback(int i6, ByteBuffer byteBuffer, int i7) {
        FlutterJNI flutterJNI;
        if (byteBuffer.isDirect()) {
            this.shellHolderLock.readLock().lock();
            try {
                flutterJNI = isAttached();
                try {
                    if (flutterJNI != 0) {
                        FlutterJNI flutterJNI2 = this;
                        flutterJNI2.nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i6, byteBuffer, i7);
                        flutterJNI = flutterJNI2;
                    } else {
                        flutterJNI = this;
                        Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i6);
                    }
                    flutterJNI.shellHolderLock.readLock().unlock();
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    flutterJNI.shellHolderLock.readLock().unlock();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                flutterJNI = this;
            }
        } else {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
    }

    public boolean isAttached() {
        if (this.nativeShellHolderId != null) {
            return true;
        }
        return false;
    }

    public boolean isCodePointEmoji(int i6) {
        return nativeFlutterTextUtilsIsEmoji(i6);
    }

    public boolean isCodePointEmojiModifier(int i6) {
        return nativeFlutterTextUtilsIsEmojiModifier(i6);
    }

    public boolean isCodePointEmojiModifierBase(int i6) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i6);
    }

    public boolean isCodePointRegionalIndicator(int i6) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i6);
    }

    public boolean isCodePointVariantSelector(int i6) {
        return nativeFlutterTextUtilsIsVariationSelector(i6);
    }

    public void loadDartDeferredLibrary(int i6, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i6, strArr);
    }

    public void loadLibrary(Context context) {
        String[] strArr;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        B1.a aVar = new B1.a(20);
        y yVar = new y(6);
        yVar.f3287Q = aVar;
        if (context != null) {
            yVar.z("Beginning load of %s...", "flutter");
            C1501b c1501b = (C1501b) yVar.f3285L;
            HashSet hashSet = (HashSet) yVar.f3284H;
            if (hashSet.contains("flutter")) {
                yVar.z("%s already loaded previously!", "flutter");
            } else {
                V0.a aVar2 = null;
                try {
                    c1501b.getClass();
                    System.loadLibrary("flutter");
                    hashSet.add("flutter");
                    yVar.z("%s (%s) was loaded normally!", "flutter", null);
                } catch (UnsatisfiedLinkError e5) {
                    yVar.z("Loading the library normally failed: %s", Log.getStackTraceString(e5));
                    yVar.z("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                    File w6 = yVar.w(context);
                    if (!w6.exists()) {
                        File dir = context.getDir("lib", 0);
                        File w7 = yVar.w(context);
                        c1501b.getClass();
                        File[] listFiles = dir.listFiles(new X1.b(System.mapLibraryName("flutter")));
                        if (listFiles != null) {
                            for (File file : listFiles) {
                                if (!file.getAbsolutePath().equals(w7.getAbsolutePath())) {
                                    file.delete();
                                }
                            }
                        }
                        n1.h hVar = (n1.h) yVar.f3286M;
                        String[] strArr2 = Build.SUPPORTED_ABIS;
                        if (strArr2.length <= 0) {
                            String str = Build.CPU_ABI2;
                            if (str != null && str.length() != 0) {
                                strArr2 = new String[]{Build.CPU_ABI, str};
                            } else {
                                strArr2 = new String[]{Build.CPU_ABI};
                            }
                        }
                        String mapLibraryName = System.mapLibraryName("flutter");
                        hVar.getClass();
                        try {
                            V0.a g6 = n1.h.g(context, strArr2, mapLibraryName, yVar);
                            try {
                                if (g6 != null) {
                                    ZipFile zipFile = (ZipFile) g6.f4558L;
                                    int i6 = 0;
                                    while (true) {
                                        int i7 = i6 + 1;
                                        if (i6 < 5) {
                                            yVar.z("Found %s! Extracting...", mapLibraryName);
                                            try {
                                                if (w6.exists() || w6.createNewFile()) {
                                                    try {
                                                        inputStream2 = zipFile.getInputStream((ZipEntry) g6.f4559M);
                                                    } catch (FileNotFoundException unused) {
                                                        inputStream2 = null;
                                                    } catch (IOException unused2) {
                                                        inputStream2 = null;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        inputStream = null;
                                                    }
                                                    try {
                                                        fileOutputStream2 = new FileOutputStream(w6);
                                                        try {
                                                            try {
                                                                byte[] bArr = new byte[RecognitionOptions.AZTEC];
                                                                long j = 0;
                                                                while (true) {
                                                                    int read = inputStream2.read(bArr);
                                                                    if (read == -1) {
                                                                        break;
                                                                    }
                                                                    fileOutputStream2.write(bArr, 0, read);
                                                                    j += read;
                                                                }
                                                                fileOutputStream2.flush();
                                                                fileOutputStream2.getFD().sync();
                                                                if (j == w6.length()) {
                                                                    n1.h.e(inputStream2);
                                                                    n1.h.e(fileOutputStream2);
                                                                    w6.setReadable(true, false);
                                                                    w6.setExecutable(true, false);
                                                                    w6.setWritable(true);
                                                                    break;
                                                                }
                                                            } catch (FileNotFoundException | IOException unused3) {
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            inputStream = inputStream2;
                                                            fileOutputStream = fileOutputStream2;
                                                            n1.h.e(inputStream);
                                                            n1.h.e(fileOutputStream);
                                                            throw th;
                                                        }
                                                    } catch (FileNotFoundException unused4) {
                                                        fileOutputStream2 = null;
                                                        n1.h.e(inputStream2);
                                                        n1.h.e(fileOutputStream2);
                                                        i6 = i7;
                                                    } catch (IOException unused5) {
                                                        fileOutputStream2 = null;
                                                        n1.h.e(inputStream2);
                                                        n1.h.e(fileOutputStream2);
                                                        i6 = i7;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        inputStream = inputStream2;
                                                        fileOutputStream = null;
                                                        n1.h.e(inputStream);
                                                        n1.h.e(fileOutputStream);
                                                        throw th;
                                                    }
                                                    n1.h.e(inputStream2);
                                                    n1.h.e(fileOutputStream2);
                                                }
                                            } catch (IOException unused6) {
                                            }
                                            i6 = i7;
                                        } else if (((B1.a) yVar.f3287Q) != null) {
                                            lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                        }
                                    }
                                    try {
                                        zipFile.close();
                                    } catch (IOException unused7) {
                                        String absolutePath = w6.getAbsolutePath();
                                        c1501b.getClass();
                                        System.load(absolutePath);
                                        hashSet.add("flutter");
                                        yVar.z("%s (%s) was re-linked!", "flutter", null);
                                        loadLibraryCalled = true;
                                        return;
                                    }
                                } else {
                                    try {
                                        strArr = n1.h.m(context, mapLibraryName);
                                    } catch (Exception e6) {
                                        strArr = new String[]{e6.toString()};
                                    }
                                    StringBuilder q6 = AbstractC0025m0.q("Could not find '", mapLibraryName, "'. Looked for: ");
                                    q6.append(Arrays.toString(strArr2));
                                    q6.append(", but only found: ");
                                    throw new RuntimeException(AbstractC0025m0.o(q6, Arrays.toString(strArr), "."));
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                aVar2 = g6;
                                if (aVar2 != null) {
                                    try {
                                        ((ZipFile) aVar2.f4558L).close();
                                    } catch (IOException unused8) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                    String absolutePath2 = w6.getAbsolutePath();
                    c1501b.getClass();
                    System.load(absolutePath2);
                    hashSet.add("flutter");
                    yVar.z("%s (%s) was re-linked!", "flutter", null);
                }
            }
            loadLibraryCalled = true;
            return;
        }
        throw new IllegalArgumentException("Given context is null");
    }

    public void markTextureFrameAvailable(long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j);
    }

    public void maybeResizeSurfaceView(int i6, int i7) {
        boolean z3;
        Iterator<n> it = this.flutterUiResizeListeners.iterator();
        while (it.hasNext()) {
            View view = ((V4.r) it.next()).f4745a.f4753a0;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z4 = true;
                if (view.getHeight() != i7) {
                    layoutParams.height = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (view.getWidth() != i6) {
                    layoutParams.width = i6;
                } else {
                    z4 = z3;
                }
                if (z4) {
                    view.setLayoutParams(layoutParams);
                }
            } else {
                Log.e("FlutterView", "Flutter engine view not set.");
            }
        }
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        u uVar = this.platformViewsController;
        if (uVar != null) {
            uVar.f7980l0.clear();
            uVar.f7981m0.clear();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
    }

    public void onDisplayOverlaySurface(int i6, int i7, int i8, int i9, int i10) {
        ensureRunningOnMainThread();
        u uVar = this.platformViewsController;
        if (uVar != null) {
            SparseArray sparseArray = uVar.f7976g0;
            if (sparseArray.get(i6) != null) {
                uVar.g();
                View view = (C1058d) sparseArray.get(i6);
                if (view.getParent() == null) {
                    uVar.f7966Q.addView(view);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i9, i10);
                layoutParams.leftMargin = i7;
                layoutParams.topMargin = i8;
                view.setLayoutParams(layoutParams);
                view.setVisibility(0);
                view.bringToFront();
                uVar.f7980l0.add(Integer.valueOf(i6));
                return;
            }
            throw new IllegalStateException(AbstractC0025m0.k("The overlay surface (id:", i6, ") doesn't exist"));
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
    }

    public void onDisplayPlatformView(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        u uVar = this.platformViewsController;
        if (uVar != null) {
            uVar.g();
            SparseArray sparseArray = uVar.f7975f0;
            SparseArray sparseArray2 = uVar.f7974e0;
            io.flutter.plugin.platform.j jVar = (io.flutter.plugin.platform.j) sparseArray2.get(i6);
            if (jVar == null) {
                return;
            }
            if (sparseArray.get(i6) == null) {
                U2.f fVar = ((C1081j) jVar).f8175X;
                if (fVar != null) {
                    if (fVar.getParent() == null) {
                        AbstractActivityC0630d abstractActivityC0630d = uVar.f7965M;
                        b5.b bVar = new b5.b(abstractActivityC0630d, abstractActivityC0630d.getResources().getDisplayMetrics().density, uVar.f7964L);
                        bVar.setOnDescendantFocusChangeListener(new io.flutter.plugin.platform.n(uVar, i6, 0));
                        sparseArray.put(i6, bVar);
                        fVar.setImportantForAccessibility(4);
                        bVar.addView(fVar);
                        uVar.f7966Q.addView(bVar);
                    } else {
                        throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
                    }
                } else {
                    throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
                }
            }
            b5.b bVar2 = (b5.b) sparseArray.get(i6);
            bVar2.f6265H = flutterMutatorsStack;
            bVar2.f6267M = i7;
            bVar2.f6268Q = i8;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i9, i10, 51);
            layoutParams.leftMargin = i7;
            layoutParams.topMargin = i8;
            bVar2.setLayoutParams(layoutParams);
            bVar2.setWillNotDraw(false);
            bVar2.setVisibility(0);
            bVar2.bringToFront();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i11, i12);
            U2.f fVar2 = ((C1081j) ((io.flutter.plugin.platform.j) sparseArray2.get(i6))).f8175X;
            if (fVar2 != null) {
                fVar2.setLayoutParams(layoutParams2);
                fVar2.bringToFront();
            }
            uVar.f7981m0.add(Integer.valueOf(i6));
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
    }

    public void onDisplayPlatformView2(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            tVar.f(i6, i7, i8, i9, i10, i11, i12, flutterMutatorsStack);
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, io.flutter.embedding.engine.renderer.o] */
    public void onEndFrame() {
        boolean z3;
        ?? r32;
        ensureRunningOnMainThread();
        u uVar = this.platformViewsController;
        if (uVar != null) {
            boolean z4 = false;
            if (uVar.f7978j0 && uVar.f7981m0.isEmpty()) {
                uVar.f7978j0 = false;
                V4.u uVar2 = uVar.f7966Q;
                androidx.lifecycle.G g6 = new androidx.lifecycle.G(6, uVar);
                C0638l c0638l = uVar2.f4752Q;
                if (c0638l == null || (r32 = uVar2.f4754b0) == 0) {
                    return;
                }
                uVar2.f4753a0 = r32;
                uVar2.f4754b0 = null;
                io.flutter.embedding.engine.renderer.l lVar = uVar2.f4757e0.f4928b;
                if (lVar == null) {
                    c0638l.a();
                    C0638l c0638l2 = uVar2.f4752Q;
                    if (c0638l2 != null) {
                        c0638l2.f4724H.close();
                        uVar2.removeView(uVar2.f4752Q);
                        uVar2.f4752Q = null;
                    }
                    g6.run();
                    return;
                }
                r32.resume();
                lVar.a(new s(uVar2, lVar, g6));
                return;
            }
            if (uVar.f7978j0) {
                C0638l c0638l3 = uVar.f7966Q.f4752Q;
                if (c0638l3 != null) {
                    z3 = c0638l3.c();
                } else {
                    z3 = false;
                }
                if (z3) {
                    z4 = true;
                }
            }
            uVar.e(z4);
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.m> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.m> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void onSurfaceChanged(int i6, int i7) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i6, i7);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j, long j6, long j7) {
        nativeOnVsync(j, j6, j7);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j, new WeakReference<>(textureRegistry$ImageConsumer), z3);
    }

    public void registerTexture(long j, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(bVar);
    }

    public void removeIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.m mVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(mVar);
    }

    public void removeResizingFlutterUiListener(n nVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.remove(nVar);
    }

    public void requestDartDeferredLibrary(int i6) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(l lVar) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = lVar;
    }

    public void setAccessibilityFeatures(int i6) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i6);
        }
    }

    public void setAccessibilityFeaturesInNative(int i6) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i6);
    }

    public void setAsyncWaitForVsyncDelegate(m mVar) {
        asyncWaitForVsyncDelegate = mVar;
    }

    public void setDeferredComponentManager(a aVar) {
        ensureRunningOnMainThread();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setLocalizationPlugin(C1039a c1039a) {
        ensureRunningOnMainThread();
        this.localizationPlugin = c1039a;
    }

    public void setPlatformMessageHandler(i iVar) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = iVar;
    }

    public void setPlatformViewsController(u uVar) {
        ensureRunningOnMainThread();
        this.platformViewsController = uVar;
    }

    public void setPlatformViewsController2(t tVar) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = tVar;
    }

    public void setRefreshRateFPS(float f2) {
        refreshRateFPS = f2;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z3) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z3);
        }
    }

    public void setSemanticsEnabledInNative(boolean z3) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z3);
    }

    public void setSemanticsTreeEnabled(boolean z3) {
        ensureRunningOnMainThread();
        l lVar = this.accessibilityDelegate;
        if (lVar != null && !z3) {
            io.flutter.view.k kVar = (io.flutter.view.k) ((io.flutter.plugin.editing.a) lVar).f7823L;
            kVar.f8434g.clear();
            io.flutter.view.j jVar = kVar.f8436i;
            if (jVar != null) {
                kVar.h(jVar.f8396b, 65536);
            }
            kVar.f8436i = null;
            kVar.f8442p = null;
            AccessibilityEvent e5 = kVar.e(0, RecognitionOptions.PDF417);
            e5.setContentChangeTypes(1);
            kVar.i(e5);
        }
    }

    public void setSettingsChannel(C0970K c0970k) {
        ensureRunningOnMainThread();
        this.settingsChannel = c0970k;
    }

    public void setViewportMetrics(float f2, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr, int[] iArr2, int[] iArr3, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f2, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, iArr, iArr2, iArr3, i21, i22, i23, i24, i25, i26, i27, i28);
    }

    public void showOverlaySurface2() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            tVar.h();
            return;
        }
        throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j) {
        boolean z3;
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI nativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j);
        Long l4 = nativeSpawn.nativeShellHolderId;
        if (l4 != null && l4.longValue() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return nativeSpawn;
        }
        throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
    }

    public void swapTransactions() {
        t tVar = this.platformViewsController2;
        if (tVar != null) {
            synchronized (tVar) {
                tVar.f7958f0.clear();
                tVar.f7958f0.addAll(tVar.f7957e0);
                tVar.f7957e0.clear();
            }
            return;
        }
        throw new RuntimeException("");
    }

    public void unregisterTexture(long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j);
    }

    public void updateDisplayMetrics(int i6, float f2, float f6, float f7) {
        displayWidth = f2;
        displayHeight = f6;
        displayDensity = f7;
        if (!loadLibraryCalled) {
            return;
        }
        nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (!loadLibraryCalled) {
            return;
        }
        nativeUpdateRefreshRate(refreshRateFPS);
    }

    public void dispatchSemanticsAction(int i6, f fVar, Object obj) {
        ByteBuffer byteBuffer;
        int i7;
        ensureAttachedToNative();
        if (obj != null) {
            byteBuffer = C1024r.f7647a.a(obj);
            i7 = byteBuffer.position();
        } else {
            byteBuffer = null;
            i7 = 0;
        }
        dispatchSemanticsAction(i6, fVar.value, byteBuffer, i7);
    }

    public void dispatchSemanticsAction(int i6, int i7, ByteBuffer byteBuffer, int i8) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i6, i7, byteBuffer, i8);
    }

    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }
}
