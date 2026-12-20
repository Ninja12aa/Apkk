package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class h2 extends a0 implements Serializable {
    private static final int A = 31;

    /* renamed from: a, reason: collision with root package name */
    private final String f23508a;

    /* renamed from: b, reason: collision with root package name */
    private final String f23509b;

    /* renamed from: c, reason: collision with root package name */
    private String f23510c;

    /* renamed from: d, reason: collision with root package name */
    private String f23511d;

    /* renamed from: e, reason: collision with root package name */
    private String f23512e;

    /* renamed from: f, reason: collision with root package name */
    private List<ResourceContract> f23513f;

    /* renamed from: g, reason: collision with root package name */
    private String f23514g;

    /* renamed from: h, reason: collision with root package name */
    private String f23515h;

    /* renamed from: i, reason: collision with root package name */
    private String f23516i;

    /* renamed from: j, reason: collision with root package name */
    private FormTriggerType f23517j;

    /* renamed from: k, reason: collision with root package name */
    private a f23518k;

    /* renamed from: l, reason: collision with root package name */
    private b8 f23519l;

    /* renamed from: m, reason: collision with root package name */
    private InviteData f23520m;

    /* renamed from: n, reason: collision with root package name */
    private FormViewType f23521n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f23522o;

    /* renamed from: p, reason: collision with root package name */
    private String f23523p;

    /* renamed from: q, reason: collision with root package name */
    private q7 f23524q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f23525r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f23526s;

    /* renamed from: t, reason: collision with root package name */
    private ArrayList<String> f23527t;

    /* renamed from: u, reason: collision with root package name */
    private String f23528u;

    /* renamed from: v, reason: collision with root package name */
    private String f23529v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f23530w;

    /* renamed from: x, reason: collision with root package name */
    private String f23531x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f23532y;

    /* renamed from: z, reason: collision with root package name */
    private MDAppearanceMode f23533z;

    protected enum a {
        NOT_EXISTS(0),
        NOT_STARTED(1),
        IN_PROGRESS(2),
        AVAILABLE(3),
        FAILED(4);


        /* renamed from: a, reason: collision with root package name */
        private final int f23540a;

        a(int i10) {
            this.f23540a = i10;
        }

        protected int a() {
            return this.f23540a;
        }

        protected static a a(int i10) {
            for (a aVar : values()) {
                if (aVar.a() == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public h2(SDKConfigurationFormContract sDKConfigurationFormContract) {
        this.f23527t = new ArrayList<>();
        this.f23508a = sDKConfigurationFormContract.getFormId();
        this.f23509b = sDKConfigurationFormContract.getName();
        this.f23510c = sDKConfigurationFormContract.getFormJson().toString();
        this.f23511d = sDKConfigurationFormContract.getTemplateLocalUrl();
        this.f23512e = sDKConfigurationFormContract.getTemplateRemoteUrl();
        this.f23514g = sDKConfigurationFormContract.getTitle();
        this.f23515h = sDKConfigurationFormContract.getTitleTextColor();
        this.f23516i = sDKConfigurationFormContract.getTitleBackgroundColor();
        this.f23517j = sDKConfigurationFormContract.getFormType();
        this.f23518k = a.NOT_STARTED;
        this.f23519l = ModelFactory.getInstance().createTransitionType(this.f23510c);
        this.f23520m = sDKConfigurationFormContract.getInviteData();
        this.f23521n = sDKConfigurationFormContract.getFormViewType() != null ? sDKConfigurationFormContract.getFormViewType() : FormViewType.none;
        this.f23522o = sDKConfigurationFormContract.isPreloaded();
        this.f23523p = sDKConfigurationFormContract.getFormLanguage();
        a(sDKConfigurationFormContract.getResources());
        this.f23525r = sDKConfigurationFormContract.isPoweredByVisible();
        this.f23524q = ModelFactory.getInstance().createThankYouDataObject(this.f23510c);
        m();
        this.f23528u = sDKConfigurationFormContract.getTemplateDebugRemoteUrl();
        this.f23529v = sDKConfigurationFormContract.getUrlVersion();
        this.f23531x = sDKConfigurationFormContract.getHeaderThemeName();
        this.f23532y = sDKConfigurationFormContract.isDarkModeEnabled();
    }

    private void m() {
        if (this.f23518k != null) {
            z3.b("FormId: " + this.f23508a + ", FormStatus : " + this.f23518k.name());
        }
    }

    public String a() {
        return this.f23510c;
    }

    public String b() {
        return this.f23509b;
    }

    protected a c() {
        if (this.f23518k == null) {
            this.f23518k = a.NOT_STARTED;
        }
        return this.f23518k;
    }

    public MDAppearanceMode d() {
        return this.f23533z;
    }

    public ArrayList<String> e() {
        return this.f23527t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h2 h2Var = (h2) obj;
        String str = this.f23508a;
        if (str == null ? h2Var.f23508a != null : !str.equals(h2Var.f23508a)) {
            return false;
        }
        String str2 = this.f23509b;
        if (str2 == null ? h2Var.f23509b != null : !str2.equals(h2Var.f23509b)) {
            return false;
        }
        String str3 = this.f23510c;
        if (str3 == null ? h2Var.f23510c != null : !str3.equals(h2Var.f23510c)) {
            return false;
        }
        String str4 = this.f23511d;
        if (str4 == null ? h2Var.f23511d != null : !str4.equals(h2Var.f23511d)) {
            return false;
        }
        String str5 = this.f23512e;
        if (str5 == null ? h2Var.f23512e != null : !str5.equals(h2Var.f23512e)) {
            return false;
        }
        List<ResourceContract> list = this.f23513f;
        if (list == null ? h2Var.f23513f != null : !list.equals(h2Var.f23513f)) {
            return false;
        }
        String str6 = this.f23514g;
        if (str6 == null ? h2Var.f23514g != null : !str6.equals(h2Var.f23514g)) {
            return false;
        }
        String str7 = this.f23515h;
        if (str7 == null ? h2Var.f23515h != null : !str7.equals(h2Var.f23515h)) {
            return false;
        }
        String str8 = this.f23516i;
        if (str8 == null ? h2Var.f23516i != null : !str8.equals(h2Var.f23516i)) {
            return false;
        }
        FormTriggerType formTriggerType = this.f23517j;
        if (formTriggerType == null ? h2Var.f23517j != null : !formTriggerType.equals(h2Var.f23517j)) {
            return false;
        }
        if (this.f23522o != h2Var.f23522o || this.f23525r != h2Var.f23525r) {
            return false;
        }
        q7 q7Var = this.f23524q;
        if (q7Var == null ? h2Var.f23524q != null : !q7Var.equals(h2Var.f23524q)) {
            return false;
        }
        String str9 = this.f23528u;
        if (str9 == null ? h2Var.f23528u != null : !str9.equals(h2Var.f23528u)) {
            return false;
        }
        String str10 = this.f23529v;
        if (str10 == null ? h2Var.f23529v != null : !str10.equals(h2Var.f23529v)) {
            return false;
        }
        String str11 = this.f23531x;
        if (str11 == null ? h2Var.f23531x == null : str11.equals(h2Var.f23531x)) {
            return this.f23532y == h2Var.f23532y && this.f23519l == h2Var.f23519l && this.f23518k == h2Var.f23518k;
        }
        return false;
    }

    protected List<ResourceContract> f() {
        return this.f23513f;
    }

    public String g() {
        if (this.f23511d == null) {
            this.f23511d = "";
        }
        return this.f23511d;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.FormData;
    }

    protected String getFormId() {
        return this.f23508a;
    }

    protected String getFormLanguage() {
        return this.f23523p;
    }

    protected FormTriggerType getFormType() {
        return this.f23517j;
    }

    protected FormViewType getFormViewType() {
        return this.f23521n;
    }

    public String getHeaderThemeName() {
        return this.f23531x;
    }

    public InviteData getInviteData() {
        return this.f23520m;
    }

    protected String getTemplateDebugRemoteUrl() {
        if (this.f23528u == null) {
            this.f23528u = "";
        }
        return this.f23528u;
    }

    protected String getTitle() {
        return this.f23514g;
    }

    protected String getTitleBackgroundColor() {
        return this.f23516i;
    }

    protected String getTitleTextColor() {
        return this.f23515h;
    }

    protected String getUrlVersion() {
        return this.f23529v;
    }

    protected String h() {
        if (this.f23512e == null) {
            this.f23512e = "";
        }
        return this.f23512e;
    }

    public int hashCode() {
        String str = this.f23508a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23509b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f23510c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f23511d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f23512e;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<ResourceContract> list = this.f23513f;
        int hashCode6 = (hashCode5 + (list != null ? list.hashCode() : 0)) * 31;
        String str6 = this.f23514g;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f23515h;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f23516i;
        int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        FormTriggerType formTriggerType = this.f23517j;
        int hashCode10 = (hashCode9 + (formTriggerType != null ? formTriggerType.hashCode() : 0)) * 31;
        a aVar = this.f23518k;
        int hashCode11 = (hashCode10 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        b8 b8Var = this.f23519l;
        int hashCode12 = (hashCode11 + (b8Var != null ? b8Var.hashCode() : 0)) * 31;
        FormViewType formViewType = this.f23521n;
        int hashCode13 = (((((hashCode12 + (formViewType != null ? formViewType.hashCode() : 0)) * 31) + Boolean.valueOf(this.f23522o).hashCode()) * 31) + Boolean.valueOf(this.f23525r).hashCode()) * 31;
        q7 q7Var = this.f23524q;
        int hashCode14 = (hashCode13 + (q7Var != null ? q7Var.hashCode() : 0)) * 31;
        String str9 = this.f23531x;
        int hashCode15 = (((hashCode14 + (str9 != null ? str9.hashCode() : 0)) * 31) + Boolean.valueOf(this.f23532y).hashCode()) * 31;
        String str10 = this.f23528u;
        int hashCode16 = (hashCode15 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.f23529v;
        return hashCode16 + (str11 != null ? str11.hashCode() : 0);
    }

    public q7 i() {
        return this.f23524q;
    }

    public boolean isDarkModeEnabled() {
        return this.f23532y;
    }

    protected boolean isPoweredByVisible() {
        return this.f23525r;
    }

    protected b8 j() {
        b8 b8Var = this.f23519l;
        return b8Var == null ? b8.Fade : b8Var;
    }

    public boolean k() {
        return this.f23526s;
    }

    protected boolean l() {
        return this.f23522o;
    }

    protected boolean n() {
        return this.f23530w;
    }

    protected h2(String str, String str2, String str3, String str4, String str5, List<ResourceContract> list, String str6, String str7, String str8, FormTriggerType formTriggerType, a aVar, b8 b8Var, InviteData inviteData, FormViewType formViewType, boolean z10, String str9, boolean z11, q7 q7Var, boolean z12, ArrayList<String> arrayList, String str10, String str11, boolean z13, String str12, boolean z14) {
        this.f23527t = new ArrayList<>();
        this.f23508a = str;
        this.f23509b = str2;
        this.f23510c = str3;
        this.f23511d = str4;
        this.f23512e = str5;
        this.f23514g = str6;
        this.f23515h = str7;
        this.f23516i = str8;
        this.f23517j = formTriggerType;
        this.f23518k = aVar;
        this.f23519l = b8Var;
        this.f23520m = inviteData;
        this.f23521n = formViewType != null ? formViewType : FormViewType.none;
        this.f23522o = z10;
        this.f23523p = str9;
        this.f23524q = q7Var;
        this.f23525r = z11;
        this.f23527t = arrayList;
        this.f23526s = z12;
        this.f23528u = str10;
        this.f23529v = str11;
        this.f23530w = z13;
        this.f23531x = str12;
        this.f23532y = z14;
        a(list);
        m();
    }

    public void a(InviteData inviteData) {
        this.f23520m = inviteData;
    }

    public void b(String str) {
        this.f23523p = str;
    }

    public void c(String str) {
        this.f23511d = str;
    }

    protected void d(String str) {
        this.f23512e = str;
    }

    public void e(String str) {
        this.f23514g = str;
    }

    public void a(MDAppearanceMode mDAppearanceMode) {
        this.f23533z = mDAppearanceMode;
    }

    public void b(boolean z10) {
        this.f23525r = z10;
    }

    protected void c(boolean z10) {
        this.f23530w = z10;
    }

    protected void a(SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (sDKConfigurationFormContract == null) {
            return;
        }
        this.f23514g = sDKConfigurationFormContract.getTitle();
        this.f23516i = sDKConfigurationFormContract.getTitleBackgroundColor();
        this.f23515h = sDKConfigurationFormContract.getTitleTextColor();
        this.f23510c = sDKConfigurationFormContract.getFormJson().toString();
        this.f23517j = sDKConfigurationFormContract.getFormType();
        this.f23521n = sDKConfigurationFormContract.getFormViewType() != null ? sDKConfigurationFormContract.getFormViewType() : FormViewType.none;
        this.f23519l = ModelFactory.getInstance().createTransitionType(this.f23510c);
        this.f23520m = sDKConfigurationFormContract.getInviteData();
        this.f23522o = sDKConfigurationFormContract.isPreloaded();
        this.f23523p = sDKConfigurationFormContract.getFormLanguage();
        this.f23524q = ModelFactory.getInstance().createThankYouDataObject(this.f23510c);
        this.f23525r = sDKConfigurationFormContract.isPoweredByVisible();
        this.f23528u = sDKConfigurationFormContract.getTemplateDebugRemoteUrl();
        this.f23529v = sDKConfigurationFormContract.getUrlVersion();
        this.f23532y = sDKConfigurationFormContract.isDarkModeEnabled();
        this.f23531x = sDKConfigurationFormContract.getHeaderThemeName();
    }

    protected void a(a aVar) {
        this.f23518k = aVar;
        m();
    }

    public void a(q7 q7Var) {
        this.f23524q = q7Var;
    }

    public void a(String str) {
        this.f23510c = str;
    }

    public void a(ArrayList<String> arrayList) {
        this.f23527t = arrayList;
    }

    protected void a(List<ResourceContract> list) {
        this.f23513f = new ArrayList();
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ResourceContract resourceContract : list) {
            resourceContract.setFormId(this.f23508a);
            this.f23513f.add(resourceContract);
        }
    }

    public void a(boolean z10) {
        this.f23526s = z10;
    }
}
