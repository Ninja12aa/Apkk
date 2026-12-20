package p174kotlin.text;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.CollectionsKt___CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;
import p252pe.t;

/* JADX INFO: compiled from: Indent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\u0080\u0004\u001a\"\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0086\u0080\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u0001*\u00020\u0001H\u0087\u0080\u0004\u001a\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001H\u0086\u0080\u0004\u001a\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0001H\u0086\u0080\u0004\u001a\u0013\u0010\t\u001a\u00020\n*\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b\u000b\u001a#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\b\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b\u000e\u001aK\u0010\u000f\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0082\u0088\u0004¢\u0006\u0002\b\u0014¨\u0006\u0015"}, d2 = {"trimMargin", "", "marginPrefix", "replaceIndentByMargin", "newIndent", "trimIndent", "replaceIndent", "prependIndent", "indent", "indentWidth", "", "indentWidth$StringsKt__IndentKt", "getIndentFunction", "Lkotlin/Function1;", "getIndentFunction$StringsKt__IndentKt", "reindent", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "reindent$StringsKt__IndentKt", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class h extends g {
    @NotNull
    public static String b(@NotNull String str) {
        int length;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listM = t.m(new q(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (!StringsKt.G((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!CharsKt.b(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) CollectionsKt.R(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM.size();
        int iF = p.f(listM);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM) {
            int i10 = length + 1;
            String line = null;
            if (length < 0) {
                p.l();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length != 0 && length != iF) || !StringsKt.G(str3)) {
                Intrinsics.checkNotNullParameter(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(i.h("Requested character count ", iIntValue, " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                line = str3.substring(length4);
                Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
                if (line != null) {
                    Intrinsics.checkNotNullParameter(line, "line");
                } else {
                    line = str3;
                }
            }
            if (line != null) {
                arrayList3.add(line);
            }
            length = i10;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        CollectionsKt___CollectionsKt.x(arrayList3, sb2, "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
        return sb2.toString();
    }

    public static String c(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "marginPrefix");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "marginPrefix");
        if (StringsKt.G(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listM = t.m(new q(str));
        int length = str.length();
        listM.size();
        int iF = p.f(listM);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM) {
            int i11 = i10 + 1;
            String line = null;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            String str2 = (String) obj;
            if ((i10 != 0 && i10 != iF) || !StringsKt.G(str2)) {
                int length2 = str2.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!CharsKt.b(str2.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1 && n.p(str2, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, i12, false)) {
                    line = str2.substring(HiAnalyticsConstant.REPORT_VAL_SEPARATOR.length() + i12);
                    Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
                }
                if (line != null) {
                    Intrinsics.checkNotNullParameter(line, "line");
                } else {
                    line = str2;
                }
            }
            if (line != null) {
                arrayList.add(line);
            }
            i10 = i11;
        }
        StringBuilder sb2 = new StringBuilder(length);
        CollectionsKt___CollectionsKt.x(arrayList, sb2, "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
        return sb2.toString();
    }
}
