package io.flutter.plugin.platform;

import H1.E;
import O6.C0207h;
import O6.ComponentCallbacks2C0210k;
import O6.J;
import R2.C;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import l0.AbstractActivityC0918A;
import r2.AbstractC1198l;
import u7.AbstractC1330t;
import u7.C1300H;

/* loaded from: classes.dex */
public final class m implements Y6.h, g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12801a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12802b;

    public /* synthetic */ m(Object obj, int i9) {
        this.f12801a = i9;
        this.f12802b = obj;
    }

    @Override // io.flutter.plugin.platform.g
    public void a(int i9, int i10) {
        ((TextureRegistry$SurfaceProducer) this.f12802b).setSize(i9, i10);
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [io.flutter.plugin.platform.k] */
    @Override // Y6.h
    public long b(final Y6.c cVar) {
        h hVar;
        long j9;
        final int i9 = 0;
        final int i10 = 1;
        final p pVar = (p) this.f12802b;
        p.a(pVar, cVar);
        SparseArray sparseArray = pVar.f12821B;
        int i11 = cVar.f8040a;
        if (sparseArray.get(i11) != null) {
            throw new IllegalStateException(h.e.i(i11, "Trying to create an already created platform view, view id: "));
        }
        if (pVar.f12835f == null) {
            throw new IllegalStateException(h.e.i(i11, "Texture registry is null. This means that platform views controller was detached, view id: "));
        }
        if (pVar.f12833d == null) {
            throw new IllegalStateException(h.e.i(i11, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
        }
        f b9 = pVar.b(cVar, true);
        View view = b9.getView();
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        boolean C8 = AbstractC1198l.C(view, new C1300H(p.f12819K, 10));
        double d4 = cVar.f8043d;
        double d7 = cVar.f8042c;
        if (C8) {
            if (cVar.f8047h == 2) {
                p.e(19);
                if (pVar.f12834e.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                return -2L;
            }
            if (!pVar.f12828I) {
                p.e(20);
                g j10 = p.j(pVar.f12835f);
                int n2 = pVar.n(d7);
                int n5 = pVar.n(d4);
                Activity activity = pVar.f12832c;
                ?? r72 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z8) {
                        switch (i10) {
                            case 0:
                                Y6.c cVar2 = cVar;
                                p pVar2 = pVar;
                                int i12 = cVar2.f8040a;
                                if (!z8) {
                                    io.flutter.plugin.editing.i iVar = pVar2.f12836t;
                                    if (iVar != null) {
                                        iVar.b(i12);
                                        break;
                                    }
                                } else {
                                    Z6.r rVar = (Z6.r) pVar2.f12837u.f5717b;
                                    if (rVar != null) {
                                        rVar.a("viewFocused", Integer.valueOf(i12), null);
                                        break;
                                    }
                                }
                                break;
                            default:
                                p pVar3 = pVar;
                                if (!z8) {
                                    pVar3.getClass();
                                    break;
                                } else {
                                    C c3 = pVar3.f12837u;
                                    Y6.c cVar3 = cVar;
                                    Z6.r rVar2 = (Z6.r) c3.f5717b;
                                    if (rVar2 != null) {
                                        rVar2.a("viewFocused", Integer.valueOf(cVar3.f8040a), null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                x xVar = A.f12762i;
                A a2 = null;
                if (n2 != 0 && n5 != 0) {
                    DisplayManager displayManager = (DisplayManager) activity.getSystemService("display");
                    DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                    j10.a(n2, n5);
                    StringBuilder sb = new StringBuilder("flutter-vd#");
                    int i12 = cVar.f8040a;
                    sb.append(i12);
                    VirtualDisplay createVirtualDisplay = displayManager.createVirtualDisplay(sb.toString(), n2, n5, displayMetrics.densityDpi, j10.getSurface(), 0, A.f12762i, null);
                    if (createVirtualDisplay != null) {
                        a2 = new A(activity, pVar.f12838v, createVirtualDisplay, b9, j10, r72, i12);
                    }
                }
                if (a2 != null) {
                    pVar.f12839w.put(Integer.valueOf(i11), a2);
                    View view2 = b9.getView();
                    pVar.f12840x.put(view2.getContext(), view2);
                    return j10.d();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + cVar.f8041b + " with id: " + i11);
            }
        }
        p.e(23);
        int n9 = pVar.n(d7);
        int n10 = pVar.n(d4);
        if (pVar.f12828I) {
            hVar = new h(pVar.f12832c);
            j9 = -1;
        } else {
            g j11 = p.j(pVar.f12835f);
            h hVar2 = new h(pVar.f12832c);
            hVar2.f12789f = j11;
            Surface surface = j11.getSurface();
            if (surface != null) {
                Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                } finally {
                    surface.unlockCanvasAndPost(lockHardwareCanvas);
                }
            }
            long d9 = j11.d();
            hVar = hVar2;
            j9 = d9;
        }
        hVar.setTouchProcessor(pVar.f12831b);
        g gVar = hVar.f12789f;
        if (gVar != null) {
            gVar.a(n9, n10);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n9, n10);
        int n11 = pVar.n(cVar.f8044e);
        int n12 = pVar.n(cVar.f8045f);
        layoutParams.topMargin = n11;
        layoutParams.leftMargin = n12;
        hVar.setLayoutParams(layoutParams);
        View view3 = b9.getView();
        view3.setLayoutParams(new FrameLayout.LayoutParams(n9, n10));
        view3.setImportantForAccessibility(4);
        hVar.addView(view3);
        hVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view22, boolean z8) {
                switch (i9) {
                    case 0:
                        Y6.c cVar2 = cVar;
                        p pVar2 = pVar;
                        int i122 = cVar2.f8040a;
                        if (!z8) {
                            io.flutter.plugin.editing.i iVar = pVar2.f12836t;
                            if (iVar != null) {
                                iVar.b(i122);
                                break;
                            }
                        } else {
                            Z6.r rVar = (Z6.r) pVar2.f12837u.f5717b;
                            if (rVar != null) {
                                rVar.a("viewFocused", Integer.valueOf(i122), null);
                                break;
                            }
                        }
                        break;
                    default:
                        p pVar3 = pVar;
                        if (!z8) {
                            pVar3.getClass();
                            break;
                        } else {
                            C c3 = pVar3.f12837u;
                            Y6.c cVar3 = cVar;
                            Z6.r rVar2 = (Z6.r) c3.f5717b;
                            if (rVar2 != null) {
                                rVar2.a("viewFocused", Integer.valueOf(cVar3.f8040a), null);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        pVar.f12833d.addView(hVar);
        sparseArray.append(i11, hVar);
        return j9;
    }

    @Override // Y6.h
    public void c(boolean z8) {
        ((p) this.f12802b).f12824E = z8;
    }

    @Override // io.flutter.plugin.platform.g
    public long d() {
        return ((TextureRegistry$SurfaceProducer) this.f12802b).id();
    }

    @Override // Y6.h
    public void e(int i9, double d4, double d7) {
        p pVar = (p) this.f12802b;
        if (pVar.h(i9)) {
            return;
        }
        h hVar = (h) pVar.f12821B.get(i9);
        if (hVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i9);
        } else {
            int n2 = pVar.n(d4);
            int n5 = pVar.n(d7);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hVar.getLayoutParams();
            layoutParams.topMargin = n2;
            layoutParams.leftMargin = n5;
            hVar.setLayoutParams(layoutParams);
        }
    }

    @Override // Y6.h
    public void f(int i9, int i10) {
        View view;
        switch (this.f12801a) {
            case 0:
                if (i10 != 0 && i10 != 1) {
                    throw new IllegalStateException(AbstractC1330t.b("Trying to set unknown direction value: ", i10, "(view id: ", i9, ")"));
                }
                p pVar = (p) this.f12802b;
                if (pVar.h(i9)) {
                    view = ((A) pVar.f12839w.get(Integer.valueOf(i9))).a();
                } else {
                    f fVar = (f) pVar.f12841y.get(i9);
                    if (fVar == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i9);
                        return;
                    }
                    view = fVar.getView();
                }
                if (view != null) {
                    view.setLayoutDirection(i10);
                    return;
                }
                Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i9);
                return;
            default:
                f fVar2 = (f) ((o) this.f12802b).f12814v.get(i9);
                if (fVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i9);
                    return;
                }
                View view2 = fVar2.getView();
                if (view2 != null) {
                    view2.setLayoutDirection(i10);
                    return;
                }
                Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i9);
                return;
        }
    }

    public CharSequence g(Y6.a aVar) {
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((E) this.f12802b).f2520c;
        ClipboardManager clipboardManager = (ClipboardManager) abstractActivityC0918A.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (clipboardManager.hasPrimaryClip()) {
            try {
                try {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null) {
                        if (aVar != null) {
                            if (aVar == Y6.a.f8034a) {
                            }
                        }
                        ClipData.Item itemAt = primaryClip.getItemAt(0);
                        CharSequence text = itemAt.getText();
                        if (text != null) {
                            return text;
                        }
                        try {
                            Uri uri = itemAt.getUri();
                            if (uri == null) {
                                Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                                return null;
                            }
                            String scheme = uri.getScheme();
                            if (!scheme.equals("content")) {
                                Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                                return null;
                            }
                            AssetFileDescriptor openTypedAssetFileDescriptor = abstractActivityC0918A.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence coerceToText = itemAt.coerceToText(abstractActivityC0918A);
                            if (openTypedAssetFileDescriptor == null) {
                                return coerceToText;
                            }
                            try {
                                openTypedAssetFileDescriptor.close();
                                return coerceToText;
                            } catch (IOException e9) {
                                charSequence = coerceToText;
                                e = e9;
                                Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                return charSequence;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            charSequence = text;
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                }
            } catch (FileNotFoundException unused) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return charSequence;
            } catch (SecurityException e12) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e12);
                return charSequence;
            }
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.g
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f12802b).getHeight();
    }

    @Override // io.flutter.plugin.platform.g
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f12802b).getSurface();
    }

    @Override // io.flutter.plugin.platform.g
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f12802b).getWidth();
    }

    public void h() {
        AbstractActivityC0918A o8;
        E e9 = (E) this.f12802b;
        ComponentCallbacks2C0210k componentCallbacks2C0210k = (ComponentCallbacks2C0210k) e9.f2522e;
        if (componentCallbacks2C0210k == null || !componentCallbacks2C0210k.f13999f.getBoolean("should_automatically_handle_on_back_pressed", false) || (o8 = componentCallbacks2C0210k.o()) == null) {
            AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) e9.f2520c;
            if (abstractActivityC0918A != null) {
                abstractActivityC0918A.a().c();
                return;
            } else {
                abstractActivityC0918A.finish();
                return;
            }
        }
        C0207h c0207h = componentCallbacks2C0210k.f5115n0;
        boolean z8 = c0207h.f5087a;
        if (z8) {
            c0207h.c(false);
        }
        o8.a().c();
        if (z8) {
            c0207h.c(true);
        }
    }

    public void i(ArrayList arrayList) {
        E e9 = (E) this.f12802b;
        e9.getClass();
        int i9 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            int ordinal = ((Y6.b) arrayList.get(i10)).ordinal();
            if (ordinal == 0) {
                i9 &= -5;
            } else if (ordinal == 1) {
                i9 &= -515;
            }
        }
        e9.f2519b = i9;
        e9.n();
    }

    @Override // Y6.h
    public void j(Y6.c cVar) {
        p pVar = (p) this.f12802b;
        pVar.getClass();
        p.e(19);
        p.a(pVar, cVar);
        if (pVar.f12834e.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
        pVar.b(cVar, false);
        p.e(19);
        if (pVar.f12834e.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    public void k(int i9) {
        View decorView = ((AbstractActivityC0918A) ((E) this.f12802b).f2520c).getWindow().getDecorView();
        switch (B.j.d(i9)) {
            case 0:
                decorView.performHapticFeedback(0);
                break;
            case 1:
                decorView.performHapticFeedback(1);
                break;
            case 2:
                decorView.performHapticFeedback(3);
                break;
            case 3:
                decorView.performHapticFeedback(6);
                break;
            case 4:
                decorView.performHapticFeedback(4);
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(16);
                    break;
                }
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(3);
                    break;
                }
                break;
            case 7:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(17);
                    break;
                }
                break;
        }
    }

    @Override // Y6.h
    public void m(int i9) {
        View view;
        switch (this.f12801a) {
            case 0:
                p pVar = (p) this.f12802b;
                if (pVar.h(i9)) {
                    view = ((A) pVar.f12839w.get(Integer.valueOf(i9))).a();
                } else {
                    f fVar = (f) pVar.f12841y.get(i9);
                    if (fVar == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i9);
                        break;
                    } else {
                        view = fVar.getView();
                    }
                }
                if (view != null) {
                    view.clearFocus();
                    break;
                } else {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i9);
                    break;
                }
            default:
                f fVar2 = (f) ((o) this.f12802b).f12814v.get(i9);
                if (fVar2 != null) {
                    View view2 = fVar2.getView();
                    if (view2 != null) {
                        view2.clearFocus();
                        break;
                    } else {
                        Log.e("PlatformViewsController2", "Clearing focus on a null view with id: " + i9);
                        break;
                    }
                } else {
                    Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + i9);
                    break;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [io.flutter.plugin.platform.l, java.lang.Runnable] */
    @Override // Y6.h
    public void p(Y6.g gVar, final Y6.e eVar) {
        g gVar2;
        p pVar = (p) this.f12802b;
        int n2 = pVar.n(gVar.f8067b);
        int n5 = pVar.n(gVar.f8068c);
        int i9 = gVar.f8066a;
        if (!pVar.h(i9)) {
            f fVar = (f) pVar.f12841y.get(i9);
            h hVar = (h) pVar.f12821B.get(i9);
            if (fVar == null || hVar == null) {
                Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i9);
                return;
            }
            if ((n2 > hVar.getRenderTargetWidth() || n5 > hVar.getRenderTargetHeight()) && (gVar2 = hVar.f12789f) != null) {
                gVar2.a(n2, n5);
            }
            ViewGroup.LayoutParams layoutParams = hVar.getLayoutParams();
            layoutParams.width = n2;
            layoutParams.height = n5;
            hVar.setLayoutParams(layoutParams);
            View view = fVar.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = n2;
                layoutParams2.height = n5;
                view.setLayoutParams(layoutParams2);
            }
            int round = (int) Math.round(hVar.getRenderTargetWidth() / pVar.g());
            int round2 = (int) Math.round(hVar.getRenderTargetHeight() / pVar.g());
            Y6.i iVar = eVar.f8063a;
            HashMap hashMap = new HashMap();
            hashMap.put("width", Double.valueOf(round));
            hashMap.put("height", Double.valueOf(round2));
            iVar.c(hashMap);
            return;
        }
        final float g2 = pVar.g();
        final A a2 = (A) pVar.f12839w.get(Integer.valueOf(i9));
        io.flutter.plugin.editing.i iVar2 = pVar.f12836t;
        if (iVar2 != null) {
            if (iVar2.f12752e.f1282b == 3) {
                iVar2.f12761p = true;
            }
            SingleViewPresentation singleViewPresentation = a2.f12763a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                a2.f12763a.getView().getClass();
            }
        }
        ?? r32 = new Runnable() { // from class: io.flutter.plugin.platform.l
            @Override // java.lang.Runnable
            public final void run() {
                p pVar2 = (p) m.this.f12802b;
                io.flutter.plugin.editing.i iVar3 = pVar2.f12836t;
                A a4 = a2;
                if (iVar3 != null) {
                    if (iVar3.f12752e.f1282b == 3) {
                        iVar3.f12761p = false;
                    }
                    SingleViewPresentation singleViewPresentation2 = a4.f12763a;
                    if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                        a4.f12763a.getView().getClass();
                    }
                }
                double g9 = pVar2.f12832c == null ? g2 : pVar2.g();
                int round3 = (int) Math.round(a4.f12768f.getWidth() / g9);
                int round4 = (int) Math.round(a4.f12768f.getHeight() / g9);
                Y6.i iVar4 = eVar.f8063a;
                HashMap hashMap2 = new HashMap();
                hashMap2.put("width", Double.valueOf(round3));
                hashMap2.put("height", Double.valueOf(round4));
                iVar4.c(hashMap2);
            }
        };
        int width = a2.f12768f.getWidth();
        g gVar3 = a2.f12768f;
        if (n2 == width && n5 == gVar3.getHeight()) {
            a2.a().postDelayed(r32, 0L);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            View a4 = a2.a();
            gVar3.a(n2, n5);
            a2.f12770h.resize(n2, n5, a2.f12766d);
            a2.f12770h.setSurface(gVar3.getSurface());
            a4.postDelayed(r32, 0L);
            return;
        }
        boolean isFocused = a2.a().isFocused();
        u detachState = a2.f12763a.detachState();
        a2.f12770h.setSurface(null);
        a2.f12770h.release();
        DisplayManager displayManager = (DisplayManager) a2.f12764b.getSystemService("display");
        gVar3.a(n2, n5);
        a2.f12770h = displayManager.createVirtualDisplay("flutter-vd#" + a2.f12767e, n2, n5, a2.f12766d, gVar3.getSurface(), 0, A.f12762i, null);
        View a6 = a2.a();
        a6.addOnAttachStateChangeListener(new e2.i(a6, (l) r32));
        SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(a2.f12764b, a2.f12770h.getDisplay(), a2.f12765c, detachState, a2.f12769g, isFocused);
        singleViewPresentation2.show();
        a2.f12763a.cancel();
        a2.f12763a = singleViewPresentation2;
    }

    @Override // Y6.h
    public void q(int i9) {
        U6.a aVar;
        switch (this.f12801a) {
            case 0:
                p pVar = (p) this.f12802b;
                f fVar = (f) pVar.f12841y.get(i9);
                if (fVar != null) {
                    if (fVar.getView() != null) {
                        View view = fVar.getView();
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                    }
                    pVar.f12841y.remove(i9);
                    try {
                        fVar.a();
                    } catch (RuntimeException e9) {
                        Log.e("PlatformViewsController", "Disposing platform view threw an exception", e9);
                    }
                    if (!pVar.h(i9)) {
                        SparseArray sparseArray = pVar.f12821B;
                        h hVar = (h) sparseArray.get(i9);
                        if (hVar == null) {
                            SparseArray sparseArray2 = pVar.f12842z;
                            U6.b bVar = (U6.b) sparseArray2.get(i9);
                            if (bVar != null) {
                                bVar.removeAllViews();
                                bVar.a();
                                ViewGroup viewGroup2 = (ViewGroup) bVar.getParent();
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(bVar);
                                }
                                sparseArray2.remove(i9);
                                break;
                            }
                        } else {
                            hVar.removeAllViews();
                            g gVar = hVar.f12789f;
                            if (gVar != null) {
                                gVar.release();
                                hVar.f12789f = null;
                            }
                            ViewTreeObserver viewTreeObserver = hVar.getViewTreeObserver();
                            if (viewTreeObserver.isAlive() && (aVar = hVar.f12790t) != null) {
                                hVar.f12790t = null;
                                viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) hVar.getParent();
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(hVar);
                            }
                            sparseArray.remove(i9);
                            break;
                        }
                    } else {
                        HashMap hashMap = pVar.f12839w;
                        A a2 = (A) hashMap.get(Integer.valueOf(i9));
                        View a4 = a2.a();
                        if (a4 != null) {
                            pVar.f12840x.remove(a4.getContext());
                        }
                        a2.f12763a.cancel();
                        a2.f12763a.detachState();
                        a2.f12770h.release();
                        a2.f12768f.release();
                        hashMap.remove(Integer.valueOf(i9));
                        break;
                    }
                } else {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i9);
                    break;
                }
                break;
            default:
                o oVar = (o) this.f12802b;
                f fVar2 = (f) oVar.f12814v.get(i9);
                if (fVar2 != null) {
                    if (fVar2.getView() != null) {
                        View view2 = fVar2.getView();
                        ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(view2);
                        }
                    }
                    oVar.f12814v.remove(i9);
                    try {
                        fVar2.a();
                    } catch (RuntimeException e10) {
                        Log.e("PlatformViewsController2", "Disposing platform view threw an exception", e10);
                    }
                    SparseArray sparseArray3 = oVar.f12815w;
                    U6.b bVar2 = (U6.b) sparseArray3.get(i9);
                    if (bVar2 != null) {
                        bVar2.removeAllViews();
                        bVar2.a();
                        ViewGroup viewGroup5 = (ViewGroup) bVar2.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(bVar2);
                        }
                        sparseArray3.remove(i9);
                        break;
                    }
                } else {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i9);
                    break;
                }
                break;
        }
    }

    @Override // Y6.h
    public void r(Y6.d dVar) {
        switch (this.f12801a) {
            case 0:
                p pVar = (p) this.f12802b;
                float f9 = pVar.f12832c.getResources().getDisplayMetrics().density;
                int i9 = dVar.f8049a;
                if (!pVar.h(i9)) {
                    f fVar = (f) pVar.f12841y.get(i9);
                    if (fVar == null) {
                        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i9);
                        break;
                    } else {
                        View view = fVar.getView();
                        if (view == null) {
                            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i9);
                            break;
                        } else {
                            view.dispatchTouchEvent(pVar.m(f9, dVar, false));
                            break;
                        }
                    }
                } else {
                    A a2 = (A) pVar.f12839w.get(Integer.valueOf(i9));
                    MotionEvent m = pVar.m(f9, dVar, true);
                    SingleViewPresentation singleViewPresentation = a2.f12763a;
                    if (singleViewPresentation != null) {
                        singleViewPresentation.dispatchTouchEvent(m);
                        break;
                    }
                }
                break;
            default:
                o oVar = (o) this.f12802b;
                float f10 = oVar.f12808c.getResources().getDisplayMetrics().density;
                SparseArray sparseArray = oVar.f12814v;
                int i10 = dVar.f8049a;
                f fVar2 = (f) sparseArray.get(i10);
                if (fVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i10);
                    break;
                } else {
                    View view2 = fVar2.getView();
                    if (view2 == null) {
                        Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i10);
                        break;
                    } else {
                        MotionEvent Y3 = oVar.f12816x.Y(new J(dVar.f8062p));
                        List<List> list = (List) dVar.f8055g;
                        ArrayList arrayList = new ArrayList();
                        for (List list2 : list) {
                            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                            double d4 = f10;
                            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d4);
                            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d4);
                            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d4);
                            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d4);
                            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d4);
                            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d4);
                            arrayList.add(pointerCoords);
                        }
                        int i11 = dVar.f8053e;
                        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i11]);
                        if (Y3 == null) {
                            List<List> list3 = (List) dVar.f8054f;
                            ArrayList arrayList2 = new ArrayList();
                            for (List list4 : list3) {
                                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                                pointerProperties.id = ((Integer) list4.get(0)).intValue();
                                pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                                arrayList2.add(pointerProperties);
                            }
                            Y3 = MotionEvent.obtain(dVar.f8050b.longValue(), dVar.f8051c.longValue(), dVar.f8052d, dVar.f8053e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i11]), pointerCoordsArr, dVar.f8056h, dVar.f8057i, dVar.f8058j, dVar.f8059k, dVar.l, dVar.m, dVar.f8060n, dVar.f8061o);
                        } else if (pointerCoordsArr.length >= 1) {
                            Y3.offsetLocation(pointerCoordsArr[0].x - Y3.getX(), pointerCoordsArr[0].y - Y3.getY());
                        }
                        view2.dispatchTouchEvent(Y3);
                        break;
                    }
                }
        }
    }

    @Override // io.flutter.plugin.platform.g
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f12802b).release();
        this.f12802b = null;
    }

    @Override // io.flutter.plugin.platform.g
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f12802b).scheduleFrame();
    }

    public m(int i9) {
        this.f12801a = i9;
        switch (i9) {
            case 4:
                break;
            default:
                this.f12802b = new HashMap();
                break;
        }
    }
}
