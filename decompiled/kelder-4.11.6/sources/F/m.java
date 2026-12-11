package F;

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f1447c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f1448d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f1449e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: f, reason: collision with root package name */
    public static final ArrayList f1450f;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1451a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteOrder f1452b;

    static {
        k kVar = new k(0);
        kVar.f1445b = 0;
        f1450f = Collections.list(kVar);
    }

    public m() {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        k kVar = new k(1);
        kVar.f1445b = 0;
        this.f1451a = Collections.list(kVar);
        this.f1452b = byteOrder;
    }

    public static Pair a(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair a3 = a(split[0]);
            if (((Integer) a3.first).intValue() == 2) {
                return a3;
            }
            for (int i5 = 1; i5 < split.length; i5++) {
                Pair a6 = a(split[i5]);
                int intValue = (((Integer) a6.first).equals(a3.first) || ((Integer) a6.second).equals(a3.first)) ? ((Integer) a3.first).intValue() : -1;
                int intValue2 = (((Integer) a3.second).intValue() == -1 || !(((Integer) a6.first).equals(a3.second) || ((Integer) a6.second).equals(a3.second))) ? -1 : ((Integer) a3.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    a3 = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    a3 = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return a3;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long parseLong = Long.parseLong(str);
                    return (parseLong < 0 || parseLong > 65535) ? parseLong < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] split2 = str.split("/", -1);
        if (split2.length == 2) {
            try {
                long parseDouble = (long) Double.parseDouble(split2[0]);
                long parseDouble2 = (long) Double.parseDouble(split2[1]);
                if (parseDouble >= 0 && parseDouble2 >= 0) {
                    if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void b(ArrayList arrayList, String str, String str2) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        c(str, arrayList, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0180, code lost:
    
        if (r12 != r10) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r19, java.util.List r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.m.c(java.lang.String, java.util.List, java.lang.String):void");
    }

    public final void d(int i5) {
        int i6;
        if (i5 == 0) {
            i6 = 1;
        } else if (i5 == 90) {
            i6 = 6;
        } else if (i5 == 180) {
            i6 = 3;
        } else if (i5 != 270) {
            B5.a.h("ExifData", "Unexpected orientation value: " + i5 + ". Must be one of 0, 90, 180, 270.");
            i6 = 0;
        } else {
            i6 = 8;
        }
        c("Orientation", this.f1451a, String.valueOf(i6));
    }
}
