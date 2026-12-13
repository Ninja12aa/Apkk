package io.flutter.plugin.platform;

import O6.C0200a;
import O6.C0212m;
import O6.J;
import R2.C;
import android.app.Activity;
import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import s7.C1244b;

/* loaded from: classes.dex */
public final class p implements i {

    /* renamed from: K, reason: collision with root package name */
    public static final Class[] f12819K = {SurfaceView.class};

    /* renamed from: H, reason: collision with root package name */
    public final A0.l f12827H;

    /* renamed from: b, reason: collision with root package name */
    public C0200a f12831b;

    /* renamed from: c, reason: collision with root package name */
    public Activity f12832c;

    /* renamed from: d, reason: collision with root package name */
    public O6.v f12833d;

    /* renamed from: f, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f12835f;

    /* renamed from: t, reason: collision with root package name */
    public io.flutter.plugin.editing.i f12836t;

    /* renamed from: u, reason: collision with root package name */
    public C f12837u;

    /* renamed from: e, reason: collision with root package name */
    public FlutterJNI f12834e = null;

    /* renamed from: C, reason: collision with root package name */
    public int f12822C = 0;

    /* renamed from: D, reason: collision with root package name */
    public boolean f12823D = false;

    /* renamed from: E, reason: collision with root package name */
    public boolean f12824E = true;

    /* renamed from: I, reason: collision with root package name */
    public boolean f12828I = false;

    /* renamed from: J, reason: collision with root package name */
    public final m f12829J = new m(this, 0);

    /* renamed from: a, reason: collision with root package name */
    public final m f12830a = new m(2);

    /* renamed from: w, reason: collision with root package name */
    public final HashMap f12839w = new HashMap();

    /* renamed from: v, reason: collision with root package name */
    public final C0833a f12838v = new C0833a();

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f12840x = new HashMap();

    /* renamed from: A, reason: collision with root package name */
    public final SparseArray f12820A = new SparseArray();

    /* renamed from: F, reason: collision with root package name */
    public final HashSet f12825F = new HashSet();

    /* renamed from: G, reason: collision with root package name */
    public final HashSet f12826G = new HashSet();

    /* renamed from: B, reason: collision with root package name */
    public final SparseArray f12821B = new SparseArray();

    /* renamed from: y, reason: collision with root package name */
    public final SparseArray f12841y = new SparseArray();

    /* renamed from: z, reason: collision with root package name */
    public final SparseArray f12842z = new SparseArray();

    public p() {
        if (A0.l.f48d == null) {
            A0.l.f48d = new A0.l(27);
        }
        this.f12827H = A0.l.f48d;
    }

    public static void a(p pVar, Y6.c cVar) {
        pVar.getClass();
        int i9 = cVar.f8046g;
        if (i9 != 0 && i9 != 1) {
            throw new IllegalStateException(B2.v.m(U4.e.k("Trying to create a view with unknown direction value: ", i9, "(view id: "), cVar.f8040a, ")"));
        }
    }

    public static void e(int i9) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < i9) {
            throw new IllegalStateException(U4.e.f("Trying to use platform views with API ", i10, i9, ", required API level is: "));
        }
    }

    public static g j(io.flutter.embedding.engine.renderer.j jVar) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 29) {
            return i9 >= 29 ? new c(jVar.c()) : new w(jVar.e());
        }
        TextureRegistry$SurfaceProducer d4 = jVar.d(i9 <= 34 ? 2 : 1);
        m mVar = new m(4);
        mVar.f12802b = d4;
        return mVar;
    }

    public final f b(Y6.c cVar, boolean z8) {
        HashMap hashMap = (HashMap) this.f12830a.f12802b;
        String str = cVar.f8041b;
        C1244b c1244b = (C1244b) hashMap.get(str);
        if (c1244b == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = cVar.f8048i;
        f a2 = c1244b.a(z8 ? new MutableContextWrapper(this.f12832c) : this.f12832c, byteBuffer != null ? c1244b.f16047a.b(byteBuffer) : null);
        View view = a2.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(cVar.f8046g);
        this.f12841y.put(cVar.f8040a, a2);
        return a2;
    }

    public final void c() {
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f12820A;
            if (i9 >= sparseArray.size()) {
                return;
            }
            d dVar = (d) sparseArray.valueAt(i9);
            dVar.a();
            dVar.f5118a.close();
            i9++;
        }
    }

    @Override // io.flutter.plugin.platform.i
    public final void d(io.flutter.view.h hVar) {
        this.f12838v.f12773a = hVar;
    }

    public final void f(boolean z8) {
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f12820A;
            if (i9 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i9);
            d dVar = (d) sparseArray.valueAt(i9);
            if (this.f12825F.contains(Integer.valueOf(keyAt))) {
                P6.b bVar = this.f12833d.f5170w;
                if (bVar != null) {
                    dVar.c(bVar.f5320b);
                }
                z8 &= dVar.e();
            } else {
                if (!this.f12823D) {
                    dVar.a();
                }
                dVar.setVisibility(8);
                this.f12833d.removeView(dVar);
            }
            i9++;
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f12842z;
            if (i10 >= sparseArray2.size()) {
                return;
            }
            int keyAt2 = sparseArray2.keyAt(i10);
            View view = (View) sparseArray2.get(keyAt2);
            if (!this.f12826G.contains(Integer.valueOf(keyAt2)) || (!z8 && this.f12824E)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i10++;
        }
    }

    public final float g() {
        return this.f12832c.getResources().getDisplayMetrics().density;
    }

    @Override // io.flutter.plugin.platform.i
    public final boolean h(int i9) {
        return this.f12839w.containsKey(Integer.valueOf(i9));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void i() {
        if (!this.f12824E || this.f12823D) {
            return;
        }
        O6.v vVar = this.f12833d;
        vVar.f5166f.d();
        C0212m c0212m = vVar.f5165e;
        if (c0212m == null) {
            C0212m c0212m2 = new C0212m(vVar.getContext(), vVar.getWidth(), vVar.getHeight(), 1);
            vVar.f5165e = c0212m2;
            vVar.addView(c0212m2);
        } else {
            c0212m.g(vVar.getWidth(), vVar.getHeight());
        }
        vVar.f5167t = vVar.f5166f;
        C0212m c0212m3 = vVar.f5165e;
        vVar.f5166f = c0212m3;
        P6.b bVar = vVar.f5170w;
        if (bVar != null) {
            c0212m3.c(bVar.f5320b);
        }
        this.f12823D = true;
    }

    @Override // io.flutter.plugin.platform.i
    public final View k(int i9) {
        if (h(i9)) {
            return ((A) this.f12839w.get(Integer.valueOf(i9))).a();
        }
        f fVar = (f) this.f12841y.get(i9);
        if (fVar == null) {
            return null;
        }
        return fVar.getView();
    }

    public final void l() {
        for (A a2 : this.f12839w.values()) {
            int width = a2.f12768f.getWidth();
            g gVar = a2.f12768f;
            int height = gVar.getHeight();
            boolean isFocused = a2.a().isFocused();
            u detachState = a2.f12763a.detachState();
            a2.f12770h.setSurface(null);
            a2.f12770h.release();
            a2.f12770h = ((DisplayManager) a2.f12764b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + a2.f12767e, width, height, a2.f12766d, gVar.getSurface(), 0, A.f12762i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(a2.f12764b, a2.f12770h.getDisplay(), a2.f12765c, detachState, a2.f12769g, isFocused);
            singleViewPresentation.show();
            a2.f12763a.cancel();
            a2.f12763a = singleViewPresentation;
        }
    }

    public final MotionEvent m(float f9, Y6.d dVar, boolean z8) {
        MotionEvent Y3 = this.f12827H.Y(new J(dVar.f8062p));
        List<List> list = (List) dVar.f8055g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d4 = f9;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d4);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d4);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d4);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d4);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d4);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d4);
            arrayList.add(pointerCoords);
        }
        int i9 = dVar.f8053e;
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i9]);
        List<List> list3 = (List) dVar.f8054f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i9]);
        if (z8 || Y3 == null) {
            return MotionEvent.obtain(dVar.f8050b.longValue(), dVar.f8051c.longValue(), dVar.f8052d, dVar.f8053e, pointerPropertiesArr, pointerCoordsArr, dVar.f8056h, dVar.f8057i, dVar.f8058j, dVar.f8059k, dVar.l, dVar.m, dVar.f8060n, dVar.f8061o);
        }
        if (Y3.getPointerCount() == i9 && Y3.getAction() == dVar.f8052d) {
            if (pointerCoordsArr.length < 1) {
                return Y3;
            }
            Y3.offsetLocation(pointerCoordsArr[0].x - Y3.getX(), pointerCoordsArr[0].y - Y3.getY());
            return Y3;
        }
        return MotionEvent.obtain(Y3.getDownTime(), Y3.getEventTime(), dVar.f8052d, dVar.f8053e, pointerPropertiesArr, pointerCoordsArr, Y3.getMetaState(), Y3.getButtonState(), Y3.getXPrecision(), Y3.getYPrecision(), Y3.getDeviceId(), Y3.getEdgeFlags(), Y3.getSource(), Y3.getFlags());
    }

    public final int n(double d4) {
        return (int) Math.round(d4 * g());
    }

    @Override // io.flutter.plugin.platform.i
    public final void o() {
        this.f12838v.f12773a = null;
    }
}
