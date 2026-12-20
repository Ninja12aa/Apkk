package androidx.camera.camera2.pipe.compat;

import G.C0628f;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureSequence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0081\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/camera/camera2/pipe/compat/c0;", "Landroidx/camera/camera2/pipe/compat/b0;", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "Landroidx/camera/camera2/pipe/l;", "Landroid/hardware/camera2/CaptureRequest;", "LE/p;", "cameraId", "", "repeating", "", "captureRequestList", "LE/L;", "captureMetadataList", "Landroidx/camera/camera2/pipe/t$a;", "listeners", "Landroidx/camera/camera2/pipe/l$a;", "sequenceListener", "", "Landroid/view/Surface;", "LE/Q;", "surfaceToStreamMap", "LE/H;", "surfaceToOutputMap", "Landroidx/camera/camera2/pipe/v;", "streamGraph", "LE/S;", "strictMode", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/camera/camera2/pipe/l$a;Ljava/util/Map;Ljava/util/Map;Landroidx/camera/camera2/pipe/v;LE/S;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/hardware/camera2/CameraCaptureSession;", "session", "captureRequest", "", "captureTimestamp", "captureFrameNumber", "", "onReadoutStarted", "(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;JJ)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1360c0 extends CameraCaptureSession.CaptureCallback implements InterfaceC1357b0, androidx.camera.camera2.pipe.l<CaptureRequest> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<CaptureRequest> f12823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<E.L> f12824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<androidx.camera.camera2.pipe.t.a> f12825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.l.a f12826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Map<Surface, E.Q> f12827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Map<Surface, E.H> f12828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.v f12829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final E.S f12830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C3304t f12832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public volatile Integer f12833m;

    /* JADX WARN: Multi-variable type inference failed */
    private C1360c0(String cameraId, boolean z10, List<CaptureRequest> captureRequestList, List<? extends E.L> captureMetadataList, List<? extends androidx.camera.camera2.pipe.t.a> listeners, androidx.camera.camera2.pipe.l.a sequenceListener, Map<Surface, E.Q> surfaceToStreamMap, Map<Surface, E.H> surfaceToOutputMap, androidx.camera.camera2.pipe.v streamGraph, E.S strictMode) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(captureRequestList, "captureRequestList");
        Intrinsics.checkNotNullParameter(captureMetadataList, "captureMetadataList");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(sequenceListener, "sequenceListener");
        Intrinsics.checkNotNullParameter(surfaceToStreamMap, "surfaceToStreamMap");
        Intrinsics.checkNotNullParameter(surfaceToOutputMap, "surfaceToOutputMap");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        this.f12821a = cameraId;
        this.f12822b = z10;
        this.f12823c = captureRequestList;
        this.f12824d = captureMetadataList;
        this.f12825e = listeners;
        this.f12826f = sequenceListener;
        this.f12827g = surfaceToStreamMap;
        this.f12828h = surfaceToOutputMap;
        this.f12829i = streamGraph;
        this.f12830j = strictMode;
        this.f12831k = C1372g0.f12901b.b();
        this.f12832l = C3279g.b();
        if (captureRequestList.size() != captureMetadataList.size()) {
            throw new IllegalStateException("CaptureRequestList and CaptureMetadataList must have a 1:1 mapping.");
        }
    }

    public /* synthetic */ C1360c0(String str, boolean z10, List list, List list2, List list3, androidx.camera.camera2.pipe.l.a aVar, Map map, Map map2, androidx.camera.camera2.pipe.v vVar, E.S s10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, list, list2, list3, aVar, map, map2, vVar, s10);
    }

    @Override // androidx.camera.camera2.pipe.l
    @NotNull
    public final List<E.L> a() {
        return this.f12824d;
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1357b0
    public final void b(int i10, long j10) {
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureSequenceCompleted");
        this.f12832l.W(Unit.f31176a);
        this.f12826f.a(this);
        if (j() != i10) {
            String str = "onCaptureSequenceCompleted was invoked on " + j() + ", but expected " + i10 + '!';
            if (this.f12830j.f1386a) {
                throw new IllegalStateException(str);
            }
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", str);
            }
        }
        int i11 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<E.L> list = this.f12824d;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            E.L l9 = list.get(i12);
            List<androidx.camera.camera2.pipe.t.a> list2 = this.f12825e;
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                list2.get(i13).o(l9, j10);
            }
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = list.size();
        for (int i14 = 0; i14 < size3; i14++) {
            E.L l10 = list.get(i14);
            int size4 = l10.getF11729c().f13405d.size();
            for (int i15 = 0; i15 < size4; i15++) {
                l10.getF11729c().f13405d.get(i15).o(l10, j10);
            }
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1357b0
    public final void c(@NotNull CaptureRequest captureRequest, @NotNull TotalCaptureResult captureResult, long j10) {
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureCompleted");
        Trace.beginSection("onCaptureSequenceComplete");
        this.f12826f.a(this);
        Trace.endSection();
        E.L l9 = l(captureRequest);
        C1386n c1386n = new C1386n(captureResult, this.f12821a, l9, null);
        Trace.beginSection("onTotalCaptureResult");
        int i10 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).u(l9, j10, c1386n);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = l9.getF11729c().f13405d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            l9.getF11729c().f13405d.get(i12).u(l9, j10, c1386n);
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
        Trace.beginSection("onComplete");
        int i13 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        int size3 = list.size();
        for (int i14 = 0; i14 < size3; i14++) {
            list.get(i14).D(l9, j10, c1386n);
        }
        C0628f c0628f4 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size4 = l9.getF11729c().f13405d.size();
        for (int i15 = 0; i15 < size4; i15++) {
            l9.getF11729c().f13405d.get(i15).D(l9, j10, c1386n);
        }
        C0628f c0628f5 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1357b0
    public final void d(@NotNull CaptureRequest captureRequest, int i10) {
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureProcessProgressed");
        E.L l9 = l(captureRequest);
        int i11 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            list.get(i12).r(l9, i10);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = l9.getF11729c().f13405d.size();
        for (int i13 = 0; i13 < size2; i13++) {
            l9.getF11729c().f13405d.get(i13).r(l9, i10);
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.l
    @NotNull
    public final List<androidx.camera.camera2.pipe.t.a> e() {
        return this.f12825e;
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1357b0
    public final void f(@NotNull CaptureRequest captureRequest, long j10) {
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureFailed");
        this.f12832l.W(Unit.f31176a);
        E.L l9 = l(captureRequest);
        k(l9, j10, new Z0(l9, false, j10, 0, null));
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1357b0
    public final void g(int i10) {
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureSequenceAborted");
        this.f12832l.W(Unit.f31176a);
        this.f12826f.a(this);
        if (j() != i10) {
            String str = "onCaptureSequenceAborted was invoked on " + j() + ", but expected " + i10 + '!';
            if (this.f12830j.f1386a) {
                throw new IllegalStateException(str);
            }
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", str);
            }
        }
        int i11 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<E.L> list = this.f12824d;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            E.L l9 = list.get(i12);
            List<androidx.camera.camera2.pipe.t.a> list2 = this.f12825e;
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                list2.get(i13).j(l9);
            }
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = list.size();
        for (int i14 = 0; i14 < size3; i14++) {
            E.L l10 = list.get(i14);
            int size4 = l10.getF11729c().f13405d.size();
            for (int i15 = 0; i15 < size4; i15++) {
                l10.getF11729c().f13405d.get(i15).j(l10);
            }
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1357b0
    public final void h(@NotNull CaptureRequest captureRequest, long j10, long j11) {
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureStarted");
        this.f12832l.W(Unit.f31176a);
        E.L l9 = l(captureRequest);
        int i10 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).S(l9, j10, j11);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = l9.getF11729c().f13405d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            l9.getF11729c().f13405d.get(i12).S(l9, j10, j11);
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getF12822b() {
        return this.f12822b;
    }

    public final int j() {
        int iIntValue;
        if (this.f12833m != null) {
            Integer num = this.f12833m;
            if (num != null) {
                return num.intValue();
            }
            throw new IllegalStateException(("SequenceNumber has not been set for " + this + '!').toString());
        }
        synchronized (this) {
            Integer num2 = this.f12833m;
            if (num2 == null) {
                throw new IllegalStateException(("SequenceNumber has not been set for " + this + '!').toString());
            }
            iIntValue = num2.intValue();
        }
        return iIntValue;
    }

    public final void k(E.L l9, long j10, E.K k10) {
        this.f12826f.a(this);
        int i10 = androidx.camera.camera2.pipe.n.f13351a;
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).e(l9, j10, k10);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = l9.getF11729c().f13405d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            l9.getF11729c().f13405d.get(i12).e(l9, j10, k10);
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
    }

    public final E.L l(CaptureRequest captureRequest) {
        List<CaptureRequest> list = this.f12823c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) == captureRequest) {
                return this.f12824d.get(i10);
            }
        }
        throw new IllegalArgumentException("Failed to find CaptureRequest " + captureRequest + " in " + list);
    }

    public final void m(int i10) {
        this.f12833m = Integer.valueOf(i10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(@NotNull CameraCaptureSession captureSession, @NotNull CaptureRequest captureRequest, @NotNull Surface surface, long j10) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(surface, "surface");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureBufferLost");
        E.Q qA = this.f12827g.get(surface);
        Map<Surface, E.H> map = this.f12828h;
        if (qA == null) {
            E.H h10 = map.get(surface);
            androidx.camera.camera2.pipe.s sVarE = h10 != null ? this.f12829i.e(h10.f1338a) : null;
            qA = sVarE != null ? E.Q.a(sVarE.h().f13289a) : null;
        }
        E.H h11 = map.get(surface);
        if (qA == null) {
            throw new IllegalStateException(("Unable to find the streamId for " + surface + " on " + ((Object) E.A.b(j10))).toString());
        }
        if (h11 == null) {
            throw new IllegalStateException(("Unable to find the outputId for " + surface + " on " + ((Object) E.A.b(j10))).toString());
        }
        E.L requestMetadata = l(captureRequest);
        int i10 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).getClass();
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = requestMetadata.getF11729c().f13405d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            requestMetadata.getF11729c().f13405d.get(i12).getClass();
            Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        int i13 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        int size3 = list.size();
        for (int i14 = 0; i14 < size3; i14++) {
            list.get(i14).m(requestMetadata, j10, qA.f1385a, h11.f1338a);
        }
        C0628f c0628f4 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size4 = requestMetadata.getF11729c().f13405d.size();
        for (int i15 = 0; i15 < size4; i15++) {
            requestMetadata.getF11729c().f13405d.get(i15).m(requestMetadata, j10, qA.f1385a, h11.f1338a);
        }
        C0628f c0628f5 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(@NotNull CameraCaptureSession captureSession, @NotNull CaptureRequest captureRequest, @NotNull TotalCaptureResult captureResult) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        c(captureRequest, captureResult, captureResult.getFrameNumber());
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(@NotNull CameraCaptureSession captureSession, @NotNull CaptureRequest captureRequest, @NotNull CaptureFailure captureFailure) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(captureFailure, "captureFailure");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureFailed");
        this.f12832l.W(Unit.f31176a);
        E.L l9 = l(captureRequest);
        k(l9, captureFailure.getFrameNumber(), new C1376i(l9, captureFailure));
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(@NotNull CameraCaptureSession captureSession, @NotNull CaptureRequest captureRequest, @NotNull CaptureResult partialCaptureResult) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(partialCaptureResult, "partialCaptureResult");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(partialCaptureResult, "partialCaptureResult");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onCaptureProgressed");
        long frameNumber = partialCaptureResult.getFrameNumber();
        C1388o c1388o = new C1388o(partialCaptureResult, this.f12821a, null);
        E.L l9 = l(captureRequest);
        int i10 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).l(l9, frameNumber, c1388o);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = l9.getF11729c().f13405d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            l9.getF11729c().f13405d.get(i12).l(l9, frameNumber, c1388o);
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(@NotNull CameraCaptureSession captureSession, int i10) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        g(i10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(@NotNull CameraCaptureSession captureSession, int i10, long j10) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        b(i10, j10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(@NotNull CameraCaptureSession captureSession, @NotNull CaptureRequest captureRequest, long j10, long j11) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        h(captureRequest, j11, j10);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onReadoutStarted(@NotNull CameraCaptureSession session, @NotNull CaptureRequest captureRequest, long captureTimestamp, long captureFrameNumber) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection("onReadoutStarted");
        E.L l9 = l(captureRequest);
        int i10 = androidx.camera.camera2.pipe.n.f13351a;
        Trace.beginSection("InvokeInternalListeners");
        List<androidx.camera.camera2.pipe.t.a> list = this.f12825e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).w(l9, captureFrameNumber, captureTimestamp);
        }
        C0628f c0628f2 = C0628f.f2334a;
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = l9.getF11729c().f13405d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            l9.getF11729c().f13405d.get(i12).w(l9, captureFrameNumber, captureTimestamp);
        }
        C0628f c0628f3 = C0628f.f2334a;
        Trace.endSection();
        Trace.endSection();
    }

    @NotNull
    public final String toString() {
        return "Camera2CaptureSequence-" + this.f12831k;
    }
}
