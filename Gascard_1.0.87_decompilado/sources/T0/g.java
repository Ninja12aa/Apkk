package T0;

import B.AbstractC0025m0;
import O2.B5;
import O2.U7;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import s5.C1677e;
import t5.AbstractC1728g;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends B5 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4214a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4215b;

    /* renamed from: c, reason: collision with root package name */
    public final i f4216c;

    /* renamed from: d, reason: collision with root package name */
    public final l f4217d;

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable, T0.l, java.lang.Exception] */
    public g(Object obj, String str, a aVar, i iVar) {
        Collection collection;
        G5.i.f("value", obj);
        this.f4214a = obj;
        this.f4215b = str;
        this.f4216c = iVar;
        String b6 = B5.b(str, obj);
        G5.i.f("message", b6);
        ?? exc = new Exception(b6);
        StackTraceElement[] stackTrace = exc.getStackTrace();
        G5.i.e("stackTrace", stackTrace);
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length >= 0) {
            if (length == 0) {
                collection = p.f13078H;
            } else {
                int length2 = stackTrace.length;
                if (length >= length2) {
                    collection = AbstractC1728g.j(stackTrace);
                } else if (length == 1) {
                    collection = U7.a(stackTrace[length2 - 1]);
                } else {
                    ArrayList arrayList = new ArrayList(length);
                    for (int i6 = length2 - length; i6 < length2; i6++) {
                        arrayList.add(stackTrace[i6]);
                    }
                    collection = arrayList;
                }
            }
            exc.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
            this.f4217d = exc;
            return;
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("Requested element count ", length, " is less than zero.").toString());
    }

    @Override // O2.B5
    public final Object a() {
        int i6 = f.f4213a[this.f4216c.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    return null;
                }
                throw new C1677e();
            }
            String b6 = B5.b(this.f4215b, this.f4214a);
            G5.i.f("message", b6);
            Log.d("g", b6);
            return null;
        }
        throw this.f4217d;
    }

    @Override // O2.B5
    public final B5 c(String str, Function1 function1) {
        return this;
    }
}
