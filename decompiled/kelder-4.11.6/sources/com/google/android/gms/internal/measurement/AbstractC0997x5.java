package com.google.android.gms.internal.measurement;

import h0.C1433d;
import h0.C1434e;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.x5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0997x5 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1434e f7663a = new C1434e(0);

    public static synchronized void a() {
        synchronized (AbstractC0997x5.class) {
            C1434e c1434e = f7663a;
            Iterator it = ((C1433d) c1434e.values()).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
            c1434e.clear();
        }
    }
}
