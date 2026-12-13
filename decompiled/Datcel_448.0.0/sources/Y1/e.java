package Y1;

import B.j;
import E0.l;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import r2.AbstractC1198l;
import y7.o;

/* loaded from: classes.dex */
public final class e extends AbstractC1032b {

    /* renamed from: g, reason: collision with root package name */
    public final Object f7823g;

    /* renamed from: h, reason: collision with root package name */
    public final String f7824h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7825i;

    /* renamed from: j, reason: collision with root package name */
    public final l f7826j;

    public e(Object value, String str, a aVar, int i9) {
        Collection collection;
        k.f(value, "value");
        h.e.m(i9, "verificationMode");
        this.f7823g = value;
        this.f7824h = str;
        this.f7825i = i9;
        String message = AbstractC1032b.i(value, str);
        k.f(message, "message");
        l lVar = new l(message);
        StackTraceElement[] stackTrace = lVar.getStackTrace();
        k.e(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(U4.e.g("Requested element count ", length, " is less than zero.").toString());
        }
        if (length == 0) {
            collection = o.f17859a;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                collection = y7.f.K(stackTrace);
            } else if (length == 1) {
                collection = AbstractC1198l.m(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i10 = length2 - length; i10 < length2; i10++) {
                    arrayList.add(stackTrace[i10]);
                }
                collection = arrayList;
            }
        }
        lVar.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
        this.f7826j = lVar;
    }

    @Override // o4.AbstractC1032b
    public final Object c() {
        int d4 = j.d(this.f7825i);
        if (d4 == 0) {
            throw this.f7826j;
        }
        if (d4 != 1) {
            if (d4 == 2) {
                return null;
            }
            throw new B6.b();
        }
        String message = AbstractC1032b.i(this.f7823g, this.f7824h);
        k.f(message, "message");
        Log.d("f", message);
        return null;
    }

    @Override // o4.AbstractC1032b
    public final AbstractC1032b S(String str, I7.l lVar) {
        return this;
    }
}
