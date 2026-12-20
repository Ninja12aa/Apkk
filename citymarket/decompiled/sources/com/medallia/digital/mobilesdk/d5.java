package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
final class d5 {

    /* renamed from: b, reason: collision with root package name */
    private static d5 f23250b;

    /* renamed from: a, reason: collision with root package name */
    protected ArrayList<c5> f23251a = new ArrayList<>();

    d5() {
    }

    protected static d5 a() {
        if (f23250b == null) {
            f23250b = new d5();
        }
        return f23250b;
    }

    protected ArrayList<c5> b() {
        ArrayList c10 = e1.a().c(a0.a.MediaFeedback, new Object[0]);
        this.f23251a = c10;
        if (c10 != null) {
            return c10;
        }
        return null;
    }
}
