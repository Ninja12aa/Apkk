package W0;

import A0.B;
import E0.x;
import S0.J;
import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import x4.AbstractC1451L;
import x4.AbstractC1456Q;
import x4.AbstractC1484t;
import x4.i0;
import y0.AbstractC1506a;
import y0.C1519n;
import y0.C1520o;
import y0.C1523r;

/* loaded from: classes.dex */
public final class g implements d, B {

    /* renamed from: p, reason: collision with root package name */
    public static final i0 f7185p = AbstractC1451L.G(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* renamed from: q, reason: collision with root package name */
    public static final i0 f7186q = AbstractC1451L.G(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* renamed from: r, reason: collision with root package name */
    public static final i0 f7187r = AbstractC1451L.G(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* renamed from: s, reason: collision with root package name */
    public static final i0 f7188s = AbstractC1451L.G(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* renamed from: t, reason: collision with root package name */
    public static final i0 f7189t = AbstractC1451L.G(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* renamed from: u, reason: collision with root package name */
    public static final i0 f7190u = AbstractC1451L.G(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* renamed from: v, reason: collision with root package name */
    public static g f7191v;

    /* renamed from: a, reason: collision with root package name */
    public final Context f7192a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1456Q f7193b;

    /* renamed from: c, reason: collision with root package name */
    public final x f7194c;

    /* renamed from: d, reason: collision with root package name */
    public final C1523r f7195d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7196e;

    /* renamed from: f, reason: collision with root package name */
    public final s f7197f;

    /* renamed from: g, reason: collision with root package name */
    public int f7198g;

    /* renamed from: h, reason: collision with root package name */
    public long f7199h;

    /* renamed from: i, reason: collision with root package name */
    public long f7200i;

    /* renamed from: j, reason: collision with root package name */
    public long f7201j;

    /* renamed from: k, reason: collision with root package name */
    public long f7202k;
    public long l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public int f7203n;

    /* renamed from: o, reason: collision with root package name */
    public String f7204o;

    public g(Context context, HashMap hashMap) {
        boolean z8;
        C1523r c1523r = C1523r.f17723a;
        this.f7192a = context == null ? null : context.getApplicationContext();
        this.f7193b = AbstractC1456Q.a(hashMap);
        this.f7194c = new x(19);
        this.f7197f = new s();
        this.f7195d = c1523r;
        this.f7196e = true;
        if (context == null) {
            this.f7203n = 0;
            this.l = 1000000L;
            return;
        }
        C1520o a2 = C1520o.a(context);
        int b9 = a2.b();
        this.f7203n = b9;
        this.l = a(b9);
        f fVar = new f(this);
        Executor o8 = AbstractC1506a.o();
        CopyOnWriteArrayList copyOnWriteArrayList = a2.f17710b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1519n c1519n = (C1519n) it.next();
            if (c1519n.f17705a.get() == null) {
                copyOnWriteArrayList.remove(c1519n);
            }
        }
        C1519n c1519n2 = new C1519n(a2, fVar, o8);
        synchronized (a2.f17711c) {
            a2.f17710b.add(c1519n2);
            z8 = a2.f17713e;
        }
        if (z8) {
            c1519n2.f17706b.execute(new com.google.android.material.timepicker.e(c1519n2, 18));
        }
    }

    public final long a(int i9) {
        char c3;
        int[] iArr;
        long longValue;
        Integer valueOf = Integer.valueOf(i9);
        AbstractC1456Q abstractC1456Q = this.f7193b;
        Long l = (Long) abstractC1456Q.get(valueOf);
        if (l == null) {
            l = (Long) abstractC1456Q.get(0);
        } else if (l.longValue() == -9223372036854775807L) {
            String str = this.f7204o;
            if (str == null) {
                str = StringUtils.EMPTY;
            }
            char c9 = 65535;
            switch (str.hashCode()) {
                case 2083:
                    c3 = 1;
                    if (str.equals("AD")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case 2084:
                    c3 = 1;
                    if (str.equals("AE")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case 2085:
                    c3 = 1;
                    if (str.equals("AF")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 2086:
                    c3 = 1;
                    if (str.equals("AG")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 2088:
                    c3 = 1;
                    if (str.equals("AI")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 2091:
                    c3 = 1;
                    if (str.equals("AL")) {
                        c9 = 5;
                        break;
                    }
                    break;
                case 2092:
                    c3 = 1;
                    if (str.equals("AM")) {
                        c9 = 6;
                        break;
                    }
                    break;
                case 2094:
                    c3 = 1;
                    if (str.equals("AO")) {
                        c9 = 7;
                        break;
                    }
                    break;
                case 2096:
                    c3 = 1;
                    if (str.equals("AQ")) {
                        c9 = '\b';
                        break;
                    }
                    break;
                case 2097:
                    c3 = 1;
                    if (str.equals("AR")) {
                        c9 = '\t';
                        break;
                    }
                    break;
                case 2098:
                    c3 = 1;
                    if (str.equals("AS")) {
                        c9 = '\n';
                        break;
                    }
                    break;
                case 2099:
                    c3 = 1;
                    if (str.equals("AT")) {
                        c9 = 11;
                        break;
                    }
                    break;
                case 2100:
                    c3 = 1;
                    if (str.equals("AU")) {
                        c9 = '\f';
                        break;
                    }
                    break;
                case 2102:
                    c3 = 1;
                    if (str.equals("AW")) {
                        c9 = '\r';
                        break;
                    }
                    break;
                case 2103:
                    c3 = 1;
                    if (str.equals("AX")) {
                        c9 = 14;
                        break;
                    }
                    break;
                case 2105:
                    c3 = 1;
                    if (str.equals("AZ")) {
                        c9 = 15;
                        break;
                    }
                    break;
                case 2111:
                    c3 = 1;
                    if (str.equals("BA")) {
                        c9 = 16;
                        break;
                    }
                    break;
                case 2112:
                    c3 = 1;
                    if (str.equals("BB")) {
                        c9 = 17;
                        break;
                    }
                    break;
                case 2114:
                    c3 = 1;
                    if (str.equals("BD")) {
                        c9 = 18;
                        break;
                    }
                    break;
                case 2115:
                    c3 = 1;
                    if (str.equals("BE")) {
                        c9 = 19;
                        break;
                    }
                    break;
                case 2116:
                    c3 = 1;
                    if (str.equals("BF")) {
                        c9 = 20;
                        break;
                    }
                    break;
                case 2117:
                    c3 = 1;
                    if (str.equals("BG")) {
                        c9 = 21;
                        break;
                    }
                    break;
                case 2118:
                    c3 = 1;
                    if (str.equals("BH")) {
                        c9 = 22;
                        break;
                    }
                    break;
                case 2119:
                    c3 = 1;
                    if (str.equals("BI")) {
                        c9 = 23;
                        break;
                    }
                    break;
                case 2120:
                    c3 = 1;
                    if (str.equals("BJ")) {
                        c9 = 24;
                        break;
                    }
                    break;
                case 2122:
                    c3 = 1;
                    if (str.equals("BL")) {
                        c9 = 25;
                        break;
                    }
                    break;
                case 2123:
                    c3 = 1;
                    if (str.equals("BM")) {
                        c9 = 26;
                        break;
                    }
                    break;
                case 2124:
                    c3 = 1;
                    if (str.equals("BN")) {
                        c9 = 27;
                        break;
                    }
                    break;
                case 2125:
                    c3 = 1;
                    if (str.equals("BO")) {
                        c9 = 28;
                        break;
                    }
                    break;
                case 2127:
                    c3 = 1;
                    if (str.equals("BQ")) {
                        c9 = 29;
                        break;
                    }
                    break;
                case 2128:
                    c3 = 1;
                    if (str.equals("BR")) {
                        c9 = 30;
                        break;
                    }
                    break;
                case 2129:
                    c3 = 1;
                    if (str.equals("BS")) {
                        c9 = 31;
                        break;
                    }
                    break;
                case 2130:
                    c3 = 1;
                    if (str.equals("BT")) {
                        c9 = ' ';
                        break;
                    }
                    break;
                case 2133:
                    c3 = 1;
                    if (str.equals("BW")) {
                        c9 = '!';
                        break;
                    }
                    break;
                case 2135:
                    c3 = 1;
                    if (str.equals("BY")) {
                        c9 = '\"';
                        break;
                    }
                    break;
                case 2136:
                    c3 = 1;
                    if (str.equals("BZ")) {
                        c9 = '#';
                        break;
                    }
                    break;
                case 2142:
                    c3 = 1;
                    if (str.equals("CA")) {
                        c9 = '$';
                        break;
                    }
                    break;
                case 2145:
                    c3 = 1;
                    if (str.equals("CD")) {
                        c9 = '%';
                        break;
                    }
                    break;
                case 2147:
                    c3 = 1;
                    if (str.equals("CF")) {
                        c9 = '&';
                        break;
                    }
                    break;
                case 2148:
                    c3 = 1;
                    if (str.equals("CG")) {
                        c9 = '\'';
                        break;
                    }
                    break;
                case 2149:
                    c3 = 1;
                    if (str.equals("CH")) {
                        c9 = '(';
                        break;
                    }
                    break;
                case 2150:
                    c3 = 1;
                    if (str.equals("CI")) {
                        c9 = ')';
                        break;
                    }
                    break;
                case 2152:
                    c3 = 1;
                    if (str.equals("CK")) {
                        c9 = '*';
                        break;
                    }
                    break;
                case 2153:
                    c3 = 1;
                    if (str.equals("CL")) {
                        c9 = '+';
                        break;
                    }
                    break;
                case 2154:
                    c3 = 1;
                    if (str.equals("CM")) {
                        c9 = ',';
                        break;
                    }
                    break;
                case 2155:
                    c3 = 1;
                    if (str.equals("CN")) {
                        c9 = '-';
                        break;
                    }
                    break;
                case 2156:
                    c3 = 1;
                    if (str.equals("CO")) {
                        c9 = '.';
                        break;
                    }
                    break;
                case 2159:
                    c3 = 1;
                    if (str.equals("CR")) {
                        c9 = '/';
                        break;
                    }
                    break;
                case 2162:
                    c3 = 1;
                    if (str.equals("CU")) {
                        c9 = '0';
                        break;
                    }
                    break;
                case 2163:
                    c3 = 1;
                    if (str.equals("CV")) {
                        c9 = '1';
                        break;
                    }
                    break;
                case 2164:
                    c3 = 1;
                    if (str.equals("CW")) {
                        c9 = '2';
                        break;
                    }
                    break;
                case 2165:
                    c3 = 1;
                    if (str.equals("CX")) {
                        c9 = '3';
                        break;
                    }
                    break;
                case 2166:
                    c3 = 1;
                    if (str.equals("CY")) {
                        c9 = '4';
                        break;
                    }
                    break;
                case 2167:
                    c3 = 1;
                    if (str.equals("CZ")) {
                        c9 = '5';
                        break;
                    }
                    break;
                case 2177:
                    c3 = 1;
                    if (str.equals("DE")) {
                        c9 = '6';
                        break;
                    }
                    break;
                case 2182:
                    c3 = 1;
                    if (str.equals("DJ")) {
                        c9 = '7';
                        break;
                    }
                    break;
                case 2183:
                    c3 = 1;
                    if (str.equals("DK")) {
                        c9 = '8';
                        break;
                    }
                    break;
                case 2185:
                    c3 = 1;
                    if (str.equals("DM")) {
                        c9 = '9';
                        break;
                    }
                    break;
                case 2187:
                    c3 = 1;
                    if (str.equals("DO")) {
                        c9 = ':';
                        break;
                    }
                    break;
                case 2198:
                    c3 = 1;
                    if (str.equals("DZ")) {
                        c9 = ';';
                        break;
                    }
                    break;
                case 2206:
                    c3 = 1;
                    if (str.equals("EC")) {
                        c9 = '<';
                        break;
                    }
                    break;
                case 2208:
                    c3 = 1;
                    if (str.equals("EE")) {
                        c9 = '=';
                        break;
                    }
                    break;
                case 2210:
                    c3 = 1;
                    if (str.equals("EG")) {
                        c9 = '>';
                        break;
                    }
                    break;
                case 2221:
                    c3 = 1;
                    if (str.equals("ER")) {
                        c9 = '?';
                        break;
                    }
                    break;
                case 2222:
                    c3 = 1;
                    if (str.equals("ES")) {
                        c9 = '@';
                        break;
                    }
                    break;
                case 2223:
                    c3 = 1;
                    if (str.equals("ET")) {
                        c9 = 'A';
                        break;
                    }
                    break;
                case 2243:
                    c3 = 1;
                    if (str.equals("FI")) {
                        c9 = 'B';
                        break;
                    }
                    break;
                case 2244:
                    c3 = 1;
                    if (str.equals("FJ")) {
                        c9 = 'C';
                        break;
                    }
                    break;
                case 2245:
                    c3 = 1;
                    if (str.equals("FK")) {
                        c9 = 'D';
                        break;
                    }
                    break;
                case 2247:
                    c3 = 1;
                    if (str.equals("FM")) {
                        c9 = 'E';
                        break;
                    }
                    break;
                case 2249:
                    c3 = 1;
                    if (str.equals("FO")) {
                        c9 = 'F';
                        break;
                    }
                    break;
                case 2252:
                    c3 = 1;
                    if (str.equals("FR")) {
                        c9 = 'G';
                        break;
                    }
                    break;
                case 2266:
                    c3 = 1;
                    if (str.equals("GA")) {
                        c9 = 'H';
                        break;
                    }
                    break;
                case 2267:
                    c3 = 1;
                    if (str.equals("GB")) {
                        c9 = 'I';
                        break;
                    }
                    break;
                case 2269:
                    c3 = 1;
                    if (str.equals("GD")) {
                        c9 = 'J';
                        break;
                    }
                    break;
                case 2270:
                    c3 = 1;
                    if (str.equals("GE")) {
                        c9 = 'K';
                        break;
                    }
                    break;
                case 2271:
                    c3 = 1;
                    if (str.equals("GF")) {
                        c9 = 'L';
                        break;
                    }
                    break;
                case 2272:
                    c3 = 1;
                    if (str.equals("GG")) {
                        c9 = 'M';
                        break;
                    }
                    break;
                case 2273:
                    c3 = 1;
                    if (str.equals("GH")) {
                        c9 = 'N';
                        break;
                    }
                    break;
                case 2274:
                    c3 = 1;
                    if (str.equals("GI")) {
                        c9 = 'O';
                        break;
                    }
                    break;
                case 2277:
                    c3 = 1;
                    if (str.equals("GL")) {
                        c9 = 'P';
                        break;
                    }
                    break;
                case 2278:
                    c3 = 1;
                    if (str.equals("GM")) {
                        c9 = 'Q';
                        break;
                    }
                    break;
                case 2279:
                    c3 = 1;
                    if (str.equals("GN")) {
                        c9 = 'R';
                        break;
                    }
                    break;
                case 2281:
                    c3 = 1;
                    if (str.equals("GP")) {
                        c9 = 'S';
                        break;
                    }
                    break;
                case 2282:
                    c3 = 1;
                    if (str.equals("GQ")) {
                        c9 = 'T';
                        break;
                    }
                    break;
                case 2283:
                    c3 = 1;
                    if (str.equals("GR")) {
                        c9 = 'U';
                        break;
                    }
                    break;
                case 2285:
                    c3 = 1;
                    if (str.equals("GT")) {
                        c9 = 'V';
                        break;
                    }
                    break;
                case 2286:
                    c3 = 1;
                    if (str.equals("GU")) {
                        c9 = 'W';
                        break;
                    }
                    break;
                case 2288:
                    c3 = 1;
                    if (str.equals("GW")) {
                        c9 = 'X';
                        break;
                    }
                    break;
                case 2290:
                    c3 = 1;
                    if (str.equals("GY")) {
                        c9 = 'Y';
                        break;
                    }
                    break;
                case 2307:
                    c3 = 1;
                    if (str.equals("HK")) {
                        c9 = 'Z';
                        break;
                    }
                    break;
                case 2314:
                    c3 = 1;
                    if (str.equals("HR")) {
                        c9 = '[';
                        break;
                    }
                    break;
                case 2316:
                    c3 = 1;
                    if (str.equals("HT")) {
                        c9 = '\\';
                        break;
                    }
                    break;
                case 2317:
                    c3 = 1;
                    if (str.equals("HU")) {
                        c9 = ']';
                        break;
                    }
                    break;
                case 2331:
                    c3 = 1;
                    if (str.equals("ID")) {
                        c9 = '^';
                        break;
                    }
                    break;
                case 2332:
                    c3 = 1;
                    if (str.equals("IE")) {
                        c9 = '_';
                        break;
                    }
                    break;
                case 2339:
                    c3 = 1;
                    if (str.equals("IL")) {
                        c9 = '`';
                        break;
                    }
                    break;
                case 2340:
                    c3 = 1;
                    if (str.equals("IM")) {
                        c9 = 'a';
                        break;
                    }
                    break;
                case 2341:
                    c3 = 1;
                    if (str.equals("IN")) {
                        c9 = 'b';
                        break;
                    }
                    break;
                case 2342:
                    c3 = 1;
                    if (str.equals("IO")) {
                        c9 = 'c';
                        break;
                    }
                    break;
                case 2344:
                    c3 = 1;
                    if (str.equals("IQ")) {
                        c9 = 'd';
                        break;
                    }
                    break;
                case 2345:
                    c3 = 1;
                    if (str.equals("IR")) {
                        c9 = 'e';
                        break;
                    }
                    break;
                case 2346:
                    c3 = 1;
                    if (str.equals("IS")) {
                        c9 = 'f';
                        break;
                    }
                    break;
                case 2347:
                    c3 = 1;
                    if (str.equals("IT")) {
                        c9 = 'g';
                        break;
                    }
                    break;
                case 2363:
                    c3 = 1;
                    if (str.equals("JE")) {
                        c9 = 'h';
                        break;
                    }
                    break;
                case 2371:
                    c3 = 1;
                    if (str.equals("JM")) {
                        c9 = 'i';
                        break;
                    }
                    break;
                case 2373:
                    c3 = 1;
                    if (str.equals("JO")) {
                        c9 = 'j';
                        break;
                    }
                    break;
                case 2374:
                    c3 = 1;
                    if (str.equals("JP")) {
                        c9 = 'k';
                        break;
                    }
                    break;
                case 2394:
                    c3 = 1;
                    if (str.equals("KE")) {
                        c9 = 'l';
                        break;
                    }
                    break;
                case 2396:
                    c3 = 1;
                    if (str.equals("KG")) {
                        c9 = 'm';
                        break;
                    }
                    break;
                case 2397:
                    c3 = 1;
                    if (str.equals("KH")) {
                        c9 = 'n';
                        break;
                    }
                    break;
                case 2398:
                    c3 = 1;
                    if (str.equals("KI")) {
                        c9 = 'o';
                        break;
                    }
                    break;
                case 2402:
                    c3 = 1;
                    if (str.equals("KM")) {
                        c9 = 'p';
                        break;
                    }
                    break;
                case 2403:
                    c3 = 1;
                    if (str.equals("KN")) {
                        c9 = 'q';
                        break;
                    }
                    break;
                case 2407:
                    c3 = 1;
                    if (str.equals("KR")) {
                        c9 = 'r';
                        break;
                    }
                    break;
                case 2412:
                    c3 = 1;
                    if (str.equals("KW")) {
                        c9 = 's';
                        break;
                    }
                    break;
                case 2414:
                    c3 = 1;
                    if (str.equals("KY")) {
                        c9 = 't';
                        break;
                    }
                    break;
                case 2415:
                    c3 = 1;
                    if (str.equals("KZ")) {
                        c9 = 'u';
                        break;
                    }
                    break;
                case 2421:
                    c3 = 1;
                    if (str.equals("LA")) {
                        c9 = 'v';
                        break;
                    }
                    break;
                case 2422:
                    c3 = 1;
                    if (str.equals("LB")) {
                        c9 = 'w';
                        break;
                    }
                    break;
                case 2423:
                    c3 = 1;
                    if (str.equals("LC")) {
                        c9 = 'x';
                        break;
                    }
                    break;
                case 2429:
                    c3 = 1;
                    if (str.equals("LI")) {
                        c9 = 'y';
                        break;
                    }
                    break;
                case 2431:
                    c3 = 1;
                    if (str.equals("LK")) {
                        c9 = 'z';
                        break;
                    }
                    break;
                case 2438:
                    c3 = 1;
                    if (str.equals("LR")) {
                        c9 = '{';
                        break;
                    }
                    break;
                case 2439:
                    c3 = 1;
                    if (str.equals("LS")) {
                        c9 = '|';
                        break;
                    }
                    break;
                case 2440:
                    c3 = 1;
                    if (str.equals("LT")) {
                        c9 = '}';
                        break;
                    }
                    break;
                case 2441:
                    c3 = 1;
                    if (str.equals("LU")) {
                        c9 = '~';
                        break;
                    }
                    break;
                case 2442:
                    c3 = 1;
                    if (str.equals("LV")) {
                        c9 = 127;
                        break;
                    }
                    break;
                case 2445:
                    c3 = 1;
                    if (str.equals("LY")) {
                        c9 = 128;
                        break;
                    }
                    break;
                case 2452:
                    c3 = 1;
                    if (str.equals("MA")) {
                        c9 = 129;
                        break;
                    }
                    break;
                case 2454:
                    c3 = 1;
                    if (str.equals("MC")) {
                        c9 = 130;
                        break;
                    }
                    break;
                case 2455:
                    c3 = 1;
                    if (str.equals("MD")) {
                        c9 = 131;
                        break;
                    }
                    break;
                case 2456:
                    c3 = 1;
                    if (str.equals("ME")) {
                        c9 = 132;
                        break;
                    }
                    break;
                case 2457:
                    c3 = 1;
                    if (str.equals("MF")) {
                        c9 = 133;
                        break;
                    }
                    break;
                case 2458:
                    c3 = 1;
                    if (str.equals("MG")) {
                        c9 = 134;
                        break;
                    }
                    break;
                case 2459:
                    c3 = 1;
                    if (str.equals("MH")) {
                        c9 = 135;
                        break;
                    }
                    break;
                case 2462:
                    c3 = 1;
                    if (str.equals("MK")) {
                        c9 = 136;
                        break;
                    }
                    break;
                case 2463:
                    c3 = 1;
                    if (str.equals("ML")) {
                        c9 = 137;
                        break;
                    }
                    break;
                case 2464:
                    c3 = 1;
                    if (str.equals("MM")) {
                        c9 = 138;
                        break;
                    }
                    break;
                case 2465:
                    c3 = 1;
                    if (str.equals("MN")) {
                        c9 = 139;
                        break;
                    }
                    break;
                case 2466:
                    c3 = 1;
                    if (str.equals("MO")) {
                        c9 = 140;
                        break;
                    }
                    break;
                case 2467:
                    c3 = 1;
                    if (str.equals("MP")) {
                        c9 = 141;
                        break;
                    }
                    break;
                case 2468:
                    c3 = 1;
                    if (str.equals("MQ")) {
                        c9 = 142;
                        break;
                    }
                    break;
                case 2469:
                    c3 = 1;
                    if (str.equals("MR")) {
                        c9 = 143;
                        break;
                    }
                    break;
                case 2470:
                    c3 = 1;
                    if (str.equals("MS")) {
                        c9 = 144;
                        break;
                    }
                    break;
                case 2471:
                    c3 = 1;
                    if (str.equals("MT")) {
                        c9 = 145;
                        break;
                    }
                    break;
                case 2472:
                    c3 = 1;
                    if (str.equals("MU")) {
                        c9 = 146;
                        break;
                    }
                    break;
                case 2473:
                    c3 = 1;
                    if (str.equals("MV")) {
                        c9 = 147;
                        break;
                    }
                    break;
                case 2474:
                    c3 = 1;
                    if (str.equals("MW")) {
                        c9 = 148;
                        break;
                    }
                    break;
                case 2475:
                    c3 = 1;
                    if (str.equals("MX")) {
                        c9 = 149;
                        break;
                    }
                    break;
                case 2476:
                    c3 = 1;
                    if (str.equals("MY")) {
                        c9 = 150;
                        break;
                    }
                    break;
                case 2477:
                    c3 = 1;
                    if (str.equals("MZ")) {
                        c9 = 151;
                        break;
                    }
                    break;
                case 2483:
                    c3 = 1;
                    if (str.equals("NA")) {
                        c9 = 152;
                        break;
                    }
                    break;
                case 2485:
                    c3 = 1;
                    if (str.equals("NC")) {
                        c9 = 153;
                        break;
                    }
                    break;
                case 2487:
                    c3 = 1;
                    if (str.equals("NE")) {
                        c9 = 154;
                        break;
                    }
                    break;
                case 2488:
                    c3 = 1;
                    if (str.equals("NF")) {
                        c9 = 155;
                        break;
                    }
                    break;
                case 2489:
                    c3 = 1;
                    if (str.equals("NG")) {
                        c9 = 156;
                        break;
                    }
                    break;
                case 2491:
                    c3 = 1;
                    if (str.equals("NI")) {
                        c9 = 157;
                        break;
                    }
                    break;
                case 2494:
                    c3 = 1;
                    if (str.equals("NL")) {
                        c9 = 158;
                        break;
                    }
                    break;
                case 2497:
                    c3 = 1;
                    if (str.equals("NO")) {
                        c9 = 159;
                        break;
                    }
                    break;
                case 2498:
                    c3 = 1;
                    if (str.equals("NP")) {
                        c9 = 160;
                        break;
                    }
                    break;
                case 2500:
                    c3 = 1;
                    if (str.equals("NR")) {
                        c9 = 161;
                        break;
                    }
                    break;
                case 2503:
                    c3 = 1;
                    if (str.equals("NU")) {
                        c9 = 162;
                        break;
                    }
                    break;
                case 2508:
                    c3 = 1;
                    if (str.equals("NZ")) {
                        c9 = 163;
                        break;
                    }
                    break;
                case 2526:
                    c3 = 1;
                    if (str.equals("OM")) {
                        c9 = 164;
                        break;
                    }
                    break;
                case 2545:
                    c3 = 1;
                    if (str.equals("PA")) {
                        c9 = 165;
                        break;
                    }
                    break;
                case 2549:
                    c3 = 1;
                    if (str.equals("PE")) {
                        c9 = 166;
                        break;
                    }
                    break;
                case 2550:
                    c3 = 1;
                    if (str.equals("PF")) {
                        c9 = 167;
                        break;
                    }
                    break;
                case 2551:
                    c3 = 1;
                    if (str.equals("PG")) {
                        c9 = 168;
                        break;
                    }
                    break;
                case 2552:
                    c3 = 1;
                    if (str.equals("PH")) {
                        c9 = 169;
                        break;
                    }
                    break;
                case 2555:
                    c3 = 1;
                    if (str.equals("PK")) {
                        c9 = 170;
                        break;
                    }
                    break;
                case 2556:
                    c3 = 1;
                    if (str.equals("PL")) {
                        c9 = 171;
                        break;
                    }
                    break;
                case 2557:
                    c3 = 1;
                    if (str.equals("PM")) {
                        c9 = 172;
                        break;
                    }
                    break;
                case 2562:
                    c3 = 1;
                    if (str.equals("PR")) {
                        c9 = 173;
                        break;
                    }
                    break;
                case 2563:
                    c3 = 1;
                    if (str.equals("PS")) {
                        c9 = 174;
                        break;
                    }
                    break;
                case 2564:
                    c3 = 1;
                    if (str.equals("PT")) {
                        c9 = 175;
                        break;
                    }
                    break;
                case 2567:
                    c3 = 1;
                    if (str.equals("PW")) {
                        c9 = 176;
                        break;
                    }
                    break;
                case 2569:
                    c3 = 1;
                    if (str.equals("PY")) {
                        c9 = 177;
                        break;
                    }
                    break;
                case 2576:
                    c3 = 1;
                    if (str.equals("QA")) {
                        c9 = 178;
                        break;
                    }
                    break;
                case 2611:
                    c3 = 1;
                    if (str.equals("RE")) {
                        c9 = 179;
                        break;
                    }
                    break;
                case 2621:
                    c3 = 1;
                    if (str.equals("RO")) {
                        c9 = 180;
                        break;
                    }
                    break;
                case 2625:
                    c3 = 1;
                    if (str.equals("RS")) {
                        c9 = 181;
                        break;
                    }
                    break;
                case 2627:
                    c3 = 1;
                    if (str.equals("RU")) {
                        c9 = 182;
                        break;
                    }
                    break;
                case 2629:
                    c3 = 1;
                    if (str.equals("RW")) {
                        c9 = 183;
                        break;
                    }
                    break;
                case 2638:
                    c3 = 1;
                    if (str.equals("SA")) {
                        c9 = 184;
                        break;
                    }
                    break;
                case 2639:
                    c3 = 1;
                    if (str.equals("SB")) {
                        c9 = 185;
                        break;
                    }
                    break;
                case 2640:
                    c3 = 1;
                    if (str.equals("SC")) {
                        c9 = 186;
                        break;
                    }
                    break;
                case 2641:
                    c3 = 1;
                    if (str.equals("SD")) {
                        c9 = 187;
                        break;
                    }
                    break;
                case 2642:
                    c3 = 1;
                    if (str.equals("SE")) {
                        c9 = 188;
                        break;
                    }
                    break;
                case 2644:
                    c3 = 1;
                    if (str.equals("SG")) {
                        c9 = 189;
                        break;
                    }
                    break;
                case 2645:
                    c3 = 1;
                    if (str.equals("SH")) {
                        c9 = 190;
                        break;
                    }
                    break;
                case 2646:
                    c3 = 1;
                    if (str.equals("SI")) {
                        c9 = 191;
                        break;
                    }
                    break;
                case 2647:
                    c3 = 1;
                    if (str.equals("SJ")) {
                        c9 = 192;
                        break;
                    }
                    break;
                case 2648:
                    c3 = 1;
                    if (str.equals("SK")) {
                        c9 = 193;
                        break;
                    }
                    break;
                case 2649:
                    c3 = 1;
                    if (str.equals("SL")) {
                        c9 = 194;
                        break;
                    }
                    break;
                case 2650:
                    c3 = 1;
                    if (str.equals("SM")) {
                        c9 = 195;
                        break;
                    }
                    break;
                case 2651:
                    c3 = 1;
                    if (str.equals("SN")) {
                        c9 = 196;
                        break;
                    }
                    break;
                case 2652:
                    c3 = 1;
                    if (str.equals("SO")) {
                        c9 = 197;
                        break;
                    }
                    break;
                case 2655:
                    c3 = 1;
                    if (str.equals("SR")) {
                        c9 = 198;
                        break;
                    }
                    break;
                case 2656:
                    c3 = 1;
                    if (str.equals("SS")) {
                        c9 = 199;
                        break;
                    }
                    break;
                case 2657:
                    c3 = 1;
                    if (str.equals("ST")) {
                        c9 = 200;
                        break;
                    }
                    break;
                case 2659:
                    c3 = 1;
                    if (str.equals("SV")) {
                        c9 = 201;
                        break;
                    }
                    break;
                case 2661:
                    c3 = 1;
                    if (str.equals("SX")) {
                        c9 = 202;
                        break;
                    }
                    break;
                case 2662:
                    c3 = 1;
                    if (str.equals("SY")) {
                        c9 = 203;
                        break;
                    }
                    break;
                case 2663:
                    c3 = 1;
                    if (str.equals("SZ")) {
                        c9 = 204;
                        break;
                    }
                    break;
                case 2671:
                    c3 = 1;
                    if (str.equals("TC")) {
                        c9 = 205;
                        break;
                    }
                    break;
                case 2672:
                    c3 = 1;
                    if (str.equals("TD")) {
                        c9 = 206;
                        break;
                    }
                    break;
                case 2675:
                    c3 = 1;
                    if (str.equals("TG")) {
                        c9 = 207;
                        break;
                    }
                    break;
                case 2676:
                    c3 = 1;
                    if (str.equals("TH")) {
                        c9 = 208;
                        break;
                    }
                    break;
                case 2678:
                    c3 = 1;
                    if (str.equals("TJ")) {
                        c9 = 209;
                        break;
                    }
                    break;
                case 2680:
                    c3 = 1;
                    if (str.equals("TL")) {
                        c9 = 210;
                        break;
                    }
                    break;
                case 2681:
                    c3 = 1;
                    if (str.equals("TM")) {
                        c9 = 211;
                        break;
                    }
                    break;
                case 2682:
                    c3 = 1;
                    if (str.equals("TN")) {
                        c9 = 212;
                        break;
                    }
                    break;
                case 2683:
                    c3 = 1;
                    if (str.equals("TO")) {
                        c9 = 213;
                        break;
                    }
                    break;
                case 2686:
                    c3 = 1;
                    if (str.equals("TR")) {
                        c9 = 214;
                        break;
                    }
                    break;
                case 2688:
                    c3 = 1;
                    if (str.equals("TT")) {
                        c9 = 215;
                        break;
                    }
                    break;
                case 2690:
                    c3 = 1;
                    if (str.equals("TV")) {
                        c9 = 216;
                        break;
                    }
                    break;
                case 2691:
                    c3 = 1;
                    if (str.equals("TW")) {
                        c9 = 217;
                        break;
                    }
                    break;
                case 2694:
                    c3 = 1;
                    if (str.equals("TZ")) {
                        c9 = 218;
                        break;
                    }
                    break;
                case 2700:
                    c3 = 1;
                    if (str.equals("UA")) {
                        c9 = 219;
                        break;
                    }
                    break;
                case 2706:
                    c3 = 1;
                    if (str.equals("UG")) {
                        c9 = 220;
                        break;
                    }
                    break;
                case 2718:
                    c3 = 1;
                    if (str.equals("US")) {
                        c9 = 221;
                        break;
                    }
                    break;
                case 2724:
                    c3 = 1;
                    if (str.equals("UY")) {
                        c9 = 222;
                        break;
                    }
                    break;
                case 2725:
                    c3 = 1;
                    if (str.equals("UZ")) {
                        c9 = 223;
                        break;
                    }
                    break;
                case 2731:
                    c3 = 1;
                    if (str.equals("VA")) {
                        c9 = 224;
                        break;
                    }
                    break;
                case 2733:
                    c3 = 1;
                    if (str.equals("VC")) {
                        c9 = 225;
                        break;
                    }
                    break;
                case 2735:
                    c3 = 1;
                    if (str.equals("VE")) {
                        c9 = 226;
                        break;
                    }
                    break;
                case 2737:
                    c3 = 1;
                    if (str.equals("VG")) {
                        c9 = 227;
                        break;
                    }
                    break;
                case 2739:
                    c3 = 1;
                    if (str.equals("VI")) {
                        c9 = 228;
                        break;
                    }
                    break;
                case 2744:
                    c3 = 1;
                    if (str.equals("VN")) {
                        c9 = 229;
                        break;
                    }
                    break;
                case 2751:
                    c3 = 1;
                    if (str.equals("VU")) {
                        c9 = 230;
                        break;
                    }
                    break;
                case 2767:
                    c3 = 1;
                    if (str.equals("WF")) {
                        c9 = 231;
                        break;
                    }
                    break;
                case 2780:
                    c3 = 1;
                    if (str.equals("WS")) {
                        c9 = 232;
                        break;
                    }
                    break;
                case 2803:
                    c3 = 1;
                    if (str.equals("XK")) {
                        c9 = 233;
                        break;
                    }
                    break;
                case 2828:
                    c3 = 1;
                    if (str.equals("YE")) {
                        c9 = 234;
                        break;
                    }
                    break;
                case 2843:
                    c3 = 1;
                    if (str.equals("YT")) {
                        c9 = 235;
                        break;
                    }
                    break;
                case 2855:
                    c3 = 1;
                    if (str.equals("ZA")) {
                        c9 = 236;
                        break;
                    }
                    break;
                case 2867:
                    c3 = 1;
                    if (str.equals("ZM")) {
                        c9 = 237;
                        break;
                    }
                    break;
                case 2877:
                    c3 = 1;
                    if (str.equals("ZW")) {
                        c9 = 238;
                        break;
                    }
                    break;
                default:
                    c3 = 1;
                    break;
            }
            switch (c9) {
                case 0:
                case 4:
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                case 29:
                case '2':
                case '9':
                case 'q':
                case 't':
                case 202:
                case 225:
                    iArr = new int[]{1, 2, 0, 0, 2, 2};
                    break;
                case 1:
                    iArr = new int[]{1, 4, 2, 3, 4, 1};
                    break;
                case 2:
                case 204:
                    iArr = new int[]{4, 4, 3, 4, 2, 2};
                    break;
                case 3:
                case ')':
                    iArr = new int[]{2, 4, 3, 4, 2, 2};
                    break;
                case 5:
                    iArr = new int[]{1, 1, 1, 2, 2, 2};
                    break;
                case 6:
                case 165:
                    iArr = new int[]{2, 3, 2, 3, 2, 2};
                    break;
                case 7:
                    iArr = new int[]{3, 4, 4, 3, 2, 2};
                    break;
                case '\b':
                case '?':
                case 162:
                case 186:
                case 190:
                    iArr = new int[]{4, 2, 2, 2, 2, 2};
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    iArr = new int[]{2, 2, 2, 2, 1, 2};
                    break;
                case '\n':
                    iArr = new int[]{2, 2, 3, 3, 2, 2};
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                case '=':
                case ']':
                case 'f':
                case 127:
                case 145:
                case 188:
                    iArr = new int[]{0, 0, 0, 0, 0, 2};
                    break;
                case '\f':
                    iArr = new int[]{0, 3, 1, 1, 3, 0};
                    break;
                case '\r':
                    iArr = new int[]{2, 2, 3, 4, 2, 2};
                    break;
                case 14:
                case '3':
                case 'y':
                case 144:
                case 172:
                case 195:
                case 224:
                    iArr = new int[]{0, 2, 2, 2, 2, 2};
                    break;
                case 15:
                case '7':
                case 128:
                case 194:
                    iArr = new int[]{4, 2, 3, 3, 2, 2};
                    break;
                case 16:
                case 'j':
                case 214:
                    iArr = new int[]{1, 1, 1, 1, 2, 2};
                    break;
                case 18:
                    iArr = new int[]{2, 1, 3, 2, 4, 2};
                    break;
                case 19:
                    iArr = new int[]{0, 0, 1, 0, 1, 2};
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                case 187:
                case 203:
                case 206:
                    iArr = new int[]{4, 3, 4, 4, 2, 2};
                    break;
                case 21:
                case 175:
                case 191:
                    iArr = new int[]{0, 0, 0, 0, 1, 2};
                    break;
                case 22:
                    iArr = new int[]{1, 3, 1, 3, 4, 2};
                    break;
                case 23:
                case 'T':
                case '\\':
                case 154:
                case 226:
                case 234:
                    iArr = new int[]{4, 4, 4, 4, 2, 2};
                    break;
                case 24:
                    iArr = new int[]{4, 4, 2, 3, 2, 2};
                    break;
                case 25:
                case 141:
                case 177:
                    iArr = new int[]{1, 2, 2, 2, 2, 2};
                    break;
                case 26:
                    iArr = new int[]{0, 2, 0, 0, 2, 2};
                    break;
                case 27:
                    iArr = new int[]{3, 2, 0, 0, 2, 2};
                    break;
                case 28:
                    iArr = new int[]{1, 2, 4, 4, 2, 2};
                    break;
                case 30:
                    iArr = new int[]{1, 1, 1, 1, 2, 4};
                    break;
                case 31:
                    iArr = new int[]{3, 2, 1, 1, 2, 2};
                    break;
                case ' ':
                    iArr = new int[]{3, 1, 2, 2, 3, 2};
                    break;
                case '!':
                    iArr = new int[]{3, 2, 1, 0, 2, 2};
                    break;
                case '\"':
                    iArr = new int[]{1, 2, 3, 3, 2, 2};
                    break;
                case '#':
                case '*':
                    iArr = new int[]{2, 2, 2, 1, 2, 2};
                    break;
                case '$':
                case 219:
                    iArr = new int[]{0, 2, 1, 2, 3, 3};
                    break;
                case '%':
                case 137:
                    iArr = new int[]{3, 3, 2, 2, 2, 2};
                    break;
                case '&':
                    iArr = new int[]{4, 2, 4, 2, 2, 2};
                    break;
                case '\'':
                case '>':
                case 134:
                    iArr = new int[]{3, 4, 3, 3, 2, 2};
                    break;
                case '(':
                    iArr = new int[]{0, 1, 0, 0, 0, 2};
                    break;
                case '+':
                case 208:
                    iArr = new int[]{0, 1, 2, 2, 2, 2};
                    break;
                case ',':
                case 143:
                    iArr = new int[]{4, 3, 3, 4, 2, 2};
                    break;
                case '-':
                    iArr = new int[]{2, 0, 1, 1, 3, 1};
                    break;
                case '.':
                    iArr = new int[]{2, 3, 3, 2, 2, 2};
                    break;
                case '/':
                case 157:
                    iArr = new int[]{2, 4, 4, 4, 2, 2};
                    break;
                case '0':
                case 'o':
                case 161:
                case 210:
                    iArr = new int[]{4, 2, 4, 4, 2, 2};
                    break;
                case '1':
                    iArr = new int[]{2, 3, 0, 1, 2, 2};
                    break;
                case '4':
                    iArr = new int[]{1, 0, 1, 0, 0, 2};
                    break;
                case '5':
                    iArr = new int[]{0, 0, 2, 0, 1, 2};
                    break;
                case '6':
                    iArr = new int[]{0, 1, 4, 2, 2, 1};
                    break;
                case '8':
                    iArr = new int[]{0, 0, 2, 0, 0, 2};
                    break;
                case ':':
                case '{':
                    iArr = new int[]{3, 4, 4, 4, 2, 2};
                    break;
                case ';':
                case 209:
                    iArr = new int[]{3, 3, 4, 4, 2, 2};
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    iArr = new int[]{1, 3, 2, 1, 2, 2};
                    break;
                case '@':
                    iArr = new int[]{0, 0, 0, 0, 1, 0};
                    break;
                case 'A':
                    iArr = new int[]{4, 3, 4, 4, 4, 2};
                    break;
                case 'B':
                    iArr = new int[]{0, 0, 0, 1, 0, 2};
                    break;
                case 'C':
                    iArr = new int[]{3, 2, 2, 3, 2, 2};
                    break;
                case 'D':
                case 155:
                case 192:
                    iArr = new int[]{3, 2, 2, 2, 2, 2};
                    break;
                case 'E':
                    iArr = new int[]{4, 2, 4, 0, 2, 2};
                    break;
                case 'F':
                    iArr = new int[]{0, 2, 2, 0, 2, 2};
                    break;
                case 'G':
                    iArr = new int[]{1, 1, 1, 1, 0, 2};
                    break;
                case 'H':
                    iArr = new int[]{3, 4, 0, 0, 2, 2};
                    break;
                case 'I':
                    iArr = new int[]{1, 1, 3, 2, 2, 2};
                    break;
                case 'J':
                    iArr = new int[]{2, 2, 0, 0, 2, 2};
                    break;
                case 'K':
                    iArr = new int[]{1, 1, 0, 2, 2, 2};
                    break;
                case 'L':
                    iArr = new int[]{3, 2, 3, 3, 2, 2};
                    break;
                case 'M':
                    iArr = new int[]{0, 2, 1, 1, 2, 2};
                    break;
                case 'N':
                    iArr = new int[]{3, 3, 3, 2, 2, 2};
                    break;
                case 'O':
                case 'a':
                case 'h':
                    iArr = new int[]{0, 2, 0, 1, 2, 2};
                    break;
                case 'P':
                case 130:
                    iArr = new int[]{1, 2, 2, 0, 2, 2};
                    break;
                case 'Q':
                case 199:
                    iArr = new int[]{4, 3, 2, 4, 2, 2};
                    break;
                case 'R':
                    iArr = new int[]{3, 4, 4, 2, 2, 2};
                    break;
                case 'S':
                    iArr = new int[]{2, 1, 1, 3, 2, 2};
                    break;
                case 'U':
                    iArr = new int[]{1, 0, 0, 0, 1, 2};
                    break;
                case 'V':
                    iArr = new int[]{2, 1, 2, 1, 2, 2};
                    break;
                case 'W':
                    iArr = new int[]{2, 2, 4, 3, 3, 2};
                    break;
                case 'X':
                    iArr = new int[]{4, 4, 1, 2, 2, 2};
                    break;
                case 'Y':
                    iArr = new int[]{3, 1, 1, 3, 2, 2};
                    break;
                case 'Z':
                    iArr = new int[]{0, 1, 0, 1, 1, 0};
                    break;
                case '[':
                case 's':
                    iArr = new int[]{1, 0, 0, 0, 0, 2};
                    break;
                case '^':
                    iArr = new int[]{3, 1, 3, 3, 2, 4};
                    break;
                case '_':
                    iArr = new int[]{1, 1, 1, 1, 1, 2};
                    break;
                case '`':
                    iArr = new int[]{1, 2, 2, 3, 4, 2};
                    break;
                case 'b':
                    iArr = new int[]{1, 1, 3, 2, 2, 3};
                    break;
                case 'c':
                    iArr = new int[]{3, 2, 2, 0, 2, 2};
                    break;
                case 'd':
                    iArr = new int[]{3, 2, 3, 2, 2, 2};
                    break;
                case 'e':
                    iArr = new int[]{4, 2, 3, 3, 4, 3};
                    break;
                case 'g':
                    iArr = new int[]{0, 1, 1, 2, 1, 2};
                    break;
                case 'i':
                    iArr = new int[]{2, 4, 3, 1, 2, 2};
                    break;
                case 'k':
                    iArr = new int[]{0, 3, 2, 3, 4, 2};
                    break;
                case 'l':
                    iArr = new int[]{3, 2, 1, 1, 1, 2};
                    break;
                case 'm':
                    iArr = new int[]{2, 1, 1, 2, 2, 2};
                    break;
                case 'n':
                    iArr = new int[]{1, 0, 4, 2, 2, 2};
                    break;
                case 'p':
                case 230:
                    iArr = new int[]{4, 3, 3, 2, 2, 2};
                    break;
                case 'r':
                    iArr = new int[]{0, 2, 2, 4, 4, 4};
                    break;
                case 'u':
                    iArr = new int[]{2, 1, 2, 2, 3, 2};
                    break;
                case 'v':
                    iArr = new int[]{1, 2, 1, 3, 2, 2};
                    break;
                case 'w':
                    iArr = new int[]{3, 1, 1, 2, 2, 2};
                    break;
                case 'x':
                    iArr = new int[]{2, 2, 1, 1, 2, 2};
                    break;
                case 'z':
                case 138:
                    iArr = new int[]{3, 2, 3, 3, 4, 2};
                    break;
                case '|':
                case 168:
                    iArr = new int[]{4, 3, 3, 3, 2, 2};
                    break;
                case '}':
                    iArr = new int[]{0, 1, 0, 1, 0, 2};
                    break;
                case '~':
                    iArr = new int[]{4, 0, 3, 2, 1, 3};
                    break;
                case 129:
                    iArr = new int[]{3, 3, 1, 1, 2, 2};
                    break;
                case 131:
                    iArr = new int[]{1, 0, 0, 0, 2, 2};
                    break;
                case 132:
                    iArr = new int[]{2, 0, 0, 1, 3, 2};
                    break;
                case 133:
                    iArr = new int[]{1, 2, 2, 3, 2, 2};
                    break;
                case 135:
                case 211:
                case 216:
                case 231:
                    iArr = new int[]{4, 2, 2, 4, 2, 2};
                    break;
                case 136:
                    iArr = new int[]{1, 0, 0, 1, 3, 2};
                    break;
                case 139:
                    iArr = new int[]{2, 0, 2, 2, 2, 2};
                    break;
                case 140:
                    iArr = new int[]{0, 2, 4, 4, 3, 1};
                    break;
                case 142:
                    iArr = new int[]{2, 1, 2, 3, 2, 2};
                    break;
                case 146:
                    iArr = new int[]{3, 1, 0, 2, 2, 2};
                    break;
                case 147:
                    iArr = new int[]{3, 2, 1, 3, 4, 2};
                    break;
                case 148:
                    iArr = new int[]{3, 2, 2, 1, 2, 2};
                    break;
                case 149:
                    iArr = new int[]{2, 4, 4, 4, 3, 2};
                    break;
                case 150:
                    iArr = new int[]{1, 0, 4, 1, 1, 0};
                    break;
                case 151:
                case 232:
                    iArr = new int[]{3, 1, 2, 2, 2, 2};
                    break;
                case 152:
                    iArr = new int[]{3, 4, 3, 2, 2, 2};
                    break;
                case 153:
                case 235:
                    iArr = new int[]{2, 3, 3, 4, 2, 2};
                    break;
                case 156:
                    iArr = new int[]{3, 4, 2, 1, 2, 2};
                    break;
                case 158:
                    iArr = new int[]{2, 1, 4, 3, 0, 4};
                    break;
                case 159:
                    iArr = new int[]{0, 0, 3, 0, 0, 2};
                    break;
                case 160:
                    iArr = new int[]{2, 2, 4, 3, 2, 2};
                    break;
                case 163:
                    iArr = new int[]{0, 0, 1, 2, 4, 2};
                    break;
                case 164:
                    iArr = new int[]{2, 3, 1, 2, 4, 2};
                    break;
                case 166:
                    iArr = new int[]{1, 2, 4, 4, 3, 2};
                    break;
                case 167:
                    iArr = new int[]{2, 2, 3, 1, 2, 2};
                    break;
                case 169:
                    iArr = new int[]{2, 1, 2, 3, 2, 1};
                    break;
                case 170:
                    iArr = new int[]{3, 3, 3, 3, 2, 2};
                    break;
                case 171:
                    iArr = new int[]{1, 0, 2, 2, 4, 4};
                    break;
                case 173:
                    iArr = new int[]{2, 0, 2, 1, 2, 0};
                    break;
                case 174:
                    iArr = new int[]{3, 4, 1, 3, 2, 2};
                    break;
                case 176:
                    iArr = new int[]{2, 2, 4, 1, 2, 2};
                    break;
                case 178:
                    iArr = new int[]{1, 4, 4, 4, 4, 2};
                    break;
                case 179:
                    iArr = new int[]{0, 3, 2, 3, 1, 2};
                    break;
                case 180:
                    iArr = new int[]{0, 0, 1, 1, 3, 2};
                    break;
                case 181:
                    iArr = new int[]{1, 0, 0, 1, 2, 2};
                    break;
                case 182:
                    iArr = new int[]{1, 0, 0, 1, 3, 3};
                    break;
                case 183:
                    iArr = new int[]{3, 3, 2, 0, 2, 2};
                    break;
                case 184:
                    iArr = new int[]{3, 1, 1, 2, 2, 0};
                    break;
                case 185:
                case 238:
                    iArr = new int[]{4, 2, 4, 3, 2, 2};
                    break;
                case 189:
                    iArr = new int[]{2, 3, 3, 3, 1, 1};
                    break;
                case 193:
                    iArr = new int[]{0, 1, 1, 1, 2, 2};
                    break;
                case 196:
                    iArr = new int[]{4, 4, 3, 2, 2, 2};
                    break;
                case 197:
                    iArr = new int[]{2, 2, 3, 4, 4, 2};
                    break;
                case 198:
                    iArr = new int[]{2, 4, 4, 1, 2, 2};
                    break;
                case 200:
                    iArr = new int[]{2, 2, 1, 2, 2, 2};
                    break;
                case 201:
                    iArr = new int[]{2, 3, 2, 1, 2, 2};
                    break;
                case 205:
                    iArr = new int[]{3, 2, 1, 2, 2, 2};
                    break;
                case 207:
                    iArr = new int[]{3, 4, 1, 0, 2, 2};
                    break;
                case 212:
                    iArr = new int[]{3, 1, 1, 1, 2, 2};
                    break;
                case 213:
                    iArr = new int[]{3, 2, 4, 3, 2, 2};
                    break;
                case 215:
                    iArr = new int[]{2, 4, 1, 0, 2, 2};
                    break;
                case 217:
                    iArr = new int[]{0, 0, 0, 0, 0, 0};
                    break;
                case 218:
                    iArr = new int[]{3, 4, 2, 1, 3, 2};
                    break;
                case 220:
                    iArr = new int[]{3, 3, 2, 3, 4, 2};
                    break;
                case 221:
                    iArr = new int[]{2, 2, 4, 1, 3, 1};
                    break;
                case 222:
                    iArr = new int[]{2, 1, 1, 2, 1, 2};
                    break;
                case 223:
                    iArr = new int[]{1, 2, 3, 4, 3, 2};
                    break;
                case 227:
                    iArr = new int[]{2, 2, 1, 1, 2, 4};
                    break;
                case 228:
                    iArr = new int[]{0, 2, 1, 2, 2, 2};
                    break;
                case 229:
                    iArr = new int[]{0, 0, 1, 2, 2, 2};
                    break;
                case 233:
                    iArr = new int[]{1, 2, 1, 1, 2, 2};
                    break;
                case 236:
                    iArr = new int[]{2, 4, 2, 1, 1, 2};
                    break;
                case 237:
                    iArr = new int[]{4, 4, 4, 3, 2, 2};
                    break;
                default:
                    iArr = new int[]{2, 2, 2, 2, 2, 2};
                    break;
            }
            if (i9 != 2) {
                if (i9 == 3) {
                    longValue = ((Long) f7186q.get(iArr[c3])).longValue();
                } else if (i9 == 4) {
                    longValue = ((Long) f7187r.get(iArr[2])).longValue();
                } else if (i9 == 5) {
                    longValue = ((Long) f7188s.get(iArr[3])).longValue();
                } else if (i9 != 7) {
                    longValue = i9 != 9 ? i9 != 10 ? 1000000L : ((Long) f7189t.get(iArr[4])).longValue() : ((Long) f7190u.get(iArr[5])).longValue();
                }
                l = Long.valueOf(longValue);
            }
            longValue = ((Long) f7185p.get(iArr[0])).longValue();
            l = Long.valueOf(longValue);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final void b(int i9, long j9, long j10) {
        final int i10;
        final long j11;
        final long j12;
        if (i9 == 0 && j9 == 0 && j10 == this.m) {
            return;
        }
        this.m = j10;
        Iterator it = ((CopyOnWriteArrayList) this.f7194c.f2012b).iterator();
        while (it.hasNext()) {
            final c cVar = (c) it.next();
            if (cVar.f7177c) {
                i10 = i9;
                j11 = j9;
                j12 = j10;
            } else {
                i10 = i9;
                j11 = j9;
                j12 = j10;
                cVar.f7175a.post(new Runnable() { // from class: W0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        D0.f fVar = c.this.f7176b;
                        com.google.crypto.tink.internal.r rVar = fVar.f1259d;
                        D0.a I8 = fVar.I(((AbstractC1451L) rVar.f10777b).isEmpty() ? null : (J) AbstractC1484t.j((AbstractC1451L) rVar.f10777b));
                        fVar.M(I8, 1006, new D0.e(I8, i10, j11, j12));
                    }
                });
            }
            i9 = i10;
            j9 = j11;
            j10 = j12;
        }
    }
}
