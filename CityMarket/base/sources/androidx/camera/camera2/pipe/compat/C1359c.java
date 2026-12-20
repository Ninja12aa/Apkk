package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import G.C0628f;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/pipe/compat/c;", "Landroidx/camera/camera2/pipe/compat/C0;", "Landroidx/camera/camera2/pipe/compat/E0;", "device", "Landroid/hardware/camera2/CameraCaptureSession;", "cameraCaptureSession", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroid/os/Handler;", "callbackHandler", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;Landroid/hardware/camera2/CameraCaptureSession;Landroidx/camera/camera2/pipe/internal/c;Landroid/os/Handler;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C1359c implements C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E0 f12817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraCaptureSession f12818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Handler f12820d;

    public C1359c(@NotNull E0 device, @NotNull CameraCaptureSession cameraCaptureSession, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @NotNull Handler callbackHandler) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(callbackHandler, "callbackHandler");
        this.f12817a = device;
        this.f12818b = cameraCaptureSession;
        this.f12819c = cameraErrorListener;
        this.f12820d = callbackHandler;
        androidx.camera.camera2.pipe.f.f13130a.b();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:45:0x0142 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // androidx.camera.camera2.pipe.compat.C0
    public final boolean D0(@NotNull List<? extends InterfaceC1370f1> outputConfigs) {
        boolean z10;
        Unit unit;
        long jE;
        Intrinsics.checkNotNullParameter(outputConfigs, "outputConfigs");
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#finalizeOutputConfigurations-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                CameraCaptureSession cameraCaptureSession = this.f12818b;
                List<? extends InterfaceC1370f1> list = outputConfigs;
                ArrayList outputConfiguration = new ArrayList(p174kotlin.collections.q.m(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    outputConfiguration.add((OutputConfiguration) ((InterfaceC1370f1) it.next()).l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class)));
                }
                int i10 = C1401v.f13074a;
                Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
                Intrinsics.checkNotNullParameter(outputConfiguration, "outputConfiguration");
                cameraCaptureSession.finalizeOutputConfigurations(outputConfiguration);
                unit = Unit.f31176a;
            } catch (Exception e11) {
                if (!(e11 instanceof CameraAccessException)) {
                    if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                        }
                        C0573n.f1426b.getClass();
                        z10 = false;
                        cVar.a(C0573n.f1435k, strB, false);
                        unit = null;
                    } else {
                        if (!(e11 instanceof IllegalStateException)) {
                            throw e11;
                        }
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                    }
                    Trace.endSection();
                    jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                    int i11 = G.g.f2336b;
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        StringBuilder sbL = B.l.l(string, " - ");
                        int i12 = G.B.f2310a;
                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
                    }
                    if (unit != null) {
                        return true;
                    }
                    return z10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                unit = null;
            }
            z10 = false;
            Trace.endSection();
            jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i13 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i14 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            if (unit != null) {
                return true;
            }
            return z10;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i15 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL3 = B.l.l(string, " - ");
                int i16 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL3);
            }
            throw th;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer H(@NotNull CaptureRequest request, @NotNull C1360c0 listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#setRepeatingRequest-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                numValueOf = Integer.valueOf(this.f12818b.setRepeatingRequest(request, listener, this.f12820d));
            } catch (Exception e11) {
                if (e11 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, strB, false);
                } else {
                    if (!(e11 instanceof IllegalStateException)) {
                        throw e11;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                numValueOf = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i10 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i11 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return numValueOf;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i12 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i13 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer H0(@NotNull CaptureRequest request, @NotNull C1360c0 listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#capture-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                numValueOf = Integer.valueOf(this.f12818b.capture(request, listener, this.f12820d));
            } catch (Exception e11) {
                if (e11 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, strB, false);
                } else {
                    if (!(e11 instanceof IllegalStateException)) {
                        throw e11;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                numValueOf = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i10 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i11 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return numValueOf;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i12 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i13 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer Q0(@NotNull List requests, @NotNull C1360c0 listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#captureBurst-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                numValueOf = Integer.valueOf(this.f12818b.captureBurst(requests, listener, this.f12820d));
            } catch (Exception e11) {
                if (e11 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, strB, false);
                } else {
                    if (!(e11 instanceof IllegalStateException)) {
                        throw e11;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                numValueOf = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i10 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i11 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return numValueOf;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i12 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i13 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f12818b.close();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @NotNull
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final E0 getF12863a() {
        return this.f12817a;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Surface getInputSurface() {
        return this.f12818b.getInputSurface();
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    public final boolean i() {
        Unit unit;
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#abortCaptures-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                this.f12818b.abortCaptures();
                unit = Unit.f31176a;
            } catch (Exception e11) {
                if (e11 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, strB, false);
                } else {
                    if (!(e11 instanceof IllegalStateException)) {
                        throw e11;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                unit = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i10 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i11 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return unit != null;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i12 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i13 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }

    @Override // E.U
    @Nullable
    public <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(CameraCaptureSession.class))) {
            return (T) this.f12818b;
        }
        return null;
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    public final boolean stopRepeating() {
        Unit unit;
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#stopRepeating-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                this.f12818b.stopRepeating();
                unit = Unit.f31176a;
            } catch (Exception e11) {
                if (e11 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, strB, false);
                } else {
                    if (!(e11 instanceof IllegalStateException)) {
                        throw e11;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                unit = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i10 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i11 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return unit != null;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i12 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i13 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.C0
    @Nullable
    public final Integer x0(@NotNull List requests, @NotNull C1360c0 listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#setRepeatingBurst-");
        E0 e10 = this.f12817a;
        sb2.append(e10.getF12853c());
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strB = e10.getF12853c();
            androidx.camera.camera2.pipe.internal.c cVar = this.f12819c;
            try {
                numValueOf = Integer.valueOf(this.f12818b.setRepeatingBurst(requests, listener, this.f12820d));
            } catch (Exception e11) {
                if (e11 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e11), strB, true);
                } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, strB, false);
                } else {
                    if (!(e11 instanceof IllegalStateException)) {
                        throw e11;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                numValueOf = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i10 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i11 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return numValueOf;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i12 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i13 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }
}
