package e1;

import a1.C0605d;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.HashMap;

/* renamed from: e1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1296i extends s {

    /* renamed from: o0, reason: collision with root package name */
    public static final String[] f8563o0 = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: n0, reason: collision with root package name */
    public final int f8564n0;

    public C1296i(int i5) {
        this.f8564n0 = i5;
    }

    public static void K(z zVar) {
        int visibility = zVar.f8616b.getVisibility();
        HashMap hashMap = zVar.f8615a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = zVar.f8616b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e1.C1286F M(e1.z r8, e1.z r9) {
        /*
            e1.F r0 = new e1.F
            r0.<init>()
            r1 = 0
            r0.f8539a = r1
            r0.f8540b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f8615a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f8541c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f8543e = r6
            goto L33
        L2f:
            r0.f8541c = r3
            r0.f8543e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f8615a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f8542d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f8544f = r2
            goto L56
        L52:
            r0.f8542d = r3
            r0.f8544f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L8a
            if (r9 == 0) goto L8a
            int r8 = r0.f8541c
            int r9 = r0.f8542d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f8543e
            android.view.ViewGroup r4 = r0.f8544f
            if (r3 != r4) goto L68
            goto L9f
        L68:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L71
            r0.f8540b = r1
            r0.f8539a = r2
            return r0
        L71:
            if (r9 != 0) goto L9f
            r0.f8540b = r2
            r0.f8539a = r2
            return r0
        L78:
            android.view.ViewGroup r8 = r0.f8544f
            if (r8 != 0) goto L81
            r0.f8540b = r1
            r0.f8539a = r2
            return r0
        L81:
            android.view.ViewGroup r8 = r0.f8543e
            if (r8 != 0) goto L9f
            r0.f8540b = r2
            r0.f8539a = r2
            return r0
        L8a:
            if (r8 != 0) goto L95
            int r8 = r0.f8542d
            if (r8 != 0) goto L95
            r0.f8540b = r2
            r0.f8539a = r2
            return r0
        L95:
            if (r9 != 0) goto L9f
            int r8 = r0.f8541c
            if (r8 != 0) goto L9f
            r0.f8540b = r1
            r0.f8539a = r2
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C1296i.M(e1.z, e1.z):e1.F");
    }

    public final ObjectAnimator L(View view, float f6, float f7) {
        if (f6 == f7) {
            return null;
        }
        AbstractC1281A.f8523a.b(view, f6);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AbstractC1281A.f8524b, f7);
        ofFloat.addListener(new C0605d(view));
        b(new C1295h(0, view));
        return ofFloat;
    }

    @Override // e1.s
    public final void h(z zVar) {
        K(zVar);
    }

    @Override // e1.s
    public final void k(z zVar) {
        K(zVar);
        zVar.f8615a.put("android:fade:transitionAlpha", Float.valueOf(AbstractC1281A.f8523a.a(zVar.f8616b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (M(r(r3, false), u(r3, false)).f8539a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0209  */
    @Override // e1.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator o(android.view.ViewGroup r25, e1.z r26, e1.z r27) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C1296i.o(android.view.ViewGroup, e1.z, e1.z):android.animation.Animator");
    }

    @Override // e1.s
    public final String[] t() {
        return f8563o0;
    }

    @Override // e1.s
    public final boolean v(z zVar, z zVar2) {
        if (zVar == null && zVar2 == null) {
            return false;
        }
        if (zVar != null && zVar2 != null && zVar2.f8615a.containsKey("android:visibility:visibility") != zVar.f8615a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C1286F M5 = M(zVar, zVar2);
        if (M5.f8539a) {
            return M5.f8541c == 0 || M5.f8542d == 0;
        }
        return false;
    }
}
