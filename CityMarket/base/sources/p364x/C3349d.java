package p364x;

import E.C0575p;
import E.InterfaceC0572m;
import I.a;
import O.D;
import O.F;
import O.U;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.pipe.g;
import androidx.camera.camera2.pipe.h;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.f0;
import androidx.camera.core.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: renamed from: x.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCoordinatorAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx/d;", "LI/a;", "LO/U;", "Landroidx/camera/camera2/pipe/h;", "cameraPipe", "LE/m;", "cameraDevices", "<init>", "(Landroidx/camera/camera2/pipe/h;LE/m;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3349d implements a, U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public h f37184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC0572m f37185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f37186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public D f37187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public EmptyList f37188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f37189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37191h;

    public C3349d(@Nullable h hVar, @NotNull InterfaceC0572m cameraDevices) {
        Intrinsics.checkNotNullParameter(cameraDevices, "cameraDevices");
        this.f37184a = hVar;
        this.f37185b = cameraDevices;
        this.f37186c = new Object();
        EmptySet emptySet = EmptySet.f31178a;
        I.f();
        this.f37188e = EmptyList.f31207a;
        this.f37189f = new ArrayList();
    }

    @Override // I.a
    public final int a() {
        int i10;
        synchronized (this.f37186c) {
            i10 = this.f37190g;
        }
        return i10;
    }

    @Override // O.U
    public final void c(@NotNull List<String> cameraIds) throws F {
        Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Set<Set<C0575p>> setD = this.f37185b.d(null);
            if (setD == null) {
                setD = EmptySet.f31178a;
            }
            for (Set<C0575p> set : setD) {
                ArrayList arrayList = new ArrayList(q.m(set, 10));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0575p) it.next()).f1442a);
                }
                Set setL0 = CollectionsKt.l0(arrayList);
                if (cameraIds.containsAll(setL0)) {
                    List listI0 = CollectionsKt.i0(set);
                    if (listI0.size() >= 2) {
                        String str = ((C0575p) listI0.get(0)).f1442a;
                        String str2 = ((C0575p) listI0.get(1)).f1442a;
                        try {
                            if (C.a.a(str, this.f37185b) && C.a.a(str2, this.f37185b)) {
                                linkedHashSet.add(set);
                                if (!linkedHashMap.containsKey(str)) {
                                    linkedHashMap.put(str, new ArrayList());
                                }
                                Object obj = linkedHashMap.get(str);
                                Intrinsics.c(obj);
                                ((List) obj).add(str2);
                                if (!linkedHashMap.containsKey(str2)) {
                                    linkedHashMap.put(str2, new ArrayList());
                                }
                                Object obj2 = linkedHashMap.get(str2);
                                Intrinsics.c(obj2);
                                ((List) obj2).add(str);
                            }
                        } catch (f0 e10) {
                            String str3 = C1306c.f12063a;
                            if (h0.e(5, "CXCP")) {
                                Log.w(C1306c.f12063a, "Skipping incompatible concurrent pair: " + set + " due to " + e10.getMessage());
                            }
                        }
                    }
                } else {
                    String str4 = C1306c.f12063a;
                    if (h0.e(5, "CXCP")) {
                        Log.w(C1306c.f12063a, "Failed to retrieve concurrent camera: " + setL0 + " from " + cameraIds);
                    }
                }
            }
            synchronized (this.f37186c) {
                Unit unit = Unit.f31176a;
            }
        } catch (Exception e11) {
            throw new F("Failed to retrieve concurrent camera id info for camera-pipe.", e11);
        }
    }

    @Override // I.a
    public final void e(@NotNull InterfaceC1433u cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraInfo");
        synchronized (this.f37186c) {
            try {
                if (this.f37191h) {
                    ArrayList arrayList = this.f37189f;
                    i.f37214k.getClass();
                    Intrinsics.checkNotNullParameter(cameraId, "$this$cameraId");
                    g gVar = (g) i.a.a(cameraId, J.f31221a.b(g.class));
                    String strC = gVar != null ? gVar.getF12756a() : null;
                    C0575p c0575pA = strC != null ? C0575p.a(strC) : null;
                    if (c0575pA == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList.remove(c0575pA.f1442a);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // I.a
    public final void f(@NotNull InterfaceC1433u cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraInfo");
        synchronized (this.f37186c) {
            try {
                if (this.f37191h) {
                    ArrayList arrayList = this.f37189f;
                    i.f37214k.getClass();
                    Intrinsics.checkNotNullParameter(cameraId, "$this$cameraId");
                    g gVar = (g) i.a.a(cameraId, J.f31221a.b(g.class));
                    String strC = gVar != null ? gVar.getF12756a() : null;
                    C0575p c0575pA = strC != null ? C0575p.a(strC) : null;
                    if (c0575pA == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList.add(c0575pA.f1442a);
                    synchronized (this.f37186c) {
                        this.f37188e.getClass();
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v0, types: [x.d] */
    public final void g(@NotNull D repository) throws F {
        ?? arrayList;
        Intrinsics.checkNotNullParameter(repository, "repository");
        synchronized (this.f37186c) {
            this.f37187d = repository;
            Unit unit = Unit.f31176a;
        }
        List<C0575p> listB = this.f37185b.b(null);
        if (listB != null) {
            List<C0575p> list = listB;
            arrayList = new ArrayList(q.m(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0575p) it.next()).f1442a);
            }
        } else {
            arrayList = EmptyList.f31207a;
        }
        c(arrayList);
    }
}
