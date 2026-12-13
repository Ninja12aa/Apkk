package io.flutter.embedding.engine;

import B2.v;
import D4.B;
import E0.x;
import O6.C0212m;
import O6.t;
import O6.u;
import P6.g;
import P6.h;
import P6.i;
import Q6.j;
import R2.C;
import R6.a;
import S6.c;
import S6.d;
import Y6.k;
import Z6.e;
import Z6.w;
import a7.C0364b;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.AttachedSurfaceControl;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import g5.C0765h;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.embedding.engine.renderer.l;
import io.flutter.plugin.platform.o;
import io.flutter.plugin.platform.p;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.b;
import io.flutter.view.f;
import io.flutter.view.q;
import j0.C0851d;
import j0.C0855h;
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
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import w0.AbstractC1404c;
import z5.C1563d;

@Keep
/* loaded from: classes.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static i asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private h accessibilityDelegate;
    private a deferredComponentManager;
    private C0364b localizationPlugin;
    private Long nativeShellHolderId;
    private j platformMessageHandler;
    private p platformViewsController;
    private o platformViewsController2;
    private k settingsChannel;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<P6.a> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<io.flutter.embedding.engine.renderer.k> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Set<l> flutterUiResizeListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    private static void asyncWaitForVsync(long j9) {
        i iVar = asyncWaitForVsyncDelegate;
        if (iVar == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        b bVar = (b) iVar;
        bVar.getClass();
        Choreographer choreographer = Choreographer.getInstance();
        C0765h c0765h = (C0765h) bVar.f12880a;
        q qVar = (q) c0765h.f12201d;
        if (qVar != null) {
            qVar.f13002a = j9;
            c0765h.f12201d = null;
        } else {
            qVar = new q(c0765h, j9);
        }
        choreographer.postFrameCallback(qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j9) {
        S6.b bVar;
        x xVar = 0;
        xVar = 0;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        g gVar = new g(j9);
        d dVar = new d();
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        int i9 = 1;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
            dVar.f6296b = options.outMimeType;
            dVar.f6300f = options.outHeight;
            dVar.f6301g = options.outWidth;
        } catch (Exception e9) {
            Log.e("BitmapMetadataReader", "Failed to decode image for mime type", e9);
        }
        if ("image/heif".equals(dVar.f6296b)) {
            try {
                c cVar = new c(bArr);
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(cVar);
                AbstractC1404c.s(dVar, mediaExtractor);
            } catch (Exception e10) {
                Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e10);
            }
            nativeImageHeaderCallback(gVar.f5347a, dVar.f6295a, dVar.f6297c);
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    C0855h c0855h = new C0855h(byteArrayInputStream);
                    C0851d c3 = c0855h.c("Orientation");
                    if (c3 != null) {
                        try {
                            i9 = c3.i(c0855h.f13364h);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    dVar.f6299e = i9;
                    byteArrayInputStream.close();
                } finally {
                }
            } catch (IOException e11) {
                Log.e("ExifMetadataReader", "Failed to read EXIF metadata", e11);
            }
        }
        if ("image/heif".equals(dVar.f6296b)) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 == 36) {
                bVar = new S6.b(xVar, 0);
            } else if (i10 < 36) {
                bVar = new S6.b(xVar, 1);
            }
            xVar = bVar;
        }
        if (xVar == 0) {
            xVar = new x(gVar, 15);
        }
        return xVar.l(byteBuffer, dVar);
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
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

    private void handlePlatformMessageResponse(int i9, ByteBuffer byteBuffer) {
        e eVar;
        j jVar = this.platformMessageHandler;
        if (jVar == null || (eVar = (e) ((Q6.i) jVar).f5496f.remove(Integer.valueOf(i9))) == null) {
            return;
        }
        try {
            eVar.a(byteBuffer);
            if (byteBuffer == null || !byteBuffer.isDirect()) {
                return;
            }
            byteBuffer.limit(0);
        } catch (Error e9) {
            Thread currentThread = Thread.currentThread();
            if (currentThread.getUncaughtExceptionHandler() == null) {
                throw e9;
            }
            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e9);
        } catch (Exception e10) {
            Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j9);

    private native void nativeDeferredComponentInstallFailure(int i9, String str, boolean z8);

    private native void nativeDestroy(long j9);

    private native void nativeDispatchEmptyPlatformMessage(long j9, String str, int i9);

    private native void nativeDispatchPlatformMessage(long j9, String str, ByteBuffer byteBuffer, int i9, int i10);

    private native void nativeDispatchPointerDataPacket(long j9, ByteBuffer byteBuffer, int i9);

    private native void nativeDispatchSemanticsAction(long j9, int i9, int i10, ByteBuffer byteBuffer, int i11);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i9);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i9);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i9);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i9);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i9);

    private native Bitmap nativeGetBitmap(long j9);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j9, int i9, int i10);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j9, int i9);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j9, int i9);

    private native void nativeInvokePlatformMessageResponseCallback(long j9, int i9, ByteBuffer byteBuffer, int i10);

    private native boolean nativeIsSurfaceControlEnabled(long j9);

    private native void nativeLoadDartDeferredLibrary(long j9, int i9, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j9);

    private native void nativeMarkTextureFrameAvailable(long j9, long j10);

    private native void nativeNotifyLowMemoryWarning(long j9);

    private native void nativeOnVsync(long j9, long j10, long j11);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j9, long j10, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z8);

    private native void nativeRegisterTexture(long j9, long j10, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j9, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j10);

    private native void nativeScheduleFrame(long j9);

    private native void nativeSetAccessibilityFeatures(long j9, int i9);

    private native void nativeSetSemanticsEnabled(long j9, boolean z8);

    private native void nativeSetViewportMetrics(long j9, float f9, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int[] iArr, int[] iArr2, int[] iArr3, int i24, int i25, int i26, int i27);

    private native FlutterJNI nativeSpawn(long j9, String str, String str2, String str3, List<String> list, long j10);

    private native void nativeSurfaceChanged(long j9, int i9, int i10);

    private native void nativeSurfaceCreated(long j9, Surface surface);

    private native void nativeSurfaceDestroyed(long j9);

    private native void nativeSurfaceWindowChanged(long j9, Surface surface);

    private native void nativeUnregisterTexture(long j9, long j10);

    private native void nativeUpdateDisplayMetrics(long j9);

    private native void nativeUpdateJavaAssetManager(long j9, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f9);

    private void onPreEngineRestart() {
        Iterator<P6.a> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        h hVar = this.accessibilityDelegate;
        if (hVar != null) {
            ((io.flutter.view.h) ((b) hVar).f12880a).m = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        h hVar = this.accessibilityDelegate;
        if (hVar != null) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            io.flutter.view.h hVar2 = (io.flutter.view.h) ((b) hVar).f12880a;
            hVar2.getClass();
            while (byteBuffer.hasRemaining()) {
                f b9 = hVar2.b(byteBuffer.getInt());
                b9.f12912c = byteBuffer.getInt();
                b9.f12913d = io.flutter.view.h.d(byteBuffer, strArr);
                b9.f12914e = io.flutter.view.h.d(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        h hVar = this.accessibilityDelegate;
        if (hVar != null) {
            ((b) hVar).a(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(P6.a aVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(aVar);
    }

    public void addIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(kVar);
    }

    public void addResizingFlutterUiListener(l lVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.add(lVar);
    }

    @SuppressLint({"NewApi"})
    public void applyTransactions() {
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException(StringUtils.EMPTY);
        }
        SurfaceControl.Transaction i9 = V.d.i();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = oVar.f12817y;
            if (i10 >= arrayList.size()) {
                i9.apply();
                arrayList.clear();
                return;
            } else {
                i9 = i9.merge(V.d.k(arrayList.get(i10)));
                i10++;
            }
        }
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

    public void cleanupMessageData(long j9) {
        nativeCleanupMessageData(j9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        if (r10 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011d, code lost:
    
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0125, code lost:
    
        if (r4.hasNext() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0127, code lost:
    
        r5 = (java.util.Locale) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0139, code lost:
    
        if (r3.getLanguage().equals(r5.toLanguageTag()) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013c, code lost:
    
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0144, code lost:
    
        if (r4.hasNext() == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0146, code lost:
    
        r5 = (java.util.Locale) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0158, code lost:
    
        if (r3.getLanguage().equals(r5.getLanguage()) == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015b, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] computePlatformResolvedLocale(String[] strArr) {
        Locale locale;
        Locale locale2;
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < strArr.length; i9 += 3) {
            String str = strArr[i9];
            String str2 = strArr[i9 + 1];
            String str3 = strArr[i9 + 2];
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
        C0364b c0364b = this.localizationPlugin;
        c0364b.getClass();
        if (arrayList.isEmpty()) {
            locale2 = null;
        } else {
            int i10 = Build.VERSION.SDK_INT;
            Context context = c0364b.f8463b;
            if (i10 >= 26) {
                ArrayList arrayList2 = new ArrayList();
                LocaleList locales = context.getResources().getConfiguration().getLocales();
                int size = locales.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Locale locale3 = locales.get(i11);
                    String language = locale3.getLanguage();
                    if (!locale3.getScript().isEmpty()) {
                        StringBuilder c3 = B.j.c(language, "-");
                        c3.append(locale3.getScript());
                        language = c3.toString();
                    }
                    if (!locale3.getCountry().isEmpty()) {
                        StringBuilder c9 = B.j.c(language, "-");
                        c9.append(locale3.getCountry());
                        language = c9.toString();
                    }
                    arrayList2.add(D3.b.l(language));
                    D3.b.n();
                    arrayList2.add(D3.b.l(locale3.getLanguage()));
                    D3.b.n();
                    arrayList2.add(D3.b.l(locale3.getLanguage() + "-*"));
                }
                locale2 = Locale.lookup(arrayList2, arrayList);
            } else {
                LocaleList locales2 = context.getResources().getConfiguration().getLocales();
                int i12 = 0;
                loop2: while (i12 < locales2.size()) {
                    Locale locale4 = locales2.get(i12);
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        locale = (Locale) it.next();
                        if (locale4.equals(locale)) {
                            break loop2;
                        }
                    }
                    locale2 = locale;
                }
                locale2 = (Locale) arrayList.get(0);
            }
        }
        return locale2 == null ? new String[0] : new String[]{locale2.getLanguage(), locale2.getCountry(), locale2.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        p pVar = this.platformViewsController;
        if (pVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        io.flutter.plugin.platform.d dVar = new io.flutter.plugin.platform.d(pVar.f12833d.getContext(), pVar.f12833d.getWidth(), pVar.f12833d.getHeight(), 2);
        dVar.f12781u = pVar.f12838v;
        int i9 = pVar.f12822C;
        pVar.f12822C = i9 + 1;
        pVar.f12820A.put(i9, dVar);
        return new FlutterOverlaySurface(i9, dVar.getSurface());
    }

    @SuppressLint({"NewApi"})
    public FlutterOverlaySurface createOverlaySurface2() {
        SurfaceControl build;
        AttachedSurfaceControl rootSurfaceControl;
        SurfaceControl.Transaction buildReparentTransaction;
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        if (oVar.f12803A == null) {
            SurfaceControl.Builder h9 = V.d.h();
            h9.setBufferSize(oVar.f12809d.getWidth(), oVar.f12809d.getHeight());
            h9.setFormat(1);
            h9.setName("Flutter Overlay Surface");
            h9.setOpaque(false);
            h9.setHidden(false);
            build = h9.build();
            rootSurfaceControl = oVar.f12809d.getRootSurfaceControl();
            buildReparentTransaction = rootSurfaceControl.buildReparentTransaction(build);
            buildReparentTransaction.setLayer(build, PipesIterator.DEFAULT_QUEUE_SIZE);
            buildReparentTransaction.apply();
            oVar.f12803A = V.d.g(build);
            oVar.f12804B = build;
        }
        return new FlutterOverlaySurface(0, oVar.f12803A);
    }

    @SuppressLint({"NewApi"})
    public SurfaceControl.Transaction createTransaction() {
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException(StringUtils.EMPTY);
        }
        SurfaceControl.Transaction i9 = V.d.i();
        oVar.f12817y.add(i9);
        return i9;
    }

    public void deferredComponentInstallFailure(int i9, String str, boolean z8) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i9, str, z8);
    }

    @SuppressLint({"NewApi"})
    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface = oVar.f12803A;
        if (surface != null) {
            surface.release();
            oVar.f12803A = null;
            oVar.f12804B = null;
        }
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        p pVar = this.platformViewsController;
        if (pVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        pVar.c();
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

    public void dispatchEmptyPlatformMessage(String str, int i9) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i9);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i9);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i9, int i10) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i9, i10);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i10);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i9) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i9);
    }

    public void dispatchSemanticsAction(int i9, io.flutter.view.e eVar) {
        dispatchSemanticsAction(i9, eVar, null);
    }

    @SuppressLint({"NewApi"})
    public void endFrame2() {
        AttachedSurfaceControl rootSurfaceControl;
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException(StringUtils.EMPTY);
        }
        SurfaceControl.Transaction i9 = V.d.i();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = oVar.f12818z;
            if (i10 >= arrayList.size()) {
                arrayList.clear();
                oVar.f12809d.invalidate();
                rootSurfaceControl = oVar.f12809d.getRootSurfaceControl();
                rootSurfaceControl.applyTransactionOnDraw(i9);
                return;
            }
            i9 = i9.merge(V.d.k(arrayList.get(i10)));
            i10++;
        }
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
    public float getScaledFontSize(float f9, int i9) {
        Y6.j jVar;
        k kVar = this.settingsChannel;
        DisplayMetrics displayMetrics = null;
        if (kVar != null) {
            p2.b bVar = kVar.f8075a;
            Y6.j jVar2 = (Y6.j) bVar.f14913c;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) bVar.f14912b;
            if (jVar2 == null) {
                bVar.f14913c = (Y6.j) concurrentLinkedQueue.poll();
            }
            while (true) {
                jVar = (Y6.j) bVar.f14913c;
                if (jVar == null || jVar.f8073a >= i9) {
                    break;
                }
                bVar.f14913c = (Y6.j) concurrentLinkedQueue.poll();
            }
            if (jVar == null) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i9 + ", after exhausting the queue.");
            } else {
                if (jVar.f8073a != i9) {
                    StringBuilder k2 = U4.e.k("Cannot find config with generation: ", i9, ", the oldest config is now: ");
                    k2.append(((Y6.j) bVar.f14913c).f8073a);
                    Log.e("SettingsChannel", k2.toString());
                }
                if (jVar != null) {
                    displayMetrics = jVar.f8074b;
                }
            }
            jVar = null;
            if (jVar != null) {
            }
        }
        if (displayMetrics != null) {
            return TypedValue.applyDimension(2, f9, displayMetrics) / displayMetrics.density;
        }
        Log.e(TAG, "getScaledFontSize called with configurationId " + String.valueOf(i9) + ", which can't be found.");
        return -1.0f;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i9, long j9) {
        Q6.f fVar;
        boolean z8;
        j jVar = this.platformMessageHandler;
        if (jVar == null) {
            nativeCleanupMessageData(j9);
            return;
        }
        Q6.i iVar = (Q6.i) jVar;
        synchronized (iVar.f5494d) {
            try {
                fVar = (Q6.f) iVar.f5492b.get(str);
                z8 = iVar.f5495e.get() && fVar == null;
                if (z8) {
                    if (!iVar.f5493c.containsKey(str)) {
                        iVar.f5493c.put(str, new LinkedList());
                    }
                    ((List) iVar.f5493c.get(str)).add(new Q6.d(j9, byteBuffer, i9));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            return;
        }
        iVar.b(str, fVar, byteBuffer, i9, j9);
    }

    @SuppressLint({"NewApi"})
    public void hideOverlaySurface2() {
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (oVar.f12804B == null) {
            return;
        }
        SurfaceControl.Transaction i9 = V.d.i();
        i9.setVisibility(oVar.f12804B, false);
        i9.apply();
    }

    @SuppressLint({"NewApi"})
    public void hidePlatformView2(int i9) {
        ensureRunningOnMainThread();
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to hide a platform view");
        }
        if (oVar.a(i9)) {
            ((U6.b) oVar.f12815w.get(i9)).setVisibility(8);
        }
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j9, int i9) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j9, i9);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i9) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i9);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i9);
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
    public void invokePlatformMessageResponseCallback(int i9, ByteBuffer byteBuffer, int i10) {
        FlutterJNI flutterJNI;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            flutterJNI = isAttached();
            try {
                if (flutterJNI != 0) {
                    FlutterJNI flutterJNI2 = this;
                    flutterJNI2.nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i9, byteBuffer, i10);
                    flutterJNI = flutterJNI2;
                } else {
                    flutterJNI = this;
                    Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i9);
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
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i9) {
        return nativeFlutterTextUtilsIsEmoji(i9);
    }

    public boolean isCodePointEmojiModifier(int i9) {
        return nativeFlutterTextUtilsIsEmojiModifier(i9);
    }

    public boolean isCodePointEmojiModifierBase(int i9) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i9);
    }

    public boolean isCodePointRegionalIndicator(int i9) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i9);
    }

    public boolean isCodePointVariantSelector(int i9) {
        return nativeFlutterTextUtilsIsVariationSelector(i9);
    }

    public void loadDartDeferredLibrary(int i9, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i9, strArr);
    }

    public void loadLibrary(Context context) {
        C c3;
        String[] strArr;
        ZipFile zipFile;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        B b9 = new B(22);
        J5.B b10 = new J5.B(11);
        b10.f3833e = b9;
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        b10.u("Beginning load of %s...", "flutter");
        i4.e eVar = (i4.e) b10.f3831c;
        HashSet hashSet = (HashSet) b10.f3830b;
        if (hashSet.contains("flutter")) {
            b10.u("%s already loaded previously!", "flutter");
        } else {
            try {
                eVar.getClass();
                System.loadLibrary("flutter");
                hashSet.add("flutter");
                b10.u("%s (%s) was loaded normally!", "flutter", null);
            } catch (UnsatisfiedLinkError e9) {
                b10.u("Loading the library normally failed: %s", Log.getStackTraceString(e9));
                b10.u("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                File r9 = b10.r(context);
                if (!r9.exists()) {
                    File dir = context.getDir("lib", 0);
                    File r10 = b10.r(context);
                    eVar.getClass();
                    File[] listFiles = dir.listFiles(new U2.a(System.mapLibraryName("flutter")));
                    if (listFiles != null) {
                        for (File file : listFiles) {
                            if (!file.getAbsolutePath().equals(r10.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    String[] strArr2 = Build.SUPPORTED_ABIS;
                    if (strArr2.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr2 = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String mapLibraryName = System.mapLibraryName("flutter");
                    ((C1563d) b10.f3832d).getClass();
                    try {
                        C f9 = C1563d.f(context, strArr2, mapLibraryName, b10);
                        try {
                            if (f9 == null) {
                                try {
                                    strArr = C1563d.n(context, mapLibraryName);
                                } catch (Exception e10) {
                                    strArr = new String[]{e10.toString()};
                                }
                                StringBuilder l = h.e.l("Could not find '", mapLibraryName, "'. Looked for: ");
                                l.append(Arrays.toString(strArr2));
                                l.append(", but only found: ");
                                throw new B6.b(v.n(l, Arrays.toString(strArr), "."));
                            }
                            int i9 = 0;
                            while (true) {
                                int i10 = i9 + 1;
                                zipFile = (ZipFile) f9.f5717b;
                                if (i9 < 5) {
                                    b10.u("Found %s! Extracting...", mapLibraryName);
                                    try {
                                        if (r9.exists() || r9.createNewFile()) {
                                            try {
                                                inputStream2 = zipFile.getInputStream((ZipEntry) f9.f5718c);
                                                try {
                                                    fileOutputStream2 = new FileOutputStream(r9);
                                                    try {
                                                        byte[] bArr = new byte[4096];
                                                        long j9 = 0;
                                                        while (true) {
                                                            int read = inputStream2.read(bArr);
                                                            if (read == -1) {
                                                                break;
                                                            }
                                                            fileOutputStream2.write(bArr, 0, read);
                                                            j9 += read;
                                                        }
                                                        fileOutputStream2.flush();
                                                        fileOutputStream2.getFD().sync();
                                                        if (j9 == r9.length()) {
                                                            C1563d.c(inputStream2);
                                                            C1563d.c(fileOutputStream2);
                                                            r9.setReadable(true, false);
                                                            r9.setExecutable(true, false);
                                                            r9.setWritable(true);
                                                            break;
                                                        }
                                                        C1563d.c(inputStream2);
                                                        C1563d.c(fileOutputStream2);
                                                    } catch (FileNotFoundException unused) {
                                                        C1563d.c(inputStream2);
                                                        C1563d.c(fileOutputStream2);
                                                        i9 = i10;
                                                    } catch (IOException unused2) {
                                                        C1563d.c(inputStream2);
                                                        C1563d.c(fileOutputStream2);
                                                        i9 = i10;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        inputStream = inputStream2;
                                                        fileOutputStream = fileOutputStream2;
                                                        C1563d.c(inputStream);
                                                        C1563d.c(fileOutputStream);
                                                        throw th;
                                                    }
                                                } catch (FileNotFoundException unused3) {
                                                    fileOutputStream2 = null;
                                                    C1563d.c(inputStream2);
                                                    C1563d.c(fileOutputStream2);
                                                    i9 = i10;
                                                } catch (IOException unused4) {
                                                    fileOutputStream2 = null;
                                                    C1563d.c(inputStream2);
                                                    C1563d.c(fileOutputStream2);
                                                    i9 = i10;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    inputStream = inputStream2;
                                                    fileOutputStream = null;
                                                    C1563d.c(inputStream);
                                                    C1563d.c(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused5) {
                                                inputStream2 = null;
                                            } catch (IOException unused6) {
                                                inputStream2 = null;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                inputStream = null;
                                            }
                                        }
                                    } catch (IOException unused7) {
                                    }
                                    i9 = i10;
                                } else if (((B) b10.f3833e) != null) {
                                    lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                }
                            }
                            try {
                                zipFile.close();
                            } catch (IOException unused8) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c3 = f9;
                            if (c3 != null) {
                                try {
                                    ((ZipFile) c3.f5717b).close();
                                } catch (IOException unused9) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        c3 = null;
                    }
                }
                String absolutePath = r9.getAbsolutePath();
                eVar.getClass();
                System.load(absolutePath);
                hashSet.add("flutter");
                b10.u("%s (%s) was re-linked!", "flutter", null);
            }
        }
        loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long j9) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j9);
    }

    public void maybeResizeSurfaceView(int i9, int i10) {
        boolean z8;
        Iterator<l> it = this.flutterUiResizeListeners.iterator();
        while (it.hasNext()) {
            O6.v vVar = ((t) it.next()).f5142a;
            View view = vVar.f5166f;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z9 = true;
                if (view.getHeight() != i10) {
                    layoutParams.height = i10;
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (view.getWidth() != i9) {
                    layoutParams.width = i9;
                } else {
                    z9 = z8;
                }
                if (z9) {
                    vVar.f5161a.set(false);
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
        p pVar = this.platformViewsController;
        if (pVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        pVar.f12825F.clear();
        pVar.f12826G.clear();
    }

    public void onDisplayOverlaySurface(int i9, int i10, int i11, int i12, int i13) {
        ensureRunningOnMainThread();
        p pVar = this.platformViewsController;
        if (pVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray = pVar.f12820A;
        if (sparseArray.get(i9) == null) {
            throw new IllegalStateException(U4.e.g("The overlay surface (id:", i9, ") doesn't exist"));
        }
        pVar.i();
        View view = (io.flutter.plugin.platform.d) sparseArray.get(i9);
        if (view.getParent() == null) {
            pVar.f12833d.addView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.bringToFront();
        pVar.f12825F.add(Integer.valueOf(i9));
    }

    public void onDisplayPlatformView(int i9, int i10, int i11, int i12, int i13, int i14, int i15, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        p pVar = this.platformViewsController;
        if (pVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        pVar.i();
        SparseArray sparseArray = pVar.f12841y;
        io.flutter.plugin.platform.f fVar = (io.flutter.plugin.platform.f) sparseArray.get(i9);
        if (fVar == null) {
            return;
        }
        SparseArray sparseArray2 = pVar.f12842z;
        if (sparseArray2.get(i9) == null) {
            View view = fVar.getView();
            if (view == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            Activity activity = pVar.f12832c;
            U6.b bVar = new U6.b(activity, activity.getResources().getDisplayMetrics().density, pVar.f12831b);
            bVar.setOnDescendantFocusChangeListener(new io.flutter.plugin.platform.j(pVar, i9, 0));
            sparseArray2.put(i9, bVar);
            view.setImportantForAccessibility(4);
            bVar.addView(view);
            pVar.f12833d.addView(bVar);
        }
        U6.b bVar2 = (U6.b) sparseArray2.get(i9);
        bVar2.f6840a = flutterMutatorsStack;
        bVar2.f6842c = i10;
        bVar2.f6843d = i11;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        bVar2.setLayoutParams(layoutParams);
        bVar2.setWillNotDraw(false);
        bVar2.setVisibility(0);
        bVar2.bringToFront();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i14, i15);
        View view2 = ((io.flutter.plugin.platform.f) sparseArray.get(i9)).getView();
        if (view2 != null) {
            view2.setLayoutParams(layoutParams2);
            view2.bringToFront();
        }
        pVar.f12826G.add(Integer.valueOf(i9));
    }

    @SuppressLint({"NewApi"})
    public void onDisplayPlatformView2(int i9, int i10, int i11, int i12, int i13, int i14, int i15, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if (oVar.a(i9)) {
            U6.b bVar = (U6.b) oVar.f12815w.get(i9);
            bVar.f6840a = flutterMutatorsStack;
            bVar.f6842c = i10;
            bVar.f6843d = i11;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
            layoutParams.leftMargin = i10;
            layoutParams.topMargin = i11;
            bVar.setLayoutParams(layoutParams);
            bVar.setWillNotDraw(false);
            bVar.setVisibility(0);
            bVar.bringToFront();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i14, i15);
            View view = ((io.flutter.plugin.platform.f) oVar.f12814v.get(i9)).getView();
            if (view != null) {
                view.setLayoutParams(layoutParams2);
                view.bringToFront();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public void onEndFrame() {
        ?? r32;
        ensureRunningOnMainThread();
        p pVar = this.platformViewsController;
        if (pVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        boolean z8 = false;
        if (!pVar.f12823D || !pVar.f12826G.isEmpty()) {
            if (pVar.f12823D) {
                C0212m c0212m = pVar.f12833d.f5165e;
                if (c0212m != null ? c0212m.e() : false) {
                    z8 = true;
                }
            }
            pVar.f(z8);
            return;
        }
        pVar.f12823D = false;
        O6.v vVar = pVar.f12833d;
        com.google.android.material.timepicker.e eVar = new com.google.android.material.timepicker.e(pVar, 6);
        C0212m c0212m2 = vVar.f5165e;
        if (c0212m2 == null || (r32 = vVar.f5167t) == 0) {
            return;
        }
        vVar.f5166f = r32;
        vVar.f5167t = null;
        io.flutter.embedding.engine.renderer.j jVar = vVar.f5170w.f5320b;
        if (jVar != null) {
            r32.b();
            jVar.a(new u(vVar, jVar, eVar));
            return;
        }
        c0212m2.a();
        C0212m c0212m3 = vVar.f5165e;
        if (c0212m3 != null) {
            c0212m3.f5118a.close();
            vVar.removeView(vVar.f5165e);
            vVar.f5165e = null;
        }
        eVar.run();
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void onSurfaceChanged(int i9, int i10) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i9, i10);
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

    public void onVsync(long j9, long j10, long j11) {
        nativeOnVsync(j9, j10, j11);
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

    public void registerImageTexture(long j9, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z8) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j9, new WeakReference<>(textureRegistry$ImageConsumer), z8);
    }

    public void registerTexture(long j9, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j9, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(P6.a aVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(aVar);
    }

    public void removeIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(kVar);
    }

    public void removeResizingFlutterUiListener(l lVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.remove(lVar);
    }

    public void requestDartDeferredLibrary(int i9) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j9) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j9);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(h hVar) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = hVar;
    }

    public void setAccessibilityFeatures(int i9) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i9);
        }
    }

    public void setAccessibilityFeaturesInNative(int i9) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i9);
    }

    public void setAsyncWaitForVsyncDelegate(i iVar) {
        asyncWaitForVsyncDelegate = iVar;
    }

    public void setDeferredComponentManager(a aVar) {
        ensureRunningOnMainThread();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setLocalizationPlugin(C0364b c0364b) {
        ensureRunningOnMainThread();
        this.localizationPlugin = c0364b;
    }

    public void setPlatformMessageHandler(j jVar) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = jVar;
    }

    public void setPlatformViewsController(p pVar) {
        ensureRunningOnMainThread();
        this.platformViewsController = pVar;
    }

    public void setPlatformViewsController2(o oVar) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = oVar;
    }

    public void setRefreshRateFPS(float f9) {
        refreshRateFPS = f9;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z8) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z8);
        }
    }

    public void setSemanticsEnabledInNative(boolean z8) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z8);
    }

    public void setSemanticsTreeEnabled(boolean z8) {
        ensureRunningOnMainThread();
        h hVar = this.accessibilityDelegate;
        if (hVar == null || z8) {
            return;
        }
        io.flutter.view.h hVar2 = (io.flutter.view.h) ((b) hVar).f12880a;
        hVar2.f12974g.clear();
        io.flutter.view.g gVar = hVar2.f12976i;
        if (gVar != null) {
            hVar2.h(gVar.f12942b, 65536);
        }
        hVar2.f12976i = null;
        hVar2.f12981p = null;
        AccessibilityEvent e9 = hVar2.e(0, 2048);
        e9.setContentChangeTypes(1);
        hVar2.i(e9);
    }

    public void setSettingsChannel(k kVar) {
        ensureRunningOnMainThread();
        this.settingsChannel = kVar;
    }

    public void setViewportMetrics(float f9, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int[] iArr, int[] iArr2, int[] iArr3, int i24, int i25, int i26, int i27) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f9, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, iArr, iArr2, iArr3, i24, i25, i26, i27);
    }

    @SuppressLint({"NewApi"})
    public void showOverlaySurface2() {
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (oVar.f12804B == null) {
            return;
        }
        SurfaceControl.Transaction i9 = V.d.i();
        i9.setVisibility(oVar.f12804B, true);
        i9.apply();
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j9) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI nativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j9);
        Long l = nativeSpawn.nativeShellHolderId;
        if ((l == null || l.longValue() == 0) ? false : true) {
            return nativeSpawn;
        }
        throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
    }

    @SuppressLint({"NewApi"})
    public void swapTransactions() {
        o oVar = this.platformViewsController2;
        if (oVar == null) {
            throw new RuntimeException(StringUtils.EMPTY);
        }
        synchronized (oVar) {
            try {
                oVar.f12818z.clear();
                for (int i9 = 0; i9 < oVar.f12817y.size(); i9++) {
                    oVar.f12818z.add(V.d.k(oVar.f12817y.get(i9)));
                }
                oVar.f12817y.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterTexture(long j9) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j9);
    }

    public void updateDisplayMetrics(int i9, float f9, float f10, float f11) {
        displayWidth = f9;
        displayHeight = f10;
        displayDensity = f11;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i9, io.flutter.view.e eVar, Object obj) {
        ByteBuffer byteBuffer;
        int i10;
        ensureAttachedToNative();
        if (obj != null) {
            byteBuffer = w.f8220a.a(obj);
            i10 = byteBuffer.position();
        } else {
            byteBuffer = null;
            i10 = 0;
        }
        dispatchSemanticsAction(i9, eVar.f12909a, byteBuffer, i10);
    }

    public void dispatchSemanticsAction(int i9, int i10, ByteBuffer byteBuffer, int i11) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i9, i10, byteBuffer, i11);
    }
}
