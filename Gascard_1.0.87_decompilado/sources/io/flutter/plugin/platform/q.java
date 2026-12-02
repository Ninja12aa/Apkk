package io.flutter.plugin.platform;

import B.AbstractC0025m0;
import B0.K;
import O2.AbstractC0282m7;
import O2.AbstractC0381w7;
import V4.AbstractActivityC0630d;
import V4.J;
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
import b5.ViewTreeObserverOnGlobalFocusChangeListenerC0738a;
import f5.EnumC0991n;
import f5.EnumC0993p;
import f5.EnumC0995r;
import f5.EnumC0996s;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.sentry.android.core.Z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import n.H0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements f5.z, k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7942H;

    /* renamed from: L, reason: collision with root package name */
    public Object f7943L;

    public /* synthetic */ q(int i6, Object obj) {
        this.f7942H = i6;
        this.f7943L = obj;
    }

    @Override // f5.z
    public void G(int i6) {
        ViewTreeObserverOnGlobalFocusChangeListenerC0738a viewTreeObserverOnGlobalFocusChangeListenerC0738a;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        switch (this.f7942H) {
            case 0:
                u uVar = (u) this.f7943L;
                SparseArray sparseArray = uVar.f7975f0;
                SparseArray sparseArray2 = uVar.h0;
                HashMap hashMap = uVar.f7972c0;
                SparseArray sparseArray3 = uVar.f7974e0;
                j jVar = (j) sparseArray3.get(i6);
                if (jVar == null) {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i6);
                    return;
                }
                U2.f fVar = ((C1081j) jVar).f8175X;
                if (fVar != null && (viewGroup = (ViewGroup) fVar.getParent()) != null) {
                    viewGroup.removeView(fVar);
                }
                sparseArray3.remove(i6);
                try {
                    ((C1081j) jVar).B();
                } catch (RuntimeException e5) {
                    Log.e("PlatformViewsController", "Disposing platform view threw an exception", e5);
                }
                if (uVar.l(i6)) {
                    G g6 = (G) hashMap.get(Integer.valueOf(i6));
                    U2.f a6 = g6.a();
                    if (a6 != null) {
                        uVar.f7973d0.remove(a6.getContext());
                    }
                    g6.f7894a.cancel();
                    g6.f7894a.detachState();
                    g6.f7901h.release();
                    g6.f7899f.release();
                    hashMap.remove(Integer.valueOf(i6));
                    return;
                }
                l lVar = (l) sparseArray2.get(i6);
                if (lVar != null) {
                    lVar.removeAllViews();
                    k kVar = lVar.f7930b0;
                    if (kVar != null) {
                        kVar.release();
                        lVar.f7930b0 = null;
                    }
                    ViewTreeObserver viewTreeObserver = lVar.getViewTreeObserver();
                    if (viewTreeObserver.isAlive() && (viewTreeObserverOnGlobalFocusChangeListenerC0738a = lVar.f7931c0) != null) {
                        lVar.f7931c0 = null;
                        viewTreeObserver.removeOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0738a);
                    }
                    ViewGroup viewGroup3 = (ViewGroup) lVar.getParent();
                    if (viewGroup3 != null) {
                        viewGroup3.removeView(lVar);
                    }
                    sparseArray2.remove(i6);
                    return;
                }
                b5.b bVar = (b5.b) sparseArray.get(i6);
                if (bVar != null) {
                    bVar.removeAllViews();
                    bVar.a();
                    ViewGroup viewGroup4 = (ViewGroup) bVar.getParent();
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(bVar);
                    }
                    sparseArray.remove(i6);
                    return;
                }
                return;
            default:
                t tVar = (t) this.f7943L;
                tVar.f7960i0.remove(Integer.valueOf(i6));
                j jVar2 = (j) tVar.f7954b0.get(i6);
                if (jVar2 == null) {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i6);
                    return;
                }
                U2.f fVar2 = ((C1081j) jVar2).f8175X;
                if (fVar2 != null && (viewGroup2 = (ViewGroup) fVar2.getParent()) != null) {
                    viewGroup2.removeView(fVar2);
                }
                tVar.f7954b0.remove(i6);
                try {
                    ((C1081j) jVar2).B();
                } catch (RuntimeException e6) {
                    Log.e("PlatformViewsController2", "Disposing platform view threw an exception", e6);
                }
                b5.b bVar2 = (b5.b) tVar.f7955c0.get(i6);
                if (bVar2 != null) {
                    bVar2.removeAllViews();
                    bVar2.a();
                    ViewGroup viewGroup5 = (ViewGroup) bVar2.getParent();
                    if (viewGroup5 != null) {
                        viewGroup5.removeView(bVar2);
                    }
                    tVar.f7955c0.remove(i6);
                    return;
                }
                return;
        }
    }

    @Override // f5.z
    public void J(f5.u uVar) {
        u uVar2 = (u) this.f7943L;
        u.a(uVar2, uVar);
        if (!uVar2.f7967X.IsSurfaceControlEnabled()) {
            uVar2.b(uVar, false);
            if (!uVar2.f7967X.IsSurfaceControlEnabled()) {
                return;
            } else {
                throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
            }
        }
        throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
    }

    @Override // f5.z
    public boolean L() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [io.flutter.plugin.platform.o] */
    @Override // f5.z
    public long a(final f5.u uVar) {
        l lVar;
        long j;
        final u uVar2 = (u) this.f7943L;
        u.a(uVar2, uVar);
        double d6 = uVar.f7552d;
        double d7 = uVar.f7551c;
        int i6 = uVar.f7549a;
        SparseArray sparseArray = uVar2.h0;
        if (sparseArray.get(i6) == null) {
            if (uVar2.f7968Y != null) {
                if (uVar2.f7966Q != null) {
                    final int i7 = 1;
                    C1081j b6 = uVar2.b(uVar, true);
                    U2.f fVar = b6.f8175X;
                    if (fVar.getParent() == null) {
                        if (AbstractC0381w7.c(fVar, new Z(23, u.f7962q0))) {
                            if (uVar.f7556h == f5.t.TEXTURE_WITH_HYBRID_FALLBACK) {
                                if (!uVar2.f7967X.IsSurfaceControlEnabled()) {
                                    return -2L;
                                }
                                throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                            }
                            if (!uVar2.f7983o0) {
                                k h6 = u.h(uVar2.f7968Y);
                                int k6 = uVar2.k(d7);
                                int k7 = uVar2.k(d6);
                                AbstractActivityC0630d abstractActivityC0630d = uVar2.f7965M;
                                C1055a c1055a = uVar2.f7971b0;
                                int i8 = uVar.f7549a;
                                ?? r6 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.o
                                    @Override // android.view.View.OnFocusChangeListener
                                    public final void onFocusChange(View view, boolean z3) {
                                        switch (i7) {
                                            case 0:
                                                int i9 = uVar.f7549a;
                                                u uVar3 = uVar2;
                                                if (z3) {
                                                    MethodChannel methodChannel = (MethodChannel) uVar3.f7970a0.f4558L;
                                                    if (methodChannel != null) {
                                                        methodChannel.a("viewFocused", Integer.valueOf(i9), null);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                io.flutter.plugin.editing.l lVar2 = uVar3.f7969Z;
                                                if (lVar2 != null) {
                                                    lVar2.d(i9);
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (z3) {
                                                    V0.a aVar = uVar2.f7970a0;
                                                    int i10 = uVar.f7549a;
                                                    MethodChannel methodChannel2 = (MethodChannel) aVar.f4558L;
                                                    if (methodChannel2 != null) {
                                                        methodChannel2.a("viewFocused", Integer.valueOf(i10), null);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                D d8 = G.f7893i;
                                G g6 = null;
                                if (k6 != 0 && k7 != 0) {
                                    DisplayManager displayManager = (DisplayManager) abstractActivityC0630d.getSystemService("display");
                                    DisplayMetrics displayMetrics = abstractActivityC0630d.getResources().getDisplayMetrics();
                                    h6.c(k6, k7);
                                    VirtualDisplay createVirtualDisplay = displayManager.createVirtualDisplay(AbstractC0025m0.i(i8, "flutter-vd#"), k6, k7, displayMetrics.densityDpi, h6.getSurface(), 0, G.f7893i, null);
                                    if (createVirtualDisplay != null) {
                                        g6 = new G(abstractActivityC0630d, c1055a, createVirtualDisplay, b6, h6, r6, i8);
                                    }
                                }
                                if (g6 != null) {
                                    uVar2.f7972c0.put(Integer.valueOf(i6), g6);
                                    U2.f fVar2 = b6.f8175X;
                                    uVar2.f7973d0.put(fVar2.getContext(), fVar2);
                                    return h6.getId();
                                }
                                throw new IllegalStateException("Failed creating virtual display for a " + uVar.f7550b + " with id: " + i6);
                            }
                        }
                        int k8 = uVar2.k(d7);
                        int k9 = uVar2.k(d6);
                        if (uVar2.f7983o0) {
                            lVar = new l(uVar2.f7965M);
                            j = -1;
                        } else {
                            k h7 = u.h(uVar2.f7968Y);
                            l lVar2 = new l(uVar2.f7965M);
                            lVar2.f7930b0 = h7;
                            Surface surface = h7.getSurface();
                            if (surface != null) {
                                Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
                                try {
                                    lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                                } finally {
                                    surface.unlockCanvasAndPost(lockHardwareCanvas);
                                }
                            }
                            long id = h7.getId();
                            lVar = lVar2;
                            j = id;
                        }
                        lVar.setTouchProcessor(uVar2.f7964L);
                        k kVar = lVar.f7930b0;
                        if (kVar != null) {
                            kVar.c(k8, k9);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(k8, k9, 51);
                        int k10 = uVar2.k(uVar.f7553e);
                        int k11 = uVar2.k(uVar.f7554f);
                        layoutParams.topMargin = k10;
                        layoutParams.leftMargin = k11;
                        lVar.setLayoutParams(layoutParams);
                        U2.f fVar3 = b6.f8175X;
                        fVar3.setLayoutParams(new FrameLayout.LayoutParams(k8, k9));
                        fVar3.setImportantForAccessibility(4);
                        lVar.addView(fVar3);
                        final int i9 = 0;
                        lVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.o
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z3) {
                                switch (i9) {
                                    case 0:
                                        int i92 = uVar.f7549a;
                                        u uVar3 = uVar2;
                                        if (z3) {
                                            MethodChannel methodChannel = (MethodChannel) uVar3.f7970a0.f4558L;
                                            if (methodChannel != null) {
                                                methodChannel.a("viewFocused", Integer.valueOf(i92), null);
                                                return;
                                            }
                                            return;
                                        }
                                        io.flutter.plugin.editing.l lVar22 = uVar3.f7969Z;
                                        if (lVar22 != null) {
                                            lVar22.d(i92);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (z3) {
                                            V0.a aVar = uVar2.f7970a0;
                                            int i10 = uVar.f7549a;
                                            MethodChannel methodChannel2 = (MethodChannel) aVar.f4558L;
                                            if (methodChannel2 != null) {
                                                methodChannel2.a("viewFocused", Integer.valueOf(i10), null);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        uVar2.f7966Q.addView(lVar);
                        sparseArray.append(i6, lVar);
                        return j;
                    }
                    throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
                }
                throw new IllegalStateException(AbstractC0025m0.i(i6, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
            }
            throw new IllegalStateException(AbstractC0025m0.i(i6, "Texture registry is null. This means that platform views controller was detached, view id: "));
        }
        throw new IllegalStateException(AbstractC0025m0.i(i6, "Trying to create an already created platform view, view id: "));
    }

    @Override // f5.z
    public void b(boolean z3) {
        ((u) this.f7943L).f7979k0 = z3;
    }

    @Override // io.flutter.plugin.platform.k
    public void c(int i6, int i7) {
        ((TextureRegistry$SurfaceProducer) this.f7943L).setSize(i6, i7);
    }

    public CharSequence d(EnumC0991n enumC0991n) {
        Activity activity = ((i) this.f7943L).f7919a;
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (clipboardManager.hasPrimaryClip()) {
            try {
                try {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null) {
                        if (enumC0991n != null) {
                            if (enumC0991n == EnumC0991n.PLAIN_TEXT) {
                            }
                        }
                        ClipData.Item itemAt = primaryClip.getItemAt(0);
                        CharSequence text = itemAt.getText();
                        if (text == null) {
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
                                AssetFileDescriptor openTypedAssetFileDescriptor = activity.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                                CharSequence coerceToText = itemAt.coerceToText(activity);
                                if (openTypedAssetFileDescriptor != null) {
                                    try {
                                        openTypedAssetFileDescriptor.close();
                                        return coerceToText;
                                    } catch (IOException e5) {
                                        charSequence = coerceToText;
                                        e = e5;
                                        Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                        return charSequence;
                                    }
                                }
                                return coerceToText;
                            } catch (IOException e6) {
                                e = e6;
                                charSequence = text;
                            }
                        } else {
                            return text;
                        }
                    }
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (FileNotFoundException unused) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return charSequence;
            } catch (SecurityException e8) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e8);
                return charSequence;
            }
        }
        return null;
    }

    public void e(ArrayList arrayList) {
        int i6;
        i iVar = (i) this.f7943L;
        if (iVar.f7924f) {
            iVar.f7924f = false;
            AbstractC0282m7.a(iVar.f7919a.getWindow(), true);
        }
        if (arrayList.isEmpty()) {
            i6 = 5894;
        } else {
            i6 = 1798;
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            int i8 = AbstractC1062h.f7917b[((EnumC0996s) arrayList.get(i7)).ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    i6 &= -515;
                }
            } else {
                i6 &= -5;
            }
        }
        iVar.f7923e = i6;
        iVar.b();
    }

    public void f(EnumC0995r enumC0995r) {
        int i6;
        i iVar = (i) this.f7943L;
        Activity activity = iVar.f7919a;
        EnumC0995r enumC0995r2 = EnumC0995r.EDGE_TO_EDGE;
        if (enumC0995r != enumC0995r2 && iVar.f7924f) {
            iVar.f7924f = false;
            AbstractC0282m7.a(activity.getWindow(), true);
        }
        if (enumC0995r == EnumC0995r.LEAN_BACK) {
            i6 = 1798;
        } else if (enumC0995r == EnumC0995r.IMMERSIVE) {
            i6 = 3846;
        } else if (enumC0995r == EnumC0995r.IMMERSIVE_STICKY) {
            i6 = 5894;
        } else {
            if (enumC0995r == enumC0995r2 && Build.VERSION.SDK_INT >= 29) {
                iVar.f7924f = true;
                activity.getWindow().getDecorView().setSystemUiVisibility(0);
                AbstractC0282m7.a(activity.getWindow(), false);
                H0 h0 = iVar.f7922d;
                if (h0 != null) {
                    iVar.a(h0);
                    return;
                }
                return;
            }
            return;
        }
        iVar.f7923e = i6;
        iVar.b();
    }

    @Override // f5.z
    public void g(int i6, double d6, double d7) {
        u uVar = (u) this.f7943L;
        if (uVar.l(i6)) {
            return;
        }
        l lVar = (l) uVar.h0.get(i6);
        if (lVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i6);
            return;
        }
        int k6 = uVar.k(d6);
        int k7 = uVar.k(d7);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lVar.getLayoutParams();
        layoutParams.topMargin = k6;
        layoutParams.leftMargin = k7;
        layoutParams.gravity = 51;
        lVar.setLayoutParams(layoutParams);
    }

    @Override // io.flutter.plugin.platform.k
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f7943L).getHeight();
    }

    @Override // io.flutter.plugin.platform.k
    public long getId() {
        return ((TextureRegistry$SurfaceProducer) this.f7943L).id();
    }

    @Override // io.flutter.plugin.platform.k
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f7943L).getSurface();
    }

    @Override // io.flutter.plugin.platform.k
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f7943L).getWidth();
    }

    public void h(EnumC0993p enumC0993p) {
        View decorView = ((i) this.f7943L).f7919a.getWindow().getDecorView();
        switch (AbstractC1062h.f7916a[enumC0993p.ordinal()]) {
            case 1:
                decorView.performHapticFeedback(0);
                return;
            case 2:
                decorView.performHapticFeedback(1);
                return;
            case 3:
                decorView.performHapticFeedback(3);
                return;
            case 4:
                decorView.performHapticFeedback(6);
                return;
            case 5:
                decorView.performHapticFeedback(4);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(16);
                    return;
                }
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(3);
                    return;
                }
                return;
            case 8:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(17);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // f5.z
    public void i(int i6, int i7) {
        U2.f fVar;
        switch (this.f7942H) {
            case 0:
                u uVar = (u) this.f7943L;
                if (i7 != 0 && i7 != 1) {
                    throw new IllegalStateException("Trying to set unknown direction value: " + i7 + "(view id: " + i6 + ")");
                }
                if (uVar.l(i6)) {
                    fVar = ((G) uVar.f7972c0.get(Integer.valueOf(i6))).a();
                } else {
                    j jVar = (j) uVar.f7974e0.get(i6);
                    if (jVar == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i6);
                        return;
                    }
                    fVar = ((C1081j) jVar).f8175X;
                }
                if (fVar == null) {
                    Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i6);
                    return;
                }
                fVar.setLayoutDirection(i7);
                return;
            default:
                j jVar2 = (j) ((t) this.f7943L).f7954b0.get(i6);
                if (jVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i6);
                    return;
                }
                U2.f fVar2 = ((C1081j) jVar2).f8175X;
                if (fVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i6);
                    return;
                }
                fVar2.setLayoutDirection(i7);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [io.flutter.plugin.platform.p, java.lang.Runnable] */
    @Override // f5.z
    public void j(f5.y yVar, final f5.w wVar) {
        k kVar;
        u uVar = (u) this.f7943L;
        int k6 = uVar.k(yVar.f7577b);
        int k7 = uVar.k(yVar.f7578c);
        int i6 = yVar.f7576a;
        if (uVar.l(i6)) {
            final float f2 = uVar.f();
            final G g6 = (G) uVar.f7972c0.get(Integer.valueOf(i6));
            io.flutter.plugin.editing.l lVar = uVar.f7969Z;
            if (lVar != null) {
                if (((io.flutter.plugin.editing.k) lVar.f7869e.f748b) == io.flutter.plugin.editing.k.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
                    lVar.f7879p = true;
                }
                SingleViewPresentation singleViewPresentation = g6.f7894a;
                if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                    g6.f7894a.getView().getClass();
                }
            }
            ?? r32 = new Runnable() { // from class: io.flutter.plugin.platform.p
                @Override // java.lang.Runnable
                public final void run() {
                    float f6;
                    u uVar2 = (u) q.this.f7943L;
                    io.flutter.plugin.editing.l lVar2 = uVar2.f7969Z;
                    G g7 = g6;
                    if (lVar2 != null) {
                        if (((io.flutter.plugin.editing.k) lVar2.f7869e.f748b) == io.flutter.plugin.editing.k.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
                            lVar2.f7879p = false;
                        }
                        SingleViewPresentation singleViewPresentation2 = g7.f7894a;
                        if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                            g7.f7894a.getView().getClass();
                        }
                    }
                    if (uVar2.f7965M == null) {
                        f6 = f2;
                    } else {
                        f6 = uVar2.f();
                    }
                    double d6 = f6;
                    int round = (int) Math.round(g7.f7899f.getWidth() / d6);
                    int round2 = (int) Math.round(g7.f7899f.getHeight() / d6);
                    io.flutter.plugin.common.a aVar = wVar.f7574L;
                    HashMap hashMap = new HashMap();
                    hashMap.put("width", Double.valueOf(round));
                    hashMap.put("height", Double.valueOf(round2));
                    aVar.a(hashMap);
                }
            };
            k kVar2 = g6.f7899f;
            if (k6 == kVar2.getWidth() && k7 == g6.f7899f.getHeight()) {
                g6.a().postDelayed(r32, 0L);
                return;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                U2.f a6 = g6.a();
                kVar2.c(k6, k7);
                g6.f7901h.resize(k6, k7, g6.f7897d);
                g6.f7901h.setSurface(kVar2.getSurface());
                a6.postDelayed(r32, 0L);
                return;
            }
            boolean isFocused = g6.a().isFocused();
            z detachState = g6.f7894a.detachState();
            g6.f7901h.setSurface(null);
            g6.f7901h.release();
            DisplayManager displayManager = (DisplayManager) g6.f7895b.getSystemService("display");
            kVar2.c(k6, k7);
            g6.f7901h = displayManager.createVirtualDisplay("flutter-vd#" + g6.f7898e, k6, k7, g6.f7897d, kVar2.getSurface(), 0, G.f7893i, null);
            U2.f a7 = g6.a();
            a7.addOnAttachStateChangeListener(new K(a7, (p) r32));
            SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(g6.f7895b, g6.f7901h.getDisplay(), g6.f7896c, detachState, g6.f7900g, isFocused);
            singleViewPresentation2.show();
            g6.f7894a.cancel();
            g6.f7894a = singleViewPresentation2;
            return;
        }
        j jVar = (j) uVar.f7974e0.get(i6);
        l lVar2 = (l) uVar.h0.get(i6);
        if (jVar != null && lVar2 != null) {
            if ((k6 > lVar2.getRenderTargetWidth() || k7 > lVar2.getRenderTargetHeight()) && (kVar = lVar2.f7930b0) != null) {
                kVar.c(k6, k7);
            }
            ViewGroup.LayoutParams layoutParams = lVar2.getLayoutParams();
            layoutParams.width = k6;
            layoutParams.height = k7;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 51;
            }
            lVar2.setLayoutParams(layoutParams);
            U2.f fVar = ((C1081j) jVar).f8175X;
            if (fVar != null) {
                ViewGroup.LayoutParams layoutParams2 = fVar.getLayoutParams();
                layoutParams2.width = k6;
                layoutParams2.height = k7;
                fVar.setLayoutParams(layoutParams2);
            }
            int round = (int) Math.round(lVar2.getRenderTargetWidth() / uVar.f());
            int round2 = (int) Math.round(lVar2.getRenderTargetHeight() / uVar.f());
            io.flutter.plugin.common.a aVar = wVar.f7574L;
            HashMap hashMap = new HashMap();
            hashMap.put("width", Double.valueOf(round));
            hashMap.put("height", Double.valueOf(round2));
            aVar.a(hashMap);
            return;
        }
        Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i6);
    }

    @Override // io.flutter.plugin.platform.k
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f7943L).release();
        this.f7943L = null;
    }

    @Override // io.flutter.plugin.platform.k
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f7943L).scheduleFrame();
    }

    @Override // f5.z
    public void u(f5.u uVar) {
        throw new IllegalStateException("Trying to create an HC++ platform view from within PlatformViewsController1. Request: " + uVar);
    }

    @Override // f5.z
    public void w(int i6) {
        U2.f fVar;
        switch (this.f7942H) {
            case 0:
                u uVar = (u) this.f7943L;
                if (uVar.l(i6)) {
                    fVar = ((G) uVar.f7972c0.get(Integer.valueOf(i6))).a();
                } else {
                    j jVar = (j) uVar.f7974e0.get(i6);
                    if (jVar == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i6);
                        return;
                    }
                    fVar = ((C1081j) jVar).f8175X;
                }
                if (fVar == null) {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i6);
                    return;
                }
                fVar.clearFocus();
                return;
            default:
                j jVar2 = (j) ((t) this.f7943L).f7954b0.get(i6);
                if (jVar2 == null) {
                    Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + i6);
                    return;
                }
                U2.f fVar2 = ((C1081j) jVar2).f8175X;
                if (fVar2 == null) {
                    Log.e("PlatformViewsController2", "Clearing focus on a null view with id: " + i6);
                    return;
                }
                fVar2.clearFocus();
                return;
        }
    }

    @Override // f5.z
    public void z(f5.v vVar) {
        switch (this.f7942H) {
            case 0:
                int i6 = vVar.f7558a;
                u uVar = (u) this.f7943L;
                float f2 = uVar.f7965M.getResources().getDisplayMetrics().density;
                if (uVar.l(i6)) {
                    G g6 = (G) uVar.f7972c0.get(Integer.valueOf(i6));
                    MotionEvent j = uVar.j(f2, vVar, true);
                    SingleViewPresentation singleViewPresentation = g6.f7894a;
                    if (singleViewPresentation != null) {
                        singleViewPresentation.dispatchTouchEvent(j);
                        return;
                    }
                    return;
                }
                j jVar = (j) uVar.f7974e0.get(i6);
                if (jVar == null) {
                    Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i6);
                    return;
                }
                U2.f fVar = ((C1081j) jVar).f8175X;
                if (fVar == null) {
                    Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i6);
                    return;
                }
                fVar.dispatchTouchEvent(uVar.j(f2, vVar, false));
                return;
            default:
                int i7 = vVar.f7558a;
                t tVar = (t) this.f7943L;
                float f6 = tVar.f7948M.getResources().getDisplayMetrics().density;
                j jVar2 = (j) tVar.f7954b0.get(i7);
                if (jVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i7);
                    return;
                }
                U2.f fVar2 = ((C1081j) jVar2).f8175X;
                if (fVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i7);
                    return;
                }
                long j6 = vVar.f7572p;
                int i8 = vVar.f7562e;
                MotionEvent X6 = tVar.f7956d0.X(new J(j6));
                List<List> list = (List) vVar.f7564g;
                ArrayList arrayList = new ArrayList();
                for (List list2 : list) {
                    MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                    pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                    pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                    pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                    double d6 = f6;
                    pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d6);
                    pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d6);
                    pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d6);
                    pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d6);
                    pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d6);
                    pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d6);
                    arrayList.add(pointerCoords);
                }
                MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i8]);
                if (X6 != null) {
                    if (pointerCoordsArr.length >= 1) {
                        X6.offsetLocation(pointerCoordsArr[0].x - X6.getX(), pointerCoordsArr[0].y - X6.getY());
                    }
                } else {
                    List<List> list3 = (List) vVar.f7563f;
                    ArrayList arrayList2 = new ArrayList();
                    for (List list4 : list3) {
                        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                        pointerProperties.id = ((Integer) list4.get(0)).intValue();
                        pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                        arrayList2.add(pointerProperties);
                    }
                    X6 = MotionEvent.obtain(vVar.f7559b.longValue(), vVar.f7560c.longValue(), vVar.f7561d, vVar.f7562e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i8]), pointerCoordsArr, vVar.f7565h, vVar.f7566i, vVar.j, vVar.f7567k, vVar.f7568l, vVar.f7569m, vVar.f7570n, vVar.f7571o);
                }
                fVar2.dispatchTouchEvent(X6);
                return;
        }
    }

    public q(int i6) {
        this.f7942H = i6;
        switch (i6) {
            case 4:
                return;
            default:
                this.f7943L = new HashMap();
                return;
        }
    }
}
