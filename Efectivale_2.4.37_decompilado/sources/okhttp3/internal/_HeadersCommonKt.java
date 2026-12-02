package okhttp3.internal;

import a6.t;
import g5.k;
import g5.o;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.collections.m;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class _HeadersCommonKt {
    private static final String charCode(char c7) {
        String num = Integer.toString(c7, kotlin.text.a.a(16));
        h.e(num, "toString(...)");
        if (num.length() < 2) {
            return '0' + num;
        }
        return num;
    }

    @NotNull
    public static final t.a commonAdd(@NotNull t.a aVar, @NotNull String str, @NotNull String str2) {
        h.f(aVar, "<this>");
        h.f(str, "name");
        h.f(str2, "value");
        headersCheckName(str);
        headersCheckValue(str2, str);
        commonAddLenient(aVar, str, str2);
        return aVar;
    }

    @NotNull
    public static final t.a commonAddAll(@NotNull t.a aVar, @NotNull t tVar) {
        h.f(aVar, "<this>");
        h.f(tVar, "headers");
        int size = tVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            commonAddLenient(aVar, tVar.c(i6), tVar.f(i6));
        }
        return aVar;
    }

    @NotNull
    public static final t.a commonAddLenient(@NotNull t.a aVar, @NotNull String str, @NotNull String str2) {
        h.f(aVar, "<this>");
        h.f(str, "name");
        h.f(str2, "value");
        aVar.g().add(str);
        aVar.g().add(l.z0(str2).toString());
        return aVar;
    }

    @NotNull
    public static final t commonBuild(@NotNull t.a aVar) {
        h.f(aVar, "<this>");
        return new t((String[]) aVar.g().toArray(new String[0]));
    }

    public static final boolean commonEquals(@NotNull t tVar, @Nullable Object obj) {
        h.f(tVar, "<this>");
        if ((obj instanceof t) && Arrays.equals(tVar.b(), ((t) obj).b())) {
            return true;
        }
        return false;
    }

    @Nullable
    public static final String commonGet(@NotNull t.a aVar, @NotNull String str) {
        h.f(aVar, "<this>");
        h.f(str, "name");
        int size = aVar.g().size() - 2;
        int b7 = m5.c.b(size, 0, -2);
        if (b7 <= size) {
            while (!l.r(str, (String) aVar.g().get(size), true)) {
                if (size != b7) {
                    size -= 2;
                } else {
                    return null;
                }
            }
            return (String) aVar.g().get(size + 1);
        }
        return null;
    }

    public static final int commonHashCode(@NotNull t tVar) {
        h.f(tVar, "<this>");
        return Arrays.hashCode(tVar.b());
    }

    @Nullable
    public static final String commonHeadersGet(@NotNull String[] strArr, @NotNull String str) {
        h.f(strArr, "namesAndValues");
        h.f(str, "name");
        int length = strArr.length - 2;
        int b7 = m5.c.b(length, 0, -2);
        if (b7 <= length) {
            while (!l.r(str, strArr[length], true)) {
                if (length != b7) {
                    length -= 2;
                } else {
                    return null;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    @NotNull
    public static final t commonHeadersOf(@NotNull String... strArr) {
        h.f(strArr, "inputNamesAndValues");
        if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
            int length = strArr2.length;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (strArr2[i7] != null) {
                    strArr2[i7] = l.z0(strArr[i7]).toString();
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            int b7 = m5.c.b(0, strArr2.length - 1, 2);
            if (b7 >= 0) {
                while (true) {
                    String str = strArr2[i6];
                    String str2 = strArr2[i6 + 1];
                    headersCheckName(str);
                    headersCheckValue(str2, str);
                    if (i6 == b7) {
                        break;
                    }
                    i6 += 2;
                }
            }
            return new t(strArr2);
        }
        throw new IllegalArgumentException("Expected alternating header names and values");
    }

    @NotNull
    public static final Iterator<k> commonIterator(@NotNull t tVar) {
        h.f(tVar, "<this>");
        int size = tVar.size();
        k[] kVarArr = new k[size];
        for (int i6 = 0; i6 < size; i6++) {
            kVarArr[i6] = o.a(tVar.c(i6), tVar.f(i6));
        }
        return s5.b.a(kVarArr);
    }

    @NotNull
    public static final String commonName(@NotNull t tVar, int i6) {
        h.f(tVar, "<this>");
        String str = (String) g.t(tVar.b(), i6 * 2);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i6 + ']');
    }

    @NotNull
    public static final t.a commonNewBuilder(@NotNull t tVar) {
        h.f(tVar, "<this>");
        t.a aVar = new t.a();
        m.x(aVar.g(), tVar.b());
        return aVar;
    }

    @NotNull
    public static final t.a commonRemoveAll(@NotNull t.a aVar, @NotNull String str) {
        h.f(aVar, "<this>");
        h.f(str, "name");
        int i6 = 0;
        while (i6 < aVar.g().size()) {
            if (l.r(str, (String) aVar.g().get(i6), true)) {
                aVar.g().remove(i6);
                aVar.g().remove(i6);
                i6 -= 2;
            }
            i6 += 2;
        }
        return aVar;
    }

    @NotNull
    public static final t.a commonSet(@NotNull t.a aVar, @NotNull String str, @NotNull String str2) {
        h.f(aVar, "<this>");
        h.f(str, "name");
        h.f(str2, "value");
        headersCheckName(str);
        headersCheckValue(str2, str);
        aVar.h(str);
        commonAddLenient(aVar, str, str2);
        return aVar;
    }

    @NotNull
    public static final t commonToHeaders(@NotNull Map<String, String> map) {
        h.f(map, "<this>");
        String[] strArr = new String[map.size() * 2];
        int i6 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String obj = l.z0(key).toString();
            String obj2 = l.z0(value).toString();
            headersCheckName(obj);
            headersCheckValue(obj2, obj);
            strArr[i6] = obj;
            strArr[i6 + 1] = obj2;
            i6 += 2;
        }
        return new t(strArr);
    }

    @NotNull
    public static final String commonToString(@NotNull t tVar) {
        h.f(tVar, "<this>");
        StringBuilder sb = new StringBuilder();
        int size = tVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            String c7 = tVar.c(i6);
            String f6 = tVar.f(i6);
            sb.append(c7);
            sb.append(": ");
            if (_UtilCommonKt.isSensitiveHeader(c7)) {
                f6 = "██";
            }
            sb.append(f6);
            sb.append("\n");
        }
        return sb.toString();
    }

    @NotNull
    public static final String commonValue(@NotNull t tVar, int i6) {
        h.f(tVar, "<this>");
        String str = (String) g.t(tVar.b(), (i6 * 2) + 1);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i6 + ']');
    }

    @NotNull
    public static final List<String> commonValues(@NotNull t tVar, @NotNull String str) {
        h.f(tVar, "<this>");
        h.f(str, "name");
        int size = tVar.size();
        List<String> list = null;
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            if (l.r(str, tVar.c(i6), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(tVar.f(i6));
            }
        }
        if (arrayList != null) {
            list = DesugarCollections.unmodifiableList(arrayList);
            h.e(list, "unmodifiableList(...)");
        }
        if (list == null) {
            return m.j();
        }
        return list;
    }

    public static final void headersCheckName(@NotNull String str) {
        h.f(str, "name");
        if (str.length() > 0) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if ('!' > charAt || charAt >= 127) {
                    throw new IllegalArgumentException(("Unexpected char 0x" + charCode(charAt) + " at " + i6 + " in header name: " + str).toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException("name is empty");
    }

    public static final void headersCheckValue(@NotNull String str, @NotNull String str2) {
        String str3;
        h.f(str, "value");
        h.f(str2, "name");
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected char 0x");
                sb.append(charCode(charAt));
                sb.append(" at ");
                sb.append(i6);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                if (_UtilCommonKt.isSensitiveHeader(str2)) {
                    str3 = "";
                } else {
                    str3 = ": " + str;
                }
                sb.append(str3);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }
}
