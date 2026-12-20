package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E0.C0584e;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CameraExtensionSession$ExtensionCaptureCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSessionWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001:\u0002\f\rB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/compat/f;", "Landroidx/camera/camera2/pipe/compat/F0;", "Landroidx/camera/camera2/pipe/compat/E0;", "device", "Landroid/hardware/camera2/CameraExtensionSession;", "cameraExtensionSession", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Ljava/util/concurrent/Executor;", "callbackExecutor", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;Landroid/hardware/camera2/CameraExtensionSession;Landroidx/camera/camera2/pipe/internal/c;Ljava/util/concurrent/Executor;)V", "a", "b", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C1368f implements F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E0 f12863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraExtensionSession f12864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Executor f12866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p300se.d f12867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final HashMap f12868f;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.f$a */
    /* JADX INFO: compiled from: ExtensionSessionWrapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/f$a;", "Landroid/hardware/camera2/CameraExtensionSession$ExtensionCaptureCallback;", "Landroidx/camera/camera2/pipe/compat/b0;", "captureCallback", "<init>", "(Landroidx/camera/camera2/pipe/compat/f;Landroidx/camera/camera2/pipe/compat/b0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends CameraExtensionSession$ExtensionCaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final InterfaceC1357b0 f12869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ConcurrentLinkedQueue<Long> f12870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1368f f12871c;

        public a(@NotNull C1368f c1368f, InterfaceC1357b0 captureCallback) {
            Intrinsics.checkNotNullParameter(captureCallback, "captureCallback");
            this.f12871c = c1368f;
            this.f12869a = captureCallback;
            this.f12870b = new ConcurrentLinkedQueue<>();
        }

        public final void onCaptureFailed(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            if (this.f12870b.isEmpty()) {
                long jB = this.f12871c.f12867e.b();
                this.f12871c.f12868f.put(session, Long.valueOf(jB));
                this.f12870b.add(Long.valueOf(jB));
            }
            Long lRemove = this.f12870b.remove();
            Intrinsics.checkNotNullExpressionValue(lRemove, "remove(...)");
            this.f12869a.f(request, lRemove.longValue());
        }

        public final void onCaptureProcessProgressed(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            this.f12869a.d(request, i10);
        }

        public final void onCaptureProcessStarted(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
        }

        public final void onCaptureResultAvailable(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request, @NotNull TotalCaptureResult result) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.f12870b.isEmpty()) {
                long jB = this.f12871c.f12867e.b();
                this.f12871c.f12868f.put(session, Long.valueOf(jB));
                this.f12870b.add(Long.valueOf(jB));
            }
            Long lRemove = this.f12870b.remove();
            Intrinsics.checkNotNullExpressionValue(lRemove, "remove(...)");
            this.f12869a.c(request, result, lRemove.longValue());
        }

        public final void onCaptureSequenceAborted(@NotNull CameraExtensionSession session, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.f12869a.g(i10);
        }

        public final void onCaptureSequenceCompleted(@NotNull CameraExtensionSession session, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            Long l9 = (Long) this.f12871c.f12868f.get(session);
            InterfaceC1357b0 interfaceC1357b0 = this.f12869a;
            Intrinsics.c(l9);
            interfaceC1357b0.b(i10, l9.longValue());
        }

        public final void onCaptureStarted(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request, long j10) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            long jB = this.f12871c.f12867e.b();
            this.f12871c.f12868f.put(session, Long.valueOf(jB));
            this.f12870b.add(Long.valueOf(jB));
            this.f12869a.h(request, jB, j10);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.f$b */
    /* JADX INFO: compiled from: ExtensionSessionWrapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/f$b;", "Landroid/hardware/camera2/CameraExtensionSession$ExtensionCaptureCallback;", "Landroidx/camera/camera2/pipe/compat/b0;", "captureCallback", "", "Landroid/hardware/camera2/CaptureRequest;", "", "", "captureRequestMap", "<init>", "(Landroidx/camera/camera2/pipe/compat/f;Landroidx/camera/camera2/pipe/compat/b0;Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends CameraExtensionSession$ExtensionCaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final InterfaceC1357b0 f12872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Map<CaptureRequest, List<Long>> f12873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1368f f12874c;

        public b(@NotNull C1368f c1368f, @NotNull InterfaceC1357b0 captureCallback, Map<CaptureRequest, List<Long>> captureRequestMap) {
            Intrinsics.checkNotNullParameter(captureCallback, "captureCallback");
            Intrinsics.checkNotNullParameter(captureRequestMap, "captureRequestMap");
            this.f12874c = c1368f;
            this.f12872a = captureCallback;
            this.f12873b = captureRequestMap;
        }

        public final void onCaptureFailed(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            List<Long> list = this.f12873b.get(request);
            Intrinsics.c(list);
            if (list.size() == 1) {
                List<Long> list2 = this.f12873b.get(request);
                Intrinsics.c(list2);
                this.f12872a.f(request, list2.get(0).longValue());
                return;
            }
            G.i.f2339a.getClass();
            if (G.i.f2341c) {
                StringBuilder sb2 = new StringBuilder("onCaptureFailed is not triggered for repeating requests. Request frame numbers: ");
                List<Long> list3 = this.f12873b.get(request);
                Intrinsics.c(list3);
                sb2.append(list3.stream());
                Log.i("CXCP", sb2.toString());
            }
        }

        public final void onCaptureProcessProgressed(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            this.f12872a.d(request, i10);
        }

        public final void onCaptureProcessStarted(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
        }

        public final void onCaptureSequenceAborted(@NotNull CameraExtensionSession session, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.f12872a.g(i10);
        }

        public final void onCaptureSequenceCompleted(@NotNull CameraExtensionSession session, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            Long l9 = (Long) this.f12874c.f12868f.get(session);
            InterfaceC1357b0 interfaceC1357b0 = this.f12872a;
            Intrinsics.c(l9);
            interfaceC1357b0.b(i10, l9.longValue());
        }

        public final void onCaptureStarted(@NotNull CameraExtensionSession session, @NotNull CaptureRequest request, long j10) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            long jB = this.f12874c.f12867e.b();
            this.f12874c.f12868f.put(session, Long.valueOf(jB));
            Map<CaptureRequest, List<Long>> map = this.f12873b;
            List<Long> arrayList = map.get(request);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(request, arrayList);
            }
            arrayList.add(Long.valueOf(jB));
            this.f12872a.h(request, jB, j10);
        }
    }

    public C1368f(@NotNull E0 device, @NotNull CameraExtensionSession cameraExtensionSession, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @NotNull Executor callbackExecutor) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(cameraExtensionSession, "cameraExtensionSession");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(callbackExecutor, "callbackExecutor");
        this.f12863a = device;
        this.f12864b = cameraExtensionSession;
        this.f12865c = cameraErrorListener;
        this.f12866d = callbackExecutor;
        androidx.camera.camera2.pipe.f.f13130a.b();
        this.f12867e = p300se.b.c();
        this.f12868f = new HashMap();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    public final boolean D0(@NotNull List<? extends InterfaceC1370f1> outputConfigs) {
        Intrinsics.checkNotNullParameter(outputConfigs, "outputConfigs");
        G.i.f2339a.getClass();
        if (!G.i.f2342d) {
            return false;
        }
        Log.w("CXCP", "CameraExtensionSession does not support finalizeOutputConfigurations()");
        return false;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer H(@NotNull CaptureRequest request, @NotNull C1360c0 listener) throws Exception {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String f12853c = this.f12863a.getF12853c();
        try {
            int i10 = Build.VERSION.SDK_INT;
            Executor executor = this.f12866d;
            return Integer.valueOf(i10 >= 33 ? this.f12864b.setRepeatingRequest(request, executor, new a(this, listener)) : this.f12864b.setRepeatingRequest(request, executor, new b(this, listener, new LinkedHashMap())));
        } catch (Exception e10) {
            boolean z10 = e10 instanceof CameraAccessException;
            androidx.camera.camera2.pipe.internal.c cVar = this.f12865c;
            if (z10) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e10), f12853c, true);
            } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.f1435k, f12853c, false);
            } else {
                if (!(e10 instanceof IllegalStateException)) {
                    throw e10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            return null;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer H0(@NotNull CaptureRequest request, @NotNull C1360c0 listener) throws Exception {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String f12853c = this.f12863a.getF12853c();
        try {
            int i10 = Build.VERSION.SDK_INT;
            Executor executor = this.f12866d;
            return Integer.valueOf(i10 >= 33 ? this.f12864b.capture(request, executor, new a(this, listener)) : this.f12864b.capture(request, executor, new b(this, listener, new LinkedHashMap())));
        } catch (Exception e10) {
            boolean z10 = e10 instanceof CameraAccessException;
            androidx.camera.camera2.pipe.internal.c cVar = this.f12865c;
            if (z10) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e10), f12853c, true);
            } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.f1435k, f12853c, false);
            } else {
                if (!(e10 instanceof IllegalStateException)) {
                    throw e10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            return null;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer Q0(@NotNull List requests, @NotNull C1360c0 listener) throws Exception {
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = requests.iterator();
        while (it.hasNext()) {
            H0((CaptureRequest) it.next(), listener);
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws CameraAccessException {
        this.f12864b.close();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @NotNull
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final E0 getF12863a() {
        return this.f12863a;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Surface getInputSurface() {
        return null;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    public final boolean i() {
        return false;
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(C0584e.i()))) {
            return (T) this.f12864b;
        }
        return null;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    public final boolean stopRepeating() throws Exception {
        Unit unit;
        String f12853c = this.f12863a.getF12853c();
        try {
            this.f12864b.stopRepeating();
            unit = Unit.f31176a;
        } catch (Exception e10) {
            boolean z10 = e10 instanceof CameraAccessException;
            androidx.camera.camera2.pipe.internal.c cVar = this.f12865c;
            if (z10) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e10), f12853c, true);
            } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.f1435k, f12853c, false);
            } else {
                if (!(e10 instanceof IllegalStateException)) {
                    throw e10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            unit = null;
        }
        return unit != null;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer x0(@NotNull List requests, @NotNull C1360c0 listener) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (requests.size() == 1) {
            return H((CaptureRequest) CollectionsKt.Z(requests), listener);
        }
        throw new IllegalStateException("CameraExtensionSession does not support setRepeatingBurst for more than oneCaptureRequest");
    }
}
