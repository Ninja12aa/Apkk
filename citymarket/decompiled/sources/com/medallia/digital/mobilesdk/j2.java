package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.h2;
import com.medallia.digital.mobilesdk.l6;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class j2 {

    /* renamed from: a, reason: collision with root package name */
    private final h2 f23699a;

    /* renamed from: b, reason: collision with root package name */
    private final l2 f23700b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f23701c;

    /* renamed from: d, reason: collision with root package name */
    protected ArrayList<ResourceContract> f23702d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    private long f23703e;

    class a implements m6<o7> {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            j2 j2Var = j2.this;
            j2Var.f23701c = false;
            j2Var.a(j2Var.f23699a);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(o7 o7Var) {
            j2 j2Var = j2.this;
            j2Var.f23701c = false;
            j2Var.f23699a.c(o7Var.a());
            j2 j2Var2 = j2.this;
            j2Var2.a(j2Var2.f23699a);
        }
    }

    class b implements m6<File> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23705a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ m6 f23706b;

        b(String str, m6 m6Var) {
            this.f23705a = str;
            this.f23706b = m6Var;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.b(this.f23705a + " download failed");
            j2.this.f23699a.a(h2.a.FAILED);
            this.f23706b.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(File file) {
            if (file == null) {
                z3.b(this.f23705a + " download failed");
                j2.this.f23699a.a(h2.a.FAILED);
                this.f23706b.a((f4) null);
                return;
            }
            z3.b(this.f23705a + " downloaded download complete");
            o7 o7Var = new o7(file.getAbsolutePath(), this.f23705a);
            e1.a().b(o7Var);
            this.f23706b.a((m6) o7Var);
        }
    }

    class c implements l6.b {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.l6.b
        public void a(ResourceContract resourceContract) {
            j2.this.f23702d.remove(resourceContract);
            int i10 = 0;
            while (true) {
                if (i10 >= j2.this.f23699a.f().size()) {
                    break;
                }
                if (j2.this.f23699a.f().get(i10).getRemoteUrl().equals(resourceContract.getRemoteUrl())) {
                    j2.this.f23699a.f().set(i10, resourceContract);
                    break;
                }
                i10++;
            }
            j2 j2Var = j2.this;
            j2Var.a(j2Var.f23699a);
        }

        @Override // com.medallia.digital.mobilesdk.l6.b
        public void b(ResourceContract resourceContract) {
            j2.this.f23702d.remove(resourceContract);
            j2.this.f23699a.a(h2.a.FAILED);
            j2 j2Var = j2.this;
            j2Var.a(j2Var.f23699a);
        }
    }

    protected j2(h2 h2Var, l2 l2Var) {
        this.f23699a = h2Var;
        this.f23700b = l2Var;
    }

    private void d() {
        this.f23703e = System.currentTimeMillis();
        z3.b("execute form: " + this.f23699a.getFormId());
        if (this.f23699a.c() == h2.a.AVAILABLE) {
            l2 l2Var = this.f23700b;
            if (l2Var != null) {
                l2Var.a(this.f23699a);
                return;
            }
            return;
        }
        this.f23699a.a(h2.a.IN_PROGRESS);
        o7 o7Var = (o7) e1.a().b(a0.a.Template, this.f23699a.h());
        boolean z10 = (o7Var != null && this.f23699a.h().equals(o7Var.b()) && this.f23699a.g().equals(o7Var.a()) && this.f23699a.n()) ? false : true;
        this.f23701c = !TextUtils.isEmpty(this.f23699a.h()) && z10;
        if (b() || z10) {
            a(new a());
        } else {
            a(this.f23699a);
        }
    }

    h2 a(SDKConfigurationFormContract sDKConfigurationFormContract) {
        if (sDKConfigurationFormContract == null) {
            return null;
        }
        return (h2) e1.a().b(a0.a.FormData, sDKConfigurationFormContract.getFormId());
    }

    boolean b() {
        if (this.f23699a.f() == null || this.f23699a.f().isEmpty()) {
            return false;
        }
        for (ResourceContract resourceContract : this.f23699a.f()) {
            resourceContract.setFormId(this.f23699a.getFormId());
            this.f23702d.add(resourceContract);
        }
        if (this.f23702d.size() != 0) {
            a(this.f23702d);
        }
        z3.b("Resources downloading finished for form: " + this.f23699a.getFormId());
        return true;
    }

    boolean c() {
        return this.f23701c || this.f23702d.size() > 0;
    }

    protected void a() {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(h2 h2Var) {
        if (c()) {
            return;
        }
        if (h2Var.c() != h2.a.FAILED) {
            h2Var.a(h2.a.AVAILABLE);
        }
        e1.a().c(h2Var);
        l2 l2Var = this.f23700b;
        if (l2Var != null) {
            l2Var.a(h2Var);
        }
        z3.b("Form: " + h2Var.getFormId() + " was preloaded");
        AnalyticsBridge.getInstance().reportPreloadMechanismEvent(this.f23703e, System.currentTimeMillis(), h2Var.getFormId(), h2Var.c());
    }

    void a(m6<o7> m6Var) {
        String templateDebugRemoteUrl = this.f23699a.n() ? this.f23699a.getTemplateDebugRemoteUrl() : this.f23699a.h();
        if (this.f23699a.n()) {
            e1.a().a(a0.a.Template, this.f23699a.h());
        } else {
            e1.a().a(a0.a.Template, this.f23699a.getTemplateDebugRemoteUrl());
        }
        o7 o7Var = (o7) e1.a().b(a0.a.Template, templateDebugRemoteUrl);
        if (o7Var != null) {
            m6Var.a((m6<o7>) o7Var);
        } else {
            q4.h().a(templateDebugRemoteUrl, this.f23699a.g(), new b(templateDebugRemoteUrl, m6Var));
        }
    }

    void a(List<ResourceContract> list) {
        new l6(list, new c());
    }
}
