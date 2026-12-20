package N0;

import E0.C0580a;
import E0.L;
import E0.V;
import F0.h;
import F0.i;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends C0580a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f4836n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0067a f4837o = new C0067a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f4838p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f4843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f4844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f4845j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4839d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4840e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f4841f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f4842g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4846k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4847l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4848m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: N0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    public class C0067a implements N0.b.a<h> {
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    public class b {
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    public class c extends i {
        public c() {
        }

        @Override // F0.i
        public final h a(int i10) {
            return h.i(a.this.n(i10));
        }

        @Override // F0.i
        public final h b(int i10) {
            a aVar = a.this;
            int i11 = i10 == 2 ? aVar.f4846k : aVar.f4847l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i11);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002c  */
        @Override // F0.i
        public final boolean c(int i10, int i11, Bundle bundle) {
            int i12;
            a aVar = a.this;
            View view = aVar.f4844i;
            if (i10 == -1) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                return view.performAccessibilityAction(i11, bundle);
            }
            boolean z10 = true;
            if (i11 == 1) {
                return aVar.s(i10);
            }
            if (i11 == 2) {
                return aVar.j(i10);
            }
            if (i11 == 64) {
                AccessibilityManager accessibilityManager = aVar.f4843h;
                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i12 = aVar.f4846k) != i10) {
                    if (i12 != Integer.MIN_VALUE) {
                        aVar.f4846k = Integer.MIN_VALUE;
                        aVar.f4844i.invalidate();
                        aVar.t(i12, 65536);
                    }
                    aVar.f4846k = i10;
                    view.invalidate();
                    aVar.t(i10, RecognitionOptions.TEZ_CODE);
                } else {
                    z10 = false;
                }
            } else {
                if (i11 != 128) {
                    return aVar.o(i10, i11);
                }
                if (aVar.f4846k == i10) {
                    aVar.f4846k = Integer.MIN_VALUE;
                    view.invalidate();
                    aVar.t(i10, 65536);
                } else {
                    z10 = false;
                }
            }
            return z10;
        }
    }

    public a(@NonNull View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f4844i = view;
        this.f4843h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // E0.C0580a
    public final i b(View view) {
        if (this.f4845j == null) {
            this.f4845j = new c();
        }
        return this.f4845j;
    }

    @Override // E0.C0580a
    public final void d(View view, h hVar) {
        this.f1524a.onInitializeAccessibilityNodeInfo(view, hVar.f1943a);
        p(hVar);
    }

    public final boolean j(int i10) {
        if (this.f4847l != i10) {
            return false;
        }
        this.f4847l = Integer.MIN_VALUE;
        r(i10, false);
        t(i10, 8);
        return true;
    }

    @NonNull
    public final h k(int i10) {
        h hVarH = h.h();
        AccessibilityNodeInfo accessibilityNodeInfo = hVarH.f1943a;
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setFocusable(true);
        accessibilityNodeInfo.setClassName("android.view.View");
        Rect rect = f4836n;
        accessibilityNodeInfo.setBoundsInParent(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        View view = this.f4844i;
        accessibilityNodeInfo.setParent(view);
        q(i10, hVarH);
        if (hVarH.g() == null && accessibilityNodeInfo.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f4840e;
        hVarH.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfo.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfo.setPackageName(view.getContext().getPackageName());
        hVarH.f1944b = i10;
        accessibilityNodeInfo.setSource(view, i10);
        if (this.f4846k == i10) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
            hVarH.a(128);
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            hVarH.a(64);
        }
        boolean z10 = this.f4847l == i10;
        if (z10) {
            hVarH.a(2);
        } else if (accessibilityNodeInfo.isFocusable()) {
            hVarH.a(1);
        }
        accessibilityNodeInfo.setFocused(z10);
        int[] iArr = this.f4842g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f4839d;
        accessibilityNodeInfo.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            hVarH.f(rect3);
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f4841f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfo.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo.setVisibleToUser(true);
                    }
                }
            }
        }
        return hVarH;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code duplicated, block: B:114:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:68:0x0150  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a6  */
    public final boolean m(int i10, Rect rect) {
        int i11;
        int i12;
        Object obj;
        h hVar;
        int i13;
        Rect rect2;
        int i14;
        Rect rect3;
        int i15;
        h hVar2;
        int i16;
        int iD;
        int iE;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        p080f0.i iVar = new p080f0.i();
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            iVar.d(((Integer) arrayList.get(i17)).intValue(), k(((Integer) arrayList.get(i17)).intValue()));
        }
        int i18 = this.f4847l;
        int i19 = Integer.MIN_VALUE;
        h hVar3 = i18 == Integer.MIN_VALUE ? null : (h) iVar.c(i18);
        C0067a c0067a = f4837o;
        b bVar = f4838p;
        View view = this.f4844i;
        if (i10 == 1 || i10 == 2) {
            i11 = 0;
            i12 = -1;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            boolean z10 = view.getLayoutDirection() == 1;
            bVar.getClass();
            int i20 = iVar.f27217c;
            ArrayList arrayList2 = new ArrayList(i20);
            for (int i21 = 0; i21 < i20; i21++) {
                arrayList2.add((h) iVar.f27216b[i21]);
            }
            Collections.sort(arrayList2, new N0.b.C0068b(z10, c0067a));
            if (i10 == 1) {
                int size = arrayList2.size();
                if (hVar3 != null) {
                    size = arrayList2.indexOf(hVar3);
                }
                int i22 = size - 1;
                if (i22 >= 0) {
                    obj = arrayList2.get(i22);
                } else {
                    obj = null;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (hVar3 == null ? -1 : arrayList2.lastIndexOf(hVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            hVar = (h) obj;
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i23 = this.f4847l;
            if (i23 != Integer.MIN_VALUE) {
                n(i23).f(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i10 == 17) {
                        i12 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i10 == 33) {
                        i12 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i10 == 66) {
                        rect4.set(-1, 0, -1, height);
                        i12 = -1;
                    } else {
                        if (i10 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        rect4.set(0, -1, width, -1);
                        i12 = -1;
                    }
                }
                rect2 = new Rect(rect4);
                if (i10 != 17) {
                    i11 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i10 != 33) {
                    i11 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i10 != 66) {
                    i11 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i10 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i11 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                bVar.getClass();
                i14 = iVar.f27217c;
                rect3 = new Rect();
                hVar = null;
                for (i15 = i11; i15 < i14; i15++) {
                    hVar2 = (h) iVar.f27216b[i15];
                    if (hVar2 == hVar3) {
                        c0067a.getClass();
                        hVar2.f(rect3);
                        if (N0.b.c(i10, rect4, rect3)) {
                            if (N0.b.c(i10, rect4, rect2) || N0.b.a(i10, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                hVar = hVar2;
                            } else if (N0.b.a(i10, rect4, rect2, rect3)) {
                                int iD2 = N0.b.d(i10, rect4, rect3);
                                int iE2 = N0.b.e(i10, rect4, rect3);
                                i16 = (iE2 * iE2) + (iD2 * 13 * iD2);
                                iD = N0.b.d(i10, rect4, rect2);
                                iE = N0.b.e(i10, rect4, rect2);
                                if (i16 < (iE * iE) + (iD * 13 * iD)) {
                                    rect2.set(rect3);
                                    hVar = hVar2;
                                }
                            }
                        }
                    }
                }
            }
            i12 = -1;
            rect2 = new Rect(rect4);
            if (i10 != 17) {
                i11 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i10 != 33) {
                i11 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i10 != 66) {
                i11 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i10 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i11 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            bVar.getClass();
            i14 = iVar.f27217c;
            rect3 = new Rect();
            hVar = null;
            while (i15 < i14) {
                hVar2 = (h) iVar.f27216b[i15];
                if (hVar2 == hVar3) {
                    c0067a.getClass();
                    hVar2.f(rect3);
                    if (N0.b.c(i10, rect4, rect3)) {
                        if (N0.b.c(i10, rect4, rect2)) {
                            rect2.set(rect3);
                            hVar = hVar2;
                        } else if (N0.b.a(i10, rect4, rect2, rect3)) {
                            int iD3 = N0.b.d(i10, rect4, rect3);
                            int iE3 = N0.b.e(i10, rect4, rect3);
                            i16 = (iE3 * iE3) + (iD3 * 13 * iD3);
                            iD = N0.b.d(i10, rect4, rect2);
                            iE = N0.b.e(i10, rect4, rect2);
                            if (i16 < (iE * iE) + (iD * 13 * iD)) {
                                rect2.set(rect3);
                                hVar = hVar2;
                            }
                        }
                    }
                }
            }
        }
        h hVar4 = hVar;
        if (hVar4 != null) {
            int i24 = iVar.f27217c;
            int i25 = i11;
            while (true) {
                if (i25 >= i24) {
                    i13 = i12;
                    break;
                }
                if (iVar.f27216b[i25] == hVar4) {
                    i13 = i25;
                    break;
                }
                i25++;
            }
            i19 = iVar.f27215a[i13];
        }
        return s(i19);
    }

    @NonNull
    public final h n(int i10) {
        if (i10 != -1) {
            return k(i10);
        }
        View view = this.f4844i;
        h hVarJ = h.j(view);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        AccessibilityNodeInfo accessibilityNodeInfo = hVarJ.f1943a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfo.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            accessibilityNodeInfo.addChild(view, ((Integer) arrayList.get(i11)).intValue());
        }
        return hVarJ;
    }

    public abstract boolean o(int i10, int i11);

    public void p(@NonNull h hVar) {
    }

    public abstract void q(int i10, @NonNull h hVar);

    public void r(int i10, boolean z10) {
    }

    public final boolean s(int i10) {
        int i11;
        View view = this.f4844i;
        if ((!view.isFocused() && !view.requestFocus()) || (i11 = this.f4847l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            j(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f4847l = i10;
        r(i10, true);
        t(i10, 8);
        return true;
    }

    public final void t(int i10, int i11) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i10 == Integer.MIN_VALUE || !this.f4843h.isEnabled() || (parent = (view = this.f4844i).getParent()) == null) {
            return;
        }
        if (i10 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            h hVarN = n(i10);
            accessibilityEventObtain.getText().add(hVarN.g());
            AccessibilityNodeInfo accessibilityNodeInfo = hVarN.f1943a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            accessibilityEventObtain.setSource(view, i10);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
