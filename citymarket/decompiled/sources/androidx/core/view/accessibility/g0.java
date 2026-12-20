package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.j0;
import com.google.maps.android.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class g0 {

    /* renamed from: d, reason: collision with root package name */
    private static int f3008d;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f3009a;

    /* renamed from: b, reason: collision with root package name */
    public int f3010b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f3011c = -1;

    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;

        /* renamed from: e, reason: collision with root package name */
        public static final a f3012e = new a(1, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f3013f = new a(2, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f3014g = new a(4, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f3015h = new a(8, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f3016i = new a(16, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f3017j = new a(32, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f3018k = new a(64, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f3019l = new a(128, null);

        /* renamed from: m, reason: collision with root package name */
        public static final a f3020m = new a(256, (CharSequence) null, j0.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f3021n = new a(512, (CharSequence) null, j0.b.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f3022o = new a(1024, (CharSequence) null, j0.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f3023p = new a(2048, (CharSequence) null, j0.c.class);

        /* renamed from: q, reason: collision with root package name */
        public static final a f3024q = new a(4096, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f3025r = new a(8192, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f3026s = new a(16384, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f3027t = new a(32768, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f3028u = new a(65536, null);

        /* renamed from: v, reason: collision with root package name */
        public static final a f3029v = new a(131072, (CharSequence) null, j0.g.class);

        /* renamed from: w, reason: collision with root package name */
        public static final a f3030w = new a(262144, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f3031x = new a(524288, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f3032y = new a(1048576, null);

        /* renamed from: z, reason: collision with root package name */
        public static final a f3033z = new a(2097152, (CharSequence) null, j0.h.class);

        /* renamed from: a, reason: collision with root package name */
        final Object f3034a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3035b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f3036c;

        /* renamed from: d, reason: collision with root package name */
        protected final j0 f3037d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction22;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction23;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction24;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction25;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction26;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction27;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction28;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction29;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction30;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction31;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction32;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction33;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction34;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction35;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction36;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction37;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction38;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction39;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction40;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                accessibilityAction40 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
                accessibilityAction = accessibilityAction40;
            } else {
                accessibilityAction = null;
            }
            A = new a(accessibilityAction, R.id.accessibilityActionShowOnScreen, null, null, null);
            if (i10 >= 23) {
                accessibilityAction39 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
                accessibilityAction2 = accessibilityAction39;
            } else {
                accessibilityAction2 = null;
            }
            B = new a(accessibilityAction2, R.id.accessibilityActionScrollToPosition, null, null, j0.e.class);
            if (i10 >= 23) {
                accessibilityAction38 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
                accessibilityAction3 = accessibilityAction38;
            } else {
                accessibilityAction3 = null;
            }
            C = new a(accessibilityAction3, R.id.accessibilityActionScrollUp, null, null, null);
            if (i10 >= 23) {
                accessibilityAction37 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
                accessibilityAction4 = accessibilityAction37;
            } else {
                accessibilityAction4 = null;
            }
            D = new a(accessibilityAction4, R.id.accessibilityActionScrollLeft, null, null, null);
            if (i10 >= 23) {
                accessibilityAction36 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
                accessibilityAction5 = accessibilityAction36;
            } else {
                accessibilityAction5 = null;
            }
            E = new a(accessibilityAction5, R.id.accessibilityActionScrollDown, null, null, null);
            if (i10 >= 23) {
                accessibilityAction35 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
                accessibilityAction6 = accessibilityAction35;
            } else {
                accessibilityAction6 = null;
            }
            F = new a(accessibilityAction6, R.id.accessibilityActionScrollRight, null, null, null);
            if (i10 >= 29) {
                accessibilityAction34 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
                accessibilityAction7 = accessibilityAction34;
            } else {
                accessibilityAction7 = null;
            }
            G = new a(accessibilityAction7, R.id.accessibilityActionPageUp, null, null, null);
            if (i10 >= 29) {
                accessibilityAction33 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
                accessibilityAction8 = accessibilityAction33;
            } else {
                accessibilityAction8 = null;
            }
            H = new a(accessibilityAction8, R.id.accessibilityActionPageDown, null, null, null);
            if (i10 >= 29) {
                accessibilityAction32 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
                accessibilityAction9 = accessibilityAction32;
            } else {
                accessibilityAction9 = null;
            }
            I = new a(accessibilityAction9, R.id.accessibilityActionPageLeft, null, null, null);
            if (i10 >= 29) {
                accessibilityAction31 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
                accessibilityAction10 = accessibilityAction31;
            } else {
                accessibilityAction10 = null;
            }
            J = new a(accessibilityAction10, R.id.accessibilityActionPageRight, null, null, null);
            if (i10 >= 23) {
                accessibilityAction30 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
                accessibilityAction11 = accessibilityAction30;
            } else {
                accessibilityAction11 = null;
            }
            K = new a(accessibilityAction11, R.id.accessibilityActionContextClick, null, null, null);
            if (i10 >= 24) {
                accessibilityAction29 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
                accessibilityAction12 = accessibilityAction29;
            } else {
                accessibilityAction12 = null;
            }
            L = new a(accessibilityAction12, R.id.accessibilityActionSetProgress, null, null, j0.f.class);
            if (i10 >= 26) {
                accessibilityAction28 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
                accessibilityAction13 = accessibilityAction28;
            } else {
                accessibilityAction13 = null;
            }
            M = new a(accessibilityAction13, R.id.accessibilityActionMoveWindow, null, null, j0.d.class);
            if (i10 >= 28) {
                accessibilityAction27 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
                accessibilityAction14 = accessibilityAction27;
            } else {
                accessibilityAction14 = null;
            }
            N = new a(accessibilityAction14, R.id.accessibilityActionShowTooltip, null, null, null);
            if (i10 >= 28) {
                accessibilityAction26 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
                accessibilityAction15 = accessibilityAction26;
            } else {
                accessibilityAction15 = null;
            }
            O = new a(accessibilityAction15, R.id.accessibilityActionHideTooltip, null, null, null);
            if (i10 >= 30) {
                accessibilityAction25 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
                accessibilityAction16 = accessibilityAction25;
            } else {
                accessibilityAction16 = null;
            }
            P = new a(accessibilityAction16, R.id.accessibilityActionPressAndHold, null, null, null);
            if (i10 >= 30) {
                accessibilityAction24 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
                accessibilityAction17 = accessibilityAction24;
            } else {
                accessibilityAction17 = null;
            }
            Q = new a(accessibilityAction17, R.id.accessibilityActionImeEnter, null, null, null);
            if (i10 >= 32) {
                accessibilityAction23 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
                accessibilityAction18 = accessibilityAction23;
            } else {
                accessibilityAction18 = null;
            }
            R = new a(accessibilityAction18, R.id.accessibilityActionDragStart, null, null, null);
            if (i10 >= 32) {
                accessibilityAction22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
                accessibilityAction19 = accessibilityAction22;
            } else {
                accessibilityAction19 = null;
            }
            S = new a(accessibilityAction19, R.id.accessibilityActionDragDrop, null, null, null);
            if (i10 >= 32) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
                accessibilityAction20 = accessibilityAction21;
            } else {
                accessibilityAction20 = null;
            }
            T = new a(accessibilityAction20, R.id.accessibilityActionDragCancel, null, null, null);
            U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, j0 j0Var) {
            return new a(null, this.f3035b, charSequence, j0Var, this.f3036c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3034a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3034a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f3037d == null) {
                return false;
            }
            Class cls = this.f3036c;
            if (cls != null) {
                try {
                    android.support.v4.media.session.b.a(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    throw null;
                } catch (Exception e10) {
                    Class cls2 = this.f3036c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? BuildConfig.TRAVIS : cls2.getName()), e10);
                }
            }
            return this.f3037d.perform(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f3034a;
            Object obj3 = ((a) obj).f3034a;
            return obj2 == null ? obj3 == null : obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f3034a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public a(int i10, CharSequence charSequence, j0 j0Var) {
            this(null, i10, charSequence, j0Var, null);
        }

        private a(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i10, CharSequence charSequence, j0 j0Var, Class cls) {
            this.f3035b = i10;
            this.f3037d = j0Var;
            this.f3034a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence) : obj;
            this.f3036c = cls;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        final Object f3038a;

        b(Object obj) {
            this.f3038a = obj;
        }

        public static b a(int i10, int i11, boolean z10) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static b b(int i10, int i11, boolean z10, int i12) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final Object f3039a;

        c(Object obj) {
            this.f3039a = obj;
        }

        public static c a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        final Object f3040a;

        d(Object obj) {
            this.f3040a = obj;
        }

        public static d a(int i10, float f10, float f11, float f12) {
            return new d(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }
    }

    private g0(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3009a = accessibilityNodeInfo;
    }

    private int A(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i10)).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f3008d;
        f3008d = i11 + 1;
        return i11;
    }

    public static g0 H0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new g0(accessibilityNodeInfo);
    }

    public static g0 O() {
        return H0(AccessibilityNodeInfo.obtain());
    }

    public static g0 P(View view) {
        return H0(AccessibilityNodeInfo.obtain(view));
    }

    public static g0 Q(g0 g0Var) {
        return H0(AccessibilityNodeInfo.obtain(g0Var.f3009a));
    }

    private void U(View view) {
        SparseArray v10 = v(view);
        if (v10 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < v10.size(); i10++) {
                if (((WeakReference) v10.valueAt(i10)).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                v10.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private void W(int i10, boolean z10) {
        Bundle s10 = s();
        if (s10 != null) {
            int i11 = s10.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            s10.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    private void g() {
        this.f3009a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f3009a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f3009a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f3009a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List h(String str) {
        ArrayList<Integer> integerArrayList = this.f3009a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3009a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private static String j(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean l(int i10) {
        Bundle s10 = s();
        return s10 != null && (s10.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray t(View view) {
        SparseArray v10 = v(view);
        if (v10 != null) {
            return v10;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(w.c.I, sparseArray);
        return sparseArray;
    }

    private SparseArray v(View view) {
        return (SparseArray) view.getTag(w.c.I);
    }

    private boolean z() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public void A0(View view) {
        this.f3011c = -1;
        this.f3009a.setSource(view);
    }

    public boolean B() {
        return this.f3009a.isAccessibilityFocused();
    }

    public void B0(View view, int i10) {
        this.f3011c = i10;
        this.f3009a.setSource(view, i10);
    }

    public boolean C() {
        return this.f3009a.isCheckable();
    }

    public void C0(CharSequence charSequence) {
        if (androidx.core.os.a.b()) {
            this.f3009a.setStateDescription(charSequence);
        } else {
            this.f3009a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean D() {
        return this.f3009a.isChecked();
    }

    public void D0(CharSequence charSequence) {
        this.f3009a.setText(charSequence);
    }

    public boolean E() {
        return this.f3009a.isClickable();
    }

    public void E0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3009a.setTraversalAfter(view);
        }
    }

    public boolean F() {
        return this.f3009a.isEnabled();
    }

    public void F0(boolean z10) {
        this.f3009a.setVisibleToUser(z10);
    }

    public boolean G() {
        return this.f3009a.isFocusable();
    }

    public AccessibilityNodeInfo G0() {
        return this.f3009a;
    }

    public boolean H() {
        return this.f3009a.isFocused();
    }

    public boolean I() {
        return this.f3009a.isLongClickable();
    }

    public boolean J() {
        return this.f3009a.isPassword();
    }

    public boolean K() {
        return this.f3009a.isScrollable();
    }

    public boolean L() {
        return this.f3009a.isSelected();
    }

    public boolean M() {
        boolean isShowingHintText;
        if (Build.VERSION.SDK_INT < 26) {
            return l(4);
        }
        isShowingHintText = this.f3009a.isShowingHintText();
        return isShowingHintText;
    }

    public boolean N() {
        return this.f3009a.isVisibleToUser();
    }

    public boolean R(int i10, Bundle bundle) {
        return this.f3009a.performAction(i10, bundle);
    }

    public void S() {
        this.f3009a.recycle();
    }

    public boolean T(a aVar) {
        return this.f3009a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3034a);
    }

    public void V(boolean z10) {
        this.f3009a.setAccessibilityFocused(z10);
    }

    public void X(Rect rect) {
        this.f3009a.setBoundsInParent(rect);
    }

    public void Y(Rect rect) {
        this.f3009a.setBoundsInScreen(rect);
    }

    public void Z(boolean z10) {
        this.f3009a.setCanOpenPopup(z10);
    }

    public void a(int i10) {
        this.f3009a.addAction(i10);
    }

    public void a0(boolean z10) {
        this.f3009a.setCheckable(z10);
    }

    public void b(a aVar) {
        this.f3009a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3034a);
    }

    public void b0(boolean z10) {
        this.f3009a.setChecked(z10);
    }

    public void c(View view) {
        this.f3009a.addChild(view);
    }

    public void c0(CharSequence charSequence) {
        this.f3009a.setClassName(charSequence);
    }

    public void d(View view, int i10) {
        this.f3009a.addChild(view, i10);
    }

    public void d0(boolean z10) {
        this.f3009a.setClickable(z10);
    }

    public void e0(Object obj) {
        this.f3009a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f3038a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3009a;
        if (accessibilityNodeInfo == null) {
            if (g0Var.f3009a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(g0Var.f3009a)) {
            return false;
        }
        return this.f3011c == g0Var.f3011c && this.f3010b == g0Var.f3010b;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            U(view);
            ClickableSpan[] q10 = q(charSequence);
            if (q10 == null || q10.length <= 0) {
                return;
            }
            s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", w.c.f35312a);
            SparseArray t10 = t(view);
            for (int i10 = 0; i10 < q10.length; i10++) {
                int A = A(q10[i10], t10);
                t10.put(A, new WeakReference(q10[i10]));
                e(q10[i10], (Spanned) charSequence, A);
            }
        }
    }

    public void f0(Object obj) {
        this.f3009a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f3039a);
    }

    public void g0(CharSequence charSequence) {
        this.f3009a.setContentDescription(charSequence);
    }

    public void h0(boolean z10) {
        this.f3009a.setDismissable(z10);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3009a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f3009a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public void i0(boolean z10) {
        this.f3009a.setEnabled(z10);
    }

    public void j0(CharSequence charSequence) {
        this.f3009a.setError(charSequence);
    }

    public int k() {
        return this.f3009a.getActions();
    }

    public void k0(boolean z10) {
        this.f3009a.setFocusable(z10);
    }

    public void l0(boolean z10) {
        this.f3009a.setFocused(z10);
    }

    public void m(Rect rect) {
        this.f3009a.getBoundsInParent(rect);
    }

    public void m0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3009a.setHeading(z10);
        } else {
            W(2, z10);
        }
    }

    public void n(Rect rect) {
        this.f3009a.getBoundsInScreen(rect);
    }

    public void n0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3009a.setHintText(charSequence);
        } else {
            this.f3009a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public int o() {
        return this.f3009a.getChildCount();
    }

    public void o0(boolean z10) {
        this.f3009a.setLongClickable(z10);
    }

    public CharSequence p() {
        return this.f3009a.getClassName();
    }

    public void p0(int i10) {
        this.f3009a.setMaxTextLength(i10);
    }

    public void q0(CharSequence charSequence) {
        this.f3009a.setPackageName(charSequence);
    }

    public CharSequence r() {
        return this.f3009a.getContentDescription();
    }

    public void r0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3009a.setPaneTitle(charSequence);
        } else {
            this.f3009a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public Bundle s() {
        return this.f3009a.getExtras();
    }

    public void s0(View view) {
        this.f3010b = -1;
        this.f3009a.setParent(view);
    }

    public void t0(View view, int i10) {
        this.f3010b = i10;
        this.f3009a.setParent(view, i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb2.append("; boundsInParent: " + rect);
        n(rect);
        sb2.append("; boundsInScreen: " + rect);
        sb2.append("; packageName: ");
        sb2.append(u());
        sb2.append("; className: ");
        sb2.append(p());
        sb2.append("; text: ");
        sb2.append(w());
        sb2.append("; contentDescription: ");
        sb2.append(r());
        sb2.append("; viewId: ");
        sb2.append(y());
        sb2.append("; uniqueId: ");
        sb2.append(x());
        sb2.append("; checkable: ");
        sb2.append(C());
        sb2.append("; checked: ");
        sb2.append(D());
        sb2.append("; focusable: ");
        sb2.append(G());
        sb2.append("; focused: ");
        sb2.append(H());
        sb2.append("; selected: ");
        sb2.append(L());
        sb2.append("; clickable: ");
        sb2.append(E());
        sb2.append("; longClickable: ");
        sb2.append(I());
        sb2.append("; enabled: ");
        sb2.append(F());
        sb2.append("; password: ");
        sb2.append(J());
        sb2.append("; scrollable: " + K());
        sb2.append("; [");
        List i10 = i();
        for (int i11 = 0; i11 < i10.size(); i11++) {
            a aVar = (a) i10.get(i11);
            String j10 = j(aVar.b());
            if (j10.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                j10 = aVar.c().toString();
            }
            sb2.append(j10);
            if (i11 != i10.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public CharSequence u() {
        return this.f3009a.getPackageName();
    }

    public void u0(d dVar) {
        this.f3009a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f3040a);
    }

    public void v0(CharSequence charSequence) {
        this.f3009a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public CharSequence w() {
        if (!z()) {
            return this.f3009a.getText();
        }
        List h10 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List h11 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List h12 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List h13 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3009a.getText(), 0, this.f3009a.getText().length()));
        for (int i10 = 0; i10 < h10.size(); i10++) {
            spannableString.setSpan(new androidx.core.view.accessibility.a(((Integer) h13.get(i10)).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) h10.get(i10)).intValue(), ((Integer) h11.get(i10)).intValue(), ((Integer) h12.get(i10)).intValue());
        }
        return spannableString;
    }

    public void w0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3009a.setScreenReaderFocusable(z10);
        } else {
            W(1, z10);
        }
    }

    public String x() {
        String uniqueId;
        if (!androidx.core.os.a.d()) {
            return this.f3009a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
        }
        uniqueId = this.f3009a.getUniqueId();
        return uniqueId;
    }

    public void x0(boolean z10) {
        this.f3009a.setScrollable(z10);
    }

    public String y() {
        return this.f3009a.getViewIdResourceName();
    }

    public void y0(boolean z10) {
        this.f3009a.setSelected(z10);
    }

    public void z0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3009a.setShowingHintText(z10);
        } else {
            W(4, z10);
        }
    }
}
