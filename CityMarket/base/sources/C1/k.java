package C1;

import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebViewProviderFactoryAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebViewProviderFactoryBoundaryInterface f960a;

    public k(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f960a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // C1.j
    public final String[] a() {
        return this.f960a.getSupportedFeatures();
    }

    @Override // C1.j
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) Qe.a.a(StaticsBoundaryInterface.class, this.f960a.getStatics());
    }

    @Override // C1.j
    public final WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) Qe.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f960a.getWebkitToCompatConverter());
    }
}
