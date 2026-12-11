package C1;

import B.AbstractC0020i;
import E1.o;
import X2.AbstractC0258i;
import android.location.Location;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements o, D1.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ h f782S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean[] f783T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ E1.h f784U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ String f785V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f786W;

    public /* synthetic */ f(h hVar, boolean[] zArr, E1.h hVar2, String str, MethodChannel.Result result) {
        this.f782S = hVar;
        this.f783T = zArr;
        this.f784U = hVar2;
        this.f785V = str;
        this.f786W = result;
    }

    @Override // E1.o
    public void a(Location location) {
        h hVar = this.f782S;
        boolean[] zArr = this.f783T;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        E1.h hVar2 = this.f784U;
        hVar.f790T.f1268S.remove(hVar2);
        hVar2.e();
        hVar.f792V.remove(this.f785V);
        this.f786W.success(AbstractC0258i.a(location));
    }

    @Override // D1.a
    public void b(int i5) {
        h hVar = this.f782S;
        boolean[] zArr = this.f783T;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        E1.h hVar2 = this.f784U;
        hVar.f790T.f1268S.remove(hVar2);
        hVar2.e();
        hVar.f792V.remove(this.f785V);
        this.f786W.error(AbstractC0020i.b(i5), AbstractC0020i.a(i5), null);
    }
}
