package b0;

import D0.n;
import U.C0277b;
import U.L;
import V.g;
import a1.C0355g;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.gms.common.api.f;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import r2.AbstractC1195i;
import x.C1433k;

/* renamed from: b0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0418b extends C0277b {

    /* renamed from: n, reason: collision with root package name */
    public static final Rect f9304n = new Rect(f.API_PRIORITY_OTHER, f.API_PRIORITY_OTHER, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o, reason: collision with root package name */
    public static final Y7.b f9305o = new Y7.b(4);

    /* renamed from: p, reason: collision with root package name */
    public static final C0355g f9306p = new C0355g(4);

    /* renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f9311h;

    /* renamed from: i, reason: collision with root package name */
    public final Chip f9312i;

    /* renamed from: j, reason: collision with root package name */
    public C0417a f9313j;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f9307d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public final Rect f9308e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    public final Rect f9309f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    public final int[] f9310g = new int[2];

    /* renamed from: k, reason: collision with root package name */
    public int f9314k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    public AbstractC0418b(Chip chip) {
        this.f9312i = chip;
        this.f9311h = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap weakHashMap = L.f6624a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // U.C0277b
    public final n b(View view) {
        if (this.f9313j == null) {
            this.f9313j = new C0417a(this);
        }
        return this.f9313j;
    }

    @Override // U.C0277b
    public final void d(View view, g gVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f6665a;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((X3.d) this).f7416q;
        X3.f fVar = chip.f10352e;
        accessibilityNodeInfo.setCheckable(fVar != null && fVar.d0);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        accessibilityNodeInfo.setClassName(chip.getAccessibilityClassName());
        gVar.k(chip.getText());
    }

    public final boolean j(int i9) {
        if (this.l != i9) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        X3.d dVar = (X3.d) this;
        if (i9 == 1) {
            Chip chip = dVar.f7416q;
            chip.f10360z = false;
            chip.refreshDrawableState();
        }
        q(i9, 8);
        return true;
    }

    public final g k(int i9) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        g gVar = new g(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        obtain.setClassName("android.view.View");
        Rect rect = f9304n;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        Chip chip = this.f9312i;
        obtain.setParent(chip);
        o(i9, gVar);
        if (gVar.g() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f9308e;
        gVar.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        obtain.setPackageName(chip.getContext().getPackageName());
        gVar.f6902b = i9;
        obtain.setSource(chip, i9);
        if (this.f9314k == i9) {
            obtain.setAccessibilityFocused(true);
            gVar.a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            gVar.a(64);
        }
        boolean z8 = this.l == i9;
        if (z8) {
            gVar.a(2);
        } else if (obtain.isFocusable()) {
            gVar.a(1);
        }
        obtain.setFocused(z8);
        int[] iArr = this.f9310g;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.f9307d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            gVar.f(rect3);
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f9309f;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                obtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view = (View) parent;
                            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                break;
                            }
                            parent = view.getParent();
                        } else if (parent != null) {
                            obtain.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return gVar;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(int i9, Rect rect) {
        int i10;
        int i11;
        Object obj;
        g gVar;
        Object obj2;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        C1433k c1433k = new C1433k();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            c1433k.c(((Integer) arrayList.get(i15)).intValue(), k(((Integer) arrayList.get(i15)).intValue()));
        }
        int i16 = this.l;
        int i17 = Integer.MIN_VALUE;
        g gVar2 = i16 == Integer.MIN_VALUE ? null : (g) c1433k.b(i16);
        Y7.b bVar = f9305o;
        C0355g c0355g = f9306p;
        Chip chip = this.f9312i;
        if (i9 == 1 || i9 == 2) {
            i10 = 0;
            i11 = -1;
            WeakHashMap weakHashMap = L.f6624a;
            boolean z8 = chip.getLayoutDirection() == 1;
            c0355g.getClass();
            int i18 = c1433k.f17367c;
            ArrayList arrayList2 = new ArrayList(i18);
            for (int i19 = 0; i19 < i18; i19++) {
                arrayList2.add((g) c1433k.f17366b[i19]);
            }
            Collections.sort(arrayList2, new C0419c(z8, bVar));
            if (i9 == 1) {
                int size = arrayList2.size();
                if (gVar2 != null) {
                    size = arrayList2.indexOf(gVar2);
                }
                int i20 = size - 1;
                if (i20 >= 0) {
                    obj2 = arrayList2.get(i20);
                    obj = obj2;
                }
                obj = null;
            } else {
                if (i9 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int lastIndexOf = (gVar2 == null ? -1 : arrayList2.lastIndexOf(gVar2)) + 1;
                if (lastIndexOf < size2) {
                    obj2 = arrayList2.get(lastIndexOf);
                    obj = obj2;
                }
                obj = null;
            }
            gVar = (g) obj;
        } else {
            if (i9 != 17 && i9 != 33 && i9 != 66 && i9 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i21 = this.l;
            if (i21 != Integer.MIN_VALUE) {
                n(i21).f(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = chip.getWidth();
                int height = chip.getHeight();
                if (i9 == 17) {
                    i11 = -1;
                    rect2.set(width, 0, width, height);
                } else if (i9 == 33) {
                    i11 = -1;
                    rect2.set(0, height, width, height);
                } else if (i9 == 66) {
                    rect2.set(-1, 0, -1, height);
                    i11 = -1;
                } else {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                    i11 = -1;
                }
                Rect rect3 = new Rect(rect2);
                if (i9 != 17) {
                    i10 = 0;
                    rect3.offset(rect2.width() + 1, 0);
                } else if (i9 == 33) {
                    i10 = 0;
                    rect3.offset(0, rect2.height() + 1);
                } else if (i9 == 66) {
                    i10 = 0;
                    rect3.offset(-(rect2.width() + 1), 0);
                } else {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i10 = 0;
                    rect3.offset(0, -(rect2.height() + 1));
                }
                c0355g.getClass();
                i13 = c1433k.f17367c;
                Rect rect4 = new Rect();
                gVar = null;
                for (i14 = i10; i14 < i13; i14++) {
                    g gVar3 = (g) c1433k.f17366b[i14];
                    if (gVar3 != gVar2) {
                        bVar.getClass();
                        gVar3.f(rect4);
                        if (AbstractC1195i.l(i9, rect2, rect4)) {
                            if (AbstractC1195i.l(i9, rect2, rect3) && !AbstractC1195i.c(i9, rect2, rect4, rect3)) {
                                if (!AbstractC1195i.c(i9, rect2, rect3, rect4)) {
                                    int m = AbstractC1195i.m(i9, rect2, rect4);
                                    int n2 = AbstractC1195i.n(i9, rect2, rect4);
                                    int i22 = (n2 * n2) + (m * 13 * m);
                                    int m2 = AbstractC1195i.m(i9, rect2, rect3);
                                    int n5 = AbstractC1195i.n(i9, rect2, rect3);
                                    if (i22 >= (n5 * n5) + (m2 * 13 * m2)) {
                                    }
                                }
                            }
                            rect3.set(rect4);
                            gVar = gVar3;
                        }
                    }
                }
            }
            i11 = -1;
            Rect rect32 = new Rect(rect2);
            if (i9 != 17) {
            }
            c0355g.getClass();
            i13 = c1433k.f17367c;
            Rect rect42 = new Rect();
            gVar = null;
            while (i14 < i13) {
            }
        }
        g gVar4 = gVar;
        if (gVar4 != null) {
            int i23 = c1433k.f17367c;
            int i24 = i10;
            while (true) {
                if (i24 >= i23) {
                    i12 = i11;
                    break;
                }
                if (c1433k.f17366b[i24] == gVar4) {
                    i12 = i24;
                    break;
                }
                i24++;
            }
            i17 = c1433k.f17365a[i12];
        }
        return p(i17);
    }

    public final g n(int i9) {
        if (i9 != -1) {
            return k(i9);
        }
        Chip chip = this.f9312i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(chip);
        g gVar = new g(obtain);
        WeakHashMap weakHashMap = L.f6624a;
        chip.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            gVar.f6901a.addChild(chip, ((Integer) arrayList.get(i10)).intValue());
        }
        return gVar;
    }

    public abstract void o(int i9, g gVar);

    public final boolean p(int i9) {
        int i10;
        Chip chip = this.f9312i;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i10 = this.l) == i9) {
            return false;
        }
        if (i10 != Integer.MIN_VALUE) {
            j(i10);
        }
        if (i9 == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i9;
        X3.d dVar = (X3.d) this;
        if (i9 == 1) {
            Chip chip2 = dVar.f7416q;
            chip2.f10360z = true;
            chip2.refreshDrawableState();
        }
        q(i9, 8);
        return true;
    }

    public final void q(int i9, int i10) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i9 == Integer.MIN_VALUE || !this.f9311h.isEnabled() || (parent = (view = this.f9312i).getParent()) == null) {
            return;
        }
        if (i9 != -1) {
            obtain = AccessibilityEvent.obtain(i10);
            g n2 = n(i9);
            obtain.getText().add(n2.g());
            AccessibilityNodeInfo accessibilityNodeInfo = n2.f6901a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            obtain.setSource(view, i9);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i10);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
