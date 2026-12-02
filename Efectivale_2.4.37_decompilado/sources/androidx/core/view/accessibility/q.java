package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3018a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a, reason: collision with root package name */
        final q f3019a;

        a(q qVar) {
            this.f3019a = qVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
            p b7 = this.f3019a.b(i6);
            if (b7 == null) {
                return null;
            }
            return b7.C0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i6) {
            List c7 = this.f3019a.c(str, i6);
            if (c7 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c7.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList.add(((p) c7.get(i7)).C0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i6, int i7, Bundle bundle) {
            return this.f3019a.f(i6, i7, bundle);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b extends a {
        b(q qVar) {
            super(qVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i6) {
            p d6 = this.f3019a.d(i6);
            if (d6 == null) {
                return null;
            }
            return d6.C0();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c extends b {
        c(q qVar) {
            super(qVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i6, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f3019a.a(i6, p.D0(accessibilityNodeInfo), str, bundle);
        }
    }

    public q() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3018a = new c(this);
        } else {
            this.f3018a = new b(this);
        }
    }

    public p b(int i6) {
        return null;
    }

    public List c(String str, int i6) {
        return null;
    }

    public p d(int i6) {
        return null;
    }

    public Object e() {
        return this.f3018a;
    }

    public boolean f(int i6, int i7, Bundle bundle) {
        return false;
    }

    public q(Object obj) {
        this.f3018a = obj;
    }

    public void a(int i6, p pVar, String str, Bundle bundle) {
    }
}
