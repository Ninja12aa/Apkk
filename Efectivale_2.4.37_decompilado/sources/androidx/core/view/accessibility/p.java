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
import androidx.core.os.BuildCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p {

    /* renamed from: d, reason: collision with root package name */
    private static int f2986d;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f2987a;

    /* renamed from: b, reason: collision with root package name */
    public int f2988b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f2989c = -1;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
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
        public static final a f2990e = new a(1, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f2991f = new a(2, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f2992g = new a(4, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f2993h = new a(8, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f2994i = new a(16, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f2995j = new a(32, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f2996k = new a(64, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f2997l = new a(128, null);

        /* renamed from: m, reason: collision with root package name */
        public static final a f2998m = new a(256, (CharSequence) null, AccessibilityViewCommand.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f2999n = new a(512, (CharSequence) null, AccessibilityViewCommand.b.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f3000o = new a(1024, (CharSequence) null, AccessibilityViewCommand.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f3001p = new a(2048, (CharSequence) null, AccessibilityViewCommand.c.class);

        /* renamed from: q, reason: collision with root package name */
        public static final a f3002q = new a(4096, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f3003r = new a(8192, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f3004s = new a(Http2.INITIAL_MAX_FRAME_SIZE, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f3005t = new a(32768, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f3006u = new a(65536, null);

        /* renamed from: v, reason: collision with root package name */
        public static final a f3007v = new a(131072, (CharSequence) null, AccessibilityViewCommand.g.class);

        /* renamed from: w, reason: collision with root package name */
        public static final a f3008w = new a(262144, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f3009x = new a(524288, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f3010y = new a(1048576, null);

        /* renamed from: z, reason: collision with root package name */
        public static final a f3011z = new a(2097152, (CharSequence) null, AccessibilityViewCommand.h.class);

        /* renamed from: a, reason: collision with root package name */
        final Object f3012a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3013b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f3014c;

        /* renamed from: d, reason: collision with root package name */
        protected final AccessibilityViewCommand f3015d;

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
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction24 = null;
            int i6 = Build.VERSION.SDK_INT;
            A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AccessibilityViewCommand.e.class);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            if (i6 >= 29) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            } else {
                accessibilityAction = null;
            }
            G = new a(accessibilityAction, R.id.accessibilityActionPageUp, null, null, null);
            if (i6 >= 29) {
                accessibilityAction23 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
                accessibilityAction2 = accessibilityAction23;
            } else {
                accessibilityAction2 = null;
            }
            H = new a(accessibilityAction2, R.id.accessibilityActionPageDown, null, null, null);
            if (i6 >= 29) {
                accessibilityAction22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
                accessibilityAction3 = accessibilityAction22;
            } else {
                accessibilityAction3 = null;
            }
            I = new a(accessibilityAction3, R.id.accessibilityActionPageLeft, null, null, null);
            if (i6 >= 29) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
                accessibilityAction4 = accessibilityAction21;
            } else {
                accessibilityAction4 = null;
            }
            J = new a(accessibilityAction4, R.id.accessibilityActionPageRight, null, null, null);
            K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            if (i6 >= 24) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
                accessibilityAction5 = accessibilityAction20;
            } else {
                accessibilityAction5 = null;
            }
            L = new a(accessibilityAction5, R.id.accessibilityActionSetProgress, null, null, AccessibilityViewCommand.f.class);
            if (i6 >= 26) {
                accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
            } else {
                accessibilityAction6 = null;
            }
            M = new a(accessibilityAction6, R.id.accessibilityActionMoveWindow, null, null, AccessibilityViewCommand.d.class);
            if (i6 >= 28) {
                accessibilityAction7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            } else {
                accessibilityAction7 = null;
            }
            N = new a(accessibilityAction7, R.id.accessibilityActionShowTooltip, null, null, null);
            if (i6 >= 28) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
                accessibilityAction8 = accessibilityAction19;
            } else {
                accessibilityAction8 = null;
            }
            O = new a(accessibilityAction8, R.id.accessibilityActionHideTooltip, null, null, null);
            if (i6 >= 30) {
                accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
                accessibilityAction9 = accessibilityAction18;
            } else {
                accessibilityAction9 = null;
            }
            P = new a(accessibilityAction9, R.id.accessibilityActionPressAndHold, null, null, null);
            if (i6 >= 30) {
                accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
                accessibilityAction10 = accessibilityAction17;
            } else {
                accessibilityAction10 = null;
            }
            Q = new a(accessibilityAction10, R.id.accessibilityActionImeEnter, null, null, null);
            if (i6 >= 32) {
                accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
                accessibilityAction11 = accessibilityAction16;
            } else {
                accessibilityAction11 = null;
            }
            R = new a(accessibilityAction11, R.id.ALT, null, null, null);
            if (i6 >= 32) {
                accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
                accessibilityAction12 = accessibilityAction15;
            } else {
                accessibilityAction12 = null;
            }
            S = new a(accessibilityAction12, R.id.CTRL, null, null, null);
            if (i6 >= 32) {
                accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
                accessibilityAction13 = accessibilityAction14;
            } else {
                accessibilityAction13 = null;
            }
            T = new a(accessibilityAction13, R.id.FUNCTION, null, null, null);
            if (i6 >= 33) {
                accessibilityAction24 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            }
            U = new a(accessibilityAction24, R.id.KEYCODE_0, null, null, null);
        }

        public a(int i6, CharSequence charSequence) {
            this(null, i6, charSequence, null, null);
        }

        public a a(CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            return new a(null, this.f3013b, charSequence, accessibilityViewCommand, this.f3014c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3012a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3012a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            String name;
            if (this.f3015d != null) {
                Class cls = this.f3014c;
                if (cls != null) {
                    try {
                        android.support.v4.media.session.a.a(cls.getDeclaredConstructor(null).newInstance(null));
                        throw null;
                    } catch (Exception e6) {
                        Class cls2 = this.f3014c;
                        if (cls2 == null) {
                            name = "null";
                        } else {
                            name = cls2.getName();
                        }
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e6);
                    }
                }
                return this.f3015d.a(view, null);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f3012a;
            if (obj2 == null) {
                if (aVar.f3012a != null) {
                    return false;
                }
                return true;
            }
            if (!obj2.equals(aVar.f3012a)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            Object obj = this.f3012a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public a(int i6, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            this(null, i6, charSequence, accessibilityViewCommand, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i6, CharSequence charSequence, Class cls) {
            this(null, i6, charSequence, null, cls);
        }

        a(Object obj, int i6, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand, Class cls) {
            this.f3013b = i6;
            this.f3015d = accessibilityViewCommand;
            if (obj == null) {
                this.f3012a = new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence);
            } else {
                this.f3012a = obj;
            }
            this.f3014c = cls;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        final Object f3016a;

        b(Object obj) {
            this.f3016a = obj;
        }

        public static b a(int i6, int i7, boolean z6) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z6));
        }

        public static b b(int i6, int i7, boolean z6, int i8) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z6, i8));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final Object f3017a;

        c(Object obj) {
            this.f3017a = obj;
        }

        public static c a(int i6, int i7, int i8, int i9, boolean z6, boolean z7) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z6, z7));
        }
    }

    private p(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f2987a = accessibilityNodeInfo;
    }

    private int A(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i6)).get())) {
                    return sparseArray.keyAt(i6);
                }
            }
        }
        int i7 = f2986d;
        f2986d = i7 + 1;
        return i7;
    }

    public static p D0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new p(accessibilityNodeInfo);
    }

    public static p O() {
        return D0(AccessibilityNodeInfo.obtain());
    }

    public static p P(View view) {
        return D0(AccessibilityNodeInfo.obtain(view));
    }

    public static p Q(p pVar) {
        return D0(AccessibilityNodeInfo.obtain(pVar.f2987a));
    }

    private void U(View view) {
        SparseArray v6 = v(view);
        if (v6 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < v6.size(); i6++) {
                if (((WeakReference) v6.valueAt(i6)).get() == null) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                v6.remove(((Integer) arrayList.get(i7)).intValue());
            }
        }
    }

    private void W(int i6, boolean z6) {
        Bundle s6 = s();
        if (s6 != null) {
            int i7 = s6.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z6) {
                i6 = 0;
            }
            s6.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i7);
        }
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i6) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i6));
    }

    private void g() {
        this.f2987a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f2987a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f2987a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f2987a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List h(String str) {
        ArrayList<Integer> integerArrayList = this.f2987a.getExtras().getIntegerArrayList(str);
        if (integerArrayList == null) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            this.f2987a.getExtras().putIntegerArrayList(str, arrayList);
            return arrayList;
        }
        return integerArrayList;
    }

    private static String j(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                switch (i6) {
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
                    case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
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
                        switch (i6) {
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
                                switch (i6) {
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
                                        switch (i6) {
                                            case R.id.accessibilityActionImeEnter:
                                                return "ACTION_IME_ENTER";
                                            case R.id.ALT:
                                                return "ACTION_DRAG_START";
                                            case R.id.CTRL:
                                                return "ACTION_DRAG_DROP";
                                            case R.id.FUNCTION:
                                                return "ACTION_DRAG_CANCEL";
                                            default:
                                                return "ACTION_UNKNOWN";
                                        }
                                }
                        }
                }
            }
            return "ACTION_CLEAR_FOCUS";
        }
        return "ACTION_FOCUS";
    }

    private boolean l(int i6) {
        Bundle s6 = s();
        if (s6 == null || (s6.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) != i6) {
            return false;
        }
        return true;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray t(View view) {
        SparseArray v6 = v(view);
        if (v6 == null) {
            SparseArray sparseArray = new SparseArray();
            view.setTag(p.c.I, sparseArray);
            return sparseArray;
        }
        return v6;
    }

    private SparseArray v(View view) {
        return (SparseArray) view.getTag(p.c.I);
    }

    private boolean z() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public void A0(View view) {
        this.f2987a.setTraversalAfter(view);
    }

    public boolean B() {
        return this.f2987a.isAccessibilityFocused();
    }

    public void B0(boolean z6) {
        this.f2987a.setVisibleToUser(z6);
    }

    public boolean C() {
        return this.f2987a.isCheckable();
    }

    public AccessibilityNodeInfo C0() {
        return this.f2987a;
    }

    public boolean D() {
        return this.f2987a.isChecked();
    }

    public boolean E() {
        return this.f2987a.isClickable();
    }

    public boolean F() {
        return this.f2987a.isEnabled();
    }

    public boolean G() {
        return this.f2987a.isFocusable();
    }

    public boolean H() {
        return this.f2987a.isFocused();
    }

    public boolean I() {
        return this.f2987a.isLongClickable();
    }

    public boolean J() {
        return this.f2987a.isPassword();
    }

    public boolean K() {
        return this.f2987a.isScrollable();
    }

    public boolean L() {
        return this.f2987a.isSelected();
    }

    public boolean M() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f2987a.isShowingHintText();
        }
        return l(4);
    }

    public boolean N() {
        return this.f2987a.isVisibleToUser();
    }

    public boolean R(int i6, Bundle bundle) {
        return this.f2987a.performAction(i6, bundle);
    }

    public void S() {
        this.f2987a.recycle();
    }

    public boolean T(a aVar) {
        return this.f2987a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3012a);
    }

    public void V(boolean z6) {
        this.f2987a.setAccessibilityFocused(z6);
    }

    public void X(Rect rect) {
        this.f2987a.setBoundsInParent(rect);
    }

    public void Y(Rect rect) {
        this.f2987a.setBoundsInScreen(rect);
    }

    public void Z(boolean z6) {
        this.f2987a.setCheckable(z6);
    }

    public void a(int i6) {
        this.f2987a.addAction(i6);
    }

    public void a0(boolean z6) {
        this.f2987a.setChecked(z6);
    }

    public void b(a aVar) {
        this.f2987a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3012a);
    }

    public void b0(CharSequence charSequence) {
        this.f2987a.setClassName(charSequence);
    }

    public void c(View view) {
        this.f2987a.addChild(view);
    }

    public void c0(boolean z6) {
        this.f2987a.setClickable(z6);
    }

    public void d(View view, int i6) {
        this.f2987a.addChild(view, i6);
    }

    public void d0(Object obj) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2987a;
        if (obj == null) {
            collectionInfo = null;
        } else {
            collectionInfo = (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f3016a;
        }
        accessibilityNodeInfo.setCollectionInfo(collectionInfo);
    }

    public void e0(Object obj) {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2987a;
        if (obj == null) {
            collectionItemInfo = null;
        } else {
            collectionItemInfo = (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f3017a;
        }
        accessibilityNodeInfo.setCollectionItemInfo(collectionItemInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2987a;
        if (accessibilityNodeInfo == null) {
            if (pVar.f2987a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(pVar.f2987a)) {
            return false;
        }
        if (this.f2989c == pVar.f2989c && this.f2988b == pVar.f2988b) {
            return true;
        }
        return false;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            U(view);
            ClickableSpan[] q6 = q(charSequence);
            if (q6 != null && q6.length > 0) {
                s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", p.c.f14273a);
                SparseArray t6 = t(view);
                for (int i6 = 0; i6 < q6.length; i6++) {
                    int A = A(q6[i6], t6);
                    t6.put(A, new WeakReference(q6[i6]));
                    e(q6[i6], (Spanned) charSequence, A);
                }
            }
        }
    }

    public void f0(CharSequence charSequence) {
        this.f2987a.setContentDescription(charSequence);
    }

    public void g0(boolean z6) {
        this.f2987a.setEnabled(z6);
    }

    public void h0(CharSequence charSequence) {
        this.f2987a.setError(charSequence);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2987a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f2987a.getActionList();
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(new a(actionList.get(i6)));
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public void i0(boolean z6) {
        this.f2987a.setFocusable(z6);
    }

    public void j0(boolean z6) {
        this.f2987a.setFocused(z6);
    }

    public int k() {
        return this.f2987a.getActions();
    }

    public void k0(boolean z6) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2987a.setHeading(z6);
        } else {
            W(2, z6);
        }
    }

    public void l0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2987a.setHintText(charSequence);
        } else {
            this.f2987a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public void m(Rect rect) {
        this.f2987a.getBoundsInParent(rect);
    }

    public void m0(View view) {
        this.f2987a.setLabelFor(view);
    }

    public void n(Rect rect) {
        this.f2987a.getBoundsInScreen(rect);
    }

    public void n0(int i6) {
        this.f2987a.setMaxTextLength(i6);
    }

    public int o() {
        return this.f2987a.getChildCount();
    }

    public void o0(CharSequence charSequence) {
        this.f2987a.setPackageName(charSequence);
    }

    public CharSequence p() {
        return this.f2987a.getClassName();
    }

    public void p0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2987a.setPaneTitle(charSequence);
        } else {
            this.f2987a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void q0(View view) {
        this.f2988b = -1;
        this.f2987a.setParent(view);
    }

    public CharSequence r() {
        return this.f2987a.getContentDescription();
    }

    public void r0(View view, int i6) {
        this.f2988b = i6;
        this.f2987a.setParent(view, i6);
    }

    public Bundle s() {
        return this.f2987a.getExtras();
    }

    public void s0(boolean z6) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2987a.setScreenReaderFocusable(z6);
        } else {
            W(1, z6);
        }
    }

    public void t0(boolean z6) {
        this.f2987a.setScrollable(z6);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb.append("; boundsInParent: " + rect);
        n(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(u());
        sb.append("; className: ");
        sb.append(p());
        sb.append("; text: ");
        sb.append(w());
        sb.append("; contentDescription: ");
        sb.append(r());
        sb.append("; viewId: ");
        sb.append(y());
        sb.append("; uniqueId: ");
        sb.append(x());
        sb.append("; checkable: ");
        sb.append(C());
        sb.append("; checked: ");
        sb.append(D());
        sb.append("; focusable: ");
        sb.append(G());
        sb.append("; focused: ");
        sb.append(H());
        sb.append("; selected: ");
        sb.append(L());
        sb.append("; clickable: ");
        sb.append(E());
        sb.append("; longClickable: ");
        sb.append(I());
        sb.append("; enabled: ");
        sb.append(F());
        sb.append("; password: ");
        sb.append(J());
        sb.append("; scrollable: " + K());
        sb.append("; [");
        List i6 = i();
        for (int i7 = 0; i7 < i6.size(); i7++) {
            a aVar = (a) i6.get(i7);
            String j6 = j(aVar.b());
            if (j6.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                j6 = aVar.c().toString();
            }
            sb.append(j6);
            if (i7 != i6.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.f2987a.getPackageName();
    }

    public void u0(boolean z6) {
        this.f2987a.setSelected(z6);
    }

    public void v0(boolean z6) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2987a.setShowingHintText(z6);
        } else {
            W(4, z6);
        }
    }

    public CharSequence w() {
        if (z()) {
            List h6 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List h7 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List h8 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List h9 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.f2987a.getText(), 0, this.f2987a.getText().length()));
            for (int i6 = 0; i6 < h6.size(); i6++) {
                spannableString.setSpan(new androidx.core.view.accessibility.a(((Integer) h9.get(i6)).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) h6.get(i6)).intValue(), ((Integer) h7.get(i6)).intValue(), ((Integer) h8.get(i6)).intValue());
            }
            return spannableString;
        }
        return this.f2987a.getText();
    }

    public void w0(View view) {
        this.f2989c = -1;
        this.f2987a.setSource(view);
    }

    public String x() {
        if (BuildCompat.d()) {
            return this.f2987a.getUniqueId();
        }
        return this.f2987a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void x0(View view, int i6) {
        this.f2989c = i6;
        this.f2987a.setSource(view, i6);
    }

    public String y() {
        return this.f2987a.getViewIdResourceName();
    }

    public void y0(CharSequence charSequence) {
        if (BuildCompat.b()) {
            this.f2987a.setStateDescription(charSequence);
        } else {
            this.f2987a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void z0(CharSequence charSequence) {
        this.f2987a.setText(charSequence);
    }
}
