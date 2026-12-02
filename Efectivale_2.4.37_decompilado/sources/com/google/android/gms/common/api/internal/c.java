package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.internal.ListenerHolder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final Set f7161a = Collections.newSetFromMap(new WeakHashMap());

    public static ListenerHolder a(Object obj, Looper looper, String str) {
        t1.e.n(obj, "Listener must not be null");
        t1.e.n(looper, "Looper must not be null");
        t1.e.n(str, "Listener type must not be null");
        return new ListenerHolder(looper, obj, str);
    }

    public static ListenerHolder.a b(Object obj, String str) {
        t1.e.n(obj, "Listener must not be null");
        t1.e.n(str, "Listener type must not be null");
        t1.e.h(str, "Listener type must not be empty");
        return new ListenerHolder.a(obj, str);
    }

    public final void c() {
        Iterator it = this.f7161a.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).a();
        }
        this.f7161a.clear();
    }
}
