package x0;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: x0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1848c {

    /* renamed from: c, reason: collision with root package name */
    public static final C1848c f12387c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1848c f12388d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1848c f12389e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1848c f12390f;

    /* renamed from: a, reason: collision with root package name */
    public final Object f12391a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12392b;

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0203, code lost:
    
        if ((r4 < 36 ? r4 * 100000 : android.os.Build.VERSION.SDK_INT_FULL) >= 3600001) goto L67;
     */
    static {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.C1848c.<clinit>():void");
    }

    public C1848c(Object obj, int i5, Class cls) {
        this.f12392b = i5;
        if (obj == null) {
            this.f12391a = new AccessibilityNodeInfo.AccessibilityAction(i5, null);
        } else {
            this.f12391a = obj;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1848c)) {
            return false;
        }
        Object obj2 = ((C1848c) obj).f12391a;
        Object obj3 = this.f12391a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f12391a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String b2 = C1850e.b(this.f12392b);
        if (b2.equals("ACTION_UNKNOWN")) {
            Object obj = this.f12391a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                b2 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(b2);
        return sb.toString();
    }
}
