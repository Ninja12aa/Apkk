package l1;

import H.O;
import android.location.Location;
import java.util.concurrent.CopyOnWriteArrayList;
import m1.EnumC1396b;
import m1.InterfaceC1395a;
import n1.j;
import n1.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements q, InterfaceC1395a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ f f11484H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ boolean[] f11485L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ j f11486M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ String f11487Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f11488X;

    public /* synthetic */ e(f fVar, boolean[] zArr, j jVar, String str, io.flutter.plugin.common.a aVar) {
        this.f11484H = fVar;
        this.f11485L = zArr;
        this.f11486M = jVar;
        this.f11487Q = str;
        this.f11488X = aVar;
    }

    @Override // n1.q
    public void a(Location location) {
        boolean[] zArr = this.f11485L;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        f fVar = this.f11484H;
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.f11490L.f12124H;
        j jVar = this.f11486M;
        copyOnWriteArrayList.remove(jVar);
        jVar.e();
        fVar.f11492Q.remove(this.f11487Q);
        this.f11488X.a(O.n(location));
    }

    @Override // m1.InterfaceC1395a
    public void b(EnumC1396b enumC1396b) {
        boolean[] zArr = this.f11485L;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        f fVar = this.f11484H;
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.f11490L.f12124H;
        j jVar = this.f11486M;
        copyOnWriteArrayList.remove(jVar);
        jVar.e();
        fVar.f11492Q.remove(this.f11487Q);
        this.f11488X.c(enumC1396b.toString(), enumC1396b.a(), null);
    }
}
