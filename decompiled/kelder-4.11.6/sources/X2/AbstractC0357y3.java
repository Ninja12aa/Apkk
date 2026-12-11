package X2;

import Y2.C0562w;
import Y2.C0571x;
import Y2.Q7;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X2.y3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0357y3 {
    public static AbstractList a(List list, Q7 q7) {
        return list instanceof RandomAccess ? new C0562w(list, q7) : new C0571x(list, q7);
    }
}
