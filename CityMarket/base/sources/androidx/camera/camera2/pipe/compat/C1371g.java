package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import G.C0628f;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/camera/camera2/pipe/compat/g;", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "LE/p;", "cameraId", "Landroidx/camera/camera2/pipe/g;", "metadata", "", "attemptNumber", "LG/A;", "attemptTimestampNanos", "LG/z;", "timeSource", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroidx/camera/camera2/pipe/compat/p0;", "camera2DeviceCloser", "Landroidx/camera/camera2/pipe/compat/z0;", "camera2Quirks", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/compat/F;", "audioRestrictionController", "interopCameraDeviceStateCallback", "Landroidx/camera/camera2/pipe/f$a;", "interopCaptureSessionListener", "<init>", "(Ljava/lang/String;Landroidx/camera/camera2/pipe/g;IJLG/z;Landroidx/camera/camera2/pipe/internal/c;Landroidx/camera/camera2/pipe/compat/p0;Landroidx/camera/camera2/pipe/compat/z0;LG/y;Landroidx/camera/camera2/pipe/compat/F;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroidx/camera/camera2/pipe/f$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1371g extends CameraDevice.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f12876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G.z f12879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final InterfaceC1391p0 f12881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final C1410z0 f12882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final G.y f12883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final F f12884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final CameraDevice.StateCallback f12885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.f.a f12886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12887m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Object f12888n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public a f12890p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12891q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final CountDownLatch f12892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f12893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public G.A f12894t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final p363we.V f12895u;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.g$a */
    /* JADX INFO: compiled from: VirtualCamera.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/pipe/compat/g$a;", "", "Landroidx/camera/camera2/pipe/compat/ClosedReason;", Constants.REASON, "LG/A;", "closingTimestamp", "LE/n;", "errorCode", "", Constants.EXCEPTION, "<init>", "(Landroidx/camera/camera2/pipe/compat/ClosedReason;JLE/n;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ClosedReason f12896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final C0573n f12898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Throwable f12899d;

        private a(ClosedReason reason, long j10, C0573n c0573n, Throwable th) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f12896a = reason;
            this.f12897b = j10;
            this.f12898c = c0573n;
            this.f12899d = th;
        }

        public a(ClosedReason closedReason, long j10, C0573n c0573n, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 2) != 0) {
                int i11 = G.B.f2310a;
                new G.w();
                j10 = SystemClock.elapsedRealtimeNanos();
            }
            this(closedReason, j10, (i10 & 4) != 0 ? null : c0573n, (i10 & 8) != 0 ? null : th, null);
        }

        public /* synthetic */ a(ClosedReason closedReason, long j10, C0573n c0573n, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
            this(closedReason, j10, c0573n, th);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12896a == aVar.f12896a && this.f12897b == aVar.f12897b && Intrinsics.a(this.f12898c, aVar.f12898c) && Intrinsics.a(this.f12899d, aVar.f12899d);
        }

        public final int hashCode() {
            int iH = B.l.h(this.f12897b, this.f12896a.hashCode() * 31, 31);
            C0573n c0573n = this.f12898c;
            int iHashCode = (iH + (c0573n == null ? 0 : Integer.hashCode(c0573n.f1440a))) * 31;
            Throwable th = this.f12899d;
            return iHashCode + (th != null ? th.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "ClosingInfo(reason=" + this.f12896a + ", closingTimestamp=" + ((Object) G.A.b(this.f12897b)) + ", errorCode=" + this.f12898c + ", exception=" + this.f12899d + ')';
        }
    }

    private C1371g(String cameraId, androidx.camera.camera2.pipe.g metadata, int i10, long j10, G.z timeSource, androidx.camera.camera2.pipe.internal.c cameraErrorListener, InterfaceC1391p0 camera2DeviceCloser, C1410z0 camera2Quirks, G.y threads, F audioRestrictionController, CameraDevice.StateCallback stateCallback, androidx.camera.camera2.pipe.f.a aVar) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(camera2DeviceCloser, "camera2DeviceCloser");
        Intrinsics.checkNotNullParameter(camera2Quirks, "camera2Quirks");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(audioRestrictionController, "audioRestrictionController");
        this.f12875a = cameraId;
        this.f12876b = metadata;
        this.f12877c = i10;
        this.f12878d = j10;
        this.f12879e = timeSource;
        this.f12880f = cameraErrorListener;
        this.f12881g = camera2DeviceCloser;
        this.f12882h = camera2Quirks;
        this.f12883i = threads;
        this.f12884j = audioRestrictionController;
        this.f12885k = stateCallback;
        this.f12886l = aVar;
        this.f12887m = E1.f12545b.b();
        this.f12888n = new Object();
        this.f12892r = new CountDownLatch(1);
        this.f12895u = p363we.W.a(Q0.f12721a);
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            Log.i("CXCP", "Opening " + ((Object) C0575p.c(cameraId)));
        }
        if (i10 != 1) {
            int i11 = G.B.f2310a;
            j10 = timeSource.a();
        }
        this.f12893s = j10;
    }

    public /* synthetic */ C1371g(String str, androidx.camera.camera2.pipe.g gVar, int i10, long j10, G.z zVar, androidx.camera.camera2.pipe.internal.c cVar, InterfaceC1391p0 interfaceC1391p0, C1410z0 c1410z0, G.y yVar, F f10, CameraDevice.StateCallback stateCallback, androidx.camera.camera2.pipe.f.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, gVar, i10, j10, zVar, cVar, interfaceC1391p0, c1410z0, yVar, f10, (i11 & 1024) != 0 ? null : stateCallback, (i11 & 2048) != 0 ? null : aVar, null);
    }

    public /* synthetic */ C1371g(String str, androidx.camera.camera2.pipe.g gVar, int i10, long j10, G.z zVar, androidx.camera.camera2.pipe.internal.c cVar, InterfaceC1391p0 interfaceC1391p0, C1410z0 c1410z0, G.y yVar, F f10, CameraDevice.StateCallback stateCallback, androidx.camera.camera2.pipe.f.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, gVar, i10, j10, zVar, cVar, interfaceC1391p0, c1410z0, yVar, f10, stateCallback, aVar);
    }

    public static boolean e(C1410z0 c1410z0, String cameraId, C0573n c0573n) {
        c1410z0.getClass();
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (!c1410z0.f13122b.f1386a && Build.VERSION.SDK_INT < 29) {
            androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
            androidx.camera.camera2.pipe.g gVarA = c1410z0.f13121a.a(cameraId);
            aVar.getClass();
            if (androidx.camera.camera2.pipe.g.a.c(gVarA) && c0573n == null) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        J0 j10 = (J0) this.f12895u.getValue();
        E0 e10 = j10 instanceof M0 ? ((M0) j10).f12612a : null;
        b(e10 != null ? (CameraDevice) e10.l(p174kotlin.jvm.internal.J.f31221a.b(CameraDevice.class)) : null, new a(ClosedReason.APP_CLOSED, 0L, null, null, 14, null));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    public final void b(CameraDevice cameraDevice, a aVar) {
        J0 j10 = (J0) this.f12895u.getValue();
        E0 e10 = j10 instanceof M0 ? ((M0) j10).f12612a : null;
        synchronized (this.f12888n) {
            if (this.f12890p == null) {
                this.f12890p = aVar;
                if (this.f12889o) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            C0573n c0573n = aVar.f12898c;
            if (c0573n != null && aVar.f12896a != ClosedReason.CAMERA2_EXCEPTION) {
                this.f12880f.a(c0573n.f1440a, this.f12875a, false);
            }
            this.f12895u.k(null, new L0(aVar.f12898c, null));
            if (aVar.f12896a != ClosedReason.CAMERA2_CLOSED) {
                C1410z0 c1410z0 = this.f12882h;
                String str = this.f12875a;
                boolean z10 = e(c1410z0, str, aVar.f12898c) && c1410z0.a(str);
                if (z10) {
                    synchronized (this.f12888n) {
                        this.f12891q = true;
                        Unit unit = Unit.f31176a;
                    }
                }
                this.f12881g.a(e10, cameraDevice, this, this.f12884j, z10, e(this.f12882h, this.f12875a, aVar.f12898c));
            }
            this.f12895u.k(null, c(aVar));
        }
    }

    public final K0 c(a aVar) {
        G.g gVarA;
        G.g gVarA2;
        int i10 = G.B.f2310a;
        long jA = this.f12879e.a();
        G.A a10 = this.f12894t;
        long j10 = aVar.f12897b;
        if (a10 != null) {
            gVarA = G.g.a(a10.f2309a - this.f12878d);
        } else {
            gVarA = null;
        }
        if (a10 != null) {
            gVarA2 = G.g.a(a10.f2309a - this.f12893s);
        } else {
            gVarA2 = null;
        }
        G.g gVarA3 = a10 != null ? G.g.a(j10 - a10.f2309a) : null;
        int i11 = G.g.f2336b;
        return new K0(this.f12875a, aVar.f12896a, Integer.valueOf(this.f12877c - 1), gVarA, aVar.f12899d, gVarA2, gVarA3, G.g.a(jA - j10), aVar.f12898c, null);
    }

    public final void d(@NotNull CameraDevice cameraDevice) {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(((Object) C0575p.c(this.f12875a)) + "#onFinalized");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + ": onFinalized");
        }
        b(cameraDevice, new a(ClosedReason.CAMERA2_CLOSED, 0L, null, null, 14, null));
        CameraDevice.StateCallback stateCallback = this.f12885k;
        if (stateCallback != null) {
            stateCallback.onClosed(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(@NotNull CameraDevice cameraDevice) {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        if (!Intrinsics.a(cameraDevice.getId(), this.f12875a)) {
            throw new IllegalStateException("Check failed.");
        }
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", ((Object) C0575p.c(this.f12875a)) + ": onClosed");
        }
        this.f12892r.countDown();
        synchronized (this.f12888n) {
            if (!this.f12891q) {
                Unit unit = Unit.f31176a;
                d(cameraDevice);
                return;
            }
            if (G.i.f2341c) {
                Log.i("CXCP", this + "#onClosed: Delaying finalizing.");
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(@NotNull CameraDevice cameraDevice) {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        String id2 = cameraDevice.getId();
        String str = this.f12875a;
        if (!Intrinsics.a(id2, str)) {
            throw new IllegalStateException("Check failed.");
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(((Object) C0575p.c(str)) + "#onDisconnected");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", ((Object) C0575p.c(str)) + ": onDisconnected");
        }
        this.f12892r.countDown();
        ClosedReason closedReason = ClosedReason.CAMERA2_DISCONNECTED;
        C0573n.f1426b.getClass();
        b(cameraDevice, new a(closedReason, 0L, C0573n.a(C0573n.f1432h), null, 10, null));
        CameraDevice.StateCallback stateCallback = this.f12885k;
        if (stateCallback != null) {
            stateCallback.onDisconnected(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(@NotNull CameraDevice cameraDevice, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        String id2 = cameraDevice.getId();
        String str = this.f12875a;
        if (!Intrinsics.a(id2, str)) {
            throw new IllegalStateException("Check failed.");
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(((Object) C0575p.c(str)) + "#onError-" + i10);
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", ((Object) C0575p.c(str)) + ": onError " + i10);
        }
        this.f12892r.countDown();
        ClosedReason closedReason = ClosedReason.CAMERA2_ERROR;
        C0573n.f1426b.getClass();
        if (i10 == 1) {
            i11 = C0573n.f1427c;
        } else if (i10 == 2) {
            i11 = C0573n.f1428d;
        } else if (i10 == 3) {
            i11 = C0573n.f1429e;
        } else if (i10 == 4) {
            i11 = C0573n.f1430f;
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(Dc.a.k(i10, "Unexpected StateCallback error code: "));
            }
            i11 = C0573n.f1431g;
        }
        b(cameraDevice, new a(closedReason, 0L, C0573n.a(i11), null, 10, null));
        CameraDevice.StateCallback stateCallback = this.f12885k;
        if (stateCallback != null) {
            stateCallback.onError(cameraDevice, i10);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(@NotNull CameraDevice cameraDevice) {
        a aVar;
        a aVar2;
        String strG;
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        if (!Intrinsics.a(cameraDevice.getId(), this.f12875a)) {
            throw new IllegalStateException("Check failed.");
        }
        int i10 = G.B.f2310a;
        long jA = this.f12879e.a();
        this.f12894t = G.A.a(jA);
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(((Object) C0575p.c(this.f12875a)) + "#onOpened");
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            long j10 = jA - this.f12893s;
            int i11 = G.g.f2336b;
            long j11 = jA - this.f12878d;
            if (this.f12877c == 1) {
                strG = "Opened " + ((Object) C0575p.c(this.f12875a)) + " in " + p246p8.a.j(new Object[]{Double.valueOf(j10 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)");
            } else {
                StringBuilder sb2 = new StringBuilder("Opened ");
                sb2.append((Object) C0575p.c(this.f12875a));
                sb2.append(" in ");
                sb2.append(p246p8.a.j(new Object[]{Double.valueOf(j10 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"));
                sb2.append(" (");
                sb2.append(p246p8.a.j(new Object[]{Double.valueOf(j11 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"));
                sb2.append(" total) after ");
                strG = p183l7.h.g(sb2, this.f12877c, " attempts.");
            }
            Log.i("CXCP", strG);
        }
        synchronized (this.f12888n) {
            aVar = this.f12890p;
            if (aVar == null) {
                this.f12889o = true;
            }
        }
        CameraDevice.StateCallback stateCallback = this.f12885k;
        if (stateCallback != null) {
            stateCallback.onOpened(cameraDevice);
        }
        if (aVar != null) {
            InterfaceC1391p0 interfaceC1391p0 = this.f12881g;
            F f10 = this.f12884j;
            C1410z0 c1410z0 = this.f12882h;
            String str = this.f12875a;
            interfaceC1391p0.a(null, cameraDevice, this, f10, e(c1410z0, str, aVar.f12898c) && c1410z0.a(str), e(this.f12882h, this.f12875a, aVar.f12898c));
            return;
        }
        C1365e c1365e = new C1365e(this.f12876b, cameraDevice, this.f12875a, this.f12880f, this.f12886l, this.f12883i, null);
        this.f12884j.b(c1365e);
        this.f12895u.k(null, new M0(c1365e));
        synchronized (this.f12888n) {
            this.f12889o = false;
            aVar2 = this.f12890p;
        }
        if (aVar2 != null) {
            this.f12895u.k(null, new L0(aVar2.f12898c, null));
            InterfaceC1391p0 interfaceC1391p1 = this.f12881g;
            F f11 = this.f12884j;
            C1410z0 c1410z1 = this.f12882h;
            String str2 = this.f12875a;
            interfaceC1391p1.a(c1365e, cameraDevice, this, f11, e(c1410z1, str2, aVar2.f12898c) && c1410z1.a(str2), e(this.f12882h, this.f12875a, aVar2.f12898c));
            this.f12895u.k(null, c(aVar2));
        }
        Trace.endSection();
    }

    @NotNull
    public final String toString() {
        return "CameraState-" + this.f12887m;
    }
}
