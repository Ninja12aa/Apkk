package com.google.android.gms.internal.measurement;

import java.util.Comparator;
import java.util.Map;
import u.AbstractC1781v;

/* renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0955t implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7564S;

    public /* synthetic */ C0955t(int i5) {
        this.f7564S = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f7564S) {
            case 0:
                int b2 = android.support.v4.media.session.a.b(obj);
                int b4 = android.support.v4.media.session.a.b(obj2);
                if (b2 != b4) {
                    if (b2 == 0 || b4 == 0) {
                        throw null;
                    }
                    return b2 - b4;
                }
                int j = AbstractC1781v.j(b2);
                if (j == 0) {
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (j == 1) {
                    return ((String) obj).compareTo((String) obj2);
                }
                if (j == 2) {
                    return ((Long) obj).compareTo((Long) obj2);
                }
                if (j == 3) {
                    return ((Double) obj).compareTo((Double) obj2);
                }
                throw null;
            default:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        }
    }
}
