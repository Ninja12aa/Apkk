package ca;

import aa.k;
import com.google.firebase.messaging.Constants;

/* loaded from: classes3.dex */
public abstract class d {
    public static final String a(Object obj, Object obj2) {
        k.f(obj, Constants.MessagePayloadKeys.FROM);
        k.f(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void b(int i10, int i11) {
        if (i11 <= i10) {
            throw new IllegalArgumentException(a(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
        }
    }

    public static final int c(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static final int d(c cVar, ea.d dVar) {
        k.f(cVar, "<this>");
        k.f(dVar, "range");
        if (!dVar.isEmpty()) {
            return dVar.q() < Integer.MAX_VALUE ? cVar.d(dVar.o(), dVar.q() + 1) : dVar.o() > Integer.MIN_VALUE ? cVar.d(dVar.o() - 1, dVar.q()) + 1 : cVar.c();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + dVar);
    }

    public static final int e(int i10, int i11) {
        return (i10 >>> (32 - i11)) & ((-i11) >> 31);
    }
}
