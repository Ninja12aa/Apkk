package k1;

import B.C0028p;
import G4.j;
import G4.s;
import X2.AbstractC0334u4;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class f extends AbstractC0334u4 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10466a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10467b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10468c;

    /* renamed from: d, reason: collision with root package name */
    public final C0028p f10469d;

    public f(Object value, String str, a aVar, int i5) {
        Collection collection;
        l.f(value, "value");
        android.support.v4.media.session.a.p(i5, "verificationMode");
        this.f10466a = value;
        this.f10467b = str;
        this.f10468c = i5;
        String message = AbstractC0334u4.b(value, str);
        l.f(message, "message");
        C0028p c0028p = new C0028p(message, 6);
        StackTraceElement[] stackTrace = c0028p.getStackTrace();
        l.e(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC1781v.c(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            collection = s.f1729S;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                collection = j.k(stackTrace);
            } else if (length == 1) {
                collection = G4.l.e(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i6 = length2 - length; i6 < length2; i6++) {
                    arrayList.add(stackTrace[i6]);
                }
                collection = arrayList;
            }
        }
        c0028p.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
        this.f10469d = c0028p;
    }

    @Override // X2.AbstractC0334u4
    public final Object a() {
        int j = AbstractC1781v.j(this.f10468c);
        if (j == 0) {
            throw this.f10469d;
        }
        if (j != 1) {
            if (j == 2) {
                return null;
            }
            throw new F4.f();
        }
        String message = AbstractC0334u4.b(this.f10466a, this.f10467b);
        l.f(message, "message");
        Log.d("f", message);
        return null;
    }

    @Override // X2.AbstractC0334u4
    public final AbstractC0334u4 c(R4.l lVar, String str) {
        return this;
    }
}
