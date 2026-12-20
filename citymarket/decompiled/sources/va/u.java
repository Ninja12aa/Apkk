package va;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public final class u implements Iterable, ba.a {

    /* renamed from: b, reason: collision with root package name */
    public static final b f35118b = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final String[] f35119a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f35120a = new ArrayList(20);

        public final a a(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            b bVar = u.f35118b;
            bVar.d(str);
            bVar.e(str2, str);
            c(str, str2);
            return this;
        }

        public final a b(String str) {
            aa.k.f(str, "line");
            int Q = ha.r.Q(str, ':', 1, false, 4, null);
            if (Q != -1) {
                String substring = str.substring(0, Q);
                aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String substring2 = str.substring(Q + 1);
                aa.k.e(substring2, "(this as java.lang.String).substring(startIndex)");
                c(substring, substring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    aa.k.e(str, "(this as java.lang.String).substring(startIndex)");
                }
                c("", str);
            }
            return this;
        }

        public final a c(String str, String str2) {
            CharSequence G0;
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            this.f35120a.add(str);
            List list = this.f35120a;
            G0 = ha.r.G0(str2);
            list.add(G0.toString());
            return this;
        }

        public final u d() {
            Object[] array = this.f35120a.toArray(new String[0]);
            if (array != null) {
                return new u((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final String e(String str) {
            ea.b f10;
            ea.b h10;
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            f10 = ea.g.f(this.f35120a.size() - 2, 0);
            h10 = ea.g.h(f10, 2);
            int o10 = h10.o();
            int q10 = h10.q();
            int s10 = h10.s();
            if (s10 >= 0) {
                if (o10 > q10) {
                    return null;
                }
            } else if (o10 < q10) {
                return null;
            }
            while (!ha.q.n(str, (String) this.f35120a.get(o10), true)) {
                if (o10 == q10) {
                    return null;
                }
                o10 += s10;
            }
            return (String) this.f35120a.get(o10 + 1);
        }

        public final List f() {
            return this.f35120a;
        }

        public final a g(String str) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            int i10 = 0;
            while (i10 < this.f35120a.size()) {
                if (ha.q.n(str, (String) this.f35120a.get(i10), true)) {
                    this.f35120a.remove(i10);
                    this.f35120a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public final a h(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            b bVar = u.f35118b;
            bVar.d(str);
            bVar.e(str2, str);
            g(str);
            c(str, str2);
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if (!('!' <= charAt && '~' >= charAt)) {
                    throw new IllegalArgumentException(wa.c.q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    throw new IllegalArgumentException(wa.c.q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str2, str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(String[] strArr, String str) {
            ea.b f10;
            ea.b h10;
            f10 = ea.g.f(strArr.length - 2, 0);
            h10 = ea.g.h(f10, 2);
            int o10 = h10.o();
            int q10 = h10.q();
            int s10 = h10.s();
            if (s10 >= 0) {
                if (o10 > q10) {
                    return null;
                }
            } else if (o10 < q10) {
                return null;
            }
            while (!ha.q.n(str, strArr[o10], true)) {
                if (o10 == q10) {
                    return null;
                }
                o10 += s10;
            }
            return strArr[o10 + 1];
        }

        public final u g(String... strArr) {
            ea.d i10;
            ea.b h10;
            CharSequence G0;
            aa.k.f(strArr, "namesAndValues");
            if (!(strArr.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            Object clone = strArr.clone();
            if (clone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            String[] strArr2 = (String[]) clone;
            int length = strArr2.length;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr2[i11];
                if (!(str != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                G0 = ha.r.G0(str);
                strArr2[i11] = G0.toString();
            }
            i10 = ea.g.i(0, strArr2.length);
            h10 = ea.g.h(i10, 2);
            int o10 = h10.o();
            int q10 = h10.q();
            int s10 = h10.s();
            if (s10 < 0 ? o10 >= q10 : o10 <= q10) {
                while (true) {
                    String str2 = strArr2[o10];
                    String str3 = strArr2[o10 + 1];
                    d(str2);
                    e(str3, str2);
                    if (o10 == q10) {
                        break;
                    }
                    o10 += s10;
                }
            }
            return new u(strArr2, null);
        }
    }

    private u(String[] strArr) {
        this.f35119a = strArr;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && Arrays.equals(this.f35119a, ((u) obj).f35119a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f35119a);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        n9.m[] mVarArr = new n9.m[size];
        for (int i10 = 0; i10 < size; i10++) {
            mVarArr[i10] = n9.q.a(m(i10), q(i10));
        }
        return aa.b.a(mVarArr);
    }

    public final String l(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return f35118b.f(this.f35119a, str);
    }

    public final String m(int i10) {
        return this.f35119a[i10 * 2];
    }

    public final a o() {
        a aVar = new a();
        o9.t.t(aVar.f(), this.f35119a);
        return aVar;
    }

    public final String q(int i10) {
        return this.f35119a[(i10 * 2) + 1];
    }

    public final List s(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (ha.q.n(str, m(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(q(i10));
            }
        }
        if (arrayList == null) {
            return o9.o.h();
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        aa.k.e(unmodifiableList, "Collections.unmodifiableList(result)");
        return unmodifiableList;
    }

    public final int size() {
        return this.f35119a.length / 2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(m(i10));
            sb2.append(": ");
            sb2.append(q(i10));
            sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public /* synthetic */ u(String[] strArr, aa.g gVar) {
        this(strArr);
    }
}
