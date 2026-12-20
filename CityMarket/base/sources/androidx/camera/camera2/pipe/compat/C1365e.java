package androidx.camera.camera2.pipe.compat;

import E.C0568i;
import E.C0573n;
import E.C0575p;
import G.C0628f;
import android.graphics.ColorSpace;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/compat/e;", "Landroidx/camera/camera2/pipe/compat/E0;", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Landroid/hardware/camera2/CameraDevice;", "cameraDevice", "LE/p;", "cameraId", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroidx/camera/camera2/pipe/f$a;", "interopCaptureSessionListener", "LG/y;", "threads", "<init>", "(Landroidx/camera/camera2/pipe/g;Landroid/hardware/camera2/CameraDevice;Ljava/lang/String;Landroidx/camera/camera2/pipe/internal/c;Landroidx/camera/camera2/pipe/f$a;LG/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1365e implements E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f12851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraDevice f12852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f12853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.f.a f12855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final G.y f12856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p300se.a f12857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p300se.e<A1> f12858h;

    private C1365e(androidx.camera.camera2.pipe.g cameraMetadata, CameraDevice cameraDevice, String cameraId, androidx.camera.camera2.pipe.internal.c cameraErrorListener, androidx.camera.camera2.pipe.f.a aVar, G.y threads) {
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f12851a = cameraMetadata;
        this.f12852b = cameraDevice;
        this.f12853c = cameraId;
        this.f12854d = cameraErrorListener;
        this.f12855e = aVar;
        this.f12856f = threads;
        this.f12857g = p300se.b.a(false);
        this.f12858h = p300se.b.d(null);
    }

    public /* synthetic */ C1365e(androidx.camera.camera2.pipe.g gVar, CameraDevice cameraDevice, String str, androidx.camera.camera2.pipe.internal.c cVar, androidx.camera.camera2.pipe.f.a aVar, G.y yVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, cameraDevice, str, cVar, (i10 & 16) != 0 ? null : aVar, yVar, null);
    }

    public /* synthetic */ C1365e(androidx.camera.camera2.pipe.g gVar, CameraDevice cameraDevice, String str, androidx.camera.camera2.pipe.internal.c cVar, androidx.camera.camera2.pipe.f.a aVar, G.y yVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, cameraDevice, str, cVar, aVar, yVar);
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final void C0() {
        if (!this.f12857g.b()) {
            throw new IllegalStateException("Check failed.");
        }
        A1 a1B = this.f12858h.b(null);
        if (a1B != null) {
            g(a1B);
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final void D() {
        A1 a10;
        if (!this.f12857g.a() || (a10 = this.f12858h.value) == null) {
            return;
        }
        e(a10);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0190  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d8  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0190, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.camera.camera2.pipe.compat.e] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean F0(@NotNull InputConfiguration input, @NotNull ArrayList outputs, @NotNull CaptureSessionState stateCallback) throws Throwable {
        ?? r10;
        String str;
        long j10;
        long jE;
        boolean z10;
        String str2;
        A1 a10;
        String str3;
        boolean z11;
        Unit unit;
        ?? r11;
        long jE2;
        A1 a11;
        boolean z12;
        ?? r12 = this;
        G.y yVar = r12.f12856f;
        CameraDevice cameraDevice = r12.f12852b;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Pair<Boolean, A1> pairD = r12.d(stateCallback);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a12 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a12 != null) {
            r12.e(a12);
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createReprocessableCaptureSession-");
        String str4 = r12.f12853c;
        sb2.append(str4);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            androidx.camera.camera2.pipe.internal.c cVar = r12.f12854d;
            try {
                try {
                    try {
                        androidx.camera.camera2.pipe.internal.c cVar2 = r12.f12854d;
                        try {
                            androidx.camera.camera2.pipe.f.a aVar = r12.f12855e;
                            z10 = true;
                            str2 = string;
                            a10 = a12;
                            str3 = "Failed to execute call: Camera encountered an error: ";
                            try {
                                cameraDevice.createReprocessableCaptureSession(input, outputs, new C1378j(this, stateCallback, a12, cVar2, aVar, yVar.a()), yVar.a());
                                unit = Unit.f31176a;
                                z12 = z10;
                            } catch (Exception e10) {
                                e = e10;
                                if (!(e instanceof CameraAccessException)) {
                                    if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        G.i.f2339a.getClass();
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        }
                                        C0573n.f1426b.getClass();
                                        z11 = false;
                                        cVar.a(C0573n.f1435k, str4, false);
                                        unit = null;
                                        r11 = z10;
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        G.i.f2339a.getClass();
                                        if (G.i.f2340b) {
                                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                        }
                                    }
                                    Trace.endSection();
                                    jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                    int i10 = G.g.f2336b;
                                    G.i.f2339a.getClass();
                                    if (G.i.f2340b) {
                                        StringBuilder sbL = B.l.l(str2, " - ");
                                        int i11 = G.B.f2310a;
                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r11, null, "%.3f ms", "format(...)"), "CXCP", sbL);
                                    }
                                    if (unit != null) {
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                                        }
                                        a11 = a10;
                                        if (a11 != null) {
                                            g(a11);
                                        }
                                    }
                                    return unit != null ? r11 : z11;
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", str3 + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                cVar.a(C0573n.a.a((CameraAccessException) e), str4, z10);
                                unit = null;
                                z12 = z10;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            z10 = true;
                            str2 = string;
                            a10 = a12;
                            str3 = "Failed to execute call: Camera encountered an error: ";
                        }
                    } catch (Throwable th) {
                        th = th;
                        r10 = r12;
                        j10 = jElapsedRealtimeNanos;
                        str = string;
                        Trace.endSection();
                        jE = E.z.e(C0628f.f2335b, j10);
                        int i12 = G.g.f2336b;
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            StringBuilder sbL2 = B.l.l(str, " - ");
                            int i13 = G.B.f2310a;
                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, r10, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r12 = 1;
                    r10 = r12;
                    j10 = jElapsedRealtimeNanos;
                    str = string;
                    Trace.endSection();
                    jE = E.z.e(C0628f.f2335b, j10);
                    int i14 = G.g.f2336b;
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        StringBuilder sbL3 = B.l.l(str, " - ");
                        int i15 = G.B.f2310a;
                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, r10, null, "%.3f ms", "format(...)"), "CXCP", sbL3);
                    }
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                z10 = true;
                str2 = string;
                a10 = a12;
                str3 = "Failed to execute call: Camera encountered an error: ";
            }
            z11 = false;
            r11 = z12;
            Trace.endSection();
            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i16 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL4 = B.l.l(str2, " - ");
                int i17 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r11, null, "%.3f ms", "format(...)"), "CXCP", sbL4);
            }
            if (unit != null) {
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                }
                a11 = a10;
                if (a11 != null) {
                    g(a11);
                }
            }
            if (unit != null) {
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = 1;
            str = string;
            j10 = jElapsedRealtimeNanos;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c5 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0157  */
    /* JADX WARN: Code duplicated, block: B:57:0x017a  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:63:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0120, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0181, please report this as an issue */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean L(@NotNull List<? extends Surface> outputs, @NotNull C0.a stateCallback) throws Throwable {
        String str;
        long j10;
        int i10;
        String str2;
        boolean z10;
        Unit unit;
        long jE;
        boolean z11;
        G.y yVar = this.f12856f;
        CameraDevice cameraDevice = this.f12852b;
        String str3 = "Failed to execute call: Unexpected exception: ";
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Pair<Boolean, A1> pairD = d(stateCallback);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a10 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a10 != null) {
            e(a10);
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createCaptureSession-");
        String str4 = this.f12853c;
        sb2.append(str4);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
            try {
                try {
                    try {
                        string = string;
                        str3 = "Failed to execute call: Unexpected exception: ";
                        a10 = a10;
                        str2 = "Failed to execute call: Camera encountered an error: ";
                        try {
                            try {
                                cameraDevice.createCaptureSession(outputs, new C1378j(this, stateCallback, a10, this.f12854d, this.f12855e, yVar.a()), yVar.a());
                                unit = Unit.f31176a;
                            } catch (Exception e10) {
                                e = e10;
                                if (e instanceof CameraAccessException) {
                                    if (e instanceof IllegalArgumentException) {
                                    }
                                    G.i.f2339a.getClass();
                                    if (G.i.f2342d) {
                                        Log.w("CXCP", str3 + e.getMessage());
                                    }
                                    C0573n.f1426b.getClass();
                                    z10 = false;
                                    cVar.a(C0573n.f1435k, str4, false);
                                    unit = null;
                                    Trace.endSection();
                                    jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                    int i11 = G.g.f2336b;
                                    G.i.f2339a.getClass();
                                    if (G.i.f2340b) {
                                        StringBuilder sbL = B.l.l(string, " - ");
                                        int i12 = G.B.f2310a;
                                        z11 = true;
                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
                                    } else {
                                        z11 = true;
                                    }
                                    if (unit != null) {
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                        }
                                        if (a10 != null) {
                                            g(a10);
                                        }
                                    }
                                    return unit != null ? z11 : z10;
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", str2 + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                cVar.a(C0573n.a.a((CameraAccessException) e), str4, true);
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
                                z11 = true;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
                            } else {
                                z11 = true;
                            }
                            if (unit != null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                }
                            }
                            if (unit != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            j10 = jElapsedRealtimeNanos;
                            str = string;
                            i10 = 1;
                            Trace.endSection();
                            long jE2 = E.z.e(C0628f.f2335b, j10);
                            int i15 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL3 = B.l.l(str, " - ");
                                int i16 = G.B.f2310a;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, "%.3f ms", "format(...)"), "CXCP", sbL3);
                            }
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        str2 = "Failed to execute call: Camera encountered an error: ";
                        if (e instanceof CameraAccessException) {
                            if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", str3 + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                z10 = false;
                                cVar.a(C0573n.f1435k, str4, false);
                                unit = null;
                            } else {
                                if (!(e instanceof IllegalStateException)) {
                                    throw e;
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                }
                            }
                            Trace.endSection();
                            jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                            int i17 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL4 = B.l.l(string, " - ");
                                int i18 = G.B.f2310a;
                                z11 = true;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL4);
                            } else {
                                z11 = true;
                            }
                            if (unit != null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                }
                            }
                            if (unit != null) {
                            }
                        }
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", str2 + e.getMessage());
                        }
                        C0573n.f1426b.getClass();
                        cVar.a(C0573n.a.a((CameraAccessException) e), str4, true);
                        unit = null;
                        z10 = false;
                        Trace.endSection();
                        jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                        int i19 = G.g.f2336b;
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            StringBuilder sbL5 = B.l.l(string, " - ");
                            int i110 = G.B.f2310a;
                            z11 = true;
                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL5);
                        } else {
                            z11 = true;
                        }
                        if (unit != null) {
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                            }
                            if (a10 != null) {
                                g(a10);
                            }
                        }
                        if (unit != null) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    str2 = "Failed to execute call: Camera encountered an error: ";
                }
            } catch (Throwable th2) {
                th = th2;
                string = string;
            }
        } catch (Throwable th3) {
            th = th3;
            str = string;
            j10 = jElapsedRealtimeNanos;
            i10 = 1;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    @Nullable
    public final CaptureRequest.Builder M(int i10) {
        CaptureRequest.Builder builderCreateCaptureRequest;
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createCaptureRequest-");
        String str = this.f12853c;
        sb2.append(str);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
            try {
                builderCreateCaptureRequest = this.f12852b.createCaptureRequest(i10);
            } catch (Exception e10) {
                if (e10 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e10), str, true);
                } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, str, false);
                } else {
                    if (!(e10 instanceof IllegalStateException)) {
                        throw e10;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                builderCreateCaptureRequest = null;
            }
            Trace.endSection();
            long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i11 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL = B.l.l(string, " - ");
                int i12 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
            }
            return builderCreateCaptureRequest;
        } catch (Throwable th) {
            Trace.endSection();
            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i13 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL2 = B.l.l(string, " - ");
                int i14 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x021d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean P0(@NotNull C1361c1 inputConfig, @NotNull List outputs, @NotNull CaptureSessionState stateCallback) throws Throwable {
        String str;
        Locale locale;
        int i10;
        long jE;
        String str2;
        A1 a10;
        boolean z10;
        boolean z11;
        Unit unit;
        G.y yVar = this.f12856f;
        CameraDevice cameraDevice = this.f12852b;
        Intrinsics.checkNotNullParameter(inputConfig, "inputConfig");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Pair<Boolean, A1> pairD = d(stateCallback);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a11 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a11 != null) {
            e(a11);
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createReprocessableCaptureSessionByConfigurations-");
        String str3 = this.f12853c;
        sb2.append(str3);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        String str4 = "format(...)";
        String str5 = "%.3f ms";
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            try {
                androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
                try {
                    try {
                        InputConfiguration inputConfiguration = new InputConfiguration(inputConfig.f12834a, inputConfig.f12835b, inputConfig.f12836c);
                        List list = outputs;
                        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                arrayList.add((OutputConfiguration) ((InterfaceC1370f1) it.next()).l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class)));
                            } catch (Throwable th) {
                                th = th;
                                string = string;
                                str4 = str4;
                                str5 = str5;
                                str = " - ";
                                jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                locale = null;
                                i10 = 1;
                                Trace.endSection();
                                jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                int i11 = G.g.f2336b;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    StringBuilder sbL = B.l.l(string, str);
                                    int i12 = G.B.f2310a;
                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, i10, locale, str5, str4), "CXCP", sbL);
                                }
                                throw th;
                            }
                        }
                        i10 = 1;
                        ?? r10 = 1;
                        z10 = true;
                        str2 = string;
                        a10 = a11;
                        try {
                            try {
                                C1399u.b(cameraDevice, inputConfiguration, arrayList, new C1378j(this, stateCallback, a11, this.f12854d, this.f12855e, yVar.a()), yVar.a());
                                unit = Unit.f31176a;
                                z11 = false;
                            } catch (Exception e10) {
                                e = e10;
                                if (e instanceof CameraAccessException) {
                                    G.i.f2339a.getClass();
                                    if (G.i.f2342d) {
                                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    }
                                    C0573n.f1426b.getClass();
                                    cVar.a(C0573n.a.a((CameraAccessException) e), str3, z10);
                                } else {
                                    if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                        G.i.f2339a.getClass();
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        }
                                        C0573n.f1426b.getClass();
                                        z11 = false;
                                        cVar.a(C0573n.f1435k, str3, false);
                                    } else {
                                        if (!(e instanceof IllegalStateException)) {
                                            throw e;
                                        }
                                        G.i.f2339a.getClass();
                                        if (G.i.f2340b) {
                                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                        }
                                    }
                                    unit = null;
                                    r10 = z10;
                                }
                                z11 = false;
                                unit = null;
                                r10 = z10;
                            }
                            Trace.endSection();
                            long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                            int i13 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL2 = B.l.l(str2, " - ");
                                int i14 = G.B.f2310a;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r10, null, str5, str4), "CXCP", sbL2);
                            }
                            if (unit == null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create reprocess session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                }
                            }
                            return unit != null ? r10 : z11;
                        } catch (Throwable th2) {
                            th = th2;
                            str4 = str4;
                            str5 = str5;
                            str = " - ";
                            jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                            string = str2;
                            locale = null;
                            Trace.endSection();
                            jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                            int i15 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL3 = B.l.l(string, str);
                                int i16 = G.B.f2310a;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, i10, locale, str5, str4), "CXCP", sbL3);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str2 = string;
                        i10 = 1;
                    }
                } catch (Exception e11) {
                    e = e11;
                    str2 = string;
                    a10 = a11;
                    z10 = true;
                }
            } catch (Throwable th4) {
                th = th4;
                str = " - ";
                locale = null;
                i10 = 1;
                Trace.endSection();
                jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                int i17 = G.g.f2336b;
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    StringBuilder sbL4 = B.l.l(string, str);
                    int i18 = G.B.f2310a;
                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, i10, locale, str5, str4), "CXCP", sbL4);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            str = " - ";
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.F.a
    public final void a(int i10) {
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("setCameraAudioRestriction");
            String str = this.f12853c;
            androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
            try {
                CameraDevice cameraDevice = this.f12852b;
                int i11 = C1407y.f13108a;
                Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
                cameraDevice.setCameraAudioRestriction(i10);
                Unit unit = Unit.f31176a;
            } catch (Exception e10) {
                if (e10 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e10), str, true);
                } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, str, false);
                } else {
                    if (!(e10 instanceof IllegalStateException)) {
                        throw e10;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF12853c() {
        return this.f12853c;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fa A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:36:0x00db, B:38:0x00e6, B:40:0x00ec, B:42:0x00fa, B:45:0x0118, B:46:0x011f, B:51:0x0125, B:77:0x0195, B:79:0x0199, B:81:0x01a2, B:82:0x01ba, B:84:0x01cc, B:86:0x01d0, B:88:0x01d4, B:90:0x01d8, B:93:0x01dd, B:95:0x01e1, B:97:0x01ea, B:98:0x01f0, B:99:0x01f1, B:101:0x01fa, B:102:0x0212), top: B:128:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0234  */
    /* JADX WARN: Code duplicated, block: B:108:0x0258  */
    /* JADX WARN: Code duplicated, block: B:110:0x025c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0274  */
    /* JADX WARN: Code duplicated, block: B:113:0x027c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0280 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0282  */
    /* JADX WARN: Code duplicated, block: B:122:0x029e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0199 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:36:0x00db, B:38:0x00e6, B:40:0x00ec, B:42:0x00fa, B:45:0x0118, B:46:0x011f, B:51:0x0125, B:77:0x0195, B:79:0x0199, B:81:0x01a2, B:82:0x01ba, B:84:0x01cc, B:86:0x01d0, B:88:0x01d4, B:90:0x01d8, B:93:0x01dd, B:95:0x01e1, B:97:0x01ea, B:98:0x01f0, B:99:0x01f1, B:101:0x01fa, B:102:0x0212), top: B:128:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:36:0x00db, B:38:0x00e6, B:40:0x00ec, B:42:0x00fa, B:45:0x0118, B:46:0x011f, B:51:0x0125, B:77:0x0195, B:79:0x0199, B:81:0x01a2, B:82:0x01ba, B:84:0x01cc, B:86:0x01d0, B:88:0x01d4, B:90:0x01d8, B:93:0x01dd, B:95:0x01e1, B:97:0x01ea, B:98:0x01f0, B:99:0x01f1, B:101:0x01fa, B:102:0x0212), top: B:128:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01cc A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:36:0x00db, B:38:0x00e6, B:40:0x00ec, B:42:0x00fa, B:45:0x0118, B:46:0x011f, B:51:0x0125, B:77:0x0195, B:79:0x0199, B:81:0x01a2, B:82:0x01ba, B:84:0x01cc, B:86:0x01d0, B:88:0x01d4, B:90:0x01d8, B:93:0x01dd, B:95:0x01e1, B:97:0x01ea, B:98:0x01f0, B:99:0x01f1, B:101:0x01fa, B:102:0x0212), top: B:128:0x0058 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x01fa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x025c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x01a2, please report this as an issue */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean b0(@NotNull C1355a1 config) throws Throwable {
        long j10;
        String str;
        String str2;
        String str3;
        long jE;
        String str4;
        String str5;
        A1 a10;
        String str6;
        boolean z10;
        Unit unit;
        long jE2;
        String str7 = "%.3f ms";
        String str8 = " - ";
        CameraDevice cameraDevice = this.f12852b;
        Intrinsics.checkNotNullParameter(config, "config");
        F0.a aVar = config.f12807h;
        if (aVar == null) {
            throw new IllegalStateException("extensionStateCallback must be set to create Extension session");
        }
        Integer num = config.f12806g;
        if (num == null) {
            throw new IllegalStateException("extensionMode must be set to create Extension session");
        }
        Pair<Boolean, A1> pairD = d(aVar);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a11 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a11 != null) {
            e(a11);
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createExtensionSession-");
        String str9 = this.f12853c;
        sb2.append(str9);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(string);
                androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
                try {
                    try {
                        int iIntValue = num.intValue();
                        try {
                            List<InterfaceC1370f1> list = config.f12801b;
                            str5 = "format(...)";
                            try {
                                ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                                Iterator it = list.iterator();
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    while (true) {
                                                        str4 = str7;
                                                        if (!it.hasNext()) {
                                                            try {
                                                                break;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                str = str5;
                                                                str2 = str4;
                                                                string = string;
                                                                str3 = str8;
                                                                j10 = jElapsedRealtimeNanos;
                                                                Trace.endSection();
                                                                jE = E.z.e(C0628f.f2335b, j10);
                                                                int i10 = G.g.f2336b;
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2340b) {
                                                                    StringBuilder sbL = B.l.l(string, str3);
                                                                    int i11 = G.B.f2310a;
                                                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, str2, str), "CXCP", sbL);
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                Iterator it2 = it;
                                                                arrayList.add((OutputConfiguration) ((InterfaceC1370f1) it.next()).l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class)));
                                                                str7 = str4;
                                                                it = it2;
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                                jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                                string = string;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j10 = jElapsedRealtimeNanos;
                                                            str3 = " - ";
                                                            str = str5;
                                                            str2 = str4;
                                                            Trace.endSection();
                                                            jE = E.z.e(C0628f.f2335b, j10);
                                                            int i12 = G.g.f2336b;
                                                            G.i.f2339a.getClass();
                                                            if (G.i.f2340b) {
                                                                StringBuilder sbL2 = B.l.l(string, str3);
                                                                int i13 = G.B.f2310a;
                                                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, str2, str), "CXCP", sbL2);
                                                            }
                                                            throw th;
                                                        }
                                                        e = e10;
                                                        jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                        string = string;
                                                        a10 = a11;
                                                        str6 = str9;
                                                        if (e instanceof CameraAccessException) {
                                                            if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                                                }
                                                                C0573n.f1426b.getClass();
                                                                z10 = false;
                                                                cVar.a(C0573n.f1435k, str6, false);
                                                                unit = null;
                                                            } else {
                                                                if (!(e instanceof IllegalStateException)) {
                                                                    throw e;
                                                                }
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2340b) {
                                                                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                                                }
                                                            }
                                                            Trace.endSection();
                                                            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                            int i14 = G.g.f2336b;
                                                            G.i.f2339a.getClass();
                                                            if (G.i.f2340b) {
                                                                StringBuilder sbL3 = B.l.l(string, str8);
                                                                int i15 = G.B.f2310a;
                                                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, str4, str5), "CXCP", sbL3);
                                                            }
                                                            if (unit != null) {
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                                                                }
                                                                if (a10 != null) {
                                                                    g(a10);
                                                                }
                                                            }
                                                            if (unit != null) {
                                                                return true;
                                                            }
                                                            return z10;
                                                        }
                                                        G.i.f2339a.getClass();
                                                        if (G.i.f2342d) {
                                                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                                        }
                                                        C0573n.f1426b.getClass();
                                                        cVar.a(C0573n.a.a((CameraAccessException) e), str6, true);
                                                        unit = null;
                                                        z10 = false;
                                                        Trace.endSection();
                                                        jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                        int i16 = G.g.f2336b;
                                                        G.i.f2339a.getClass();
                                                        if (G.i.f2340b) {
                                                            StringBuilder sbL4 = B.l.l(string, str8);
                                                            int i17 = G.B.f2310a;
                                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, str4, str5), "CXCP", sbL4);
                                                        }
                                                        if (unit != null) {
                                                            if (G.i.f2342d) {
                                                                Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                                                            }
                                                            if (a10 != null) {
                                                                g(a10);
                                                            }
                                                        }
                                                        if (unit != null) {
                                                            return true;
                                                        }
                                                        return z10;
                                                    }
                                                    ExtensionSessionConfiguration extensionConfiguration = C1409z.a(iIntValue, arrayList, config.f12802c, new C1384m(this, aVar, a11, this.f12854d, this.f12855e, config.f12802c));
                                                    InterfaceC1370f1 interfaceC1370f1 = config.f12808i;
                                                    if (interfaceC1370f1 != null && Build.VERSION.SDK_INT >= 34) {
                                                        OutputConfiguration postviewOutputConfiguration = (OutputConfiguration) interfaceC1370f1.l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class));
                                                        if (postviewOutputConfiguration == null) {
                                                            throw new IllegalStateException("Failed to unwrap Postview OutputConfiguration");
                                                        }
                                                        int i18 = C.f12497a;
                                                        Intrinsics.checkNotNullParameter(extensionConfiguration, "extensionSessionConfiguration");
                                                        Intrinsics.checkNotNullParameter(postviewOutputConfiguration, "postviewOutputConfiguration");
                                                        extensionConfiguration.setPostviewOutputConfiguration(postviewOutputConfiguration);
                                                    }
                                                    Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
                                                    Intrinsics.checkNotNullParameter(extensionConfiguration, "extensionConfiguration");
                                                    cameraDevice.createExtensionSession(extensionConfiguration);
                                                    unit = Unit.f31176a;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    if (e instanceof CameraAccessException) {
                                                        if (e instanceof IllegalArgumentException) {
                                                        }
                                                        G.i.f2339a.getClass();
                                                        if (G.i.f2342d) {
                                                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                                        }
                                                        C0573n.f1426b.getClass();
                                                        z10 = false;
                                                        cVar.a(C0573n.f1435k, str6, false);
                                                        unit = null;
                                                        Trace.endSection();
                                                        jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                        int i19 = G.g.f2336b;
                                                        G.i.f2339a.getClass();
                                                        if (G.i.f2340b) {
                                                            StringBuilder sbL5 = B.l.l(string, str8);
                                                            int i110 = G.B.f2310a;
                                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, str4, str5), "CXCP", sbL5);
                                                        }
                                                        if (unit != null) {
                                                            if (G.i.f2342d) {
                                                                Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                                                            }
                                                            if (a10 != null) {
                                                                g(a10);
                                                            }
                                                        }
                                                        if (unit != null) {
                                                            return true;
                                                        }
                                                        return z10;
                                                    }
                                                    G.i.f2339a.getClass();
                                                    if (G.i.f2342d) {
                                                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                                    }
                                                    C0573n.f1426b.getClass();
                                                    cVar.a(C0573n.a.a((CameraAccessException) e), str6, true);
                                                    unit = null;
                                                }
                                                str8 = " - ";
                                                jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                a10 = a11;
                                                string = string;
                                                str6 = str9;
                                            } catch (Exception e12) {
                                                e = e12;
                                                str8 = " - ";
                                                jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                string = string;
                                                a10 = a11;
                                                str6 = str9;
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                            jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                            string = string;
                                            a10 = a11;
                                            str6 = str9;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                        string = string;
                                        str = str5;
                                        str2 = str4;
                                        string = string;
                                        str3 = str8;
                                        j10 = jElapsedRealtimeNanos;
                                        Trace.endSection();
                                        jE = E.z.e(C0628f.f2335b, j10);
                                        int i111 = G.g.f2336b;
                                        G.i.f2339a.getClass();
                                        if (G.i.f2340b) {
                                            StringBuilder sbL6 = B.l.l(string, str3);
                                            int i112 = G.B.f2310a;
                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, str2, str), "CXCP", sbL6);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                    str8 = " - ";
                                    str = str5;
                                    str2 = str4;
                                    str3 = str8;
                                    j10 = jElapsedRealtimeNanos;
                                    Trace.endSection();
                                    jE = E.z.e(C0628f.f2335b, j10);
                                    int i113 = G.g.f2336b;
                                    G.i.f2339a.getClass();
                                    if (G.i.f2340b) {
                                        StringBuilder sbL7 = B.l.l(string, str3);
                                        int i114 = G.B.f2310a;
                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, str2, str), "CXCP", sbL7);
                                    }
                                    throw th;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                str4 = str7;
                            } catch (Throwable th5) {
                                th = th5;
                                str4 = str7;
                                str8 = " - ";
                                str = str5;
                                str2 = str4;
                                str3 = str8;
                                j10 = jElapsedRealtimeNanos;
                                Trace.endSection();
                                jE = E.z.e(C0628f.f2335b, j10);
                                int i115 = G.g.f2336b;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    StringBuilder sbL8 = B.l.l(string, str3);
                                    int i116 = G.B.f2310a;
                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, str2, str), "CXCP", sbL8);
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            str5 = "format(...)";
                            str4 = "%.3f ms";
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        str5 = "format(...)";
                    }
                } catch (Exception e15) {
                    e = e15;
                    str5 = "format(...)";
                }
                z10 = false;
                Trace.endSection();
                jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                int i117 = G.g.f2336b;
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    StringBuilder sbL9 = B.l.l(string, str8);
                    int i118 = G.B.f2310a;
                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, str4, str5), "CXCP", sbL9);
                }
                if (unit != null) {
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to create extension session from " + cameraDevice + ". Finalizing previous session");
                    }
                    if (a10 != null) {
                        g(a10);
                    }
                }
                if (unit != null) {
                    return true;
                }
                return z10;
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            j10 = jElapsedRealtimeNanos;
            str = "format(...)";
            str2 = "%.3f ms";
            str3 = " - ";
        }
    }

    public final Pair<Boolean, A1> d(A1 a10) {
        if (!this.f12857g.b()) {
            return new Pair<>(Boolean.TRUE, this.f12858h.b(a10));
        }
        g(a10);
        return new Pair<>(Boolean.FALSE, null);
    }

    public final void e(A1 a10) {
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(this + "#onSessionDisconnected");
            a10.c();
            Unit unit = Unit.f31176a;
        } finally {
            Trace.endSection();
        }
    }

    public final void g(A1 a10) {
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(this + "#onSessionFinalized");
            a10.a();
            Unit unit = Unit.f31176a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02c8 A[Catch: all -> 0x0113, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x0113, blocks: (B:116:0x02bb, B:120:0x02c8, B:39:0x00e5, B:42:0x00f2, B:45:0x00fa, B:51:0x0118, B:52:0x013e, B:55:0x0148, B:57:0x014e, B:65:0x01a5, B:67:0x01b2, B:68:0x01cf, B:70:0x01d5, B:71:0x01e3, B:72:0x01ed, B:74:0x01f3, B:76:0x0205, B:78:0x0212, B:79:0x0216, B:81:0x023e, B:84:0x0248, B:85:0x024b, B:87:0x024d, B:88:0x0250, B:58:0x015e, B:60:0x0167, B:62:0x0183, B:64:0x018c), top: B:188:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0304 A[Catch: all -> 0x02f4, TryCatch #15 {all -> 0x02f4, blocks: (B:123:0x02ee, B:129:0x0304, B:131:0x030b, B:133:0x030f, B:135:0x0313, B:138:0x0318, B:140:0x031c, B:142:0x0325, B:143:0x032b, B:144:0x032c, B:146:0x0335, B:147:0x034d), top: B:189:0x02bd }] */
    /* JADX WARN: Code duplicated, block: B:131:0x030b A[Catch: all -> 0x02f4, TryCatch #15 {all -> 0x02f4, blocks: (B:123:0x02ee, B:129:0x0304, B:131:0x030b, B:133:0x030f, B:135:0x0313, B:138:0x0318, B:140:0x031c, B:142:0x0325, B:143:0x032b, B:144:0x032c, B:146:0x0335, B:147:0x034d), top: B:189:0x02bd }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0335 A[Catch: all -> 0x02f4, TryCatch #15 {all -> 0x02f4, blocks: (B:123:0x02ee, B:129:0x0304, B:131:0x030b, B:133:0x030f, B:135:0x0313, B:138:0x0318, B:140:0x031c, B:142:0x0325, B:143:0x032b, B:144:0x032c, B:146:0x0335, B:147:0x034d), top: B:189:0x02bd }] */
    /* JADX WARN: Code duplicated, block: B:151:0x036f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0392  */
    /* JADX WARN: Code duplicated, block: B:155:0x0396  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:168:0x02bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x02c8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:146:0x0335, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x0396, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean g0(@NotNull y1 config) throws Throwable {
        String str;
        String str2;
        ?? r10;
        long jE;
        String str3;
        String str4;
        boolean z10;
        Unit unit;
        int i10;
        long jE2;
        String str5;
        boolean z11;
        androidx.camera.camera2.pipe.internal.c cVar;
        String str6 = "format(...)";
        String str7 = "%.3f ms";
        String str8 = " - ";
        CameraDevice cameraDevice = this.f12852b;
        Intrinsics.checkNotNullParameter(config, "config");
        Pair<Boolean, A1> pairD = d(config.f13113e);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a10 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a10 != null) {
            e(a10);
            Unit unit2 = Unit.f31176a;
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createCaptureSession-");
        String str9 = this.f12853c;
        sb2.append(str9);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                Trace.beginSection(string);
                androidx.camera.camera2.pipe.internal.c cVar2 = this.f12854d;
                try {
                    try {
                        int i11 = config.f13109a;
                        try {
                            List<InterfaceC1370f1> list = config.f13111c;
                            str3 = "format(...)";
                            try {
                                str4 = "%.3f ms";
                                try {
                                    try {
                                        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            try {
                                                try {
                                                    cVar = cVar2;
                                                    try {
                                                        arrayList.add((OutputConfiguration) ((InterfaceC1370f1) it.next()).l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class)));
                                                        cVar2 = cVar;
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        string = string;
                                                        cVar2 = cVar;
                                                        str5 = str9;
                                                        z11 = e instanceof CameraAccessException;
                                                        try {
                                                            if (z11) {
                                                                androidx.camera.camera2.pipe.internal.c cVar3 = cVar2;
                                                                i10 = 1;
                                                                if (e instanceof IllegalArgumentException) {
                                                                }
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                                                }
                                                                C0573n.f1426b.getClass();
                                                                z10 = false;
                                                                cVar3.a(C0573n.f1435k, str5, false);
                                                                unit = null;
                                                                Trace.endSection();
                                                                jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                                int i12 = G.g.f2336b;
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2340b) {
                                                                    StringBuilder sbL = B.l.l(string, str8);
                                                                    int i13 = G.B.f2310a;
                                                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL);
                                                                }
                                                                if (unit == null) {
                                                                    if (G.i.f2342d) {
                                                                        Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                                    }
                                                                    if (a10 != null) {
                                                                        g(a10);
                                                                        Unit unit3 = Unit.f31176a;
                                                                    }
                                                                }
                                                                return unit != null ? i10 : z10;
                                                            }
                                                            try {
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                                                }
                                                                C0573n.f1426b.getClass();
                                                                i10 = 1;
                                                                cVar2.a(C0573n.a.a((CameraAccessException) e), str5, true);
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                z11 = true;
                                                                str6 = str3;
                                                                str7 = str4;
                                                                str = string;
                                                                str2 = str8;
                                                                jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                                r10 = z11;
                                                                Trace.endSection();
                                                                jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                                int i14 = G.g.f2336b;
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2340b) {
                                                                    StringBuilder sbL2 = B.l.l(str, str2);
                                                                    int i15 = G.B.f2310a;
                                                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, r10, null, str7, str6), "CXCP", sbL2);
                                                                }
                                                                throw th;
                                                            }
                                                            unit = null;
                                                            z10 = false;
                                                            Trace.endSection();
                                                            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                            int i16 = G.g.f2336b;
                                                            G.i.f2339a.getClass();
                                                            if (G.i.f2340b) {
                                                                StringBuilder sbL3 = B.l.l(string, str8);
                                                                int i17 = G.B.f2310a;
                                                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL3);
                                                            }
                                                            if (unit == null) {
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                                }
                                                                if (a10 != null) {
                                                                    g(a10);
                                                                    Unit unit4 = Unit.f31176a;
                                                                }
                                                            }
                                                            if (unit != null) {
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    cVar = cVar2;
                                                    string = string;
                                                    cVar2 = cVar;
                                                    str5 = str9;
                                                    z11 = e instanceof CameraAccessException;
                                                    if (z11) {
                                                        androidx.camera.camera2.pipe.internal.c cVar4 = cVar2;
                                                        i10 = 1;
                                                        if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                                            G.i.f2339a.getClass();
                                                            if (G.i.f2342d) {
                                                                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                                            }
                                                            C0573n.f1426b.getClass();
                                                            z10 = false;
                                                            cVar4.a(C0573n.f1435k, str5, false);
                                                            unit = null;
                                                        } else {
                                                            if (!(e instanceof IllegalStateException)) {
                                                                throw e;
                                                            }
                                                            G.i.f2339a.getClass();
                                                            if (G.i.f2340b) {
                                                                Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                                            }
                                                        }
                                                        Trace.endSection();
                                                        jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                        int i18 = G.g.f2336b;
                                                        G.i.f2339a.getClass();
                                                        if (G.i.f2340b) {
                                                            StringBuilder sbL4 = B.l.l(string, str8);
                                                            int i19 = G.B.f2310a;
                                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL4);
                                                        }
                                                        if (unit == null) {
                                                            if (G.i.f2342d) {
                                                                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                            }
                                                            if (a10 != null) {
                                                                g(a10);
                                                                Unit unit5 = Unit.f31176a;
                                                            }
                                                        }
                                                        if (unit != null) {
                                                        }
                                                    }
                                                    G.i.f2339a.getClass();
                                                    if (G.i.f2342d) {
                                                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                                    }
                                                    C0573n.f1426b.getClass();
                                                    i10 = 1;
                                                    cVar2.a(C0573n.a.a((CameraAccessException) e), str5, true);
                                                    unit = null;
                                                    z10 = false;
                                                    Trace.endSection();
                                                    jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                    int i110 = G.g.f2336b;
                                                    G.i.f2339a.getClass();
                                                    if (G.i.f2340b) {
                                                        StringBuilder sbL5 = B.l.l(string, str8);
                                                        int i111 = G.B.f2310a;
                                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL5);
                                                    }
                                                    if (unit == null) {
                                                        if (G.i.f2342d) {
                                                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                        }
                                                        if (a10 != null) {
                                                            g(a10);
                                                            Unit unit6 = Unit.f31176a;
                                                        }
                                                    }
                                                    if (unit != null) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str = string;
                                                str2 = " - ";
                                                str6 = str3;
                                                str7 = str4;
                                                r10 = 1;
                                                Trace.endSection();
                                                jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                int i112 = G.g.f2336b;
                                                G.i.f2339a.getClass();
                                                if (G.i.f2340b) {
                                                    StringBuilder sbL6 = B.l.l(str, str2);
                                                    int i113 = G.B.f2310a;
                                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, r10, null, str7, str6), "CXCP", sbL6);
                                                }
                                                throw th;
                                            }
                                        }
                                        cVar = cVar2;
                                        try {
                                            string = string;
                                            try {
                                                try {
                                                    try {
                                                        str8 = " - ";
                                                        cVar2 = cVar;
                                                        jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                        a10 = a10;
                                                        str5 = str9;
                                                        try {
                                                            SessionConfiguration sessionConfig = C1403w.a(i11, arrayList, config.f13112d, new C1378j(this, config.f13113e, a10, this.f12854d, this.f12855e, this.f12856f.a()));
                                                            List<C1361c1> list2 = config.f13110b;
                                                            if (list2 != null) {
                                                                if (Build.VERSION.SDK_INT >= 31) {
                                                                    InputConfiguration inputConfig = C1409z.b(str5, list2);
                                                                    Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                                                                    Intrinsics.checkNotNullParameter(inputConfig, "inputConfig");
                                                                    sessionConfig.setInputConfiguration(inputConfig);
                                                                } else {
                                                                    InputConfiguration inputConfig2 = new InputConfiguration(((C1361c1) CollectionsKt.Z(list2)).f12834a, ((C1361c1) CollectionsKt.Z(list2)).f12835b, ((C1361c1) CollectionsKt.Z(list2)).f12836c);
                                                                    Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                                                                    Intrinsics.checkNotNullParameter(inputConfig2, "inputConfig");
                                                                    sessionConfig.setInputConfiguration(inputConfig2);
                                                                }
                                                            }
                                                            String str10 = config.f13116h;
                                                            if (Build.VERSION.SDK_INT >= 34 && str10 != null) {
                                                                ColorSpace.Named colorSpace = C0568i.a(str10);
                                                                if (colorSpace != null) {
                                                                    int i20 = C.f12497a;
                                                                    Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfiguration");
                                                                    Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
                                                                    sessionConfig.setColorSpace(colorSpace);
                                                                } else {
                                                                    G.i.f2339a.getClass();
                                                                    if (G.i.f2342d) {
                                                                        Log.w("CXCP", "Provided session color space " + str10 + " is not supported");
                                                                    }
                                                                }
                                                            } else if (str10 != null) {
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to set session color space to " + str10 + ", at least API level 34 is required");
                                                                }
                                                            }
                                                            C0628f c0628f2 = C0628f.f2334a;
                                                            try {
                                                                Trace.beginSection("createCaptureRequest");
                                                                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(config.f13114f);
                                                                Trace.endSection();
                                                                Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "trace(...)");
                                                                Set<CaptureRequest.Key<?>> setG0 = this.f12851a.G0();
                                                                ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(setG0, 10));
                                                                Iterator it2 = setG0.iterator();
                                                                while (it2.hasNext()) {
                                                                    arrayList2.add(((CaptureRequest.Key) it2.next()).getName());
                                                                }
                                                                for (Map.Entry<?, Object> entry : config.f13115g.entrySet()) {
                                                                    Object key = entry.getKey();
                                                                    Object value = entry.getValue();
                                                                    if ((key instanceof CaptureRequest.Key) && arrayList2.contains(((CaptureRequest.Key) key).getName())) {
                                                                        androidx.camera.camera2.pipe.u.b(builderCreateCaptureRequest, key, value);
                                                                    }
                                                                }
                                                                CaptureRequest params = builderCreateCaptureRequest.build();
                                                                Intrinsics.checkNotNullExpressionValue(params, "build(...)");
                                                                Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                                                                Intrinsics.checkNotNullParameter(params, "params");
                                                                sessionConfig.setSessionParameters(params);
                                                                C0628f c0628f3 = C0628f.f2334a;
                                                                try {
                                                                    Trace.beginSection("Api28Compat.createCaptureSession");
                                                                    Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
                                                                    Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                                                                    cameraDevice.createCaptureSession(sessionConfig);
                                                                    Unit unit7 = Unit.f31176a;
                                                                    Trace.endSection();
                                                                    unit = Unit.f31176a;
                                                                    i10 = 1;
                                                                } catch (Throwable th4) {
                                                                    Trace.endSection();
                                                                    throw th4;
                                                                }
                                                            } catch (Throwable th5) {
                                                                Trace.endSection();
                                                                throw th5;
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            z11 = e instanceof CameraAccessException;
                                                            if (z11) {
                                                                androidx.camera.camera2.pipe.internal.c cVar5 = cVar2;
                                                                i10 = 1;
                                                                if (e instanceof IllegalArgumentException) {
                                                                }
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2342d) {
                                                                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                                                }
                                                                C0573n.f1426b.getClass();
                                                                z10 = false;
                                                                cVar5.a(C0573n.f1435k, str5, false);
                                                                unit = null;
                                                                Trace.endSection();
                                                                jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                                int i114 = G.g.f2336b;
                                                                G.i.f2339a.getClass();
                                                                if (G.i.f2340b) {
                                                                    StringBuilder sbL7 = B.l.l(string, str8);
                                                                    int i115 = G.B.f2310a;
                                                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL7);
                                                                }
                                                                if (unit == null) {
                                                                    if (G.i.f2342d) {
                                                                        Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                                    }
                                                                    if (a10 != null) {
                                                                        g(a10);
                                                                        Unit unit8 = Unit.f31176a;
                                                                    }
                                                                }
                                                                if (unit != null) {
                                                                }
                                                            }
                                                            G.i.f2339a.getClass();
                                                            if (G.i.f2342d) {
                                                                Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                                            }
                                                            C0573n.f1426b.getClass();
                                                            i10 = 1;
                                                            cVar2.a(C0573n.a.a((CameraAccessException) e), str5, true);
                                                            unit = null;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        str6 = str3;
                                                        str7 = str4;
                                                        str = string;
                                                        str2 = " - ";
                                                        r10 = 1;
                                                        Trace.endSection();
                                                        jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                        int i116 = G.g.f2336b;
                                                        G.i.f2339a.getClass();
                                                        if (G.i.f2340b) {
                                                            StringBuilder sbL8 = B.l.l(str, str2);
                                                            int i117 = G.B.f2310a;
                                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, r10, null, str7, str6), "CXCP", sbL8);
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    str6 = str3;
                                                    str7 = str4;
                                                    str = string;
                                                    str2 = " - ";
                                                    jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                                    r10 = 1;
                                                    Trace.endSection();
                                                    jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                    int i118 = G.g.f2336b;
                                                    G.i.f2339a.getClass();
                                                    if (G.i.f2340b) {
                                                        StringBuilder sbL9 = B.l.l(str, str2);
                                                        int i119 = G.B.f2310a;
                                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, r10, null, str7, str6), "CXCP", sbL9);
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                cVar2 = cVar;
                                                str5 = str9;
                                                z11 = e instanceof CameraAccessException;
                                                if (z11) {
                                                    androidx.camera.camera2.pipe.internal.c cVar6 = cVar2;
                                                    i10 = 1;
                                                    if (e instanceof IllegalArgumentException) {
                                                    }
                                                    G.i.f2339a.getClass();
                                                    if (G.i.f2342d) {
                                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                                    }
                                                    C0573n.f1426b.getClass();
                                                    z10 = false;
                                                    cVar6.a(C0573n.f1435k, str5, false);
                                                    unit = null;
                                                    Trace.endSection();
                                                    jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                    int i1110 = G.g.f2336b;
                                                    G.i.f2339a.getClass();
                                                    if (G.i.f2340b) {
                                                        StringBuilder sbL10 = B.l.l(string, str8);
                                                        int i1111 = G.B.f2310a;
                                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL10);
                                                    }
                                                    if (unit == null) {
                                                        if (G.i.f2342d) {
                                                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                        }
                                                        if (a10 != null) {
                                                            g(a10);
                                                            Unit unit9 = Unit.f31176a;
                                                        }
                                                    }
                                                    if (unit != null) {
                                                    }
                                                }
                                                G.i.f2339a.getClass();
                                                if (G.i.f2342d) {
                                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                                }
                                                C0573n.f1426b.getClass();
                                                i10 = 1;
                                                cVar2.a(C0573n.a.a((CameraAccessException) e), str5, true);
                                                unit = null;
                                                z10 = false;
                                                Trace.endSection();
                                                jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                                int i1112 = G.g.f2336b;
                                                G.i.f2339a.getClass();
                                                if (G.i.f2340b) {
                                                    StringBuilder sbL11 = B.l.l(string, str8);
                                                    int i1113 = G.B.f2310a;
                                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL11);
                                                }
                                                if (unit == null) {
                                                    if (G.i.f2342d) {
                                                        Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                    }
                                                    if (a10 != null) {
                                                        g(a10);
                                                        Unit unit10 = Unit.f31176a;
                                                    }
                                                }
                                                if (unit != null) {
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            string = string;
                                        }
                                    } catch (Exception e14) {
                                        e = e14;
                                        cVar2 = cVar2;
                                        jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                        string = string;
                                        str5 = str9;
                                        z11 = e instanceof CameraAccessException;
                                        if (z11) {
                                            androidx.camera.camera2.pipe.internal.c cVar7 = cVar2;
                                            i10 = 1;
                                            if (e instanceof IllegalArgumentException) {
                                            }
                                            G.i.f2339a.getClass();
                                            if (G.i.f2342d) {
                                                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                            }
                                            C0573n.f1426b.getClass();
                                            z10 = false;
                                            cVar7.a(C0573n.f1435k, str5, false);
                                            unit = null;
                                            Trace.endSection();
                                            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                            int i1114 = G.g.f2336b;
                                            G.i.f2339a.getClass();
                                            if (G.i.f2340b) {
                                                StringBuilder sbL12 = B.l.l(string, str8);
                                                int i1115 = G.B.f2310a;
                                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL12);
                                            }
                                            if (unit == null) {
                                                if (G.i.f2342d) {
                                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                                }
                                                if (a10 != null) {
                                                    g(a10);
                                                    Unit unit11 = Unit.f31176a;
                                                }
                                            }
                                            if (unit != null) {
                                            }
                                        }
                                        G.i.f2339a.getClass();
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                        }
                                        C0573n.f1426b.getClass();
                                        i10 = 1;
                                        cVar2.a(C0573n.a.a((CameraAccessException) e), str5, true);
                                        unit = null;
                                        z10 = false;
                                        Trace.endSection();
                                        jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                        int i1116 = G.g.f2336b;
                                        G.i.f2339a.getClass();
                                        if (G.i.f2340b) {
                                            StringBuilder sbL13 = B.l.l(string, str8);
                                            int i1117 = G.B.f2310a;
                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL13);
                                        }
                                        if (unit == null) {
                                            if (G.i.f2342d) {
                                                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                            }
                                            if (a10 != null) {
                                                g(a10);
                                                Unit unit12 = Unit.f31176a;
                                            }
                                        }
                                        if (unit != null) {
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    string = string;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                str4 = "%.3f ms";
                                str5 = str9;
                                z11 = e instanceof CameraAccessException;
                                if (z11) {
                                    androidx.camera.camera2.pipe.internal.c cVar8 = cVar2;
                                    i10 = 1;
                                    if (e instanceof IllegalArgumentException) {
                                    }
                                    G.i.f2339a.getClass();
                                    if (G.i.f2342d) {
                                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                    }
                                    C0573n.f1426b.getClass();
                                    z10 = false;
                                    cVar8.a(C0573n.f1435k, str5, false);
                                    unit = null;
                                    Trace.endSection();
                                    jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                    int i1118 = G.g.f2336b;
                                    G.i.f2339a.getClass();
                                    if (G.i.f2340b) {
                                        StringBuilder sbL14 = B.l.l(string, str8);
                                        int i1119 = G.B.f2310a;
                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL14);
                                    }
                                    if (unit == null) {
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                        }
                                        if (a10 != null) {
                                            g(a10);
                                            Unit unit13 = Unit.f31176a;
                                        }
                                    }
                                    if (unit != null) {
                                    }
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                i10 = 1;
                                cVar2.a(C0573n.a.a((CameraAccessException) e), str5, true);
                                unit = null;
                                z10 = false;
                                Trace.endSection();
                                jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                int i11110 = G.g.f2336b;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    StringBuilder sbL15 = B.l.l(string, str8);
                                    int i11111 = G.B.f2310a;
                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL15);
                                }
                                if (unit == null) {
                                    if (G.i.f2342d) {
                                        Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                    }
                                    if (a10 != null) {
                                        g(a10);
                                        Unit unit14 = Unit.f31176a;
                                    }
                                }
                                if (unit != null) {
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                string = string;
                                str6 = str3;
                            }
                            z10 = false;
                            Trace.endSection();
                            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                            int i11112 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL16 = B.l.l(string, str8);
                                int i11113 = G.B.f2310a;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, str4, str3), "CXCP", sbL16);
                            }
                            if (unit == null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                    Unit unit15 = Unit.f31176a;
                                }
                            }
                            if (unit != null) {
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            string = string;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        string = string;
                        str3 = "format(...)";
                        str4 = "%.3f ms";
                    }
                } catch (Exception e16) {
                    e = e16;
                    str3 = "format(...)";
                }
            } catch (Throwable th13) {
                th = th13;
            }
        } catch (Throwable th14) {
            th = th14;
            str = string;
            str2 = " - ";
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0114 A[Catch: all -> 0x00da, TryCatch #7 {all -> 0x00da, blocks: (B:26:0x00cb, B:41:0x0110, B:43:0x0114, B:45:0x011d, B:46:0x0135, B:48:0x0145, B:50:0x0149, B:52:0x014d, B:54:0x0151, B:57:0x0156, B:59:0x015a, B:61:0x0163, B:62:0x0169, B:63:0x016a, B:65:0x0173, B:66:0x018b), top: B:92:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:45:0x011d A[Catch: all -> 0x00da, TryCatch #7 {all -> 0x00da, blocks: (B:26:0x00cb, B:41:0x0110, B:43:0x0114, B:45:0x011d, B:46:0x0135, B:48:0x0145, B:50:0x0149, B:52:0x014d, B:54:0x0151, B:57:0x0156, B:59:0x015a, B:61:0x0163, B:62:0x0169, B:63:0x016a, B:65:0x0173, B:66:0x018b), top: B:92:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0145 A[Catch: all -> 0x00da, TryCatch #7 {all -> 0x00da, blocks: (B:26:0x00cb, B:41:0x0110, B:43:0x0114, B:45:0x011d, B:46:0x0135, B:48:0x0145, B:50:0x0149, B:52:0x014d, B:54:0x0151, B:57:0x0156, B:59:0x015a, B:61:0x0163, B:62:0x0169, B:63:0x016a, B:65:0x0173, B:66:0x018b), top: B:92:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0173 A[Catch: all -> 0x00da, TryCatch #7 {all -> 0x00da, blocks: (B:26:0x00cb, B:41:0x0110, B:43:0x0114, B:45:0x011d, B:46:0x0135, B:48:0x0145, B:50:0x0149, B:52:0x014d, B:54:0x0151, B:57:0x0156, B:59:0x015a, B:61:0x0163, B:62:0x0169, B:63:0x016a, B:65:0x0173, B:66:0x018b), top: B:92:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0216  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x011d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0173, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x01d2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean k(@NotNull List outputConfigurations, @NotNull CaptureSessionState stateCallback) throws Throwable {
        String str;
        int i10;
        long jE;
        String str2;
        A1 a10;
        boolean z10;
        String str3;
        boolean z11;
        Unit unit;
        ?? r10;
        long jE2;
        boolean z12;
        G.y yVar = this.f12856f;
        CameraDevice cameraDevice = this.f12852b;
        Intrinsics.checkNotNullParameter(outputConfigurations, "outputConfigurations");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Pair<Boolean, A1> pairD = d(stateCallback);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a11 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a11 != null) {
            e(a11);
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createCaptureSessionByOutputConfigurations-");
        String str4 = this.f12853c;
        sb2.append(str4);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        String str5 = "format(...)";
        try {
            Trace.beginSection(string);
            androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
            try {
                List list = outputConfigurations;
                str2 = "%.3f ms";
                try {
                    try {
                        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                Iterator it2 = it;
                                arrayList.add((OutputConfiguration) ((InterfaceC1370f1) it.next()).l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class)));
                                it = it2;
                            } catch (Throwable th) {
                                th = th;
                                str = str2;
                                i10 = 1;
                                Trace.endSection();
                                jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                int i11 = G.g.f2336b;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    StringBuilder sbL = B.l.l(string, " - ");
                                    int i12 = G.B.f2310a;
                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, i10, null, str, str5), "CXCP", sbL);
                                }
                                throw th;
                            }
                        }
                        try {
                            jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                            i10 = 1;
                            z12 = true;
                            z10 = true;
                            string = string;
                            a10 = a11;
                            str3 = str4;
                            try {
                                try {
                                    C1399u.a(cameraDevice, arrayList, new C1378j(this, stateCallback, a11, this.f12854d, this.f12855e, yVar.a()), yVar.a());
                                    unit = Unit.f31176a;
                                } catch (Exception e10) {
                                    e = e10;
                                    if (e instanceof CameraAccessException) {
                                        if (e instanceof IllegalArgumentException) {
                                        }
                                        G.i.f2339a.getClass();
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                        }
                                        C0573n.f1426b.getClass();
                                        z11 = false;
                                        cVar.a(C0573n.f1435k, str3, false);
                                        unit = null;
                                        r10 = z10;
                                        Trace.endSection();
                                        jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                        int i13 = G.g.f2336b;
                                        G.i.f2339a.getClass();
                                        if (G.i.f2340b) {
                                            StringBuilder sbL2 = B.l.l(string, " - ");
                                            int i14 = G.B.f2310a;
                                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r10, null, str2, str5), "CXCP", sbL2);
                                        }
                                        if (unit != null) {
                                            if (G.i.f2342d) {
                                                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                            }
                                            if (a10 != null) {
                                                g(a10);
                                            }
                                        }
                                        return unit != null ? r10 : z11;
                                    }
                                    G.i.f2339a.getClass();
                                    if (G.i.f2342d) {
                                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                                    }
                                    C0573n.f1426b.getClass();
                                    cVar.a(C0573n.a.a((CameraAccessException) e), str3, z10);
                                    unit = null;
                                    z12 = z10;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str5 = str5;
                                str = str2;
                                jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                                string = string;
                                Trace.endSection();
                                jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                int i15 = G.g.f2336b;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    StringBuilder sbL3 = B.l.l(string, " - ");
                                    int i16 = G.B.f2310a;
                                    p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, i10, null, str, str5), "CXCP", sbL3);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                            string = string;
                            i10 = 1;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        a10 = a11;
                        z10 = true;
                        str3 = str4;
                        if (e instanceof CameraAccessException) {
                            if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                z11 = false;
                                cVar.a(C0573n.f1435k, str3, false);
                                unit = null;
                                r10 = z10;
                            } else {
                                if (!(e instanceof IllegalStateException)) {
                                    throw e;
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                }
                            }
                            Trace.endSection();
                            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                            int i17 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL4 = B.l.l(string, " - ");
                                int i18 = G.B.f2310a;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r10, null, str2, str5), "CXCP", sbL4);
                            }
                            if (unit != null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                }
                            }
                            if (unit != null) {
                            }
                        }
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        }
                        C0573n.f1426b.getClass();
                        cVar.a(C0573n.a.a((CameraAccessException) e), str3, z10);
                        unit = null;
                        z12 = z10;
                        z11 = false;
                        r10 = z12;
                        Trace.endSection();
                        jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                        int i19 = G.g.f2336b;
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            StringBuilder sbL5 = B.l.l(string, " - ");
                            int i110 = G.B.f2310a;
                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r10, null, str2, str5), "CXCP", sbL5);
                        }
                        if (unit != null) {
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                            }
                            if (a10 != null) {
                                g(a10);
                            }
                        }
                        if (unit != null) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i10 = 1;
                    str5 = str5;
                    str = str2;
                    jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                    Trace.endSection();
                    jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                    int i111 = G.g.f2336b;
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        StringBuilder sbL6 = B.l.l(string, " - ");
                        int i112 = G.B.f2310a;
                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, i10, null, str, str5), "CXCP", sbL6);
                    }
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                str2 = "%.3f ms";
            } catch (Throwable th5) {
                th = th5;
                str2 = "%.3f ms";
            }
            z11 = false;
            r10 = z12;
            Trace.endSection();
            jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
            int i113 = G.g.f2336b;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                StringBuilder sbL7 = B.l.l(string, " - ");
                int i114 = G.B.f2310a;
                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, r10, null, str2, str5), "CXCP", sbL7);
            }
            if (unit != null) {
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                }
                if (a10 != null) {
                    g(a10);
                }
            }
            if (unit != null) {
            }
        } catch (Throwable th6) {
            th = th6;
            str = "%.3f ms";
        }
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(CameraDevice.class))) {
            return null;
        }
        T t10 = (T) this.f12852b;
        Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.AndroidCameraDevice.unwrapAs");
        return t10;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    @Nullable
    public final CaptureRequest.Builder o(@NotNull TotalCaptureResult inputResult) {
        CaptureRequest.Builder builderCreateReprocessCaptureRequest;
        Intrinsics.checkNotNullParameter(inputResult, "inputResult");
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createReprocessCaptureRequest-");
        String str = this.f12853c;
        sb2.append(str);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
            try {
                builderCreateReprocessCaptureRequest = this.f12852b.createReprocessCaptureRequest(inputResult);
            } catch (Exception e10) {
                if (e10 instanceof CameraAccessException) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.a.a((CameraAccessException) e10), str, true);
                } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                    }
                    C0573n.f1426b.getClass();
                    cVar.a(C0573n.f1435k, str, false);
                } else {
                    if (!(e10 instanceof IllegalStateException)) {
                        throw e10;
                    }
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                }
                builderCreateReprocessCaptureRequest = null;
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
            return builderCreateReprocessCaptureRequest;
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

    /* JADX WARN: Code duplicated, block: B:29:0x00c5 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:14:0x008a, B:27:0x00c1, B:29:0x00c5, B:31:0x00ce, B:32:0x00e1, B:34:0x00f2, B:36:0x00f6, B:38:0x00fa, B:40:0x00fe, B:43:0x0103, B:45:0x0107, B:47:0x0110, B:48:0x0116, B:49:0x0117, B:51:0x0120, B:52:0x0135), top: B:77:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0157  */
    /* JADX WARN: Code duplicated, block: B:57:0x017a  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:63:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0120, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0181, please report this as an issue */
    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean q0(@NotNull ArrayList outputs, @NotNull CaptureSessionState stateCallback) throws Throwable {
        String str;
        long j10;
        int i10;
        String str2;
        boolean z10;
        Unit unit;
        long jE;
        boolean z11;
        G.y yVar = this.f12856f;
        CameraDevice cameraDevice = this.f12852b;
        String str3 = "Failed to execute call: Unexpected exception: ";
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        Pair<Boolean, A1> pairD = d(stateCallback);
        boolean zBooleanValue = pairD.f31174a.booleanValue();
        A1 a10 = pairD.f31175b;
        if (!zBooleanValue) {
            return false;
        }
        if (a10 != null) {
            e(a10);
        }
        C0628f c0628f = C0628f.f2334a;
        StringBuilder sb2 = new StringBuilder("CXCP#createConstrainedHighSpeedCaptureSession-");
        String str4 = this.f12853c;
        sb2.append(str4);
        String string = sb2.toString();
        c0628f.getClass();
        C0628f.f2335b.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            androidx.camera.camera2.pipe.internal.c cVar = this.f12854d;
            try {
                try {
                    try {
                        string = string;
                        str3 = "Failed to execute call: Unexpected exception: ";
                        a10 = a10;
                        str2 = "Failed to execute call: Camera encountered an error: ";
                        try {
                            try {
                                cameraDevice.createConstrainedHighSpeedCaptureSession(outputs, new C1378j(this, stateCallback, a10, this.f12854d, this.f12855e, yVar.a()), yVar.a());
                                unit = Unit.f31176a;
                            } catch (Exception e10) {
                                e = e10;
                                if (e instanceof CameraAccessException) {
                                    if (e instanceof IllegalArgumentException) {
                                    }
                                    G.i.f2339a.getClass();
                                    if (G.i.f2342d) {
                                        Log.w("CXCP", str3 + e.getMessage());
                                    }
                                    C0573n.f1426b.getClass();
                                    z10 = false;
                                    cVar.a(C0573n.f1435k, str4, false);
                                    unit = null;
                                    Trace.endSection();
                                    jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                                    int i11 = G.g.f2336b;
                                    G.i.f2339a.getClass();
                                    if (G.i.f2340b) {
                                        StringBuilder sbL = B.l.l(string, " - ");
                                        int i12 = G.B.f2310a;
                                        z11 = true;
                                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
                                    } else {
                                        z11 = true;
                                    }
                                    if (unit != null) {
                                        if (G.i.f2342d) {
                                            Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                        }
                                        if (a10 != null) {
                                            g(a10);
                                        }
                                    }
                                    return unit != null ? z11 : z10;
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", str2 + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                cVar.a(C0573n.a.a((CameraAccessException) e), str4, true);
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
                                z11 = true;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
                            } else {
                                z11 = true;
                            }
                            if (unit != null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                }
                            }
                            if (unit != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            j10 = jElapsedRealtimeNanos;
                            str = string;
                            i10 = 1;
                            Trace.endSection();
                            long jE2 = E.z.e(C0628f.f2335b, j10);
                            int i15 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL3 = B.l.l(str, " - ");
                                int i16 = G.B.f2310a;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, i10, null, "%.3f ms", "format(...)"), "CXCP", sbL3);
                            }
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        str2 = "Failed to execute call: Camera encountered an error: ";
                        if (e instanceof CameraAccessException) {
                            if (!(e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                                G.i.f2339a.getClass();
                                if (G.i.f2342d) {
                                    Log.w("CXCP", str3 + e.getMessage());
                                }
                                C0573n.f1426b.getClass();
                                z10 = false;
                                cVar.a(C0573n.f1435k, str4, false);
                                unit = null;
                            } else {
                                if (!(e instanceof IllegalStateException)) {
                                    throw e;
                                }
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                                }
                            }
                            Trace.endSection();
                            jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                            int i17 = G.g.f2336b;
                            G.i.f2339a.getClass();
                            if (G.i.f2340b) {
                                StringBuilder sbL4 = B.l.l(string, " - ");
                                int i18 = G.B.f2310a;
                                z11 = true;
                                p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL4);
                            } else {
                                z11 = true;
                            }
                            if (unit != null) {
                                if (G.i.f2342d) {
                                    Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                                }
                                if (a10 != null) {
                                    g(a10);
                                }
                            }
                            if (unit != null) {
                            }
                        }
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", str2 + e.getMessage());
                        }
                        C0573n.f1426b.getClass();
                        cVar.a(C0573n.a.a((CameraAccessException) e), str4, true);
                        unit = null;
                        z10 = false;
                        Trace.endSection();
                        jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                        int i19 = G.g.f2336b;
                        G.i.f2339a.getClass();
                        if (G.i.f2340b) {
                            StringBuilder sbL5 = B.l.l(string, " - ");
                            int i110 = G.B.f2310a;
                            z11 = true;
                            p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL5);
                        } else {
                            z11 = true;
                        }
                        if (unit != null) {
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to create capture session from " + cameraDevice + ". Finalizing previous session");
                            }
                            if (a10 != null) {
                                g(a10);
                            }
                        }
                        if (unit != null) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    str2 = "Failed to execute call: Camera encountered an error: ";
                }
            } catch (Throwable th2) {
                th = th2;
                string = string;
            }
        } catch (Throwable th3) {
            th = th3;
            str = string;
            j10 = jElapsedRealtimeNanos;
            i10 = 1;
        }
    }

    @NotNull
    public final String toString() {
        return "AndroidCameraDevice(camera=" + ((Object) C0575p.c(this.f12853c)) + ')';
    }
}
