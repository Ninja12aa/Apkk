package C1;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.utils.StringUtils;
import x0.C1435b;
import x1.C1436a;
import x1.k;
import x1.l;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.C1521p;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f1046d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f1047e = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f1048a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1049b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f1050c = new C1521p();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static C1435b b(Spanned spanned, String str) {
        char c3;
        char c9;
        float f9;
        int i9;
        if (str == null) {
            return new C1435b(spanned, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        int i10 = (c3 == 0 || c3 == 1 || c3 == 2) ? 0 : (c3 == 3 || c3 == 4 || c3 == 5) ? 2 : 1;
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c9 = 0;
                    break;
                }
                c9 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c9 = 1;
                    break;
                }
                c9 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c9 = 2;
                    break;
                }
                c9 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c9 = 6;
                    break;
                }
                c9 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c9 = 7;
                    break;
                }
                c9 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c9 = '\b';
                    break;
                }
                c9 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c9 = 3;
                    break;
                }
                c9 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c9 = 4;
                    break;
                }
                c9 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c9 = 5;
                    break;
                }
                c9 = 65535;
                break;
            default:
                c9 = 65535;
                break;
        }
        int i11 = (c9 == 0 || c9 == 1 || c9 == 2) ? 2 : (c9 == 3 || c9 == 4 || c9 == 5) ? 0 : 1;
        float f10 = 0.92f;
        if (i10 == 0) {
            f9 = 0.08f;
        } else if (i10 == 1) {
            f9 = 0.5f;
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            f9 = 0.92f;
        }
        if (i11 == 0) {
            i9 = i11;
            f10 = 0.08f;
        } else if (i11 == 1) {
            i9 = i11;
            f10 = 0.5f;
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException();
            }
            i9 = i11;
        }
        return new C1435b(spanned, null, null, null, f10, 0, i9, f9, i10, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
    }

    public static long c(Matcher matcher, int i9) {
        String group = matcher.group(i9 + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0L;
        String group2 = matcher.group(i9 + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * 60000) + parseLong;
        String group3 = matcher.group(i9 + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i9 + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
    }

    @Override // x1.l
    public final void C(byte[] bArr, int i9, int i10, k kVar, InterfaceC1511f interfaceC1511f) {
        String l;
        String str;
        a aVar = this;
        C1521p c1521p = aVar.f1050c;
        c1521p.H(bArr, i9 + i10);
        c1521p.J(i9);
        Charset F5 = c1521p.F();
        if (F5 == null) {
            F5 = StandardCharsets.UTF_8;
        }
        long j9 = kVar.f17464a;
        long j10 = -9223372036854775807L;
        ArrayList arrayList = (j9 == -9223372036854775807L || !kVar.f17465b) ? null : new ArrayList();
        while (true) {
            String l8 = c1521p.l(F5);
            if (l8 == null) {
                break;
            }
            if (!l8.isEmpty()) {
                try {
                    Integer.parseInt(l8);
                    l = c1521p.l(F5);
                } catch (NumberFormatException unused) {
                    AbstractC1506a.A("SubripParser", "Skipping invalid index: ".concat(l8));
                }
                if (l == null) {
                    AbstractC1506a.A("SubripParser", "Unexpected end");
                    break;
                }
                Matcher matcher = f1046d.matcher(l);
                if (matcher.matches()) {
                    long c3 = c(matcher, 1);
                    long c9 = c(matcher, 6);
                    StringBuilder sb = aVar.f1048a;
                    long j11 = j10;
                    sb.setLength(0);
                    ArrayList arrayList2 = aVar.f1049b;
                    arrayList2.clear();
                    String l9 = c1521p.l(F5);
                    while (!TextUtils.isEmpty(l9)) {
                        if (sb.length() > 0) {
                            sb.append("<br>");
                        }
                        String trim = l9.trim();
                        StringBuilder sb2 = new StringBuilder(trim);
                        Matcher matcher2 = f1047e.matcher(trim);
                        int i11 = 0;
                        while (matcher2.find()) {
                            Matcher matcher3 = matcher2;
                            String group = matcher3.group();
                            arrayList2.add(group);
                            int start = matcher3.start() - i11;
                            int length = group.length();
                            sb2.replace(start, start + length, StringUtils.EMPTY);
                            i11 += length;
                            matcher2 = matcher3;
                            j9 = j9;
                        }
                        sb.append(sb2.toString());
                        l9 = c1521p.l(F5);
                        j9 = j9;
                    }
                    long j12 = j9;
                    Spanned fromHtml = Html.fromHtml(sb.toString());
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList2.size()) {
                            str = null;
                            break;
                        }
                        str = (String) arrayList2.get(i12);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (j12 == j11 || c9 >= j12) {
                        interfaceC1511f.accept(new C1436a(c3, c9 - c3, AbstractC1451L.H(b(fromHtml, str))));
                    } else if (arrayList != null) {
                        arrayList.add(new C1436a(c3, c9 - c3, AbstractC1451L.H(b(fromHtml, str))));
                    }
                    aVar = this;
                    j10 = j11;
                    j9 = j12;
                } else {
                    AbstractC1506a.A("SubripParser", "Skipping invalid timing: ".concat(l));
                    aVar = this;
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC1511f.accept((C1436a) it.next());
            }
        }
    }

    @Override // x1.l
    public final int y() {
        return 1;
    }
}
