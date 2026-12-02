package io.flutter.plugin.platform;

import V4.AbstractActivityC0630d;
import V4.C0627a;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.FlutterOverlaySurface;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.plugins.googlemaps.C1081j;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t implements m {

    /* renamed from: H, reason: collision with root package name */
    public q f7946H;

    /* renamed from: L, reason: collision with root package name */
    public C0627a f7947L;

    /* renamed from: M, reason: collision with root package name */
    public AbstractActivityC0630d f7948M;

    /* renamed from: Q, reason: collision with root package name */
    public V4.u f7949Q;

    /* renamed from: Y, reason: collision with root package name */
    public io.flutter.plugin.editing.l f7951Y;

    /* renamed from: Z, reason: collision with root package name */
    public V0.a f7952Z;

    /* renamed from: d0, reason: collision with root package name */
    public final V0.a f7956d0;

    /* renamed from: X, reason: collision with root package name */
    public FlutterJNI f7950X = null;

    /* renamed from: g0, reason: collision with root package name */
    public Surface f7959g0 = null;
    public SurfaceControl h0 = null;

    /* renamed from: i0, reason: collision with root package name */
    public final HashSet f7960i0 = new HashSet();

    /* renamed from: j0, reason: collision with root package name */
    public final q f7961j0 = new q(3, this);

    /* renamed from: a0, reason: collision with root package name */
    public final C1055a f7953a0 = new Object();

    /* renamed from: b0, reason: collision with root package name */
    public final SparseArray f7954b0 = new SparseArray();

    /* renamed from: c0, reason: collision with root package name */
    public final SparseArray f7955c0 = new SparseArray();

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f7957e0 = new ArrayList();

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f7958f0 = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v3, types: [io.flutter.plugin.platform.a, java.lang.Object] */
    public t() {
        if (V0.a.f4555Q == null) {
            V0.a.f4555Q = new V0.a(2);
        }
        this.f7956d0 = V0.a.f4555Q;
    }

    public final void a() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f7957e0;
            if (i6 < arrayList.size()) {
                transaction = transaction.merge(f3.p.h(arrayList.get(i6)));
                i6++;
            } else {
                transaction.apply();
                arrayList.clear();
                return;
            }
        }
    }

    public final FlutterOverlaySurface b() {
        if (this.f7959g0 == null) {
            SurfaceControl.Builder builder = new SurfaceControl.Builder();
            builder.setBufferSize(this.f7949Q.getWidth(), this.f7949Q.getHeight());
            builder.setFormat(1);
            builder.setName("Flutter Overlay Surface");
            builder.setOpaque(false);
            builder.setHidden(false);
            SurfaceControl build = builder.build();
            SurfaceControl.Transaction buildReparentTransaction = this.f7949Q.getRootSurfaceControl().buildReparentTransaction(build);
            buildReparentTransaction.setLayer(build, 1000);
            buildReparentTransaction.apply();
            this.f7959g0 = new Surface(build);
            this.h0 = build;
        }
        return new FlutterOverlaySurface(0, this.f7959g0);
    }

    @Override // io.flutter.plugin.platform.m
    public final void c(io.flutter.view.k kVar) {
        this.f7953a0.f7902a = kVar;
    }

    public final void d() {
        if (this.h0 == null) {
            return;
        }
        SurfaceControl.Transaction a6 = r.a();
        this.f7957e0.add(a6);
        a6.setVisibility(this.h0, false);
    }

    public final boolean e(int i6) {
        j jVar = (j) this.f7954b0.get(i6);
        if (jVar == null) {
            return false;
        }
        SparseArray sparseArray = this.f7955c0;
        if (sparseArray.get(i6) != null) {
            return true;
        }
        U2.f fVar = ((C1081j) jVar).f8175X;
        if (fVar != null) {
            if (fVar.getParent() == null) {
                AbstractActivityC0630d abstractActivityC0630d = this.f7948M;
                b5.b bVar = new b5.b(abstractActivityC0630d, abstractActivityC0630d.getResources().getDisplayMetrics().density, this.f7947L);
                bVar.setOnDescendantFocusChangeListener(new n(this, i6, 1));
                sparseArray.put(i6, bVar);
                fVar.setImportantForAccessibility(4);
                bVar.addView(fVar);
                this.f7949Q.addView(bVar);
                return true;
            }
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
    }

    public final void f(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        if (e(i6)) {
            b5.b bVar = (b5.b) this.f7955c0.get(i6);
            bVar.f6265H = flutterMutatorsStack;
            bVar.f6267M = i7;
            bVar.f6268Q = i8;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i9, i10, 51);
            layoutParams.leftMargin = i7;
            layoutParams.topMargin = i8;
            bVar.setLayoutParams(layoutParams);
            bVar.setWillNotDraw(false);
            bVar.setVisibility(0);
            bVar.bringToFront();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i11, i12, 51);
            U2.f fVar = ((C1081j) ((j) this.f7954b0.get(i6))).f8175X;
            if (fVar != null) {
                fVar.setLayoutParams(layoutParams2);
                fVar.bringToFront();
            }
        }
    }

    public final void g() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f7958f0;
            if (i6 < arrayList.size()) {
                transaction = transaction.merge(f3.p.h(arrayList.get(i6)));
                i6++;
            } else {
                arrayList.clear();
                this.f7949Q.invalidate();
                this.f7949Q.getRootSurfaceControl().applyTransactionOnDraw(transaction);
                return;
            }
        }
    }

    public final void h() {
        if (this.h0 == null) {
            return;
        }
        SurfaceControl.Transaction a6 = r.a();
        this.f7957e0.add(a6);
        a6.setVisibility(this.h0, true);
    }

    @Override // io.flutter.plugin.platform.m
    public final boolean l(int i6) {
        return false;
    }

    @Override // io.flutter.plugin.platform.m
    public final U2.f s(int i6) {
        j jVar = (j) this.f7954b0.get(i6);
        if (jVar == null) {
            return null;
        }
        return ((C1081j) jVar).f8175X;
    }

    @Override // io.flutter.plugin.platform.m
    public final void y() {
        this.f7953a0.f7902a = null;
    }
}
