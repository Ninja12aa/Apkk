package io.flutter.plugin.platform;

import B.AbstractC0025m0;
import V4.AbstractActivityC0630d;
import V4.C0627a;
import V4.C0638l;
import V4.EnumC0637k;
import V4.J;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1083k;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements m {

    /* renamed from: q0, reason: collision with root package name */
    public static final Class[] f7962q0 = {SurfaceView.class};

    /* renamed from: L, reason: collision with root package name */
    public C0627a f7964L;

    /* renamed from: M, reason: collision with root package name */
    public AbstractActivityC0630d f7965M;

    /* renamed from: Q, reason: collision with root package name */
    public V4.u f7966Q;

    /* renamed from: Y, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f7968Y;

    /* renamed from: Z, reason: collision with root package name */
    public io.flutter.plugin.editing.l f7969Z;

    /* renamed from: a0, reason: collision with root package name */
    public V0.a f7970a0;

    /* renamed from: n0, reason: collision with root package name */
    public final V0.a f7982n0;

    /* renamed from: X, reason: collision with root package name */
    public FlutterJNI f7967X = null;

    /* renamed from: i0, reason: collision with root package name */
    public int f7977i0 = 0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f7978j0 = false;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f7979k0 = true;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f7983o0 = false;

    /* renamed from: p0, reason: collision with root package name */
    public final q f7984p0 = new q(0, this);

    /* renamed from: H, reason: collision with root package name */
    public final q f7963H = new q(2);

    /* renamed from: c0, reason: collision with root package name */
    public final HashMap f7972c0 = new HashMap();

    /* renamed from: b0, reason: collision with root package name */
    public final C1055a f7971b0 = new Object();

    /* renamed from: d0, reason: collision with root package name */
    public final HashMap f7973d0 = new HashMap();

    /* renamed from: g0, reason: collision with root package name */
    public final SparseArray f7976g0 = new SparseArray();

    /* renamed from: l0, reason: collision with root package name */
    public final HashSet f7980l0 = new HashSet();

    /* renamed from: m0, reason: collision with root package name */
    public final HashSet f7981m0 = new HashSet();
    public final SparseArray h0 = new SparseArray();

    /* renamed from: e0, reason: collision with root package name */
    public final SparseArray f7974e0 = new SparseArray();

    /* renamed from: f0, reason: collision with root package name */
    public final SparseArray f7975f0 = new SparseArray();

    /* JADX WARN: Type inference failed for: r0v5, types: [io.flutter.plugin.platform.a, java.lang.Object] */
    public u() {
        if (V0.a.f4555Q == null) {
            V0.a.f4555Q = new V0.a(2);
        }
        this.f7982n0 = V0.a.f4555Q;
    }

    public static void a(u uVar, f5.u uVar2) {
        int i6 = uVar2.f7555g;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalStateException(AbstractC0025m0.n(AbstractC0025m0.p("Trying to create a view with unknown direction value: ", i6, "(view id: "), uVar2.f7549a, ")"));
        }
    }

    public static k h(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.view.t tVar;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            if (i6 <= 34) {
                tVar = io.flutter.view.t.resetInBackground;
            } else {
                tVar = io.flutter.view.t.manual;
            }
            TextureRegistry$SurfaceProducer d6 = lVar.d(tVar);
            q qVar = new q(4);
            qVar.f7943L = d6;
            return qVar;
        }
        if (i6 >= 29) {
            return new C1057c(lVar.c());
        }
        return new C(lVar.e());
    }

    public final C1081j b(f5.u uVar, boolean z3) {
        Object obj;
        Context context;
        String str = uVar.f7550b;
        int i6 = uVar.f7549a;
        C1083k c1083k = (C1083k) ((HashMap) this.f7963H.f7943L).get(str);
        if (c1083k != null) {
            ByteBuffer byteBuffer = uVar.f7557i;
            if (byteBuffer != null) {
                obj = c1083k.f8202a.b(byteBuffer);
            } else {
                obj = null;
            }
            if (z3) {
                context = new MutableContextWrapper(this.f7965M);
            } else {
                context = this.f7965M;
            }
            C1081j a6 = c1083k.a(context, i6, obj);
            U2.f fVar = a6.f8175X;
            if (fVar != null) {
                fVar.setLayoutDirection(uVar.f7555g);
                this.f7974e0.put(i6, a6);
                return a6;
            }
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
    }

    @Override // io.flutter.plugin.platform.m
    public final void c(io.flutter.view.k kVar) {
        this.f7971b0.f7902a = kVar;
    }

    public final void d() {
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f7976g0;
            if (i6 < sparseArray.size()) {
                C1058d c1058d = (C1058d) sparseArray.valueAt(i6);
                c1058d.a();
                c1058d.f4724H.close();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void e(boolean z3) {
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f7976g0;
            if (i6 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i6);
            C1058d c1058d = (C1058d) sparseArray.valueAt(i6);
            if (this.f7980l0.contains(Integer.valueOf(keyAt))) {
                W4.c cVar = this.f7966Q.f4757e0;
                if (cVar != null) {
                    c1058d.b(cVar.f4928b);
                }
                z3 &= c1058d.c();
            } else {
                if (!this.f7978j0) {
                    c1058d.a();
                }
                c1058d.setVisibility(8);
                this.f7966Q.removeView(c1058d);
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f7975f0;
            if (i7 < sparseArray2.size()) {
                int keyAt2 = sparseArray2.keyAt(i7);
                View view = (View) sparseArray2.get(keyAt2);
                if (this.f7981m0.contains(Integer.valueOf(keyAt2)) && (z3 || !this.f7979k0)) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                }
                i7++;
            } else {
                return;
            }
        }
    }

    public final float f() {
        return this.f7965M.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.o] */
    public final void g() {
        if (this.f7979k0 && !this.f7978j0) {
            V4.u uVar = this.f7966Q;
            uVar.f4753a0.pause();
            C0638l c0638l = uVar.f4752Q;
            if (c0638l == null) {
                C0638l c0638l2 = new C0638l(uVar.getContext(), uVar.getWidth(), uVar.getHeight(), EnumC0637k.background);
                uVar.f4752Q = c0638l2;
                uVar.addView(c0638l2);
            } else {
                c0638l.e(uVar.getWidth(), uVar.getHeight());
            }
            uVar.f4754b0 = uVar.f4753a0;
            C0638l c0638l3 = uVar.f4752Q;
            uVar.f4753a0 = c0638l3;
            W4.c cVar = uVar.f4757e0;
            if (cVar != null) {
                c0638l3.b(cVar.f4928b);
            }
            this.f7978j0 = true;
        }
    }

    public final void i() {
        for (G g6 : this.f7972c0.values()) {
            k kVar = g6.f7899f;
            k kVar2 = g6.f7899f;
            int width = kVar.getWidth();
            int height = kVar2.getHeight();
            boolean isFocused = g6.a().isFocused();
            z detachState = g6.f7894a.detachState();
            g6.f7901h.setSurface(null);
            g6.f7901h.release();
            g6.f7901h = ((DisplayManager) g6.f7895b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + g6.f7898e, width, height, g6.f7897d, kVar2.getSurface(), 0, G.f7893i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(g6.f7895b, g6.f7901h.getDisplay(), g6.f7896c, detachState, g6.f7900g, isFocused);
            singleViewPresentation.show();
            g6.f7894a.cancel();
            g6.f7894a = singleViewPresentation;
        }
    }

    public final MotionEvent j(float f2, f5.v vVar, boolean z3) {
        long j = vVar.f7572p;
        int i6 = vVar.f7562e;
        MotionEvent X6 = this.f7982n0.X(new J(j));
        List<List> list = (List) vVar.f7564g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d6 = f2;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d6);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d6);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d6);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d6);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d6);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d6);
            arrayList.add(pointerCoords);
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i6]);
        List<List> list3 = (List) vVar.f7563f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i6]);
        if (!z3 && X6 != null) {
            if (X6.getPointerCount() == i6 && X6.getAction() == vVar.f7561d) {
                if (pointerCoordsArr.length < 1) {
                    return X6;
                }
                X6.offsetLocation(pointerCoordsArr[0].x - X6.getX(), pointerCoordsArr[0].y - X6.getY());
                return X6;
            }
            return MotionEvent.obtain(X6.getDownTime(), X6.getEventTime(), vVar.f7561d, vVar.f7562e, pointerPropertiesArr, pointerCoordsArr, X6.getMetaState(), X6.getButtonState(), X6.getXPrecision(), X6.getYPrecision(), X6.getDeviceId(), X6.getEdgeFlags(), X6.getSource(), X6.getFlags());
        }
        return MotionEvent.obtain(vVar.f7559b.longValue(), vVar.f7560c.longValue(), vVar.f7561d, vVar.f7562e, pointerPropertiesArr, pointerCoordsArr, vVar.f7565h, vVar.f7566i, vVar.j, vVar.f7567k, vVar.f7568l, vVar.f7569m, vVar.f7570n, vVar.f7571o);
    }

    public final int k(double d6) {
        return (int) Math.round(d6 * f());
    }

    @Override // io.flutter.plugin.platform.m
    public final boolean l(int i6) {
        return this.f7972c0.containsKey(Integer.valueOf(i6));
    }

    @Override // io.flutter.plugin.platform.m
    public final U2.f s(int i6) {
        if (l(i6)) {
            return ((G) this.f7972c0.get(Integer.valueOf(i6))).a();
        }
        j jVar = (j) this.f7974e0.get(i6);
        if (jVar == null) {
            return null;
        }
        return ((C1081j) jVar).f8175X;
    }

    @Override // io.flutter.plugin.platform.m
    public final void y() {
        this.f7971b0.f7902a = null;
    }
}
