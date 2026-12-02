package com.google.android.datatransport.cct;

import com.google.android.datatransport.runtime.EncodedDestination;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements EncodedDestination {

    /* renamed from: c, reason: collision with root package name */
    static final String f6719c;

    /* renamed from: d, reason: collision with root package name */
    static final String f6720d;

    /* renamed from: e, reason: collision with root package name */
    private static final String f6721e;

    /* renamed from: f, reason: collision with root package name */
    private static final Set f6722f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f6723g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f6724h;

    /* renamed from: a, reason: collision with root package name */
    private final String f6725a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6726b;

    static {
        String a7 = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f6719c = a7;
        String a8 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f6720d = a8;
        String a9 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f6721e = a9;
        f6722f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(c1.b.b("proto"), c1.b.b("json"))));
        f6723g = new a(a7, null);
        f6724h = new a(a8, a9);
    }

    public a(String str, String str2) {
        this.f6725a = str;
        this.f6726b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    @Override // com.google.android.datatransport.runtime.EncodedDestination
    public Set a() {
        return f6722f;
    }

    public byte[] b() {
        String str = this.f6726b;
        if (str == null && this.f6725a == null) {
            return null;
        }
        String str2 = this.f6725a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f6726b;
    }

    public String e() {
        return this.f6725a;
    }

    @Override // com.google.android.datatransport.runtime.Destination
    public byte[] getExtras() {
        return b();
    }

    @Override // com.google.android.datatransport.runtime.Destination
    public String getName() {
        return "cct";
    }
}
