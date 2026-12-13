package io.flutter.plugin.platform;

import O6.C0200a;
import R2.C;
import android.app.Activity;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o implements i {

    /* renamed from: a, reason: collision with root package name */
    public m f12806a;

    /* renamed from: b, reason: collision with root package name */
    public C0200a f12807b;

    /* renamed from: c, reason: collision with root package name */
    public Activity f12808c;

    /* renamed from: d, reason: collision with root package name */
    public O6.v f12809d;

    /* renamed from: f, reason: collision with root package name */
    public io.flutter.plugin.editing.i f12811f;

    /* renamed from: t, reason: collision with root package name */
    public C f12812t;

    /* renamed from: x, reason: collision with root package name */
    public final A0.l f12816x;

    /* renamed from: e, reason: collision with root package name */
    public FlutterJNI f12810e = null;

    /* renamed from: A, reason: collision with root package name */
    public Surface f12803A = null;

    /* renamed from: B, reason: collision with root package name */
    public SurfaceControl f12804B = null;

    /* renamed from: C, reason: collision with root package name */
    public final m f12805C = new m(this, 3);

    /* renamed from: u, reason: collision with root package name */
    public final C0833a f12813u = new C0833a();

    /* renamed from: v, reason: collision with root package name */
    public final SparseArray f12814v = new SparseArray();

    /* renamed from: w, reason: collision with root package name */
    public final SparseArray f12815w = new SparseArray();

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f12817y = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f12818z = new ArrayList();

    public o() {
        if (A0.l.f48d == null) {
            A0.l.f48d = new A0.l(27);
        }
        this.f12816x = A0.l.f48d;
    }

    public final boolean a(int i9) {
        f fVar = (f) this.f12814v.get(i9);
        if (fVar == null) {
            return false;
        }
        SparseArray sparseArray = this.f12815w;
        if (sparseArray.get(i9) != null) {
            return true;
        }
        View view = fVar.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        Activity activity = this.f12808c;
        U6.b bVar = new U6.b(activity, activity.getResources().getDisplayMetrics().density, this.f12807b);
        bVar.setOnDescendantFocusChangeListener(new j(this, i9, 1));
        sparseArray.put(i9, bVar);
        view.setImportantForAccessibility(4);
        bVar.addView(view);
        this.f12809d.addView(bVar);
        return true;
    }

    @Override // io.flutter.plugin.platform.i
    public final void d(io.flutter.view.h hVar) {
        this.f12813u.f12773a = hVar;
    }

    @Override // io.flutter.plugin.platform.i
    public final boolean h(int i9) {
        return false;
    }

    @Override // io.flutter.plugin.platform.i
    public final View k(int i9) {
        f fVar = (f) this.f12814v.get(i9);
        if (fVar == null) {
            return null;
        }
        return fVar.getView();
    }

    @Override // io.flutter.plugin.platform.i
    public final void o() {
        this.f12813u.f12773a = null;
    }
}
