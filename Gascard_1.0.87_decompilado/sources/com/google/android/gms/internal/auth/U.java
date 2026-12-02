package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class U extends V {
    @Override // com.google.android.gms.internal.auth.V
    public final void a(long j, Object obj) {
        B b6 = (B) ((M) w0.d(j, obj));
        if (b6.f6551H) {
            b6.f6551H = false;
        }
    }

    @Override // com.google.android.gms.internal.auth.V
    public final void b(long j, Object obj, Object obj2) {
        M m6 = (M) w0.d(j, obj);
        M m7 = (M) w0.d(j, obj2);
        int size = m6.size();
        int size2 = m7.size();
        if (size > 0 && size2 > 0) {
            if (!((B) m6).f6551H) {
                m6 = m6.b(size2 + size);
            }
            m6.addAll(m7);
        }
        if (size > 0) {
            m7 = m6;
        }
        w0.j(j, obj, m7);
    }
}
