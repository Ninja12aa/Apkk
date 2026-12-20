package C1;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: WebSettingsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebSettingsBoundaryInterface f953a;

    public f(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f953a = webSettingsBoundaryInterface;
    }

    public void a(int i10) {
        this.f953a.setForceDark(i10);
    }

    public void b(boolean z10) {
        this.f953a.setPaymentRequestEnabled(z10);
    }
}
