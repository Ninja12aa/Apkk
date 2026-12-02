package io.flutter.view;

import O3.y;
import android.R;
import android.content.ContentResolver;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.flutter.embedding.engine.FlutterJNI;
import io.sentry.k1;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final View f8428a;

    /* renamed from: b, reason: collision with root package name */
    public final e3.m f8429b;

    /* renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f8430c;

    /* renamed from: d, reason: collision with root package name */
    public final AccessibilityViewEmbedder f8431d;

    /* renamed from: e, reason: collision with root package name */
    public final io.flutter.plugin.platform.m f8432e;

    /* renamed from: f, reason: collision with root package name */
    public final ContentResolver f8433f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f8434g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f8435h;

    /* renamed from: i, reason: collision with root package name */
    public j f8436i;
    public Integer j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f8437k;

    /* renamed from: l, reason: collision with root package name */
    public int f8438l;

    /* renamed from: m, reason: collision with root package name */
    public String f8439m;

    /* renamed from: n, reason: collision with root package name */
    public j f8440n;

    /* renamed from: o, reason: collision with root package name */
    public j f8441o;

    /* renamed from: p, reason: collision with root package name */
    public j f8442p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f8443q;

    /* renamed from: r, reason: collision with root package name */
    public int f8444r;

    /* renamed from: s, reason: collision with root package name */
    public Q3.c f8445s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8446t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8447u;

    /* renamed from: v, reason: collision with root package name */
    public final a f8448v;

    /* renamed from: w, reason: collision with root package name */
    public final c f8449w;

    /* renamed from: x, reason: collision with root package name */
    public final b f8450x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f8426y = ((f.SCROLL_RIGHT.value | f.SCROLL_LEFT.value) | f.SCROLL_UP.value) | f.SCROLL_DOWN.value;

    /* renamed from: z, reason: collision with root package name */
    public static final int f8427z = ((((((((((h.HAS_CHECKED_STATE.value | h.IS_CHECKED.value) | h.IS_SELECTED.value) | h.IS_TEXT_FIELD.value) | h.IS_FOCUSED.value) | h.HAS_ENABLED_STATE.value) | h.IS_ENABLED.value) | h.IS_IN_MUTUALLY_EXCLUSIVE_GROUP.value) | h.HAS_TOGGLED_STATE.value) | h.IS_TOGGLED.value) | h.IS_FOCUSABLE.value) | h.IS_SLIDER.value;

    /* renamed from: A, reason: collision with root package name */
    public static final int f8425A = (f.DID_GAIN_ACCESSIBILITY_FOCUS.value & f.DID_LOSE_ACCESSIBILITY_FOCUS.value) & f.SHOW_ON_SCREEN.value;

    public k(View view, e3.m mVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.m mVar2) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f8434g = new HashMap();
        this.f8435h = new HashMap();
        this.f8438l = 0;
        this.f8443q = new ArrayList();
        this.f8444r = 0;
        this.f8446t = false;
        this.f8447u = false;
        io.flutter.plugin.editing.a aVar = new io.flutter.plugin.editing.a(2, this);
        a aVar2 = new a(this);
        this.f8448v = aVar2;
        b bVar = new b(this, new Handler());
        this.f8450x = bVar;
        this.f8428a = view;
        this.f8429b = mVar;
        this.f8430c = accessibilityManager;
        this.f8433f = contentResolver;
        this.f8431d = accessibilityViewEmbedder;
        this.f8432e = mVar2;
        mVar.f7336L = aVar;
        ((FlutterJNI) mVar.f7338Q).setAccessibilityDelegate(aVar);
        aVar2.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(aVar2);
        c cVar = new c(this, accessibilityManager);
        this.f8449w = cVar;
        cVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(cVar);
        this.f8438l |= e.NO_ANNOUNCE.value;
        bVar.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, bVar);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            int i6 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i6 != Integer.MAX_VALUE && i6 >= 300) {
                this.f8438l |= e.BOLD_TEXT.value;
            } else {
                this.f8438l &= ~e.BOLD_TEXT.value;
            }
            ((FlutterJNI) mVar.f7338Q).setAccessibilityFeatures(this.f8438l);
        }
        mVar2.c(this);
    }

    public static String d(ByteBuffer byteBuffer, String[] strArr) {
        int i6 = byteBuffer.getInt();
        if (i6 == -1) {
            return null;
        }
        return strArr[i6];
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f8431d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType != 8) {
            if (eventType != 128) {
                if (eventType != 32768) {
                    if (eventType == 65536) {
                        this.f8437k = null;
                        this.j = null;
                        return true;
                    }
                    return true;
                }
                this.j = recordFlutterId;
                this.f8436i = null;
                return true;
            }
            this.f8442p = null;
            return true;
        }
        this.f8437k = recordFlutterId;
        this.f8440n = null;
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [io.flutter.view.g, java.lang.Object] */
    public final g b(int i6) {
        Integer valueOf = Integer.valueOf(i6);
        HashMap hashMap = this.f8435h;
        g gVar = (g) hashMap.get(valueOf);
        if (gVar == null) {
            ?? obj = new Object();
            obj.f8365c = -1;
            obj.f8364b = i6;
            obj.f8363a = 267386881 + i6;
            hashMap.put(Integer.valueOf(i6), obj);
            return obj;
        }
        return gVar;
    }

    public final j c(int i6) {
        Integer valueOf = Integer.valueOf(i6);
        HashMap hashMap = this.f8434g;
        j jVar = (j) hashMap.get(valueOf);
        if (jVar == null) {
            j jVar2 = new j(this);
            jVar2.f8396b = i6;
            hashMap.put(Integer.valueOf(i6), jVar2);
            return jVar2;
        }
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v34, types: [java.lang.Object, O3.y] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object, O3.y] */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.lang.Object, O3.y] */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
        boolean z3;
        boolean h6;
        boolean z4;
        Object[] objArr;
        boolean z6;
        String str;
        Object[] objArr2;
        float parseFloat;
        String str2;
        float parseFloat2;
        int i7;
        int length;
        int i8;
        boolean z7;
        boolean z8;
        boolean z9 = true;
        j(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f8431d;
        if (i6 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i6);
        }
        HashMap hashMap = this.f8434g;
        View view = this.f8428a;
        if (i6 == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(obtain);
            if (hashMap.containsKey(0)) {
                obtain.addChild(view, 0);
            }
            obtain.setImportantForAccessibility(false);
            return obtain;
        }
        j jVar = (j) hashMap.get(Integer.valueOf(i6));
        if (jVar != null) {
            int i9 = jVar.f8408i;
            io.flutter.plugin.platform.m mVar = this.f8432e;
            if (i9 != -1 && mVar.l(i9)) {
                U2.f s6 = mVar.s(jVar.f8408i);
                if (s6 != null) {
                    return accessibilityViewEmbedder.getRootNode(s6, jVar.f8396b, jVar.f8405f0);
                }
            } else {
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(view, i6);
                if (jVar.h(h.SCOPES_ROUTE) || (j.b(jVar) == null && (jVar.f8400d & (~f8425A)) == 0)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                obtain2.setImportantForAccessibility(z3);
                CharSequence charSequence = "";
                obtain2.setViewIdResourceName("");
                String str3 = jVar.f8413o;
                if (str3 != null) {
                    obtain2.setViewIdResourceName(str3);
                }
                obtain2.setPackageName(view.getContext().getPackageName());
                obtain2.setClassName("android.view.View");
                obtain2.setSource(view, i6);
                obtain2.setFocusable(jVar.j());
                j jVar2 = this.f8440n;
                if (jVar2 != null) {
                    if (jVar2.f8396b == i6) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    obtain2.setFocused(z8);
                }
                j jVar3 = this.f8436i;
                if (jVar3 != null) {
                    if (jVar3.f8396b == i6) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    obtain2.setAccessibilityFocused(z7);
                }
                if (jVar.h(h.IS_TEXT_FIELD)) {
                    obtain2.setPassword(jVar.h(h.IS_OBSCURED));
                    if (!jVar.h(h.IS_READ_ONLY)) {
                        obtain2.setClassName("android.widget.EditText");
                    }
                    obtain2.setEditable(!jVar.h(r12));
                    int i10 = jVar.f8406g;
                    if (i10 != -1 && (i8 = jVar.f8407h) != -1) {
                        obtain2.setTextSelection(i10, i8);
                    }
                    j jVar4 = this.f8436i;
                    if (jVar4 != null && jVar4.f8396b == i6) {
                        obtain2.setLiveRegion(1);
                    }
                    if (j.a(jVar, f.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                        obtain2.addAction(RecognitionOptions.QR_CODE);
                        i7 = 1;
                    } else {
                        i7 = 0;
                    }
                    if (j.a(jVar, f.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                        obtain2.addAction(RecognitionOptions.UPC_A);
                        i7 = 1;
                    }
                    if (j.a(jVar, f.MOVE_CURSOR_FORWARD_BY_WORD)) {
                        obtain2.addAction(RecognitionOptions.QR_CODE);
                        i7 |= 2;
                    }
                    if (j.a(jVar, f.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                        obtain2.addAction(RecognitionOptions.UPC_A);
                        i7 |= 2;
                    }
                    obtain2.setMovementGranularities(i7);
                    if (jVar.f8402e >= 0) {
                        String str4 = jVar.f8416r;
                        if (str4 == null) {
                            length = 0;
                        } else {
                            length = str4.length();
                        }
                        obtain2.setMaxTextLength((length - jVar.f8404f) + jVar.f8402e);
                    }
                }
                if (j.a(jVar, f.SET_SELECTION)) {
                    obtain2.addAction(131072);
                }
                if (j.a(jVar, f.COPY)) {
                    obtain2.addAction(16384);
                }
                if (j.a(jVar, f.CUT)) {
                    obtain2.addAction(65536);
                }
                if (j.a(jVar, f.PASTE)) {
                    obtain2.addAction(RecognitionOptions.TEZ_CODE);
                }
                if (j.a(jVar, f.SET_TEXT)) {
                    obtain2.addAction(2097152);
                }
                if (jVar.h(h.IS_BUTTON)) {
                    h6 = true;
                } else {
                    String str5 = jVar.f8368A;
                    if (str5 != null && !str5.isEmpty()) {
                        h6 = false;
                    } else {
                        h6 = jVar.h(h.IS_LINK);
                    }
                }
                if (h6) {
                    obtain2.setClassName("android.widget.Button");
                }
                if (jVar.h(h.IS_IMAGE)) {
                    obtain2.setClassName(k1.IMAGE_VIEW_CLASS_NAME);
                }
                int i11 = 3;
                if (i.values()[jVar.f8372E].ordinal() == 23) {
                    obtain2.setClassName("android.widget.ProgressBar");
                    if (jVar.f8416r != null) {
                        String str6 = jVar.f8370C;
                        try {
                            if (str6 != null) {
                                try {
                                    parseFloat = Float.parseFloat(str6);
                                } catch (NumberFormatException unused) {
                                }
                                str2 = jVar.f8371D;
                                if (str2 != null) {
                                    try {
                                        parseFloat2 = Float.parseFloat(str2);
                                    } catch (NumberFormatException unused2) {
                                    }
                                    obtain2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, parseFloat, parseFloat2, Float.parseFloat(jVar.f8416r)));
                                }
                                parseFloat2 = Float.POSITIVE_INFINITY;
                                obtain2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, parseFloat, parseFloat2, Float.parseFloat(jVar.f8416r)));
                            }
                            obtain2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, parseFloat, parseFloat2, Float.parseFloat(jVar.f8416r)));
                        } catch (NumberFormatException unused3) {
                            if (Build.VERSION.SDK_INT >= 36) {
                                obtain2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(3, 0.0f, 0.0f, 0.0f));
                            } else {
                                obtain2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                            }
                        }
                        parseFloat = Float.NEGATIVE_INFINITY;
                        str2 = jVar.f8371D;
                        if (str2 != null) {
                        }
                        parseFloat2 = Float.POSITIVE_INFINITY;
                    }
                }
                if (j.a(jVar, f.DISMISS)) {
                    obtain2.setDismissable(true);
                    obtain2.addAction(1048576);
                }
                j jVar5 = jVar.f8389V;
                if (jVar5 != null) {
                    obtain2.setParent(view, jVar5.f8396b);
                } else {
                    obtain2.setParent(view);
                }
                int i12 = jVar.f8374G;
                if (i12 != -1) {
                    obtain2.setTraversalAfter(view, i12);
                }
                Rect rect = jVar.f8405f0;
                j jVar6 = jVar.f8389V;
                if (jVar6 != null) {
                    Rect rect2 = jVar6.f8405f0;
                    Rect rect3 = new Rect(rect);
                    rect3.offset(-rect2.left, -rect2.top);
                    obtain2.setBoundsInParent(rect3);
                } else {
                    obtain2.setBoundsInParent(rect);
                }
                Rect rect4 = new Rect(rect);
                int i13 = 2;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rect4.offset(iArr[0], iArr[1]);
                obtain2.setBoundsInScreen(rect4);
                obtain2.setVisibleToUser(true);
                if (jVar.h(h.HAS_ENABLED_STATE) && !jVar.h(h.IS_ENABLED)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                obtain2.setEnabled(z4);
                if (j.a(jVar, f.TAP)) {
                    if (jVar.f8393Z != null) {
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jVar.f8393Z.f8367e));
                        obtain2.setClickable(true);
                    } else {
                        obtain2.addAction(16);
                        obtain2.setClickable(true);
                    }
                } else if (jVar.h(h.IS_SLIDER)) {
                    obtain2.addAction(16);
                    obtain2.setClickable(true);
                }
                if (j.a(jVar, f.LONG_PRESS)) {
                    if (jVar.f8395a0 != null) {
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, jVar.f8395a0.f8367e));
                        obtain2.setLongClickable(true);
                    } else {
                        obtain2.addAction(32);
                        obtain2.setLongClickable(true);
                    }
                }
                f fVar = f.SCROLL_LEFT;
                if (j.a(jVar, fVar) || j.a(jVar, f.SCROLL_UP) || j.a(jVar, f.SCROLL_RIGHT) || j.a(jVar, f.SCROLL_DOWN)) {
                    obtain2.setScrollable(true);
                    if (jVar.h(h.HAS_IMPLICIT_SCROLLING)) {
                        if (!j.a(jVar, fVar) && !j.a(jVar, f.SCROLL_RIGHT)) {
                            obtain2.setClassName("android.widget.ScrollView");
                        } else {
                            obtain2.setClassName("android.widget.HorizontalScrollView");
                        }
                    }
                }
                if (k(jVar)) {
                    if (!j.a(jVar, fVar) && !j.a(jVar, f.SCROLL_RIGHT)) {
                        if (Build.VERSION.SDK_INT < 33) {
                            obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(jVar.j, 1, false));
                        } else {
                            obtain2.setCollectionInfo(new AccessibilityNodeInfo.CollectionInfo(jVar.j, 1, false));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, jVar.j, false));
                    } else {
                        obtain2.setCollectionInfo(new AccessibilityNodeInfo.CollectionInfo(1, jVar.j, false));
                    }
                }
                j jVar7 = jVar.f8389V;
                if (jVar7 != null && k(jVar7) && jVar.f8389V.h(h.HAS_IMPLICIT_SCROLLING)) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (objArr != false) {
                    j jVar8 = jVar.f8389V;
                    ArrayList arrayList = jVar8.f8390W;
                    if (!j.a(jVar8, fVar) && !j.a(jVar8, f.SCROLL_RIGHT)) {
                        objArr2 = true;
                    } else {
                        objArr2 = false;
                    }
                    int indexOf = arrayList.indexOf(jVar);
                    if (objArr2 != false) {
                        if (Build.VERSION.SDK_INT < 33) {
                            obtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(indexOf, 1, 0, 1, jVar.h(h.IS_HEADER)));
                        } else {
                            obtain2.setCollectionItemInfo(new AccessibilityNodeInfo.CollectionItemInfo(indexOf, 1, 0, 1, jVar.h(h.IS_HEADER)));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        obtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, indexOf, 1, jVar.h(h.IS_HEADER)));
                    } else {
                        obtain2.setCollectionItemInfo(new AccessibilityNodeInfo.CollectionItemInfo(0, 1, indexOf, 1, jVar.h(h.IS_HEADER)));
                    }
                }
                if (j.a(jVar, fVar) || j.a(jVar, f.SCROLL_UP)) {
                    obtain2.addAction(RecognitionOptions.AZTEC);
                }
                if (j.a(jVar, f.SCROLL_RIGHT) || j.a(jVar, f.SCROLL_DOWN)) {
                    obtain2.addAction(8192);
                }
                f fVar2 = f.INCREASE;
                if (j.a(jVar, fVar2) || j.a(jVar, f.DECREASE)) {
                    obtain2.setClassName("android.widget.SeekBar");
                    if (j.a(jVar, fVar2)) {
                        obtain2.addAction(RecognitionOptions.AZTEC);
                    }
                    if (j.a(jVar, f.DECREASE)) {
                        obtain2.addAction(8192);
                    }
                }
                if (jVar.h(h.IS_LIVE_REGION)) {
                    obtain2.setLiveRegion(1);
                }
                if (jVar.h(h.IS_TEXT_FIELD)) {
                    ?? obj = new Object();
                    obj.f3284H = jVar.f8416r;
                    obj.f3285L = jVar.f8417s;
                    obj.f3286M = jVar.d();
                    obtain2.setText(obj.l());
                    if (Build.VERSION.SDK_INT >= 28) {
                        ?? obj2 = new Object();
                        obj2.f3284H = jVar.f8414p;
                        obj2.f3285L = jVar.f8415q;
                        obj2.f3287Q = jVar.f8368A;
                        obj2.f3286M = jVar.d();
                        SpannableString l4 = obj2.l();
                        ?? obj3 = new Object();
                        obj3.f3284H = jVar.f8422x;
                        obj3.f3285L = jVar.f8423y;
                        obj3.f3286M = jVar.d();
                        CharSequence[] charSequenceArr = {l4, obj3.l()};
                        CharSequence charSequence2 = null;
                        for (int i14 = 0; i14 < 2; i14++) {
                            CharSequence charSequence3 = charSequenceArr[i14];
                            if (charSequence3 != null && charSequence3.length() > 0) {
                                if (charSequence2 != null && charSequence2.length() != 0) {
                                    charSequence2 = TextUtils.concat(charSequence2, ", ", charSequence3);
                                } else {
                                    charSequence2 = charSequence3;
                                }
                            }
                        }
                        obtain2.setHintText(charSequence2);
                    }
                } else if (!jVar.h(h.SCOPES_ROUTE)) {
                    CharSequence b6 = j.b(jVar);
                    if (Build.VERSION.SDK_INT < 28 && jVar.f8424z != null) {
                        if (b6 != null) {
                            charSequence = b6;
                        }
                        b6 = ((Object) charSequence) + "\n" + jVar.f8424z;
                    }
                    if (b6 != null) {
                        obtain2.setContentDescription(b6);
                    }
                }
                int i15 = Build.VERSION.SDK_INT;
                if (i15 >= 28 && (str = jVar.f8424z) != null) {
                    obtain2.setTooltipText(str);
                    if (j.b(jVar) == null) {
                        obtain2.setContentDescription(jVar.f8424z);
                    }
                }
                boolean h7 = jVar.h(h.HAS_CHECKED_STATE);
                boolean h8 = jVar.h(h.HAS_TOGGLED_STATE);
                if (!h7 && !h8) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                obtain2.setCheckable(z6);
                if (h7) {
                    if (jVar.h(h.IS_IN_MUTUALLY_EXCLUSIVE_GROUP)) {
                        obtain2.setClassName("android.widget.RadioButton");
                    } else {
                        obtain2.setClassName("android.widget.CheckBox");
                    }
                    if (i15 >= 36) {
                        if (!jVar.h(h.IS_CHECK_STATE_MIXED)) {
                            if (jVar.h(h.IS_CHECKED)) {
                                i13 = 1;
                            } else {
                                i13 = 0;
                            }
                        }
                        obtain2.setChecked(i13);
                    } else {
                        obtain2.setChecked(jVar.h(h.IS_CHECKED));
                    }
                } else if (h8) {
                    obtain2.setClassName("android.widget.Switch");
                    if (i15 >= 36) {
                        obtain2.setChecked(jVar.h(h.IS_TOGGLED) ? 1 : 0);
                    } else {
                        obtain2.setChecked(jVar.h(h.IS_TOGGLED));
                    }
                }
                obtain2.setSelected(jVar.h(h.IS_SELECTED));
                if (i15 >= 36 && jVar.h(h.HAS_EXPANDED_STATE)) {
                    if (!jVar.h(h.IS_EXPANDED)) {
                        i11 = 1;
                    }
                    obtain2.setExpandedState(i11);
                    if (j.a(jVar, f.EXPAND)) {
                        obtain2.addAction(262144);
                    }
                    if (j.a(jVar, f.COLLAPSE)) {
                        obtain2.addAction(524288);
                    }
                }
                if (i15 >= 28) {
                    if (jVar.f8373F <= 0) {
                        z9 = false;
                    }
                    obtain2.setHeading(z9);
                }
                j jVar9 = this.f8436i;
                if (jVar9 != null && jVar9.f8396b == i6) {
                    obtain2.addAction(RecognitionOptions.ITF);
                } else {
                    obtain2.addAction(64);
                }
                ArrayList arrayList2 = jVar.f8392Y;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        g gVar = (g) it.next();
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(gVar.f8363a, gVar.f8366d));
                    }
                }
                Iterator it2 = jVar.f8390W.iterator();
                while (it2.hasNext()) {
                    j jVar10 = (j) it2.next();
                    if (!jVar10.h(h.IS_HIDDEN)) {
                        int i16 = jVar10.f8408i;
                        if (i16 != -1) {
                            U2.f s7 = mVar.s(i16);
                            if (!mVar.l(jVar10.f8408i) && s7 != null) {
                                s7.setImportantForAccessibility(0);
                                obtain2.addChild(s7);
                            }
                        }
                        obtain2.addChild(view, jVar10.f8396b);
                    }
                }
                return obtain2;
            }
        }
        return null;
    }

    public final AccessibilityEvent e(int i6, int i7) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i7);
        View view = this.f8428a;
        obtain.setPackageName(view.getContext().getPackageName());
        obtain.setSource(view, i6);
        return obtain;
    }

    public final boolean f(MotionEvent motionEvent, boolean z3) {
        j i6;
        if (this.f8430c.isTouchExplorationEnabled()) {
            HashMap hashMap = this.f8434g;
            if (!hashMap.isEmpty()) {
                j i7 = ((j) hashMap.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z3);
                if (i7 != null && i7.f8408i != -1) {
                    if (!z3) {
                        return this.f8431d.onAccessibilityHoverEvent(i7.f8396b, motionEvent);
                    }
                } else {
                    if (motionEvent.getAction() != 9 && motionEvent.getAction() != 7) {
                        if (motionEvent.getAction() == 10) {
                            j jVar = this.f8442p;
                            if (jVar != null) {
                                h(jVar.f8396b, RecognitionOptions.QR_CODE);
                                this.f8442p = null;
                            }
                        } else {
                            motionEvent.toString();
                            return false;
                        }
                    } else {
                        float x6 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        if (!hashMap.isEmpty() && (i6 = ((j) hashMap.get(0)).i(new float[]{x6, y2, 0.0f, 1.0f}, z3)) != this.f8442p) {
                            if (i6 != null) {
                                h(i6.f8396b, RecognitionOptions.ITF);
                            }
                            j jVar2 = this.f8442p;
                            if (jVar2 != null) {
                                h(jVar2.f8396b, RecognitionOptions.QR_CODE);
                            }
                            this.f8442p = i6;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return null;
            }
        } else {
            j jVar = this.f8440n;
            if (jVar != null) {
                return createAccessibilityNodeInfo(jVar.f8396b);
            }
            Integer num = this.f8437k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        }
        j jVar2 = this.f8436i;
        if (jVar2 != null) {
            return createAccessibilityNodeInfo(jVar2.f8396b);
        }
        Integer num2 = this.j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final boolean g(j jVar, int i6, Bundle bundle, boolean z3) {
        int i7;
        int i8 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z4 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i9 = jVar.f8406g;
        int i10 = jVar.f8407h;
        if (i10 >= 0 && i9 >= 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 4) {
                        if (i8 == 8 || i8 == 16) {
                            if (z3) {
                                jVar.f8407h = jVar.f8416r.length();
                            } else {
                                jVar.f8407h = 0;
                            }
                        }
                    } else if (z3 && i10 < jVar.f8416r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(jVar.f8416r.substring(jVar.f8407h));
                        if (matcher.find()) {
                            jVar.f8407h += matcher.start(1);
                        } else {
                            jVar.f8407h = jVar.f8416r.length();
                        }
                    } else if (!z3 && jVar.f8407h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(jVar.f8416r.substring(0, jVar.f8407h));
                        if (matcher2.find()) {
                            jVar.f8407h = matcher2.start(1);
                        } else {
                            jVar.f8407h = 0;
                        }
                    }
                } else if (z3 && i10 < jVar.f8416r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(jVar.f8416r.substring(jVar.f8407h));
                    matcher3.find();
                    if (matcher3.find()) {
                        jVar.f8407h += matcher3.start(1);
                    } else {
                        jVar.f8407h = jVar.f8416r.length();
                    }
                } else if (!z3 && jVar.f8407h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(jVar.f8416r.substring(0, jVar.f8407h));
                    if (matcher4.find()) {
                        jVar.f8407h = matcher4.start(1);
                    }
                }
            } else if (z3 && i10 < jVar.f8416r.length()) {
                jVar.f8407h++;
            } else if (!z3 && (i7 = jVar.f8407h) > 0) {
                jVar.f8407h = i7 - 1;
            }
            if (!z4) {
                jVar.f8406g = jVar.f8407h;
            }
        }
        if (i9 != jVar.f8406g || i10 != jVar.f8407h) {
            String str = jVar.f8416r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent e5 = e(jVar.f8396b, 8192);
            e5.getText().add(str);
            e5.setFromIndex(jVar.f8406g);
            e5.setToIndex(jVar.f8407h);
            e5.setItemCount(str.length());
            i(e5);
        }
        e3.m mVar = this.f8429b;
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 == 4 || i8 == 8 || i8 == 16) {
                    return true;
                }
            } else {
                if (z3) {
                    f fVar = f.MOVE_CURSOR_FORWARD_BY_WORD;
                    if (j.a(jVar, fVar)) {
                        mVar.F(i6, fVar, Boolean.valueOf(z4));
                        return true;
                    }
                }
                if (!z3) {
                    f fVar2 = f.MOVE_CURSOR_BACKWARD_BY_WORD;
                    if (j.a(jVar, fVar2)) {
                        mVar.F(i6, fVar2, Boolean.valueOf(z4));
                        return true;
                    }
                }
            }
        } else {
            if (z3) {
                f fVar3 = f.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (j.a(jVar, fVar3)) {
                    mVar.F(i6, fVar3, Boolean.valueOf(z4));
                    return true;
                }
            }
            if (!z3) {
                f fVar4 = f.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
                if (j.a(jVar, fVar4)) {
                    mVar.F(i6, fVar4, Boolean.valueOf(z4));
                    return true;
                }
            }
        }
        return false;
    }

    public final void h(int i6, int i7) {
        if (!this.f8430c.isEnabled()) {
            return;
        }
        i(e(i6, i7));
    }

    public final void i(AccessibilityEvent accessibilityEvent) {
        if (!this.f8430c.isEnabled()) {
            return;
        }
        View view = this.f8428a;
        view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public final void j(boolean z3) {
        if (this.f8446t == z3) {
            return;
        }
        this.f8446t = z3;
        if (z3) {
            this.f8438l |= e.ACCESSIBLE_NAVIGATION.value;
        } else {
            this.f8438l &= ~e.ACCESSIBLE_NAVIGATION.value;
        }
        ((FlutterJNI) this.f8429b.f7338Q).setAccessibilityFeatures(this.f8438l);
    }

    public final boolean k(j jVar) {
        boolean z3;
        if (jVar.j > 1) {
            j jVar2 = this.f8436i;
            j jVar3 = null;
            if (jVar2 != null) {
                j jVar4 = jVar2.f8389V;
                while (true) {
                    if (jVar4 != null) {
                        if (jVar4 == jVar) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            break;
                        }
                        jVar4 = jVar4.f8389V;
                    } else {
                        jVar4 = null;
                        break;
                    }
                }
                if (jVar4 != null) {
                    return true;
                }
            }
            j jVar5 = this.f8436i;
            if (jVar5 != null) {
                j jVar6 = jVar5.f8389V;
                while (true) {
                    if (jVar6 == null) {
                        break;
                    }
                    if (jVar6.h(h.HAS_IMPLICIT_SCROLLING)) {
                        jVar3 = jVar6;
                        break;
                    }
                    jVar6 = jVar6.f8389V;
                }
                if (jVar3 != null) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x0434, code lost:
    
        if (r3.h(r4) != r3.g(r4)) goto L178;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i6;
        io.flutter.plugin.platform.m mVar;
        ArrayList arrayList;
        j jVar;
        int i7;
        int i8;
        j jVar2;
        String str;
        float f2;
        float f6;
        U2.f s6;
        Integer num;
        U2.f s7;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            boolean hasRemaining = byteBuffer.hasRemaining();
            i6 = 16;
            mVar = this.f8432e;
            if (!hasRemaining) {
                break;
            }
            j c6 = c(byteBuffer.getInt());
            ArrayList arrayList3 = c6.f8391X;
            k kVar = c6.f8394a;
            c6.f8375H = true;
            c6.f8381N = c6.f8416r;
            c6.f8382O = c6.f8414p;
            c6.f8376I = c6.f8398c;
            c6.f8377J = c6.f8400d;
            c6.f8378K = c6.f8406g;
            c6.f8379L = c6.f8407h;
            c6.f8380M = c6.f8410l;
            c6.f8398c = byteBuffer.getLong();
            c6.f8400d = byteBuffer.getInt();
            c6.f8402e = byteBuffer.getInt();
            c6.f8404f = byteBuffer.getInt();
            c6.f8406g = byteBuffer.getInt();
            c6.f8407h = byteBuffer.getInt();
            c6.f8408i = byteBuffer.getInt();
            c6.j = byteBuffer.getInt();
            c6.f8409k = byteBuffer.getInt();
            byteBuffer.getInt();
            c6.f8410l = byteBuffer.getFloat();
            c6.f8411m = byteBuffer.getFloat();
            c6.f8412n = byteBuffer.getFloat();
            c6.f8372E = byteBuffer.getInt();
            c6.f8413o = d(byteBuffer, strArr);
            c6.f8414p = d(byteBuffer, strArr);
            c6.f8415q = j.f(byteBuffer, byteBufferArr);
            c6.f8416r = d(byteBuffer, strArr);
            c6.f8417s = j.f(byteBuffer, byteBufferArr);
            c6.f8418t = d(byteBuffer, strArr);
            c6.f8419u = j.f(byteBuffer, byteBufferArr);
            c6.f8420v = d(byteBuffer, strArr);
            c6.f8421w = j.f(byteBuffer, byteBufferArr);
            c6.f8422x = d(byteBuffer, strArr);
            c6.f8423y = j.f(byteBuffer, byteBufferArr);
            c6.f8424z = d(byteBuffer, strArr);
            c6.f8368A = d(byteBuffer, strArr);
            c6.f8369B = d(byteBuffer, strArr);
            c6.f8370C = d(byteBuffer, strArr);
            c6.f8371D = d(byteBuffer, strArr);
            c6.f8373F = byteBuffer.getInt();
            byteBuffer.getInt();
            c6.f8383P = byteBuffer.getFloat();
            c6.f8384Q = byteBuffer.getFloat();
            c6.f8385R = byteBuffer.getFloat();
            c6.f8386S = byteBuffer.getFloat();
            float[] fArr = c6.f8387T;
            if (fArr == null) {
                fArr = new float[16];
            }
            for (int i9 = 0; i9 < 16; i9++) {
                fArr[i9] = byteBuffer.getFloat();
            }
            c6.f8387T = fArr;
            float[] fArr2 = c6.f8388U;
            if (fArr2 == null) {
                fArr2 = new float[16];
            }
            for (int i10 = 0; i10 < 16; i10++) {
                fArr2[i10] = byteBuffer.getFloat();
            }
            c6.f8388U = fArr2;
            c6.f8397b0 = true;
            c6.f8401d0 = true;
            int i11 = byteBuffer.getInt();
            ArrayList arrayList4 = c6.f8390W;
            arrayList4.clear();
            for (int i12 = 0; i12 < i11; i12++) {
                j c7 = kVar.c(byteBuffer.getInt());
                c7.f8389V = c6;
                arrayList4.add(c7);
            }
            int i13 = byteBuffer.getInt();
            arrayList3.clear();
            for (int i14 = 0; i14 < i13; i14++) {
                j c8 = kVar.c(byteBuffer.getInt());
                c8.f8389V = c6;
                arrayList3.add(c8);
            }
            int i15 = byteBuffer.getInt();
            if (i15 == 0) {
                c6.f8392Y = null;
            } else {
                ArrayList arrayList5 = c6.f8392Y;
                if (arrayList5 == null) {
                    c6.f8392Y = new ArrayList(i15);
                } else {
                    arrayList5.clear();
                }
                for (int i16 = 0; i16 < i15; i16++) {
                    g b6 = kVar.b(byteBuffer.getInt());
                    int i17 = b6.f8365c;
                    if (i17 == f.TAP.value) {
                        c6.f8393Z = b6;
                    } else if (i17 == f.LONG_PRESS.value) {
                        c6.f8395a0 = b6;
                    } else {
                        c6.f8392Y.add(b6);
                    }
                    c6.f8392Y.add(b6);
                }
            }
            if (!c6.h(h.IS_HIDDEN)) {
                if (c6.h(h.IS_FOCUSED)) {
                    this.f8440n = c6;
                }
                if (c6.f8375H) {
                    arrayList2.add(c6);
                }
                int i18 = c6.f8408i;
                if (i18 != -1 && !mVar.l(i18) && (s7 = mVar.s(c6.f8408i)) != null) {
                    s7.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashMap hashMap = this.f8434g;
        j jVar3 = (j) hashMap.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (jVar3 != null) {
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            jVar3.l(fArr3, hashSet, false);
            jVar3.c(arrayList6);
        }
        Iterator it = arrayList6.iterator();
        j jVar4 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f8443q;
            if (!hasNext) {
                break;
            }
            j jVar5 = (j) it.next();
            if (!arrayList.contains(Integer.valueOf(jVar5.f8396b))) {
                jVar4 = jVar5;
            }
        }
        if (jVar4 == null && !arrayList6.isEmpty()) {
            jVar4 = (j) arrayList6.get(arrayList6.size() - 1);
        }
        if (jVar4 != null && (jVar4.f8396b != this.f8444r || arrayList6.size() != arrayList.size())) {
            this.f8444r = jVar4.f8396b;
            CharSequence e5 = jVar4.e();
            if (e5 == null) {
                e5 = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.f8428a.setAccessibilityPaneTitle(e5);
            } else {
                AccessibilityEvent e6 = e(jVar4.f8396b, 32);
                e6.getText().add(e5);
                i(e6);
            }
        }
        arrayList.clear();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((j) it2.next()).f8396b));
        }
        Iterator it3 = hashMap.entrySet().iterator();
        while (it3.hasNext()) {
            j jVar6 = (j) ((Map.Entry) it3.next()).getValue();
            if (!hashSet.contains(jVar6)) {
                jVar6.f8389V = null;
                if (jVar6.f8408i != -1 && (num = this.j) != null && this.f8431d.platformViewOfNode(num.intValue()) == mVar.s(jVar6.f8408i)) {
                    h(this.j.intValue(), 65536);
                    this.j = null;
                }
                int i19 = jVar6.f8408i;
                if (i19 != -1 && (s6 = mVar.s(i19)) != null) {
                    s6.setImportantForAccessibility(4);
                }
                j jVar7 = this.f8436i;
                if (jVar7 == jVar6) {
                    h(jVar7.f8396b, 65536);
                    this.f8436i = null;
                }
                if (this.f8440n == jVar6) {
                    this.f8440n = null;
                }
                if (this.f8442p == jVar6) {
                    this.f8442p = null;
                }
                it3.remove();
            }
        }
        int i20 = RecognitionOptions.PDF417;
        AccessibilityEvent e7 = e(0, RecognitionOptions.PDF417);
        e7.setContentChangeTypes(1);
        i(e7);
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            j jVar8 = (j) it4.next();
            if (!Float.isNaN(jVar8.f8410l) && !Float.isNaN(jVar8.f8380M) && jVar8.f8380M != jVar8.f8410l) {
                AccessibilityEvent e8 = e(jVar8.f8396b, RecognitionOptions.AZTEC);
                float f7 = jVar8.f8410l;
                float f8 = jVar8.f8411m;
                if (Float.isInfinite(f8)) {
                    if (f7 > 70000.0f) {
                        f7 = 70000.0f;
                    }
                    f8 = 100000.0f;
                }
                if (Float.isInfinite(jVar8.f8412n)) {
                    f2 = f8 + 100000.0f;
                    if (f7 < -70000.0f) {
                        f7 = -70000.0f;
                    }
                    f6 = f7 + 100000.0f;
                } else {
                    float f9 = jVar8.f8412n;
                    f2 = f8 - f9;
                    f6 = f7 - f9;
                }
                f fVar = f.SCROLL_UP;
                int i21 = jVar8.f8377J;
                if ((fVar.value & i21) != 0 || (f.SCROLL_DOWN.value & i21) != 0) {
                    e8.setScrollY((int) f6);
                    e8.setMaxScrollY((int) f2);
                } else if ((f.SCROLL_LEFT.value & i21) != 0 || (f.SCROLL_RIGHT.value & i21) != 0) {
                    e8.setScrollX((int) f6);
                    e8.setMaxScrollX((int) f2);
                }
                int i22 = jVar8.j;
                if (i22 > 0) {
                    e8.setItemCount(i22);
                    e8.setFromIndex(jVar8.f8409k);
                    Iterator it5 = jVar8.f8391X.iterator();
                    int i23 = 0;
                    while (it5.hasNext()) {
                        if (!((j) it5.next()).h(h.IS_HIDDEN)) {
                            i23++;
                        }
                    }
                    e8.setToIndex((jVar8.f8409k + i23) - 1);
                }
                i(e8);
            }
            if (jVar8.h(h.IS_LIVE_REGION) && (((str = jVar8.f8414p) != null || jVar8.f8382O != null) && (str == null || !str.equals(jVar8.f8382O)))) {
                AccessibilityEvent e9 = e(jVar8.f8396b, i20);
                e9.setContentChangeTypes(1);
                i(e9);
            }
            if (Build.VERSION.SDK_INT >= 36 && jVar8.f8375H) {
                h hVar = h.IS_CHECKED;
                if (jVar8.h(hVar) == jVar8.g(hVar)) {
                    h hVar2 = h.IS_CHECK_STATE_MIXED;
                    if (jVar8.h(hVar2) == jVar8.g(hVar2)) {
                        h hVar3 = h.IS_TOGGLED;
                    }
                }
                AccessibilityEvent e10 = e(jVar8.f8396b, i20);
                e10.setContentChangeTypes(8192);
                i(e10);
            }
            j jVar9 = this.f8436i;
            if (jVar9 != null && jVar9.f8396b == jVar8.f8396b) {
                h hVar4 = h.IS_SELECTED;
                if (!jVar8.g(hVar4) && jVar8.h(hVar4)) {
                    AccessibilityEvent e11 = e(jVar8.f8396b, 4);
                    e11.getText().add(jVar8.f8414p);
                    i(e11);
                }
            }
            j jVar10 = this.f8440n;
            if (jVar10 != null && (i7 = jVar10.f8396b) == (i8 = jVar8.f8396b) && ((jVar2 = this.f8441o) == null || jVar2.f8396b != i7)) {
                this.f8441o = jVar10;
                i(e(i8, 8));
            } else if (jVar10 == null) {
                this.f8441o = null;
            }
            j jVar11 = this.f8440n;
            if (jVar11 != null && jVar11.f8396b == jVar8.f8396b) {
                h hVar5 = h.IS_TEXT_FIELD;
                if (jVar8.g(hVar5) && jVar8.h(hVar5) && ((jVar = this.f8436i) == null || jVar.f8396b == this.f8440n.f8396b)) {
                    String str2 = jVar8.f8381N;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str4 = jVar8.f8416r;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    AccessibilityEvent e12 = e(jVar8.f8396b, i6);
                    e12.setBeforeText(str2);
                    e12.getText().add(str3);
                    int i24 = 0;
                    while (i24 < str2.length() && i24 < str3.length() && str2.charAt(i24) == str3.charAt(i24)) {
                        i24++;
                    }
                    if (i24 >= str2.length() && i24 >= str3.length()) {
                        e12 = null;
                    } else {
                        e12.setFromIndex(i24);
                        int length = str2.length() - 1;
                        int length2 = str3.length() - 1;
                        while (length >= i24 && length2 >= i24 && str2.charAt(length) == str3.charAt(length2)) {
                            length--;
                            length2--;
                        }
                        e12.setRemovedCount((length - i24) + 1);
                        e12.setAddedCount((length2 - i24) + 1);
                    }
                    if (e12 != null) {
                        i(e12);
                    }
                    if (jVar8.f8378K != jVar8.f8406g || jVar8.f8379L != jVar8.f8407h) {
                        AccessibilityEvent e13 = e(jVar8.f8396b, 8192);
                        e13.getText().add(str3);
                        e13.setFromIndex(jVar8.f8406g);
                        e13.setToIndex(jVar8.f8407h);
                        e13.setItemCount(str3.length());
                        i(e13);
                    }
                }
            }
            i20 = RecognitionOptions.PDF417;
            i6 = 16;
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i6, int i7, Bundle bundle) {
        String str;
        if (i6 >= 65536) {
            boolean performAction = this.f8431d.performAction(i6, i7, bundle);
            if (performAction && i7 == 128) {
                this.j = null;
            }
            return performAction;
        }
        Integer valueOf = Integer.valueOf(i6);
        HashMap hashMap = this.f8434g;
        j jVar = (j) hashMap.get(valueOf);
        if (jVar != null) {
            e3.m mVar = this.f8429b;
            switch (i7) {
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    mVar.E(i6, f.TAP);
                    return true;
                case RecognitionOptions.EAN_13 /* 32 */:
                    mVar.E(i6, f.LONG_PRESS);
                    return true;
                case RecognitionOptions.EAN_8 /* 64 */:
                    if (this.f8436i == null) {
                        this.f8428a.invalidate();
                    }
                    this.f8436i = jVar;
                    mVar.E(i6, f.DID_GAIN_ACCESSIBILITY_FOCUS);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", "didGainFocus");
                    hashMap2.put("nodeId", Integer.valueOf(jVar.f8396b));
                    ((y) mVar.f7337M).H(hashMap2, null);
                    h(i6, RecognitionOptions.TEZ_CODE);
                    if (!j.a(jVar, f.INCREASE) && !j.a(jVar, f.DECREASE)) {
                        return true;
                    }
                    h(i6, 4);
                    return true;
                case RecognitionOptions.ITF /* 128 */:
                    j jVar2 = this.f8436i;
                    if (jVar2 != null && jVar2.f8396b == i6) {
                        this.f8436i = null;
                    }
                    Integer num = this.j;
                    if (num != null && num.intValue() == i6) {
                        this.j = null;
                    }
                    mVar.E(i6, f.DID_LOSE_ACCESSIBILITY_FOCUS);
                    h(i6, 65536);
                    return true;
                case RecognitionOptions.QR_CODE /* 256 */:
                    return g(jVar, i6, bundle, true);
                case RecognitionOptions.UPC_A /* 512 */:
                    return g(jVar, i6, bundle, false);
                case RecognitionOptions.AZTEC /* 4096 */:
                    f fVar = f.SCROLL_UP;
                    if (j.a(jVar, fVar)) {
                        mVar.E(i6, fVar);
                        return true;
                    }
                    f fVar2 = f.SCROLL_LEFT;
                    if (j.a(jVar, fVar2)) {
                        mVar.E(i6, fVar2);
                        return true;
                    }
                    f fVar3 = f.INCREASE;
                    if (j.a(jVar, fVar3)) {
                        jVar.f8416r = jVar.f8418t;
                        jVar.f8417s = jVar.f8419u;
                        h(i6, 4);
                        mVar.E(i6, fVar3);
                        return true;
                    }
                    break;
                case 8192:
                    f fVar4 = f.SCROLL_DOWN;
                    if (j.a(jVar, fVar4)) {
                        mVar.E(i6, fVar4);
                        return true;
                    }
                    f fVar5 = f.SCROLL_RIGHT;
                    if (j.a(jVar, fVar5)) {
                        mVar.E(i6, fVar5);
                        return true;
                    }
                    f fVar6 = f.DECREASE;
                    if (j.a(jVar, fVar6)) {
                        jVar.f8416r = jVar.f8420v;
                        jVar.f8417s = jVar.f8421w;
                        h(i6, 4);
                        mVar.E(i6, fVar6);
                        return true;
                    }
                    break;
                case 16384:
                    mVar.E(i6, f.COPY);
                    return true;
                case RecognitionOptions.TEZ_CODE /* 32768 */:
                    mVar.E(i6, f.PASTE);
                    return true;
                case 65536:
                    mVar.E(i6, f.CUT);
                    return true;
                case 131072:
                    HashMap hashMap3 = new HashMap();
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        hashMap3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                        hashMap3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                    } else {
                        hashMap3.put("base", Integer.valueOf(jVar.f8407h));
                        hashMap3.put("extent", Integer.valueOf(jVar.f8407h));
                    }
                    mVar.F(i6, f.SET_SELECTION, hashMap3);
                    j jVar3 = (j) hashMap.get(Integer.valueOf(i6));
                    jVar3.f8406g = ((Integer) hashMap3.get("base")).intValue();
                    jVar3.f8407h = ((Integer) hashMap3.get("extent")).intValue();
                    return true;
                case 262144:
                    mVar.E(i6, f.EXPAND);
                    return true;
                case 524288:
                    mVar.E(i6, f.COLLAPSE);
                    return true;
                case 1048576:
                    mVar.E(i6, f.DISMISS);
                    return true;
                case 2097152:
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) {
                        str = bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    } else {
                        str = "";
                    }
                    mVar.F(i6, f.SET_TEXT, str);
                    jVar.f8416r = str;
                    jVar.f8417s = null;
                    return true;
                case R.id.accessibilityActionShowOnScreen:
                    mVar.E(i6, f.SHOW_ON_SCREEN);
                    return true;
                default:
                    g gVar = (g) this.f8435h.get(Integer.valueOf(i7 - 267386881));
                    if (gVar != null) {
                        mVar.F(i6, f.CUSTOM_ACTION, Integer.valueOf(gVar.f8364b));
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
