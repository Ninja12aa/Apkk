package O0;

import android.net.Uri;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import v0.C1342E;
import x4.C1447H;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f4808a = Pattern.compile("([a-z])=\\s?((?:.|\f)+)");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f4809b = Pattern.compile("^([a-z])=$");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f4810c = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::((?:.|\f)*))?");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f4811d = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        throw v0.C1342E.b("Malformed SDP line: ".concat(r11), null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static F a(String str) {
        char c3;
        char c9;
        E e9 = new E();
        String str2 = A.f4774h;
        if (!str.contains(str2)) {
            str2 = A.f4773g;
        }
        String str3 = AbstractC1527v.f17731a;
        char c10 = 65535;
        String[] split = str.split(str2, -1);
        int length = split.length;
        C0190a c0190a = null;
        int i9 = 0;
        boolean z8 = false;
        while (true) {
            C1447H c1447h = e9.f4787b;
            if (i9 >= length) {
                if (c0190a != null) {
                    try {
                        c1447h.a(c0190a.a());
                    } catch (IllegalArgumentException | IllegalStateException e10) {
                        throw C1342E.b(null, e10);
                    }
                }
                try {
                    return new F(e9);
                } catch (IllegalArgumentException | IllegalStateException e11) {
                    throw C1342E.b(null, e11);
                }
            }
            String trim = split[i9].trim();
            if (!trim.isEmpty()) {
                Matcher matcher = f4808a.matcher(trim);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    group.getClass();
                    String group2 = matcher.group(2);
                    group2.getClass();
                    switch (group.hashCode()) {
                        case 97:
                            if (group.equals("a")) {
                                c3 = 11;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 98:
                            if (group.equals("b")) {
                                c3 = '\b';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 99:
                            if (group.equals("c")) {
                                c3 = 7;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 100:
                        case 102:
                        case 103:
                        case 104:
                        case 106:
                        case 108:
                        case 110:
                        case 113:
                        case 119:
                        case 120:
                        case 121:
                        default:
                            c3 = 65535;
                            break;
                        case 101:
                            if (group.equals("e")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 105:
                            if (group.equals("i")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 107:
                            if (group.equals("k")) {
                                c3 = '\n';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 109:
                            if (group.equals("m")) {
                                c3 = '\f';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 111:
                            if (group.equals("o")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 112:
                            if (group.equals("p")) {
                                c3 = 6;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 114:
                            if (group.equals("r")) {
                                c3 = '\r';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 115:
                            if (group.equals("s")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 116:
                            if (group.equals("t")) {
                                c3 = '\t';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 117:
                            if (group.equals("u")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 118:
                            if (group.equals("v")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 122:
                            if (group.equals("z")) {
                                c3 = 14;
                                break;
                            }
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            c9 = 65535;
                            if (!"0".equals(group2)) {
                                throw C1342E.b("SDP version " + group2 + " is not supported.", null);
                            }
                            continue;
                            i9++;
                            c10 = c9;
                        case 1:
                            c9 = 65535;
                            e9.f4790e = group2;
                            continue;
                            i9++;
                            c10 = c9;
                        case 2:
                            c9 = 65535;
                            e9.f4789d = group2;
                            continue;
                            i9++;
                            c10 = c9;
                        case 3:
                            c9 = 65535;
                            if (!z8) {
                                if (c0190a == null) {
                                    e9.f4795j = group2;
                                    continue;
                                } else {
                                    c0190a.f4824g = group2;
                                }
                            }
                            i9++;
                            c10 = c9;
                        case 4:
                            c9 = 65535;
                            e9.f4792g = Uri.parse(group2);
                            continue;
                            i9++;
                            c10 = c9;
                        case 5:
                            c9 = 65535;
                            e9.f4796k = group2;
                            continue;
                            i9++;
                            c10 = c9;
                        case 6:
                            c9 = 65535;
                            e9.l = group2;
                            continue;
                            i9++;
                            c10 = c9;
                        case 7:
                            c9 = 65535;
                            if (!z8) {
                                if (c0190a == null) {
                                    e9.f4793h = group2;
                                    continue;
                                } else {
                                    c0190a.f4825h = group2;
                                }
                            }
                            i9++;
                            c10 = c9;
                        case '\b':
                            if (!z8) {
                                c9 = 65535;
                                String[] split2 = group2.split(":\\s?", -1);
                                AbstractC1506a.c(split2.length == 2);
                                int parseInt = Integer.parseInt(split2[1]);
                                if (c0190a == null) {
                                    e9.f4788c = parseInt * PipesIterator.DEFAULT_QUEUE_SIZE;
                                    continue;
                                } else {
                                    c0190a.f4823f = parseInt * PipesIterator.DEFAULT_QUEUE_SIZE;
                                }
                                i9++;
                                c10 = c9;
                            }
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            e9.f4791f = group2;
                            break;
                        case '\n':
                            if (!z8) {
                                if (c0190a != null) {
                                    c0190a.f4826i = group2;
                                    break;
                                } else {
                                    e9.f4794i = group2;
                                    break;
                                }
                            }
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            if (!z8) {
                                Matcher matcher2 = f4810c.matcher(group2);
                                if (!matcher2.matches()) {
                                    throw C1342E.b("Malformed Attribute line: ".concat(trim), null);
                                }
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                String group4 = matcher2.group(2);
                                if (group4 == null) {
                                    group4 = StringUtils.EMPTY;
                                }
                                if (c0190a != null) {
                                    c0190a.f4822e.put(group3, group4);
                                    break;
                                } else {
                                    e9.f4786a.put(group3, group4);
                                    break;
                                }
                            }
                            break;
                        case '\f':
                            if (c0190a != null) {
                                try {
                                    c1447h.a(c0190a.a());
                                } catch (IllegalArgumentException | IllegalStateException e12) {
                                    throw C1342E.b(null, e12);
                                }
                            }
                            Matcher matcher3 = f4811d.matcher(group2);
                            if (!matcher3.matches()) {
                                throw C1342E.b("Malformed SDP media description line: ".concat(group2), null);
                            }
                            String group5 = matcher3.group(1);
                            group5.getClass();
                            String group6 = matcher3.group(2);
                            group6.getClass();
                            String group7 = matcher3.group(3);
                            group7.getClass();
                            String group8 = matcher3.group(4);
                            group8.getClass();
                            try {
                                c0190a = new C0190a(group5, Integer.parseInt(group6), Integer.parseInt(group8), group7);
                            } catch (NumberFormatException e13) {
                                AbstractC1506a.B("SDPParser", "Malformed SDP media description line: ".concat(group2), e13);
                                c0190a = null;
                            }
                            if (c0190a != null) {
                                z8 = false;
                                break;
                            } else {
                                z8 = true;
                                break;
                            }
                    }
                    c9 = 65535;
                    i9++;
                    c10 = c9;
                } else {
                    Matcher matcher4 = f4809b.matcher(trim);
                    if (!matcher4.matches() || !Objects.equals(matcher4.group(1), "i")) {
                    }
                }
            }
            c9 = c10;
            i9++;
            c10 = c9;
        }
    }
}
