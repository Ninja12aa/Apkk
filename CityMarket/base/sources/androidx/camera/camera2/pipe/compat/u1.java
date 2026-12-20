package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import android.os.Build;
import android.util.Log;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0014BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/camera/camera2/pipe/compat/u1;", "Landroidx/camera/camera2/pipe/compat/t1;", "Landroidx/camera/camera2/pipe/compat/N0;", "cameraStateOpener", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroidx/camera/camera2/pipe/compat/B0;", "cameraAvailabilityMonitor", "LG/z;", "timeSource", "Landroidx/camera/camera2/pipe/compat/Y0;", "devicePolicyManager", "Landroidx/camera/camera2/pipe/compat/F;", "audioRestrictionController", "Landroidx/camera/camera2/pipe/h$b;", "cameraInteropConfig", "LG/y;", "threads", "<init>", "(Landroidx/camera/camera2/pipe/compat/N0;Landroidx/camera/camera2/pipe/internal/c;Landroidx/camera/camera2/pipe/compat/B0;LG/z;Landroidx/camera/camera2/pipe/compat/Y0;Landroidx/camera/camera2/pipe/compat/F;Landroidx/camera/camera2/pipe/h$b;LG/y;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u1 implements t1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f13065i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final N0 f13066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f13067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final B0 f13068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final G.z f13069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Y0 f13070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final F f13071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.h.b f13072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final G.y f13073h;

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/u1$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static boolean a(int i10, boolean z10) {
            int i11;
            if (z10 && 29 <= (i11 = Build.VERSION.SDK_INT) && i11 < 33) {
                C0573n.f1426b.getClass();
                if (C0573n.b(i10, C0573n.f1427c) || C0573n.b(i10, C0573n.f1428d) || C0573n.b(i10, C0573n.f1432h)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0027 A[PHI: r10
          0x0027: PHI (r10v4 long) = (r10v2 long), (r10v5 long) binds: [B:20:0x0034, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
        public static boolean b(int i10, int i11, long j10, boolean z10, boolean z11, @Nullable G.g gVar) {
            long j11;
            long j12;
            boolean zA = a(i10, z11);
            if (zA) {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "shouldRetry: Active resume mode is activated");
                }
            }
            if (zA) {
                j11 = x1.f13106b;
                if (gVar != null) {
                    j12 = gVar.f2337a;
                    if (G.g.b(j11, j12) != -1) {
                        j11 = j12;
                    }
                }
            } else {
                j11 = x1.f13105a;
                if (gVar != null) {
                    j12 = gVar.f2337a;
                    if (G.g.b(j11, j12) != -1) {
                        j11 = j12;
                    }
                }
            }
            if (G.g.b(j10, j11) > 0) {
                return false;
            }
            C0573n.f1426b.getClass();
            if (C0573n.b(i10, 0)) {
                if (i11 > 1) {
                    return false;
                }
            } else if (C0573n.b(i10, C0573n.f1427c)) {
                if (Build.VERSION.SDK_INT < 29 && i11 > 1) {
                    return false;
                }
            } else if (!C0573n.b(i10, C0573n.f1428d)) {
                if (C0573n.b(i10, C0573n.f1429e)) {
                    if (z10 && i11 > 1) {
                        return false;
                    }
                } else if (!C0573n.b(i10, C0573n.f1430f) && !C0573n.b(i10, C0573n.f1431g) && !C0573n.b(i10, C0573n.f1432h) && !C0573n.b(i10, C0573n.f1433i)) {
                    if (C0573n.b(i10, C0573n.f1434j)) {
                        if (i11 > 1) {
                            return false;
                        }
                    } else {
                        if (C0573n.b(i10, C0573n.f1436l)) {
                            return false;
                        }
                        if (!C0573n.b(i10, C0573n.f1437m)) {
                            G.i.f2339a.getClass();
                            if (!G.i.f2343e) {
                                return false;
                            }
                            Log.e("CXCP", "Unexpected CameraError: " + u1.f13065i);
                            return false;
                        }
                        if (i11 > 1) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    public u1(@NotNull N0 cameraStateOpener, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @NotNull B0 cameraAvailabilityMonitor, @NotNull G.z timeSource, @NotNull Y0 devicePolicyManager, @NotNull F audioRestrictionController, @Nullable androidx.camera.camera2.pipe.h.b bVar, @NotNull G.y threads) {
        Intrinsics.checkNotNullParameter(cameraStateOpener, "cameraStateOpener");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(cameraAvailabilityMonitor, "cameraAvailabilityMonitor");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        Intrinsics.checkNotNullParameter(devicePolicyManager, "devicePolicyManager");
        Intrinsics.checkNotNullParameter(audioRestrictionController, "audioRestrictionController");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f13066a = cameraStateOpener;
        this.f13067b = cameraErrorListener;
        this.f13068c = cameraAvailabilityMonitor;
        this.f13069d = timeSource;
        this.f13070e = devicePolicyManager;
        this.f13071f = audioRestrictionController;
        this.f13072g = bVar;
        this.f13073h = threads;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:42:0x011b  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f A[Catch: all -> 0x012e, TRY_ENTER, TryCatch #4 {all -> 0x012e, blocks: (B:44:0x011f, B:46:0x0128, B:53:0x013b, B:56:0x014b), top: B:114:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0128 A[Catch: all -> 0x012e, TRY_LEAVE, TryCatch #4 {all -> 0x012e, blocks: (B:44:0x011f, B:46:0x0128, B:53:0x013b, B:56:0x014b), top: B:114:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0137 A[Catch: all -> 0x028f, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x028f, blocks: (B:37:0x010e, B:52:0x0137, B:54:0x0147), top: B:116:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x015d A[Catch: all -> 0x017b, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0162  */
    /* JADX WARN: Code duplicated, block: B:64:0x0175 A[Catch: all -> 0x017b, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x017e A[Catch: all -> 0x017b, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0209 A[Catch: all -> 0x017b, TRY_ENTER, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x020f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0213 A[Catch: all -> 0x017b, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0224 A[Catch: all -> 0x017b, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x022f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:89:0x0251 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0252  */
    /* JADX WARN: Code duplicated, block: B:93:0x0263 A[Catch: all -> 0x017b, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x026c A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #3 {all -> 0x017b, blocks: (B:91:0x025b, B:93:0x0263, B:95:0x026c, B:58:0x0153, B:60:0x015d, B:62:0x0164, B:64:0x0175, B:71:0x0185, B:73:0x018e, B:76:0x0209, B:87:0x0234, B:80:0x0213, B:83:0x0224, B:69:0x017e), top: B:112:0x025b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0252 -> B:112:0x025b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.camera.camera2.pipe.compat.t1
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull androidx.camera.camera2.pipe.compat.InterfaceC1391p0 r32, @org.jetbrains.annotations.NotNull p174kotlin.jvm.functions.Function1 r33, @org.jetbrains.annotations.NotNull p077ed.c r34) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.u1.a(java.lang.String, androidx.camera.camera2.pipe.compat.p0, kotlin.jvm.functions.Function1, ed.c):java.lang.Object");
    }

    @Override // androidx.camera.camera2.pipe.compat.t1
    @NotNull
    public final J b(@NotNull String cameraId, @NotNull C1393q0 camera2DeviceCloser) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(camera2DeviceCloser, "camera2DeviceCloser");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + "#openAndAwaitCameraWithRetry(" + ((Object) C0575p.c(cameraId)) + ')');
        }
        return (J) C3279g.g(this.f13073h.f2393d, new v1(this, cameraId, camera2DeviceCloser, null));
    }

    @Override // androidx.camera.camera2.pipe.compat.t1
    public final void c() {
        this.f13066a.f12628h.W(Unit.f31176a);
    }
}
