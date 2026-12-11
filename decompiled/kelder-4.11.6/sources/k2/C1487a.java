package k2;

import X2.AbstractC0346w4;
import j2.C1467c;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: k2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1487a {

    /* renamed from: c, reason: collision with root package name */
    public static final String f10479c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f10480d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1487a f10481e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1487a f10482f;

    /* renamed from: a, reason: collision with root package name */
    public final String f10483a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10484b;

    static {
        String a3 = AbstractC0346w4.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f10479c = a3;
        String a6 = AbstractC0346w4.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a7 = AbstractC0346w4.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f10480d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C1467c("proto"), new C1467c("json"))));
        f10481e = new C1487a(a3, null);
        f10482f = new C1487a(a6, a7);
    }

    public C1487a(String str, String str2) {
        this.f10483a = str;
        this.f10484b = str2;
    }

    public static C1487a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
        if (split.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C1487a(str2, str3);
    }
}
