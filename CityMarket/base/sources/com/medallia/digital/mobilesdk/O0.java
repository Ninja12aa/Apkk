package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class O0 extends A implements Serializable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f24089B = 31;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f24090A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<ResourceContract> f24096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f24097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f24098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f24099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private FormTriggerType f24100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f24101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InviteData f24102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private FormViewType f24103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f24105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private N3 f24107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f24108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<String> f24110t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f24111u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f24112v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f24113w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f24114x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MDAppearanceMode f24116z;

    public enum a {
        NOT_EXISTS(0),
        NOT_STARTED(1),
        IN_PROGRESS(2),
        AVAILABLE(3),
        FAILED(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24123a;

        a(int i10) {
            this.f24123a = i10;
        }

        public static a a(int i10) {
            for (a aVar : values()) {
                if (aVar.b() == i10) {
                    return aVar;
                }
            }
            return null;
        }

        public int b() {
            return this.f24123a;
        }
    }

    public O0(SDKConfigurationFormContract sDKConfigurationFormContract) {
        this.f24110t = new ArrayList<>();
        this.f24091a = sDKConfigurationFormContract.getFormId();
        this.f24092b = sDKConfigurationFormContract.getName();
        this.f24093c = sDKConfigurationFormContract.getFormJson().toString();
        this.f24094d = sDKConfigurationFormContract.getTemplateLocalUrl();
        this.f24095e = sDKConfigurationFormContract.getTemplateRemoteUrl();
        this.f24097g = sDKConfigurationFormContract.getTitle();
        this.f24098h = sDKConfigurationFormContract.getTitleTextColor();
        this.f24099i = sDKConfigurationFormContract.getTitleBackgroundColor();
        this.f24100j = sDKConfigurationFormContract.getFormType();
        this.f24101k = a.NOT_STARTED;
        this.f24102l = sDKConfigurationFormContract.getInviteData();
        this.f24103m = sDKConfigurationFormContract.getFormViewType() != null ? sDKConfigurationFormContract.getFormViewType() : FormViewType.none;
        this.f24104n = sDKConfigurationFormContract.isPreloaded();
        this.f24105o = sDKConfigurationFormContract.getFormLanguage();
        this.f24106p = sDKConfigurationFormContract.isRtl();
        a(sDKConfigurationFormContract.getResources());
        this.f24108r = sDKConfigurationFormContract.isPoweredByVisible();
        this.f24107q = ModelFactory.getInstance().createThankYouDataObject(this.f24093c);
        l();
        this.f24111u = sDKConfigurationFormContract.getTemplateDebugRemoteUrl();
        this.f24112v = sDKConfigurationFormContract.getUrlVersion();
        this.f24114x = sDKConfigurationFormContract.getHeaderThemeName();
        this.f24115y = sDKConfigurationFormContract.isDarkModeEnabled();
        this.f24090A = sDKConfigurationFormContract.getCloseOrBackWcagString();
    }

    public O0(String str, String str2, String str3, String str4, String str5, List<ResourceContract> list, String str6, String str7, String str8, FormTriggerType formTriggerType, a aVar, InviteData inviteData, FormViewType formViewType, boolean z10, String str9, boolean z11, boolean z12, N3 n10, boolean z13, ArrayList<String> arrayList, String str10, String str11, boolean z14, String str12, boolean z15, String str13) {
        this.f24110t = new ArrayList<>();
        this.f24091a = str;
        this.f24092b = str2;
        this.f24093c = str3;
        this.f24094d = str4;
        this.f24095e = str5;
        this.f24097g = str6;
        this.f24098h = str7;
        this.f24099i = str8;
        this.f24100j = formTriggerType;
        this.f24101k = aVar;
        this.f24102l = inviteData;
        this.f24103m = formViewType != null ? formViewType : FormViewType.none;
        this.f24104n = z10;
        this.f24105o = str9;
        this.f24106p = z11;
        this.f24107q = n10;
        this.f24108r = z12;
        this.f24110t = arrayList;
        this.f24109s = z13;
        this.f24111u = str10;
        this.f24112v = str11;
        this.f24113w = z14;
        this.f24114x = str12;
        this.f24115y = z15;
        this.f24090A = str13;
        a(list);
        l();
    }

    private void l() {
        if (this.f24101k != null) {
            J1.b("FormId: " + this.f24091a + ", FormStatus : " + this.f24101k.name());
        }
    }

    public String a() {
        return this.f24093c;
    }

    public void a(InviteData inviteData) {
        this.f24102l = inviteData;
    }

    public void a(MDAppearanceMode mDAppearanceMode) {
        this.f24116z = mDAppearanceMode;
    }

    public void a(N3 n10) {
        this.f24107q = n10;
    }

    public void a(a aVar) {
        this.f24101k = aVar;
        l();
    }

    public void a(SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (sDKConfigurationFormContract == null) {
            return;
        }
        this.f24097g = sDKConfigurationFormContract.getTitle();
        this.f24099i = sDKConfigurationFormContract.getTitleBackgroundColor();
        this.f24098h = sDKConfigurationFormContract.getTitleTextColor();
        this.f24093c = sDKConfigurationFormContract.getFormJson().toString();
        this.f24100j = sDKConfigurationFormContract.getFormType();
        this.f24103m = sDKConfigurationFormContract.getFormViewType() != null ? sDKConfigurationFormContract.getFormViewType() : FormViewType.none;
        this.f24102l = sDKConfigurationFormContract.getInviteData();
        this.f24104n = sDKConfigurationFormContract.isPreloaded();
        this.f24105o = sDKConfigurationFormContract.getFormLanguage();
        this.f24106p = sDKConfigurationFormContract.isRtl();
        this.f24107q = ModelFactory.getInstance().createThankYouDataObject(this.f24093c);
        this.f24108r = sDKConfigurationFormContract.isPoweredByVisible();
        this.f24111u = sDKConfigurationFormContract.getTemplateDebugRemoteUrl();
        this.f24112v = sDKConfigurationFormContract.getUrlVersion();
        this.f24115y = sDKConfigurationFormContract.isDarkModeEnabled();
        this.f24114x = sDKConfigurationFormContract.getHeaderThemeName();
        this.f24090A = sDKConfigurationFormContract.getCloseOrBackWcagString();
    }

    public void a(String str) {
        this.f24093c = str;
    }

    public void a(ArrayList<String> arrayList) {
        this.f24110t = arrayList;
    }

    public void a(List<ResourceContract> list) {
        this.f24096f = new ArrayList();
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ResourceContract resourceContract : list) {
            resourceContract.setFormId(this.f24091a);
            this.f24096f.add(resourceContract);
        }
    }

    public void a(boolean z10) {
        this.f24109s = z10;
    }

    public String b() {
        return this.f24092b;
    }

    public void b(String str) {
        this.f24105o = str;
    }

    public void b(boolean z10) {
        this.f24108r = z10;
    }

    public a c() {
        if (this.f24101k == null) {
            this.f24101k = a.NOT_STARTED;
        }
        return this.f24101k;
    }

    public void c(String str) {
        this.f24094d = str;
    }

    public void c(boolean z10) {
        this.f24106p = z10;
    }

    public MDAppearanceMode d() {
        return this.f24116z;
    }

    public void d(String str) {
        this.f24095e = str;
    }

    public void d(boolean z10) {
        this.f24113w = z10;
    }

    public ArrayList<String> e() {
        return this.f24110t;
    }

    public void e(String str) {
        this.f24097g = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            O0 o10 = (O0) obj;
            String str = this.f24091a;
            if (str == null ? o10.f24091a != null : !str.equals(o10.f24091a)) {
                return false;
            }
            String str2 = this.f24092b;
            if (str2 == null ? o10.f24092b != null : !str2.equals(o10.f24092b)) {
                return false;
            }
            String str3 = this.f24093c;
            if (str3 == null ? o10.f24093c != null : !str3.equals(o10.f24093c)) {
                return false;
            }
            String str4 = this.f24094d;
            if (str4 == null ? o10.f24094d != null : !str4.equals(o10.f24094d)) {
                return false;
            }
            String str5 = this.f24095e;
            if (str5 == null ? o10.f24095e != null : !str5.equals(o10.f24095e)) {
                return false;
            }
            List<ResourceContract> list = this.f24096f;
            if (list == null ? o10.f24096f != null : !list.equals(o10.f24096f)) {
                return false;
            }
            String str6 = this.f24097g;
            if (str6 == null ? o10.f24097g != null : !str6.equals(o10.f24097g)) {
                return false;
            }
            String str7 = this.f24098h;
            if (str7 == null ? o10.f24098h != null : !str7.equals(o10.f24098h)) {
                return false;
            }
            String str8 = this.f24099i;
            if (str8 == null ? o10.f24099i != null : !str8.equals(o10.f24099i)) {
                return false;
            }
            FormTriggerType formTriggerType = this.f24100j;
            if (formTriggerType == null ? o10.f24100j != null : !formTriggerType.equals(o10.f24100j)) {
                return false;
            }
            if (this.f24104n != o10.f24104n || this.f24108r != o10.f24108r) {
                return false;
            }
            N3 n10 = this.f24107q;
            if (n10 == null ? o10.f24107q != null : !n10.equals(o10.f24107q)) {
                return false;
            }
            String str9 = this.f24111u;
            if (str9 == null ? o10.f24111u != null : !str9.equals(o10.f24111u)) {
                return false;
            }
            String str10 = this.f24112v;
            if (str10 == null ? o10.f24112v != null : !str10.equals(o10.f24112v)) {
                return false;
            }
            String str11 = this.f24114x;
            if (str11 == null ? o10.f24114x != null : !str11.equals(o10.f24114x)) {
                return false;
            }
            if (this.f24115y != o10.f24115y || this.f24106p != o10.f24106p) {
                return false;
            }
            String str12 = this.f24090A;
            if (str12 == null ? o10.f24090A != null : !str12.equals(o10.f24090A)) {
                return false;
            }
            if (this.f24101k == o10.f24101k) {
                return true;
            }
        }
        return false;
    }

    public List<ResourceContract> f() {
        return this.f24096f;
    }

    public String g() {
        if (this.f24094d == null) {
            this.f24094d = "";
        }
        return this.f24094d;
    }

    public String getCloseOrBackWcagString() {
        return this.f24090A;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.FormData;
    }

    public String getFormId() {
        return this.f24091a;
    }

    public String getFormLanguage() {
        return this.f24105o;
    }

    public FormTriggerType getFormType() {
        return this.f24100j;
    }

    public FormViewType getFormViewType() {
        return this.f24103m;
    }

    public String getHeaderThemeName() {
        return this.f24114x;
    }

    public InviteData getInviteData() {
        return this.f24102l;
    }

    public String getTemplateDebugRemoteUrl() {
        if (this.f24111u == null) {
            this.f24111u = "";
        }
        return this.f24111u;
    }

    public String getTitle() {
        return this.f24097g;
    }

    public String getTitleBackgroundColor() {
        return this.f24099i;
    }

    public String getTitleTextColor() {
        return this.f24098h;
    }

    public String getUrlVersion() {
        return this.f24112v;
    }

    public String h() {
        if (this.f24095e == null) {
            this.f24095e = "";
        }
        return this.f24095e;
    }

    public int hashCode() {
        String str = this.f24091a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24092b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24093c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f24094d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f24095e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<ResourceContract> list = this.f24096f;
        int iHashCode6 = (iHashCode5 + (list != null ? list.hashCode() : 0)) * 31;
        String str6 = this.f24097g;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f24098h;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f24099i;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        FormTriggerType formTriggerType = this.f24100j;
        int iHashCode10 = (iHashCode9 + (formTriggerType != null ? formTriggerType.hashCode() : 0)) * 31;
        a aVar = this.f24101k;
        int iHashCode11 = (iHashCode10 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        FormViewType formViewType = this.f24103m;
        int iHashCode12 = (Boolean.valueOf(this.f24108r).hashCode() + ((Boolean.valueOf(this.f24104n).hashCode() + ((iHashCode11 + (formViewType != null ? formViewType.hashCode() : 0)) * 31)) * 31)) * 31;
        N3 n10 = this.f24107q;
        int iHashCode13 = (iHashCode12 + (n10 != null ? n10.hashCode() : 0)) * 31;
        String str9 = this.f24114x;
        int iHashCode14 = (Boolean.valueOf(this.f24106p).hashCode() + ((Boolean.valueOf(this.f24115y).hashCode() + ((iHashCode13 + (str9 != null ? str9.hashCode() : 0)) * 31)) * 31)) * 31;
        String str10 = this.f24111u;
        int iHashCode15 = (iHashCode14 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.f24112v;
        int iHashCode16 = (iHashCode15 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.f24090A;
        return iHashCode16 + (str12 != null ? str12.hashCode() : 0);
    }

    public N3 i() {
        return this.f24107q;
    }

    public boolean isDarkModeEnabled() {
        return this.f24115y;
    }

    public boolean isPoweredByVisible() {
        return this.f24108r;
    }

    public boolean isRtl() {
        return this.f24106p;
    }

    public boolean j() {
        return this.f24109s;
    }

    public boolean k() {
        return this.f24104n;
    }

    public boolean m() {
        return this.f24113w;
    }
}
