package x1;

import B.C0007b0;
import B.C0009c0;
import B.C0011d0;
import android.location.Location;
import android.net.Uri;
import c5.C0754h;

/* renamed from: x1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1872t implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C0011d0 f12569S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0009c0 f12570T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0754h f12571U;

    public C1872t(C0011d0 c0011d0, C0009c0 c0009c0, C0754h c0754h) {
        this.f12569S = c0011d0;
        this.f12570T = c0009c0;
        this.f12571U = c0754h;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        Location location = (Location) obj;
        Uri uri = this.f12569S.f197a;
        kotlin.jvm.internal.l.c(uri);
        String path = uri.getPath();
        kotlin.jvm.internal.l.c(path);
        K0.g gVar = new K0.g(path);
        ((C0007b0) this.f12570T.f193U).f187c = location;
        gVar.I(location);
        gVar.D();
        this.f12571U.resumeWith(Boolean.TRUE);
        return F4.p.f1660a;
    }
}
