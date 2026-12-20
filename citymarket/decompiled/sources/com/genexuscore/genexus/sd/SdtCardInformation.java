package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtCardInformation extends c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f8189s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8190a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8191b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8192c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8193d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8194e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8195f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8196g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8197h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8198i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8199j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8200k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8201l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8202m;

    /* renamed from: n, reason: collision with root package name */
    protected String f8203n;

    /* renamed from: o, reason: collision with root package name */
    protected String f8204o;

    /* renamed from: p, reason: collision with root package name */
    protected String f8205p;

    /* renamed from: q, reason: collision with root package name */
    protected String f8206q;

    /* renamed from: r, reason: collision with root package name */
    protected String f8207r;

    public SdtCardInformation() {
        this(new u0(SdtCardInformation.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8189s.get(str);
    }

    public String getgxTv_SdtCardInformation_Cardholdername() {
        return this.f8203n;
    }

    @k0
    public String getgxTv_SdtCardInformation_Cardimage() {
        return this.f8206q;
    }

    public String getgxTv_SdtCardInformation_Cardimage_gxi() {
        return this.f8204o;
    }

    @k0
    public String getgxTv_SdtCardInformation_Cardlogo() {
        return this.f8207r;
    }

    public String getgxTv_SdtCardInformation_Cardlogo_gxi() {
        return this.f8205p;
    }

    public String getgxTv_SdtCardInformation_Cardnumber() {
        return this.f8199j;
    }

    public String getgxTv_SdtCardInformation_Cardtype() {
        return this.f8195f;
    }

    public String getgxTv_SdtCardInformation_Cvv() {
        return this.f8201l;
    }

    public byte getgxTv_SdtCardInformation_Expirymonth() {
        return this.f8191b;
    }

    public byte getgxTv_SdtCardInformation_Expiryyear() {
        return this.f8192c;
    }

    public String getgxTv_SdtCardInformation_Postalcode() {
        return this.f8202m;
    }

    public String getgxTv_SdtCardInformation_Redactedcardnumber() {
        return this.f8200k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8198i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8199j = "";
        this.f8190a = (byte) 1;
        this.f8200k = "";
        this.f8201l = "";
        this.f8202m = "";
        this.f8203n = "";
        this.f8206q = "";
        this.f8204o = "";
        this.f8195f = "";
        this.f8207r = "";
        this.f8205p = "";
        this.f8196g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8198i = false;
        this.f8196g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8194e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8196g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8193d = (short) 0;
                this.f8197h = false;
                if (d0.strcmp2(jVar.h0(), "CardNumber")) {
                    this.f8199j = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RedactedCardNumber")) {
                    this.f8200k = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ExpiryMonth")) {
                    this.f8191b = (byte) getnumericvalue(jVar.m0());
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ExpiryYear")) {
                    this.f8192c = (byte) getnumericvalue(jVar.m0());
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CVV")) {
                    this.f8201l = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PostalCode")) {
                    this.f8202m = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CardHolderName")) {
                    this.f8203n = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CardImage")) {
                    this.f8206q = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CardImage_GXI")) {
                    this.f8204o = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CardType")) {
                    this.f8195f = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CardLogo")) {
                    this.f8207r = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CardLogo_GXI")) {
                    this.f8205p = jVar.m0();
                    this.f8197h = true;
                    if (t02 > 0) {
                        this.f8193d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8197h) {
                    this.f8193d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8194e = (short) (this.f8194e + 1);
                if (this.f8193d == 0 || this.f8198i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8196g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8194e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtCardInformation_Cardholdername(String str) {
        this.f8190a = (byte) 0;
        this.f8203n = str;
    }

    public void setgxTv_SdtCardInformation_Cardimage(String str) {
        this.f8190a = (byte) 0;
        this.f8206q = str;
    }

    public void setgxTv_SdtCardInformation_Cardimage_gxi(String str) {
        this.f8190a = (byte) 0;
        this.f8204o = str;
    }

    public void setgxTv_SdtCardInformation_Cardlogo(String str) {
        this.f8190a = (byte) 0;
        this.f8207r = str;
    }

    public void setgxTv_SdtCardInformation_Cardlogo_gxi(String str) {
        this.f8190a = (byte) 0;
        this.f8205p = str;
    }

    public void setgxTv_SdtCardInformation_Cardnumber(String str) {
        this.f8190a = (byte) 0;
        this.f8199j = str;
    }

    public void setgxTv_SdtCardInformation_Cardtype(String str) {
        this.f8190a = (byte) 0;
        this.f8195f = str;
    }

    public void setgxTv_SdtCardInformation_Cvv(String str) {
        this.f8190a = (byte) 0;
        this.f8201l = str;
    }

    public void setgxTv_SdtCardInformation_Expirymonth(byte b10) {
        this.f8190a = (byte) 0;
        this.f8191b = b10;
    }

    public void setgxTv_SdtCardInformation_Expiryyear(byte b10) {
        this.f8190a = (byte) 0;
        this.f8192c = b10;
    }

    public void setgxTv_SdtCardInformation_Postalcode(String str) {
        this.f8190a = (byte) 0;
        this.f8202m = str;
    }

    public void setgxTv_SdtCardInformation_Redactedcardnumber(String str) {
        this.f8190a = (byte) 0;
        this.f8200k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "CardInformation";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "GeneXus";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("CardNumber", this.f8199j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("RedactedCardNumber", this.f8200k);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ExpiryMonth", d0.trim(d0.str(this.f8191b, 2, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ExpiryYear", d0.trim(d0.str(this.f8192c, 2, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CVV", this.f8201l);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("PostalCode", this.f8202m);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CardHolderName", this.f8203n);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CardImage", this.f8206q);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CardImage_GXI", this.f8204o);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CardType", this.f8195f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CardLogo", this.f8207r);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CardLogo_GXI", this.f8205p);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtCardInformation(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtCardInformation");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtCardInformation(u0 u0Var) {
        super(u0Var, "SdtCardInformation");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("CardNumber", this.f8199j, false, false);
        AddObjectProperty("RedactedCardNumber", this.f8200k, false, false);
        AddObjectProperty("ExpiryMonth", Byte.valueOf(this.f8191b), false, false);
        AddObjectProperty("ExpiryYear", Byte.valueOf(this.f8192c), false, false);
        AddObjectProperty("CVV", this.f8201l, false, false);
        AddObjectProperty("PostalCode", this.f8202m, false, false);
        AddObjectProperty("CardHolderName", this.f8203n, false, false);
        AddObjectProperty("CardImage", this.f8206q, false, false);
        AddObjectProperty("CardImage_GXI", this.f8204o, false, false);
        AddObjectProperty("CardType", this.f8195f, false, false);
        AddObjectProperty("CardLogo", this.f8207r, false, false);
        AddObjectProperty("CardLogo_GXI", this.f8205p, false, false);
    }
}
