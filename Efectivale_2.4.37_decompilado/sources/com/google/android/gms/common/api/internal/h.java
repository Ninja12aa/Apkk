package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final Map f7215a = DesugarCollections.synchronizedMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final Map f7216b = DesugarCollections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z6, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.f7215a) {
            hashMap = new HashMap(this.f7215a);
        }
        synchronized (this.f7216b) {
            hashMap2 = new HashMap(this.f7216b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z6 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).f(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z6 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((com.google.android.gms.tasks.d) entry2.getKey()).d(new q1.a(status));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(BasePendingResult basePendingResult, boolean z6) {
        this.f7215a.put(basePendingResult, Boolean.valueOf(z6));
        basePendingResult.c(new f(this, basePendingResult));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(com.google.android.gms.tasks.d dVar, boolean z6) {
        this.f7216b.put(dVar, Boolean.valueOf(z6));
        dVar.a().b(new g(this, dVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(int i6, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i6 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i6 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        h(true, new Status(20, sb.toString()));
    }

    public final void f() {
        h(false, b.f7116p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean g() {
        if (this.f7215a.isEmpty() && this.f7216b.isEmpty()) {
            return false;
        }
        return true;
    }
}
