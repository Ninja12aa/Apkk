package io.flutter.view;

import J5.B;
import O6.s;
import U.n0;
import android.R;
import android.content.ContentResolver;
import android.graphics.Rect;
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
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class h extends AccessibilityNodeProvider {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f12967y = 0;

    /* renamed from: a, reason: collision with root package name */
    public final View f12968a;

    /* renamed from: b, reason: collision with root package name */
    public final s3.k f12969b;

    /* renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f12970c;

    /* renamed from: d, reason: collision with root package name */
    public final AccessibilityViewEmbedder f12971d;

    /* renamed from: e, reason: collision with root package name */
    public final io.flutter.plugin.platform.i f12972e;

    /* renamed from: f, reason: collision with root package name */
    public final ContentResolver f12973f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f12974g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f12975h;

    /* renamed from: i, reason: collision with root package name */
    public g f12976i;

    /* renamed from: j, reason: collision with root package name */
    public Integer f12977j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f12978k;
    public int l;
    public String m;

    /* renamed from: n, reason: collision with root package name */
    public g f12979n;

    /* renamed from: o, reason: collision with root package name */
    public g f12980o;

    /* renamed from: p, reason: collision with root package name */
    public g f12981p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f12982q;

    /* renamed from: r, reason: collision with root package name */
    public int f12983r;

    /* renamed from: s, reason: collision with root package name */
    public L5.c f12984s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12985t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f12986u;

    /* renamed from: v, reason: collision with root package name */
    public final c f12987v;

    /* renamed from: w, reason: collision with root package name */
    public final d f12988w;

    /* renamed from: x, reason: collision with root package name */
    public final s f12989x;

    public h(View view, s3.k kVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.i iVar) {
        int i9;
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f12974g = new HashMap();
        this.f12975h = new HashMap();
        this.l = 0;
        this.f12982q = new ArrayList();
        this.f12983r = 0;
        this.f12985t = false;
        this.f12986u = false;
        b bVar = new b(this);
        c cVar = new c(this);
        this.f12987v = cVar;
        s sVar = new s(this, new Handler(), 1);
        this.f12989x = sVar;
        this.f12968a = view;
        this.f12969b = kVar;
        this.f12970c = accessibilityManager;
        this.f12973f = contentResolver;
        this.f12971d = accessibilityViewEmbedder;
        this.f12972e = iVar;
        kVar.f16023d = bVar;
        ((FlutterJNI) kVar.f16022c).setAccessibilityDelegate(bVar);
        cVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(cVar);
        d dVar = new d(this, accessibilityManager);
        this.f12988w = dVar;
        dVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(dVar);
        this.l |= 128;
        sVar.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, sVar);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            i9 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i9 == Integer.MAX_VALUE || i9 < 300) {
                this.l &= -9;
            } else {
                this.l |= 8;
            }
            ((FlutterJNI) kVar.f16022c).setAccessibilityFeatures(this.l);
        }
        iVar.d(this);
    }

    public static String d(ByteBuffer byteBuffer, String[] strArr) {
        int i9 = byteBuffer.getInt();
        if (i9 == -1) {
            return null;
        }
        return strArr[i9];
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f12971d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f12978k = recordFlutterId;
            this.f12979n = null;
            return true;
        }
        if (eventType == 128) {
            this.f12981p = null;
            return true;
        }
        if (eventType == 32768) {
            this.f12977j = recordFlutterId;
            this.f12976i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f12978k = null;
        this.f12977j = null;
        return true;
    }

    public final f b(int i9) {
        HashMap hashMap = this.f12975h;
        f fVar = (f) hashMap.get(Integer.valueOf(i9));
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f();
        fVar2.f12912c = -1;
        fVar2.f12911b = i9;
        fVar2.f12910a = 267386881 + i9;
        hashMap.put(Integer.valueOf(i9), fVar2);
        return fVar2;
    }

    public final g c(int i9) {
        HashMap hashMap = this.f12974g;
        g gVar = (g) hashMap.get(Integer.valueOf(i9));
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        gVar2.f12942b = i9;
        hashMap.put(Integer.valueOf(i9), gVar2);
        return gVar2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i9) {
        boolean g2;
        String str;
        int i10;
        int i11;
        j(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f12971d;
        if (i9 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i9);
        }
        HashMap hashMap = this.f12974g;
        View view = this.f12968a;
        if (i9 == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(obtain);
            if (hashMap.containsKey(0)) {
                obtain.addChild(view, 0);
            }
            obtain.setImportantForAccessibility(false);
            return obtain;
        }
        g gVar = (g) hashMap.get(Integer.valueOf(i9));
        if (gVar != null) {
            int i12 = gVar.f12951i;
            io.flutter.plugin.platform.i iVar = this.f12972e;
            if (i12 == -1 || !iVar.h(i12)) {
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(view, i9);
                obtain2.setImportantForAccessibility((gVar.g(12) || (g.b(gVar) == null && gVar.f12946d == 0)) ? false : true);
                CharSequence charSequence = StringUtils.EMPTY;
                obtain2.setViewIdResourceName(StringUtils.EMPTY);
                String str2 = gVar.f12955o;
                if (str2 != null) {
                    obtain2.setViewIdResourceName(str2);
                }
                obtain2.setPackageName(view.getContext().getPackageName());
                obtain2.setClassName("android.view.View");
                obtain2.setSource(view, i9);
                obtain2.setFocusable(gVar.i());
                g gVar2 = this.f12979n;
                if (gVar2 != null) {
                    obtain2.setFocused(gVar2.f12942b == i9);
                }
                g gVar3 = this.f12976i;
                if (gVar3 != null) {
                    obtain2.setAccessibilityFocused(gVar3.f12942b == i9);
                }
                if (gVar.g(5)) {
                    obtain2.setPassword(gVar.g(11));
                    if (!gVar.g(21)) {
                        obtain2.setClassName("android.widget.EditText");
                    }
                    obtain2.setEditable(!gVar.g(21));
                    int i13 = gVar.f12949g;
                    if (i13 != -1 && (i11 = gVar.f12950h) != -1) {
                        obtain2.setTextSelection(i13, i11);
                    }
                    g gVar4 = this.f12976i;
                    if (gVar4 != null && gVar4.f12942b == i9) {
                        obtain2.setLiveRegion(1);
                    }
                    if (g.a(gVar, e.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                        obtain2.addAction(256);
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (g.a(gVar, e.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                        obtain2.addAction(512);
                        i10 = 1;
                    }
                    if (g.a(gVar, e.MOVE_CURSOR_FORWARD_BY_WORD)) {
                        obtain2.addAction(256);
                        i10 |= 2;
                    }
                    if (g.a(gVar, e.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                        obtain2.addAction(512);
                        i10 |= 2;
                    }
                    obtain2.setMovementGranularities(i10);
                    if (gVar.f12947e >= 0) {
                        String str3 = gVar.f12958r;
                        obtain2.setMaxTextLength(((str3 == null ? 0 : str3.length()) - gVar.f12948f) + gVar.f12947e);
                    }
                }
                if (g.a(gVar, e.SET_SELECTION)) {
                    obtain2.addAction(131072);
                }
                if (g.a(gVar, e.COPY)) {
                    obtain2.addAction(16384);
                }
                if (g.a(gVar, e.CUT)) {
                    obtain2.addAction(65536);
                }
                if (g.a(gVar, e.PASTE)) {
                    obtain2.addAction(32768);
                }
                if (g.a(gVar, e.SET_TEXT)) {
                    obtain2.addAction(2097152);
                }
                if (gVar.g(4)) {
                    g2 = true;
                } else {
                    String str4 = gVar.f12915A;
                    g2 = (str4 == null || str4.isEmpty()) ? gVar.g(23) : false;
                }
                if (g2) {
                    obtain2.setClassName("android.widget.Button");
                }
                if (gVar.g(15)) {
                    obtain2.setClassName("android.widget.ImageView");
                }
                if (g.a(gVar, e.DISMISS)) {
                    obtain2.setDismissable(true);
                    obtain2.addAction(1048576);
                }
                g gVar5 = gVar.f12932S;
                if (gVar5 != null) {
                    obtain2.setParent(view, gVar5.f12942b);
                } else {
                    obtain2.setParent(view);
                }
                int i14 = gVar.f12918D;
                if (i14 != -1) {
                    obtain2.setTraversalAfter(view, i14);
                }
                Rect rect = gVar.f12945c0;
                g gVar6 = gVar.f12932S;
                if (gVar6 != null) {
                    Rect rect2 = gVar6.f12945c0;
                    Rect rect3 = new Rect(rect);
                    rect3.offset(-rect2.left, -rect2.top);
                    obtain2.setBoundsInParent(rect3);
                } else {
                    obtain2.setBoundsInParent(rect);
                }
                Rect rect4 = new Rect(rect);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rect4.offset(iArr[0], iArr[1]);
                obtain2.setBoundsInScreen(rect4);
                obtain2.setVisibleToUser(true);
                obtain2.setEnabled(!gVar.g(7) || gVar.g(8));
                if (g.a(gVar, e.TAP)) {
                    if (gVar.f12936W != null) {
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, gVar.f12936W.f12914e));
                        obtain2.setClickable(true);
                    } else {
                        obtain2.addAction(16);
                        obtain2.setClickable(true);
                    }
                } else if (gVar.g(24)) {
                    obtain2.addAction(16);
                    obtain2.setClickable(true);
                }
                if (g.a(gVar, e.LONG_PRESS)) {
                    if (gVar.f12937X != null) {
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, gVar.f12937X.f12914e));
                        obtain2.setLongClickable(true);
                    } else {
                        obtain2.addAction(32);
                        obtain2.setLongClickable(true);
                    }
                }
                e eVar = e.SCROLL_LEFT;
                boolean a2 = g.a(gVar, eVar);
                e eVar2 = e.SCROLL_DOWN;
                e eVar3 = e.SCROLL_UP;
                e eVar4 = e.SCROLL_RIGHT;
                if (a2 || g.a(gVar, eVar3) || g.a(gVar, eVar4) || g.a(gVar, eVar2)) {
                    obtain2.setScrollable(true);
                    if (gVar.g(19)) {
                        if (g.a(gVar, eVar) || g.a(gVar, eVar4)) {
                            obtain2.setClassName("android.widget.HorizontalScrollView");
                        } else {
                            obtain2.setClassName("android.widget.ScrollView");
                        }
                    }
                }
                if (k(gVar)) {
                    if (g.a(gVar, eVar) || g.a(gVar, eVar4)) {
                        if (Build.VERSION.SDK_INT < 33) {
                            obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, gVar.f12952j, false));
                        } else {
                            obtain2.setCollectionInfo(n0.s(gVar.f12952j));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(gVar.f12952j, 1, false));
                    } else {
                        obtain2.setCollectionInfo(n0.h(gVar.f12952j));
                    }
                }
                g gVar7 = gVar.f12932S;
                if (gVar7 != null && k(gVar7) && gVar.f12932S.g(19)) {
                    g gVar8 = gVar.f12932S;
                    ArrayList arrayList = gVar8.f12933T;
                    boolean z8 = (g.a(gVar8, eVar) || g.a(gVar8, eVar4)) ? false : true;
                    int indexOf = arrayList.indexOf(gVar);
                    if (z8) {
                        if (Build.VERSION.SDK_INT < 33) {
                            obtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(indexOf, 1, 0, 1, gVar.g(10)));
                        } else {
                            obtain2.setCollectionItemInfo(n0.i(indexOf, gVar.g(10)));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        obtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, indexOf, 1, gVar.g(10)));
                    } else {
                        obtain2.setCollectionItemInfo(n0.t(indexOf, gVar.g(10)));
                    }
                }
                if (g.a(gVar, eVar) || g.a(gVar, eVar3)) {
                    obtain2.addAction(4096);
                }
                if (g.a(gVar, eVar4) || g.a(gVar, eVar2)) {
                    obtain2.addAction(8192);
                }
                e eVar5 = e.INCREASE;
                boolean a4 = g.a(gVar, eVar5);
                e eVar6 = e.DECREASE;
                if (a4 || g.a(gVar, eVar6)) {
                    obtain2.setClassName("android.widget.SeekBar");
                    if (g.a(gVar, eVar5)) {
                        obtain2.addAction(4096);
                    }
                    if (g.a(gVar, eVar6)) {
                        obtain2.addAction(8192);
                    }
                }
                if (gVar.g(16)) {
                    obtain2.setLiveRegion(1);
                }
                if (gVar.g(5)) {
                    B b9 = new B(28, false);
                    b9.f3830b = gVar.f12958r;
                    b9.f3831c = gVar.f12959s;
                    b9.f3832d = gVar.d();
                    obtain2.setText(b9.i());
                    int i15 = 28;
                    if (Build.VERSION.SDK_INT >= 28) {
                        B b10 = new B(i15, false);
                        b10.f3830b = gVar.f12956p;
                        b10.f3831c = gVar.f12957q;
                        b10.f3833e = gVar.f12915A;
                        b10.f3832d = gVar.d();
                        SpannableString i16 = b10.i();
                        B b11 = new B(28, false);
                        b11.f3830b = gVar.f12964x;
                        b11.f3831c = gVar.f12965y;
                        b11.f3832d = gVar.d();
                        CharSequence[] charSequenceArr = {i16, b11.i()};
                        int i17 = 0;
                        CharSequence charSequence2 = null;
                        for (int i18 = 2; i17 < i18; i18 = 2) {
                            CharSequence charSequence3 = charSequenceArr[i17];
                            if (charSequence3 != null && charSequence3.length() > 0) {
                                if (charSequence2 != null && charSequence2.length() != 0) {
                                    charSequence3 = TextUtils.concat(charSequence2, ", ", charSequence3);
                                }
                                charSequence2 = charSequence3;
                            }
                            i17++;
                        }
                        obtain2.setHintText(charSequence2);
                    }
                } else if (!gVar.g(12)) {
                    CharSequence b12 = g.b(gVar);
                    if (Build.VERSION.SDK_INT < 28 && gVar.f12966z != null) {
                        if (b12 != null) {
                            charSequence = b12;
                        }
                        b12 = ((Object) charSequence) + "\n" + gVar.f12966z;
                    }
                    if (b12 != null) {
                        obtain2.setContentDescription(b12);
                    }
                }
                int i19 = Build.VERSION.SDK_INT;
                if (i19 >= 28 && (str = gVar.f12966z) != null) {
                    obtain2.setTooltipText(str);
                    if (g.b(gVar) == null) {
                        obtain2.setContentDescription(gVar.f12966z);
                    }
                }
                boolean g9 = gVar.g(1);
                boolean g10 = gVar.g(17);
                obtain2.setCheckable(g9 || g10);
                if (g9) {
                    obtain2.setChecked(gVar.g(2));
                    if (gVar.g(9)) {
                        obtain2.setClassName("android.widget.RadioButton");
                    } else {
                        obtain2.setClassName("android.widget.CheckBox");
                    }
                } else if (g10) {
                    obtain2.setChecked(gVar.g(18));
                    obtain2.setClassName("android.widget.Switch");
                }
                obtain2.setSelected(gVar.g(3));
                if (i19 >= 36 && gVar.g(27)) {
                    obtain2.setExpandedState(gVar.g(28) ? 3 : 1);
                    if (g.a(gVar, e.EXPAND)) {
                        obtain2.addAction(262144);
                    }
                    if (g.a(gVar, e.COLLAPSE)) {
                        obtain2.addAction(524288);
                    }
                }
                if (i19 >= 28) {
                    obtain2.setHeading(gVar.f12917C > 0);
                }
                g gVar9 = this.f12976i;
                if (gVar9 == null || gVar9.f12942b != i9) {
                    obtain2.addAction(64);
                } else {
                    obtain2.addAction(128);
                }
                ArrayList arrayList2 = gVar.f12935V;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        f fVar = (f) it.next();
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(fVar.f12910a, fVar.f12913d));
                    }
                }
                Iterator it2 = gVar.f12933T.iterator();
                while (it2.hasNext()) {
                    g gVar10 = (g) it2.next();
                    if (!gVar10.g(14)) {
                        int i20 = gVar10.f12951i;
                        if (i20 != -1) {
                            View k2 = iVar.k(i20);
                            if (!iVar.h(gVar10.f12951i) && k2 != null) {
                                k2.setImportantForAccessibility(0);
                                obtain2.addChild(k2);
                            }
                        }
                        obtain2.addChild(view, gVar10.f12942b);
                    }
                }
                return obtain2;
            }
            View k8 = iVar.k(gVar.f12951i);
            if (k8 != null) {
                return accessibilityViewEmbedder.getRootNode(k8, gVar.f12942b, gVar.f12945c0);
            }
        }
        return null;
    }

    public final AccessibilityEvent e(int i9, int i10) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
        View view = this.f12968a;
        obtain.setPackageName(view.getContext().getPackageName());
        obtain.setSource(view, i9);
        return obtain;
    }

    public final boolean f(MotionEvent motionEvent, boolean z8) {
        g h9;
        if (this.f12970c.isTouchExplorationEnabled()) {
            HashMap hashMap = this.f12974g;
            if (!hashMap.isEmpty()) {
                g h10 = ((g) hashMap.get(0)).h(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z8);
                if (h10 == null || h10.f12951i == -1) {
                    if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                        float x8 = motionEvent.getX();
                        float y8 = motionEvent.getY();
                        if (!hashMap.isEmpty() && (h9 = ((g) hashMap.get(0)).h(new float[]{x8, y8, 0.0f, 1.0f}, z8)) != this.f12981p) {
                            if (h9 != null) {
                                h(h9.f12942b, 128);
                            }
                            g gVar = this.f12981p;
                            if (gVar != null) {
                                h(gVar.f12942b, 256);
                            }
                            this.f12981p = h9;
                        }
                    } else {
                        if (motionEvent.getAction() != 10) {
                            motionEvent.toString();
                            return false;
                        }
                        g gVar2 = this.f12981p;
                        if (gVar2 != null) {
                            h(gVar2.f12942b, 256);
                            this.f12981p = null;
                        }
                    }
                    return true;
                }
                if (!z8) {
                    return this.f12971d.onAccessibilityHoverEvent(h10.f12942b, motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i9) {
        if (i9 == 1) {
            g gVar = this.f12979n;
            if (gVar != null) {
                return createAccessibilityNodeInfo(gVar.f12942b);
            }
            Integer num = this.f12978k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i9 != 2) {
            return null;
        }
        g gVar2 = this.f12976i;
        if (gVar2 != null) {
            return createAccessibilityNodeInfo(gVar2.f12942b);
        }
        Integer num2 = this.f12977j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final boolean g(g gVar, int i9, Bundle bundle, boolean z8) {
        int i10;
        int i11 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z9 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i12 = gVar.f12949g;
        int i13 = gVar.f12950h;
        if (i13 >= 0 && i12 >= 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 4) {
                        if (i11 == 8 || i11 == 16) {
                            if (z8) {
                                gVar.f12950h = gVar.f12958r.length();
                            } else {
                                gVar.f12950h = 0;
                            }
                        }
                    } else if (z8 && i13 < gVar.f12958r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(gVar.f12958r.substring(gVar.f12950h));
                        if (matcher.find()) {
                            gVar.f12950h += matcher.start(1);
                        } else {
                            gVar.f12950h = gVar.f12958r.length();
                        }
                    } else if (!z8 && gVar.f12950h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(gVar.f12958r.substring(0, gVar.f12950h));
                        if (matcher2.find()) {
                            gVar.f12950h = matcher2.start(1);
                        } else {
                            gVar.f12950h = 0;
                        }
                    }
                } else if (z8 && i13 < gVar.f12958r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(gVar.f12958r.substring(gVar.f12950h));
                    matcher3.find();
                    if (matcher3.find()) {
                        gVar.f12950h += matcher3.start(1);
                    } else {
                        gVar.f12950h = gVar.f12958r.length();
                    }
                } else if (!z8 && gVar.f12950h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(gVar.f12958r.substring(0, gVar.f12950h));
                    if (matcher4.find()) {
                        gVar.f12950h = matcher4.start(1);
                    }
                }
            } else if (z8 && i13 < gVar.f12958r.length()) {
                gVar.f12950h++;
            } else if (!z8 && (i10 = gVar.f12950h) > 0) {
                gVar.f12950h = i10 - 1;
            }
            if (!z9) {
                gVar.f12949g = gVar.f12950h;
            }
        }
        if (i12 != gVar.f12949g || i13 != gVar.f12950h) {
            String str = gVar.f12958r;
            if (str == null) {
                str = StringUtils.EMPTY;
            }
            AccessibilityEvent e9 = e(gVar.f12942b, 8192);
            e9.getText().add(str);
            e9.setFromIndex(gVar.f12949g);
            e9.setToIndex(gVar.f12950h);
            e9.setItemCount(str.length());
            i(e9);
        }
        s3.k kVar = this.f12969b;
        if (i11 == 1) {
            if (z8) {
                e eVar = e.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (g.a(gVar, eVar)) {
                    kVar.x(i9, eVar, Boolean.valueOf(z9));
                    return true;
                }
            }
            if (!z8) {
                e eVar2 = e.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
                if (g.a(gVar, eVar2)) {
                    kVar.x(i9, eVar2, Boolean.valueOf(z9));
                    return true;
                }
            }
        } else if (i11 == 2) {
            if (z8) {
                e eVar3 = e.MOVE_CURSOR_FORWARD_BY_WORD;
                if (g.a(gVar, eVar3)) {
                    kVar.x(i9, eVar3, Boolean.valueOf(z9));
                    return true;
                }
            }
            if (!z8) {
                e eVar4 = e.MOVE_CURSOR_BACKWARD_BY_WORD;
                if (g.a(gVar, eVar4)) {
                    kVar.x(i9, eVar4, Boolean.valueOf(z9));
                    return true;
                }
            }
        } else if (i11 == 4 || i11 == 8 || i11 == 16) {
            return true;
        }
        return false;
    }

    public final void h(int i9, int i10) {
        if (this.f12970c.isEnabled()) {
            i(e(i9, i10));
        }
    }

    public final void i(AccessibilityEvent accessibilityEvent) {
        if (this.f12970c.isEnabled()) {
            View view = this.f12968a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void j(boolean z8) {
        if (this.f12985t == z8) {
            return;
        }
        this.f12985t = z8;
        if (z8) {
            this.l |= 1;
        } else {
            this.l &= -2;
        }
        ((FlutterJNI) this.f12969b.f16022c).setAccessibilityFeatures(this.l);
    }

    public final boolean k(g gVar) {
        if (gVar.f12952j > 1) {
            g gVar2 = this.f12976i;
            g gVar3 = null;
            if (gVar2 != null) {
                g gVar4 = gVar2.f12932S;
                while (true) {
                    if (gVar4 == null) {
                        gVar4 = null;
                        break;
                    }
                    if (gVar4 == gVar) {
                        break;
                    }
                    gVar4 = gVar4.f12932S;
                }
                if (gVar4 != null) {
                    return true;
                }
            }
            g gVar5 = this.f12976i;
            a aVar = new a();
            if (gVar5 != null) {
                g gVar6 = gVar5.f12932S;
                while (true) {
                    if (gVar6 == null) {
                        break;
                    }
                    if (aVar.test(gVar6)) {
                        gVar3 = gVar6;
                        break;
                    }
                    gVar6 = gVar6.f12932S;
                }
                if (gVar3 != null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i9, int i10, Bundle bundle) {
        if (i9 >= 65536) {
            boolean performAction = this.f12971d.performAction(i9, i10, bundle);
            if (performAction && i10 == 128) {
                this.f12977j = null;
            }
            return performAction;
        }
        HashMap hashMap = this.f12974g;
        g gVar = (g) hashMap.get(Integer.valueOf(i9));
        if (gVar != null) {
            e eVar = e.INCREASE;
            e eVar2 = e.DECREASE;
            s3.k kVar = this.f12969b;
            switch (i10) {
                case 16:
                    kVar.w(i9, e.TAP);
                    return true;
                case 32:
                    kVar.w(i9, e.LONG_PRESS);
                    return true;
                case 64:
                    if (this.f12976i == null) {
                        this.f12968a.invalidate();
                    }
                    this.f12976i = gVar;
                    kVar.w(i9, e.DID_GAIN_ACCESSIBILITY_FOCUS);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", "didGainFocus");
                    hashMap2.put("nodeId", Integer.valueOf(gVar.f12942b));
                    ((B) kVar.f16021b).E(hashMap2, null);
                    h(i9, 32768);
                    if (!g.a(gVar, eVar) && !g.a(gVar, eVar2)) {
                        return true;
                    }
                    h(i9, 4);
                    return true;
                case 128:
                    g gVar2 = this.f12976i;
                    if (gVar2 != null && gVar2.f12942b == i9) {
                        this.f12976i = null;
                    }
                    Integer num = this.f12977j;
                    if (num != null && num.intValue() == i9) {
                        this.f12977j = null;
                    }
                    kVar.w(i9, e.DID_LOSE_ACCESSIBILITY_FOCUS);
                    h(i9, 65536);
                    return true;
                case 256:
                    return g(gVar, i9, bundle, true);
                case 512:
                    return g(gVar, i9, bundle, false);
                case 4096:
                    e eVar3 = e.SCROLL_UP;
                    if (g.a(gVar, eVar3)) {
                        kVar.w(i9, eVar3);
                        return true;
                    }
                    e eVar4 = e.SCROLL_LEFT;
                    if (g.a(gVar, eVar4)) {
                        kVar.w(i9, eVar4);
                        return true;
                    }
                    if (g.a(gVar, eVar)) {
                        gVar.f12958r = gVar.f12960t;
                        gVar.f12959s = gVar.f12961u;
                        h(i9, 4);
                        kVar.w(i9, eVar);
                        return true;
                    }
                    break;
                case 8192:
                    e eVar5 = e.SCROLL_DOWN;
                    if (g.a(gVar, eVar5)) {
                        kVar.w(i9, eVar5);
                        return true;
                    }
                    e eVar6 = e.SCROLL_RIGHT;
                    if (g.a(gVar, eVar6)) {
                        kVar.w(i9, eVar6);
                        return true;
                    }
                    if (g.a(gVar, eVar2)) {
                        gVar.f12958r = gVar.f12962v;
                        gVar.f12959s = gVar.f12963w;
                        h(i9, 4);
                        kVar.w(i9, eVar2);
                        return true;
                    }
                    break;
                case 16384:
                    kVar.w(i9, e.COPY);
                    return true;
                case 32768:
                    kVar.w(i9, e.PASTE);
                    return true;
                case 65536:
                    kVar.w(i9, e.CUT);
                    return true;
                case 131072:
                    HashMap hashMap3 = new HashMap();
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        hashMap3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                        hashMap3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                    } else {
                        hashMap3.put("base", Integer.valueOf(gVar.f12950h));
                        hashMap3.put("extent", Integer.valueOf(gVar.f12950h));
                    }
                    kVar.x(i9, e.SET_SELECTION, hashMap3);
                    g gVar3 = (g) hashMap.get(Integer.valueOf(i9));
                    gVar3.f12949g = ((Integer) hashMap3.get("base")).intValue();
                    gVar3.f12950h = ((Integer) hashMap3.get("extent")).intValue();
                    return true;
                case 262144:
                    kVar.w(i9, e.EXPAND);
                    return true;
                case 524288:
                    kVar.w(i9, e.COLLAPSE);
                    return true;
                case 1048576:
                    kVar.w(i9, e.DISMISS);
                    return true;
                case 2097152:
                    String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? StringUtils.EMPTY : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    kVar.x(i9, e.SET_TEXT, string);
                    gVar.f12958r = string;
                    gVar.f12959s = null;
                    return true;
                case R.id.accessibilityActionShowOnScreen:
                    kVar.w(i9, e.SHOW_ON_SCREEN);
                    return true;
                default:
                    f fVar = (f) this.f12975h.get(Integer.valueOf(i10 - 267386881));
                    if (fVar != null) {
                        kVar.x(i9, e.CUSTOM_ACTION, Integer.valueOf(fVar.f12911b));
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
