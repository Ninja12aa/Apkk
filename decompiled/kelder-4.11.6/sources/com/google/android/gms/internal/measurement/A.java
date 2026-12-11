package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.AbstractC0629l;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class A extends AbstractC0629l {

    /* renamed from: d, reason: collision with root package name */
    public static final Map f6722d;

    /* renamed from: c, reason: collision with root package name */
    public final B8 f6723c;

    static {
        EnumMap enumMap = new EnumMap(B8.class);
        for (B8 b8 : B8.values()) {
            A[] aArr = new A[10];
            for (int i5 = 0; i5 < 10; i5++) {
                aArr[i5] = new A(i5, b8, C8.f6776e);
            }
            enumMap.put((EnumMap) b8, (B8) aArr);
        }
        f6722d = Collections.unmodifiableMap(enumMap);
    }

    public A(int i5, B8 b8, C8 c8) {
        super(c8, i5);
        AbstractC0868j5.b(b8, "format char");
        this.f6723c = b8;
        if (c8.a()) {
            return;
        }
        boolean c6 = c8.c();
        int i6 = b8.f6759S;
        i6 = c6 ? i6 & 65503 : i6;
        StringBuilder sb = new StringBuilder("%");
        c8.d(sb);
        sb.append((char) i6);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final void z(H0.p pVar, Object obj) {
        pVar.e(obj, this.f6723c, (C8) this.f5757b);
    }
}
