package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SynchronizedLazyImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.InterfaceC3301r0;
import p363we.C3322b;
import p363we.C3327g;
import p363we.InterfaceC3325e;
import p395ye.C3391d;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BY\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/camera/camera2/pipe/compat/o0;", "", "LYc/a;", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "LG/y;", "threads", "Landroid/content/Context;", "context", "Landroid/content/pm/PackageManager;", "packageManager", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Lb0/e;", "cameraDeviceSetupCompatFactoryProvider", "Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;", "cameraPipeLifetime", "Lte/r0;", "cameraPipeJob", "<init>", "(LYc/a;LG/y;Landroid/content/Context;Landroid/content/pm/PackageManager;Landroidx/camera/camera2/pipe/internal/c;LYc/a;Landroidx/camera/camera2/pipe/internal/CameraPipeLifetime;Lte/r0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1389o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<CameraManager> f13014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G.y f13015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f13016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Yc.a<p016b0.e> f13017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C3391d f13018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f13019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public ArrayList f13020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13022i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f13023j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p363we.G f13024k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f13025l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    public C1389o0(@NotNull Yc.a<CameraManager> cameraManager, @NotNull G.y threads, @NotNull Context context, @NotNull PackageManager packageManager, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @NotNull Yc.a<p016b0.e> cameraDeviceSetupCompatFactoryProvider, @NotNull CameraPipeLifetime cameraPipeLifetime, @NotNull InterfaceC3301r0 cameraPipeJob) {
        p363we.O o10;
        p379xe.g gVar;
        InterfaceC3325e interfaceC3325eG;
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(cameraDeviceSetupCompatFactoryProvider, "cameraDeviceSetupCompatFactoryProvider");
        Intrinsics.checkNotNullParameter(cameraPipeLifetime, "cameraPipeLifetime");
        Intrinsics.checkNotNullParameter(cameraPipeJob, "cameraPipeJob");
        this.f13014a = cameraManager;
        this.f13015b = threads;
        this.f13016c = cameraErrorListener;
        this.f13017d = cameraDeviceSetupCompatFactoryProvider;
        C3391d c3391dA = p316te.H.a(CoroutineContext.Element.a.c(threads.f2397h, new p316te.N0(cameraPipeJob)).k(new p316te.F("Camera2DeviceCache")));
        this.f13018e = c3391dA;
        this.f13019f = new Object();
        this.f13021h = new LinkedHashMap();
        this.f13022i = new LinkedHashMap();
        int iHasSystemFeature = packageManager.hasSystemFeature("android.hardware.camera");
        int i10 = packageManager.hasSystemFeature("android.hardware.camera.front") ? iHasSystemFeature + 1 : iHasSystemFeature;
        this.f13023j = i10;
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Camera2DeviceCache: Expected minimum camera count = " + i10);
        }
        cameraPipeLifetime.a(CameraPipeLifetime.ShutdownType.SCOPE, new C6.h(this, 12));
        InterfaceC3325e interfaceC3325eC = C3327g.c(new C3322b(new C1379j0(this, null), null, 0, null, 14, null));
        p363we.P.f36976a.getClass();
        p363we.T t10 = new p363we.T(0L, Long.MAX_VALUE);
        p348ve.h.f36760j3.getClass();
        int i11 = ve.h.a.f36762b;
        int i12 = (1 >= i11 ? 1 : i11) - 1;
        if (!(interfaceC3325eC instanceof p379xe.g) || (interfaceC3325eG = (gVar = (p379xe.g) interfaceC3325eC).g()) == null) {
            o10 = new p363we.O(interfaceC3325eC, i12, BufferOverflow.SUSPEND, EmptyCoroutineContext.f31215a);
        } else {
            BufferOverflow bufferOverflow = gVar.f37540c;
            int i13 = gVar.f37539b;
            if (i13 != -3 && i13 != -2 && i13 != 0) {
                i12 = i13;
            } else if (bufferOverflow != BufferOverflow.SUSPEND || i13 == 0) {
                i12 = 0;
            }
            o10 = new p363we.O(interfaceC3325eG, i12, bufferOverflow, gVar.f37538a);
        }
        p363we.K kA = p363we.M.a(1, o10.f36973b, o10.f36974c);
        p395ye.C c10 = p363we.M.f36969a;
        CoroutineStart coroutineStart = t10.equals(we.P.a.f36978b) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED;
        p363we.C c11 = new p363we.C(t10, o10.f36972a, kA, c10, null);
        CoroutineContext coroutineContextB = p316te.B.b(c3391dA, o10.f36975d);
        InterfaceC3301r0 b10 = coroutineStart.isLazy() ? new p316te.B0(coroutineContextB, c11) : new p316te.L0(coroutineContextB, true);
        coroutineStart.invoke(c11, b10, b10);
        this.f13024k = new p363we.G(kA, b10);
        this.f13025l = kotlin.m.b(new Ie.V(this, 8));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0035, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x007e, please report this as an issue */
    public static final void a(C1389o0 c1389o0, p348ve.w wVar, String str, boolean z10) {
        ArrayList arrayList;
        synchronized (c1389o0.f13019f) {
            arrayList = c1389o0.f13020g;
        }
        ArrayList arrayListD = null;
        if (z10) {
            if (arrayList == null || arrayList.isEmpty()) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "New camera " + str + " detected");
                }
                arrayListD = c1389o0.d();
            } else {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        G.i.f2339a.getClass();
                        if (G.i.f2341c) {
                            Log.i("CXCP", "New camera " + str + " detected");
                        }
                        arrayListD = c1389o0.d();
                    } else if (Intrinsics.a(((C0575p) it.next()).f1442a, str)) {
                    }
                }
            }
        } else {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            if (arrayList == null) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "Unavailable camera " + str + " detected");
                }
                arrayListD = c1389o0.d();
            } else if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.a(((C0575p) it2.next()).f1442a, str)) {
                            G.i.f2339a.getClass();
                            if (G.i.f2341c) {
                                Log.i("CXCP", "Unavailable camera " + str + " detected");
                            }
                            arrayListD = c1389o0.d();
                        }
                    }
                }
            }
        }
        if (arrayListD != null && (arrayListD.size() >= c1389o0.f13023j || arrayList == null)) {
            arrayList = arrayListD;
        }
        if (arrayList != null) {
            e(wVar, arrayList);
        }
    }

    public static void e(p348ve.w wVar, ArrayList arrayList) {
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Emitting camera ID list: " + arrayList);
        }
        Object objA = p348ve.n.a(wVar, arrayList);
        if (objA instanceof ve.l.c) {
            p348ve.l.b(objA);
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to send camera ID list: " + arrayList + '!');
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull String str, @NotNull p077ed.c cVar) {
        C1381k0 c1381k0;
        p316te.M m10;
        if (cVar instanceof C1381k0) {
            c1381k0 = (C1381k0) cVar;
            int i10 = c1381k0.f12965e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1381k0.f12965e = i10 - Integer.MIN_VALUE;
            } else {
                c1381k0 = new C1381k0(this, cVar);
            }
        } else {
            c1381k0 = new C1381k0(this, cVar);
        }
        Object objE = c1381k0.f12963c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1381k0.f12965e;
        if (i11 == 0) {
            kotlin.q.b(objE);
            if (Build.VERSION.SDK_INT < 35) {
                return null;
            }
            synchronized (this.f13019f) {
                try {
                    LinkedHashMap linkedHashMap = this.f13021h;
                    C0575p c0575pA = C0575p.a(str);
                    Object objD = linkedHashMap.get(c0575pA);
                    if (objD == null) {
                        objD = C3279g.d(this.f13018e, this.f13015b.f2395f, null, new C1383l0(str, this, null), 2);
                        linkedHashMap.put(c0575pA, objD);
                    }
                    m10 = (p316te.M) objD;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c1381k0.f12961a = str;
            c1381k0.f12962b = m10;
            c1381k0.f12965e = 1;
            objE = m10.E(c1381k0);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p316te.M m11 = c1381k0.f12962b;
            String str2 = c1381k0.f12961a;
            kotlin.q.b(objE);
            m10 = m11;
            str = str2;
        }
        p016b0.d dVar = (p016b0.d) objE;
        if (dVar == null) {
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Removing null CameraDeviceSetupCompat from cache for " + ((Object) C0575p.c(str)));
            }
            synchronized (this.f13019f) {
                this.f13021h.remove(C0575p.a(str), m10);
            }
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull String str, @NotNull p077ed.c cVar) {
        C1385m0 c1385m0;
        p316te.M m10;
        if (cVar instanceof C1385m0) {
            c1385m0 = (C1385m0) cVar;
            int i10 = c1385m0.f12993e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1385m0.f12993e = i10 - Integer.MIN_VALUE;
            } else {
                c1385m0 = new C1385m0(this, cVar);
            }
        } else {
            c1385m0 = new C1385m0(this, cVar);
        }
        Object objE = c1385m0.f12991c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1385m0.f12993e;
        if (i11 == 0) {
            kotlin.q.b(objE);
            synchronized (this.f13019f) {
                try {
                    LinkedHashMap linkedHashMap = this.f13022i;
                    C0575p c0575pA = C0575p.a(str);
                    Object objD = linkedHashMap.get(c0575pA);
                    if (objD == null) {
                        objD = C3279g.d(this.f13018e, this.f13015b.f2395f, null, new C1387n0(str, this, null), 2);
                        linkedHashMap.put(c0575pA, objD);
                    }
                    m10 = (p316te.M) objD;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c1385m0.f12989a = str;
            c1385m0.f12990b = m10;
            c1385m0.f12993e = 1;
            objE = m10.E(c1385m0);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p316te.M m11 = c1385m0.f12990b;
            String str2 = c1385m0.f12989a;
            kotlin.q.b(objE);
            m10 = m11;
            str = str2;
        }
        InterfaceC1400u0 interfaceC1400u0 = (InterfaceC1400u0) objE;
        if (interfaceC1400u0 == null) {
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Removing null camera2DeviceSetupWrapper from cache for " + ((Object) C0575p.c(str)));
            }
            synchronized (this.f13019f) {
                this.f13022i.remove(C0575p.a(str), m10);
            }
        }
        return interfaceC1400u0;
    }

    public final ArrayList d() {
        try {
            String[] cameraIdList = this.f13014a.get().getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            ArrayList arrayList = new ArrayList();
            for (String str : cameraIdList) {
                Intrinsics.c(str);
                C0575p.b(str);
                arrayList.add(C0575p.a(str));
            }
            if (arrayList.size() >= this.f13023j) {
                synchronized (this.f13019f) {
                    this.f13020g = arrayList;
                    Unit unit = Unit.f31176a;
                }
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "Loaded CameraIdList " + arrayList);
                }
            } else {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to query camera ID list: Invalid list returned: " + arrayList + '.');
                }
            }
            return arrayList;
        } catch (CameraAccessException e10) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!", e10);
            }
            return null;
        } catch (ArrayIndexOutOfBoundsException e11) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!Unexpected ArrayIndexOutOfBoundsException thrown by framework.", e11);
            }
            return null;
        } catch (NullPointerException e12) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to query CameraManager#getCameraIdList!Null was returned by framework.", e12);
            }
            return null;
        }
    }
}
