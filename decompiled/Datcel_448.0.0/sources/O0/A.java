package O0;

import android.net.Uri;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import v0.C1342E;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.C1448I;
import x4.C1453N;
import x4.i0;
import x4.x0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f4767a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f4768b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f4769c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f4770d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f4771e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f4772f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* renamed from: g, reason: collision with root package name */
    public static final String f4773g = new String(new byte[]{10});

    /* renamed from: h, reason: collision with root package name */
    public static final String f4774h = new String(new byte[]{13, 10});

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                return 0;
        }
    }

    public static i0 b(String str) {
        if (str == null) {
            C1448I c1448i = AbstractC1451L.f17499b;
            return i0.f17552e;
        }
        AbstractC1484t.d(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String str2 = AbstractC1527v.f17731a;
        int i9 = 0;
        for (String str3 : str.split(",\\s?", -1)) {
            int a2 = a(str3);
            if (a2 != 0) {
                Integer valueOf = Integer.valueOf(a2);
                int i10 = i9 + 1;
                int e9 = AbstractC1444E.e(objArr.length, i10);
                if (e9 > objArr.length) {
                    objArr = Arrays.copyOf(objArr, e9);
                }
                objArr[i9] = valueOf;
                i9 = i10;
            }
        }
        return AbstractC1451L.B(i9, objArr);
    }

    public static F0.l c(String str) {
        long parseInt;
        Matcher matcher = f4770d.matcher(str);
        if (!matcher.matches()) {
            throw C1342E.b(str, null);
        }
        String group = matcher.group(1);
        group.getClass();
        if (matcher.group(2) != null) {
            try {
                parseInt = Integer.parseInt(r0) * 1000;
            } catch (NumberFormatException e9) {
                throw C1342E.b(str, e9);
            }
        } else {
            parseInt = 60000;
        }
        return new F0.l(group, parseInt, 2);
    }

    public static G0.u d(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER)) {
            return null;
        }
        String str = AbstractC1527v.f17731a;
        String[] split = userInfo.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, 2);
        return new G0.u(split[0], 2, split[1]);
    }

    public static t3.o e(String str) {
        Matcher matcher = f4771e.matcher(str);
        boolean find = matcher.find();
        String str2 = StringUtils.EMPTY;
        if (find) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(3);
            group2.getClass();
            String group3 = matcher.group(4);
            if (group3 != null) {
                str2 = group3;
            }
            return new t3.o(2, group, group2, str2);
        }
        Matcher matcher2 = f4772f.matcher(str);
        if (matcher2.matches()) {
            String group4 = matcher2.group(1);
            group4.getClass();
            return new t3.o(1, group4, StringUtils.EMPTY, StringUtils.EMPTY);
        }
        throw C1342E.b("Invalid WWW-Authenticate header " + str, null);
    }

    public static i0 f(B b9) {
        AbstractC1506a.c(b9.f4777c.b("CSeq") != null);
        C1447H c1447h = new C1447H(4);
        Object[] objArr = {g(b9.f4776b), b9.f4775a, "RTSP/1.0"};
        String str = AbstractC1527v.f17731a;
        c1447h.a(String.format(Locale.US, "%s %s %s", objArr));
        C1453N c1453n = b9.f4777c.f4911a;
        x0 it = c1453n.f17511d.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            AbstractC1451L d4 = c1453n.d(str2);
            for (int i9 = 0; i9 < d4.size(); i9++) {
                c1447h.a(String.format(Locale.US, "%s: %s", str2, d4.get(i9)));
            }
        }
        c1447h.a(StringUtils.EMPTY);
        c1447h.a(b9.f4778d);
        return c1447h.f();
    }

    public static String g(int i9) {
        switch (i9) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
