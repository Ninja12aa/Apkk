package com.medallia.digital.mobilesdk;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2627x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C2627x2 f25430b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ArrayList<C2622w2> f25431a = new ArrayList<>();

    public static C2627x2 a() {
        if (f25430b == null) {
            f25430b = new C2627x2();
        }
        return f25430b;
    }

    public ArrayList<C2622w2> b() {
        ArrayList arrayListC = C2541i0.a().c(A.a.MediaFeedback, new Object[0]);
        this.f25431a = arrayListC;
        if (arrayListC != null) {
            return arrayListC;
        }
        return null;
    }
}
