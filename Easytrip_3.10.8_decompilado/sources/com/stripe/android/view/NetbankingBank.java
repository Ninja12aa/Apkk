package com.stripe.android.view;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AndraBank' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: NetbankingBank.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b`\b\u0080\u0001\u0018\u0000 g2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001gB+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000ej\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bf¨\u0006h"}, d2 = {"Lcom/stripe/android/view/NetbankingBank;", "", "Lcom/stripe/android/view/Bank;", "id", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "displayName", "brandIconResId", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getBrandIconResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCode", "()Ljava/lang/String;", "getDisplayName", "getId", "KotakBank", "AndraBank", "AllahabadBank", "AndhraPragathiBank", "AirtelBank", "AUSmallFinanceBank", "BankOfBahrainAndKuwait", "BankOfBaroda", "BasseinCatholicBank", "BandhanBank", "BankOfIndia", "BankofMaharashtra", "CentralBankOfIndia", "CanaraBank", "CosmosBank", "CorporationBank", "CatholicSyrianBank", "CityUnionBank", "DeutscheBank", "Digibank", "DevelopmentCreditBank", "DenaBank", "DhanlakshmiBank", "EquitasSmallFinanceBank", "ESAFBank", "FederalBank", "FincareBank", "HDFCBank", "ICICIBank", "IDBIBank", "IDFCBank", "IndusIndBank", "IndianBank", "IndianOverseasBank", "JammuKashmirBank", "JanaBank", "JanataSahakariBank", "KarnatakaBank", "KalyanJanataBank", "KalpurBank", "KarurVysyaBank", "KarnatakaVikasGrameenaBank", "LaxmiVilasBank", "MehsanaBank", "NEBank", "NKGSBBank", "OBCBank", "PunjabNationalBank", "PunjabAndSindBank", "RBLBank", "SBI", "StandardCharteredBank", "ShivalikMercantileBank", "SouthIndianBank", "SuryodayBank", "SaraswatBank", "SyndicateBank", "ThaneBharatBank", "TJSBBank", "TamilnadMercantileBank", "TamilNaduStateBank", "UBI", "UNIBank", "AxisBank", "VijayaBank", "VarachhaBank", "YesBank", "ZoroastrianBank", "KarnatakaGraminBank", "ShamraoVithalBank", "NutanNagrikBank", "BOBBank", "PunjabNationalCorpBank", "ShamraoVithalCorpBank", "BNPParibas", "RBLCorpBank", "ICICICorpBank", "IDBICorpBank", "AxisCorpBank", "AndhraCorpBank", "DhanlaxmiCorpBank", "AllahabadCorpBank", "HFDCCorpBank", "YesCorpBank", "CorporationBankCorporate", "BarclaysCorpBank", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class NetbankingBank implements Bank {
    public static final NetbankingBank AUSmallFinanceBank;
    public static final NetbankingBank AirtelBank;
    public static final NetbankingBank AllahabadBank;
    public static final NetbankingBank AllahabadCorpBank;
    public static final NetbankingBank AndhraCorpBank;
    public static final NetbankingBank AndhraPragathiBank;
    public static final NetbankingBank AndraBank;
    public static final NetbankingBank AxisBank;
    public static final NetbankingBank AxisCorpBank;
    public static final NetbankingBank BNPParibas;
    public static final NetbankingBank BOBBank;
    public static final NetbankingBank BandhanBank;
    public static final NetbankingBank BankOfBahrainAndKuwait;
    public static final NetbankingBank BankOfBaroda;
    public static final NetbankingBank BankOfIndia;
    public static final NetbankingBank BankofMaharashtra;
    public static final NetbankingBank BarclaysCorpBank;
    public static final NetbankingBank BasseinCatholicBank;
    public static final NetbankingBank CanaraBank;
    public static final NetbankingBank CatholicSyrianBank;
    public static final NetbankingBank CentralBankOfIndia;
    public static final NetbankingBank CityUnionBank;
    public static final NetbankingBank CorporationBank;
    public static final NetbankingBank CorporationBankCorporate;
    public static final NetbankingBank CosmosBank;
    public static final NetbankingBank DenaBank;
    public static final NetbankingBank DeutscheBank;
    public static final NetbankingBank DevelopmentCreditBank;
    public static final NetbankingBank DhanlakshmiBank;
    public static final NetbankingBank DhanlaxmiCorpBank;
    public static final NetbankingBank Digibank;
    public static final NetbankingBank ESAFBank;
    public static final NetbankingBank EquitasSmallFinanceBank;
    public static final NetbankingBank FederalBank;
    public static final NetbankingBank FincareBank;
    public static final NetbankingBank HDFCBank;
    public static final NetbankingBank HFDCCorpBank;
    public static final NetbankingBank ICICIBank;
    public static final NetbankingBank ICICICorpBank;
    public static final NetbankingBank IDBIBank;
    public static final NetbankingBank IDBICorpBank;
    public static final NetbankingBank IDFCBank;
    public static final NetbankingBank IndianBank;
    public static final NetbankingBank IndianOverseasBank;
    public static final NetbankingBank IndusIndBank;
    public static final NetbankingBank JammuKashmirBank;
    public static final NetbankingBank JanaBank;
    public static final NetbankingBank JanataSahakariBank;
    public static final NetbankingBank KalpurBank;
    public static final NetbankingBank KalyanJanataBank;
    public static final NetbankingBank KarnatakaBank;
    public static final NetbankingBank KarnatakaGraminBank;
    public static final NetbankingBank KarnatakaVikasGrameenaBank;
    public static final NetbankingBank KarurVysyaBank;
    public static final NetbankingBank LaxmiVilasBank;
    public static final NetbankingBank MehsanaBank;
    public static final NetbankingBank NEBank;
    public static final NetbankingBank NKGSBBank;
    public static final NetbankingBank NutanNagrikBank;
    public static final NetbankingBank OBCBank;
    public static final NetbankingBank PunjabAndSindBank;
    public static final NetbankingBank PunjabNationalBank;
    public static final NetbankingBank PunjabNationalCorpBank;
    public static final NetbankingBank RBLBank;
    public static final NetbankingBank RBLCorpBank;
    public static final NetbankingBank SBI;
    public static final NetbankingBank SaraswatBank;
    public static final NetbankingBank ShamraoVithalBank;
    public static final NetbankingBank ShamraoVithalCorpBank;
    public static final NetbankingBank ShivalikMercantileBank;
    public static final NetbankingBank SouthIndianBank;
    public static final NetbankingBank StandardCharteredBank;
    public static final NetbankingBank SuryodayBank;
    public static final NetbankingBank SyndicateBank;
    public static final NetbankingBank TJSBBank;
    public static final NetbankingBank TamilNaduStateBank;
    public static final NetbankingBank TamilnadMercantileBank;
    public static final NetbankingBank ThaneBharatBank;
    public static final NetbankingBank UBI;
    public static final NetbankingBank UNIBank;
    public static final NetbankingBank VarachhaBank;
    public static final NetbankingBank VijayaBank;
    public static final NetbankingBank YesBank;
    public static final NetbankingBank YesCorpBank;
    public static final NetbankingBank ZoroastrianBank;
    private final Integer brandIconResId;
    private final String code;
    private final String displayName;
    private final String id;
    public static final NetbankingBank KotakBank = new NetbankingBank("KotakBank", 0, "162", "kotak", "Kotak Bank", null, 8, null);
    private static final /* synthetic */ NetbankingBank[] $VALUES = $values();

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    private static final /* synthetic */ NetbankingBank[] $values() {
        return new NetbankingBank[]{KotakBank, AndraBank, AllahabadBank, AndhraPragathiBank, AirtelBank, AUSmallFinanceBank, BankOfBahrainAndKuwait, BankOfBaroda, BasseinCatholicBank, BandhanBank, BankOfIndia, BankofMaharashtra, CentralBankOfIndia, CanaraBank, CosmosBank, CorporationBank, CatholicSyrianBank, CityUnionBank, DeutscheBank, Digibank, DevelopmentCreditBank, DenaBank, DhanlakshmiBank, EquitasSmallFinanceBank, ESAFBank, FederalBank, FincareBank, HDFCBank, ICICIBank, IDBIBank, IDFCBank, IndusIndBank, IndianBank, IndianOverseasBank, JammuKashmirBank, JanaBank, JanataSahakariBank, KarnatakaBank, KalyanJanataBank, KalpurBank, KarurVysyaBank, KarnatakaVikasGrameenaBank, LaxmiVilasBank, MehsanaBank, NEBank, NKGSBBank, OBCBank, PunjabNationalBank, PunjabAndSindBank, RBLBank, SBI, StandardCharteredBank, ShivalikMercantileBank, SouthIndianBank, SuryodayBank, SaraswatBank, SyndicateBank, ThaneBharatBank, TJSBBank, TamilnadMercantileBank, TamilNaduStateBank, UBI, UNIBank, AxisBank, VijayaBank, VarachhaBank, YesBank, ZoroastrianBank, KarnatakaGraminBank, ShamraoVithalBank, NutanNagrikBank, BOBBank, PunjabNationalCorpBank, ShamraoVithalCorpBank, BNPParibas, RBLCorpBank, ICICICorpBank, IDBICorpBank, AxisCorpBank, AndhraCorpBank, DhanlaxmiCorpBank, AllahabadCorpBank, HFDCCorpBank, YesCorpBank, CorporationBankCorporate, BarclaysCorpBank};
    }

    @JvmStatic
    public static final NetbankingBank get(String str) {
        return INSTANCE.get(str);
    }

    public static NetbankingBank valueOf(String str) {
        return (NetbankingBank) Enum.valueOf(NetbankingBank.class, str);
    }

    public static NetbankingBank[] values() {
        return (NetbankingBank[]) $VALUES.clone();
    }

    private NetbankingBank(String str, int i, String str2, String str3, String str4, Integer num) {
        this.id = str2;
        this.code = str3;
        this.displayName = str4;
        this.brandIconResId = num;
    }

    /* synthetic */ NetbankingBank(String str, int i, String str2, String str3, String str4, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, str4, (i2 & 8) != 0 ? null : num);
    }

    @Override // com.stripe.android.view.Bank
    public String getId() {
        return this.id;
    }

    @Override // com.stripe.android.view.Bank
    public String getCode() {
        return this.code;
    }

    @Override // com.stripe.android.view.Bank
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.stripe.android.view.Bank
    public Integer getBrandIconResId() {
        return this.brandIconResId;
    }

    static {
        int i = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Integer num = null;
        AndraBank = new NetbankingBank("AndraBank", 1, "ADB", "andhra", "Andhra Bank", num, i, defaultConstructorMarker);
        int i2 = 8;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        Integer num2 = null;
        AllahabadBank = new NetbankingBank("AllahabadBank", 2, "ALB", "allahabad", "Allahabad Bank", num2, i2, defaultConstructorMarker2);
        AndhraPragathiBank = new NetbankingBank("AndhraPragathiBank", 3, "APG", "andhra_pragathi", "Andhra Pragathi Grameena Bank", num, i, defaultConstructorMarker);
        AirtelBank = new NetbankingBank("AirtelBank", 4, "ATP", "airtel", "Airtel Payment Bank", num2, i2, defaultConstructorMarker2);
        AUSmallFinanceBank = new NetbankingBank("AUSmallFinanceBank", 5, "AUB", "au_small_finance", "AU Small Finance Bank", num, i, defaultConstructorMarker);
        BankOfBahrainAndKuwait = new NetbankingBank("BankOfBahrainAndKuwait", 6, "BBK", "bank_of_bahrain_and_kuwait", "Bank of Bahrain and Kuwait", num2, i2, defaultConstructorMarker2);
        BankOfBaroda = new NetbankingBank("BankOfBaroda", 7, "BBR", "bob", "Bank of Baroda - Retail Banking", num, i, defaultConstructorMarker);
        BasseinCatholicBank = new NetbankingBank("BasseinCatholicBank", 8, "BCB", "bassein_catholic", "Bassein Catholic Co-operative Bank", num2, i2, defaultConstructorMarker2);
        BandhanBank = new NetbankingBank("BandhanBank", 9, "BDN", "bandhan", "Bandhan Bank", num, i, defaultConstructorMarker);
        BankOfIndia = new NetbankingBank("BankOfIndia", 10, "BOI", "bank_of_india", "Bank of India", num2, i2, defaultConstructorMarker2);
        BankofMaharashtra = new NetbankingBank("BankofMaharashtra", 11, "BOM", "bank_of_maharashtra", "Bank of Maharashtra", num, i, defaultConstructorMarker);
        CentralBankOfIndia = new NetbankingBank("CentralBankOfIndia", 12, "cbi001", "central_bank_of_india", "Central Bank of India", num2, i2, defaultConstructorMarker2);
        CanaraBank = new NetbankingBank("CanaraBank", 13, "CNB", "canara", "Canara Bank", num, i, defaultConstructorMarker);
        CosmosBank = new NetbankingBank("CosmosBank", 14, "COB", "cosmos", "Cosmos Bank", num2, i2, defaultConstructorMarker2);
        CorporationBank = new NetbankingBank("CorporationBank", 15, "CRP", "corporation_bank", "Corporation Bank", num, i, defaultConstructorMarker);
        CatholicSyrianBank = new NetbankingBank("CatholicSyrianBank", 16, "CSB", "catholic_syrian", "Catholic Syrian Bank", num2, i2, defaultConstructorMarker2);
        CityUnionBank = new NetbankingBank("CityUnionBank", 17, "CUB", "city_union", "City Union Bank", num, i, defaultConstructorMarker);
        DeutscheBank = new NetbankingBank("DeutscheBank", 18, "DBK", "deutsche", "Deutsche Bank", num2, i2, defaultConstructorMarker2);
        Digibank = new NetbankingBank("Digibank", 19, "DBS", "digibank_dbs", "Digibank by DBS", num, i, defaultConstructorMarker);
        DevelopmentCreditBank = new NetbankingBank("DevelopmentCreditBank", 20, "DCB", "development_credit_bank", "Development Credit Bank", num2, i2, defaultConstructorMarker2);
        DenaBank = new NetbankingBank("DenaBank", 21, "DEN", "dena", "Dena Bank", num, i, defaultConstructorMarker);
        DhanlakshmiBank = new NetbankingBank("DhanlakshmiBank", 22, "DLB", "dhanlakshmi", "Dhanlakshmi Bank", num2, i2, defaultConstructorMarker2);
        EquitasSmallFinanceBank = new NetbankingBank("EquitasSmallFinanceBank", 23, "EQB", "equitas_small_finance", "Equitas Small Finance Bank", num, i, defaultConstructorMarker);
        ESAFBank = new NetbankingBank("ESAFBank", 24, "ESF", "esaf", "ESAF Small Finance Bank", num2, i2, defaultConstructorMarker2);
        FederalBank = new NetbankingBank("FederalBank", 25, "FBK", "federal_bank", "Federal Bank", num, i, defaultConstructorMarker);
        FincareBank = new NetbankingBank("FincareBank", 26, "FNC", "fincare", "Fincare Bank", num2, i2, defaultConstructorMarker2);
        HDFCBank = new NetbankingBank("HDFCBank", 27, "HDF", "hdfc", "HDFC Bank", num, i, defaultConstructorMarker);
        ICICIBank = new NetbankingBank("ICICIBank", 28, "ICI", "icici", "ICICI Bank", num2, i2, defaultConstructorMarker2);
        IDBIBank = new NetbankingBank("IDBIBank", 29, "IDB", "idbi", "IDBI Bank", num, i, defaultConstructorMarker);
        IDFCBank = new NetbankingBank("IDFCBank", 30, "IDN", "idfc_first", "IDFC FIRST Bank", num2, i2, defaultConstructorMarker2);
        IndusIndBank = new NetbankingBank("IndusIndBank", 31, "IDS", "indusind", "IndusInd Bank", num, i, defaultConstructorMarker);
        IndianBank = new NetbankingBank("IndianBank", 32, "INB", "indian_bank", "Indian Bank", num2, i2, defaultConstructorMarker2);
        IndianOverseasBank = new NetbankingBank("IndianOverseasBank", 33, "IOB", "indian_overseas", "Indian Overseas Bank", num, i, defaultConstructorMarker);
        JammuKashmirBank = new NetbankingBank("JammuKashmirBank", 34, "JKB", "jnk", "Jammu & Kashmir Bank", num2, i2, defaultConstructorMarker2);
        JanaBank = new NetbankingBank("JanaBank", 35, "JNB", "jana_small_finance", "Jana Small Finance Bank", num, i, defaultConstructorMarker);
        JanataSahakariBank = new NetbankingBank("JanataSahakariBank", 36, "JSB", "janata_sahakari_bank", "Janata Sahakari Bank Ltd Pune", num2, i2, defaultConstructorMarker2);
        KarnatakaBank = new NetbankingBank("KarnatakaBank", 37, "KBL", "karnataka_bank", "Karnataka Bank Limited", num, i, defaultConstructorMarker);
        KalyanJanataBank = new NetbankingBank("KalyanJanataBank", 38, "KJB", "kalyan_janata", "Kalyan Janata Sahakari Bank", num2, i2, defaultConstructorMarker2);
        KalpurBank = new NetbankingBank("KalpurBank", 39, "KLB", "The Kalupur Commercial Co-operative Bank", "kalupur", num, i, defaultConstructorMarker);
        KarurVysyaBank = new NetbankingBank("KarurVysyaBank", 40, "KVB", "karur_vysya", "Karur Vysya Bank", num2, i2, defaultConstructorMarker2);
        KarnatakaVikasGrameenaBank = new NetbankingBank("KarnatakaVikasGrameenaBank", 41, "KVG", "kvg", "Karnataka Vikas Grameena Bank", num, i, defaultConstructorMarker);
        LaxmiVilasBank = new NetbankingBank("LaxmiVilasBank", 42, "LVR", "kvg", "Laxmi Vilas Bank", num2, i2, defaultConstructorMarker2);
        MehsanaBank = new NetbankingBank("MehsanaBank", 43, "MSB", "mehsana", "Mehsana urban Co-operative Bank", num, i, defaultConstructorMarker);
        NEBank = new NetbankingBank("NEBank", 44, "NEB", "ne_small_finance", "North East Small Finance Bank", num2, i2, defaultConstructorMarker2);
        NKGSBBank = new NetbankingBank("NKGSBBank", 45, "NKB", "nkgsb", "NKGSB Co-op Bank", num, i, defaultConstructorMarker);
        OBCBank = new NetbankingBank("OBCBank", 46, "OBC", "obc", "PNB (Erstwhile-Oriental Bank of Commerce)", num2, i2, defaultConstructorMarker2);
        PunjabNationalBank = new NetbankingBank("PunjabNationalBank", 47, "PNB", "pnb", "Punjab National Bank - Retail Banking", num, i, defaultConstructorMarker);
        PunjabAndSindBank = new NetbankingBank("PunjabAndSindBank", 48, "PSB", "punjab_and_sind", "Punjab & Sind Bank", num2, i2, defaultConstructorMarker2);
        RBLBank = new NetbankingBank("RBLBank", 49, "RBL", "rbl", "RBL Bank Limited", num, i, defaultConstructorMarker);
        SBI = new NetbankingBank("SBI", 50, "SBI", "sbi", "State Bank of India", num2, i2, defaultConstructorMarker2);
        StandardCharteredBank = new NetbankingBank("StandardCharteredBank", 51, "SCB", "scb", "Standard Chartered Bank", num, i, defaultConstructorMarker);
        ShivalikMercantileBank = new NetbankingBank("ShivalikMercantileBank", 52, "SHB", "shivalik", "Shivalik Mercantile Cooperative Bank Ltd", num2, i2, defaultConstructorMarker2);
        SouthIndianBank = new NetbankingBank("SouthIndianBank", 53, "SIB", "south_indian_bank", "South Indian Bank", num, i, defaultConstructorMarker);
        SuryodayBank = new NetbankingBank("SuryodayBank", 54, "SRB", "suryoday", "Suryoday Small Finance Bank", num2, i2, defaultConstructorMarker2);
        SaraswatBank = new NetbankingBank("SaraswatBank", 55, "SWB", "saraswat", "Saraswat Bank", num, i, defaultConstructorMarker);
        SyndicateBank = new NetbankingBank("SyndicateBank", 56, "SYD", "syndicate", "Syndicate Bank", num2, i2, defaultConstructorMarker2);
        ThaneBharatBank = new NetbankingBank("ThaneBharatBank", 57, "TBB", "thane_bharat", "Thane Bharat Sahakari Bank Ltd", num, i, defaultConstructorMarker);
        TJSBBank = new NetbankingBank("TJSBBank", 58, "TJB", "tjsb", "TJSB Bank", num2, i2, defaultConstructorMarker2);
        TamilnadMercantileBank = new NetbankingBank("TamilnadMercantileBank", 59, "TMB", "tamilnad_mercantile", "Tamilnad Mercantile Bank Limited", num, i, defaultConstructorMarker);
        TamilNaduStateBank = new NetbankingBank("TamilNaduStateBank", 60, "TNC", "tnc", "Tamil Nadu State Co-operative Bank", num2, i2, defaultConstructorMarker2);
        UBI = new NetbankingBank("UBI", 61, "UBI", "ubi", "Union Bank of India", num, i, defaultConstructorMarker);
        UNIBank = new NetbankingBank("UNIBank", 62, "UNI", "united_bank_of_india", "PNB (Erstwhile-United Bank of India)", num2, i2, defaultConstructorMarker2);
        AxisBank = new NetbankingBank("AxisBank", 63, "UTI", "axis", "Axis Bank", num, i, defaultConstructorMarker);
        VijayaBank = new NetbankingBank("VijayaBank", 64, "VJB", "vijaya", "Vijaya Bank", num2, i2, defaultConstructorMarker2);
        VarachhaBank = new NetbankingBank("VarachhaBank", 65, "VRB", "varachha", "Varachha Co-operative Bank Limited", num, i, defaultConstructorMarker);
        YesBank = new NetbankingBank("YesBank", 66, "YBK", "yes", "Yes Bank", num2, i2, defaultConstructorMarker2);
        ZoroastrianBank = new NetbankingBank("ZoroastrianBank", 67, "ZOB", "zoroastrian", "Zoroastrian Co-operative Bank Limited", num, i, defaultConstructorMarker);
        KarnatakaGraminBank = new NetbankingBank("KarnatakaGraminBank", 68, "PKB", "karnataka_gramin", "Karnataka Gramin Bank", num2, i2, defaultConstructorMarker2);
        ShamraoVithalBank = new NetbankingBank("ShamraoVithalBank", 69, "SVC", "shamrao_vithal", "Shamrao Vithal Co-op Bank", num, i, defaultConstructorMarker);
        NutanNagrikBank = new NetbankingBank("NutanNagrikBank", 70, "NUT", "nutan_nagrik", "Nutan Nagrik Bank", num2, i2, defaultConstructorMarker2);
        BOBBank = new NetbankingBank("BOBBank", 71, "BBC", "bob_corp", "Bank of Baroda - Corporate Banking", num, i, defaultConstructorMarker);
        PunjabNationalCorpBank = new NetbankingBank("PunjabNationalCorpBank", 72, "CPN", "pnb_corp", "Punjab National Bank - Corporate Banking", num2, i2, defaultConstructorMarker2);
        ShamraoVithalCorpBank = new NetbankingBank("ShamraoVithalCorpBank", 73, "SV2", "shamrao_vithal_corp", "Shamrao Vithal Co-op Bank - Corporate", num, i, defaultConstructorMarker);
        BNPParibas = new NetbankingBank("BNPParibas", 74, "BNP", "bnp_paribas", "BNP Paribas", num2, i2, defaultConstructorMarker2);
        RBLCorpBank = new NetbankingBank("RBLCorpBank", 75, "RTC", "rbl_corp", "RBL Bank Limited - Corporate Banking", num, i, defaultConstructorMarker);
        ICICICorpBank = new NetbankingBank("ICICICorpBank", 76, "ICO", "icici_corp", "ICICI Corporate Netbanking", num2, i2, defaultConstructorMarker2);
        IDBICorpBank = new NetbankingBank("IDBICorpBank", 77, "IDC", "idbi_corp", "IDBI Corporate", num, i, defaultConstructorMarker);
        AxisCorpBank = new NetbankingBank("AxisCorpBank", 78, "AXC", "axis_corp", "Axis Bank Corporate", num2, i2, defaultConstructorMarker2);
        AndhraCorpBank = new NetbankingBank("AndhraCorpBank", 79, "ADC", "andhra_corp", "Andhra Bank Corporate", num, i, defaultConstructorMarker);
        DhanlaxmiCorpBank = new NetbankingBank("DhanlaxmiCorpBank", 80, "DL2", "dhanlaxmi_corp", "Dhanlaxmi Bank Corporate", num2, i2, defaultConstructorMarker2);
        AllahabadCorpBank = new NetbankingBank("AllahabadCorpBank", 81, "ALC", "allahabad_corp", "Allahabad Bank Corporate", num, i, defaultConstructorMarker);
        HFDCCorpBank = new NetbankingBank("HFDCCorpBank", 82, "CH3", "hdfc_corp", "HDFC Bank Corporate", num2, i2, defaultConstructorMarker2);
        YesCorpBank = new NetbankingBank("YesCorpBank", 83, "YBC", "yes_corp", "Yes Bank Corporate", num, i, defaultConstructorMarker);
        CorporationBankCorporate = new NetbankingBank("CorporationBankCorporate", 84, "CR2", "corporation_bank_corp", "Corporation Bank - Corporate", num2, i2, defaultConstructorMarker2);
        BarclaysCorpBank = new NetbankingBank("BarclaysCorpBank", 85, "BRL", "barclays_corp", "Barclays Bank - Corporate Net Banking", num, i, defaultConstructorMarker);
    }

    /* compiled from: NetbankingBank.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/stripe/android/view/NetbankingBank$Companion;", "", "()V", "get", "Lcom/stripe/android/view/NetbankingBank;", "bankCode", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NetbankingBank get(String bankCode) {
            NetbankingBank[] values = NetbankingBank.values();
            int length = values.length;
            int i = 0;
            while (i < length) {
                NetbankingBank netbankingBank = values[i];
                i++;
                if (Intrinsics.areEqual(netbankingBank.getCode(), bankCode)) {
                    return netbankingBank;
                }
            }
            return null;
        }
    }
}
