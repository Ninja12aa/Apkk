package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Y.f f6665a = new Y.k(0);

    public static synchronized void a() {
        synchronized (r.class) {
            Y.f fVar = f6665a;
            Iterator it = ((Y.e) fVar.values()).iterator();
            if (!it.hasNext()) {
                fVar.clear();
            } else {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }
}
