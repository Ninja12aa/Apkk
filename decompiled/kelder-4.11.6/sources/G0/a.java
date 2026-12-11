package G0;

import R4.l;
import java.util.Map;
import kotlin.jvm.internal.m;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class a extends m implements l {

    /* renamed from: S, reason: collision with root package name */
    public static final a f1689S = new a(1);

    @Override // R4.l
    public final Object invoke(Object obj) {
        String valueOf;
        Map.Entry entry = (Map.Entry) obj;
        kotlin.jvm.internal.l.f(entry, "entry");
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            byte[] bArr = (byte[]) value;
            kotlin.jvm.internal.l.f(bArr, "<this>");
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "[");
            int i5 = 0;
            for (byte b2 : bArr) {
                i5++;
                if (i5 > 1) {
                    sb.append((CharSequence) ", ");
                }
                sb.append((CharSequence) String.valueOf((int) b2));
            }
            sb.append((CharSequence) "]");
            valueOf = sb.toString();
        } else {
            valueOf = String.valueOf(entry.getValue());
        }
        return AbstractC1781v.f(new StringBuilder("  "), ((e) entry.getKey()).f1696a, " = ", valueOf);
    }
}
