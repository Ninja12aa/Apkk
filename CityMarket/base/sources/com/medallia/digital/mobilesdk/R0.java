package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0 f24207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U0 f24208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f24209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ArrayList<ResourceContract> f24210d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24211e;

    public class a implements InterfaceC2532g3<L3> {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(L3 l9) {
            R0 r10 = R0.this;
            r10.f24209c = false;
            r10.f24207a.c(l9.a());
            R0 r11 = R0.this;
            r11.a(r11.f24207a);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            R0 r11 = R0.this;
            r11.f24209c = false;
            r11.a(r11.f24207a);
        }
    }

    public class b implements InterfaceC2532g3<File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f24214b;

        public b(String str, InterfaceC2532g3 interfaceC2532g3) {
            this.f24213a = str;
            this.f24214b = interfaceC2532g3;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            J1.b(p246p8.a.h(this.f24213a, " download failed", new StringBuilder()));
            R0.this.f24207a.a(O0.a.FAILED);
            this.f24214b.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(File file) {
            if (file == null) {
                J1.b(p246p8.a.h(this.f24213a, " download failed", new StringBuilder()));
                R0.this.f24207a.a(O0.a.FAILED);
                this.f24214b.a(null);
                return;
            }
            J1.b(p246p8.a.h(this.f24213a, " downloaded download complete", new StringBuilder()));
            L3 l9 = new L3(file.getAbsolutePath(), this.f24213a);
            C2541i0.a().b(l9);
            this.f24214b.onSuccess(l9);
        }
    }

    public class c implements C2526f3.b {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.C2526f3.b
        public void a(ResourceContract resourceContract) {
            R0.this.f24210d.remove(resourceContract);
            for (int i10 = 0; i10 < R0.this.f24207a.f().size(); i10++) {
                if (R0.this.f24207a.f().get(i10).getRemoteUrl().equals(resourceContract.getRemoteUrl())) {
                    R0.this.f24207a.f().set(i10, resourceContract);
                    break;
                }
            }
            R0 r10 = R0.this;
            r10.a(r10.f24207a);
        }

        @Override // com.medallia.digital.mobilesdk.C2526f3.b
        public void b(ResourceContract resourceContract) {
            R0.this.f24210d.remove(resourceContract);
            R0.this.f24207a.a(O0.a.FAILED);
            R0 r10 = R0.this;
            r10.a(r10.f24207a);
        }
    }

    public R0(O0 o10, U0 u10) {
        this.f24207a = o10;
        this.f24208b = u10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(O0 o10) {
        if (c()) {
            return;
        }
        if (o10.c() != O0.a.FAILED) {
            o10.a(O0.a.AVAILABLE);
        }
        C2541i0.a().c(o10);
        U0 u10 = this.f24208b;
        if (u10 != null) {
            u10.a(o10);
        }
        J1.b("Form: " + o10.getFormId() + " was preloaded");
        AnalyticsBridge.getInstance().reportPreloadMechanismEvent(this.f24211e, System.currentTimeMillis(), o10.getFormId(), o10.c());
    }

    private void d() {
        this.f24211e = System.currentTimeMillis();
        J1.b("execute form: " + this.f24207a.getFormId());
        if (this.f24207a.c() == O0.a.AVAILABLE) {
            U0 u10 = this.f24208b;
            if (u10 != null) {
                u10.a(this.f24207a);
                return;
            }
            return;
        }
        this.f24207a.a(O0.a.IN_PROGRESS);
        L3 l9 = (L3) C2541i0.a().b(A.a.Template, this.f24207a.h());
        boolean z10 = false;
        boolean z11 = (l9 != null && this.f24207a.h().equals(l9.b()) && this.f24207a.g().equals(l9.a()) && this.f24207a.m()) ? false : true;
        if (!TextUtils.isEmpty(this.f24207a.h()) && z11) {
            z10 = true;
        }
        this.f24209c = z10;
        if (b() || z11) {
            a(new a());
        } else {
            a(this.f24207a);
        }
    }

    public O0 a(SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (sDKConfigurationFormContract == null) {
            return null;
        }
        return (O0) C2541i0.a().b(A.a.FormData, sDKConfigurationFormContract.getFormId());
    }

    public void a() {
        d();
    }

    public void a(InterfaceC2532g3<L3> interfaceC2532g3) {
        String templateDebugRemoteUrl = this.f24207a.m() ? this.f24207a.getTemplateDebugRemoteUrl() : this.f24207a.h();
        if (this.f24207a.m()) {
            C2541i0.a().a(A.a.Template, this.f24207a.h());
        } else {
            C2541i0.a().a(A.a.Template, this.f24207a.getTemplateDebugRemoteUrl());
        }
        L3 l9 = (L3) C2541i0.a().b(A.a.Template, templateDebugRemoteUrl);
        if (l9 != null) {
            interfaceC2532g3.onSuccess(l9);
        } else {
            C2555k2.f().a(templateDebugRemoteUrl, this.f24207a.g(), new b(templateDebugRemoteUrl, interfaceC2532g3));
        }
    }

    public void a(List<ResourceContract> list) {
        new C2526f3(list, new c());
    }

    public boolean b() {
        if (this.f24207a.f() == null || this.f24207a.f().isEmpty()) {
            return false;
        }
        for (ResourceContract resourceContract : this.f24207a.f()) {
            resourceContract.setFormId(this.f24207a.getFormId());
            this.f24210d.add(resourceContract);
        }
        if (!this.f24210d.isEmpty()) {
            a(this.f24210d);
        }
        J1.b("Resources downloading finished for form: " + this.f24207a.getFormId());
        return true;
    }

    public boolean c() {
        return this.f24209c || !this.f24210d.isEmpty();
    }
}
