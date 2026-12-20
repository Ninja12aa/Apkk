package P5;

import I5.InterfaceC0632d;
import Q5.C1020h;
import Q5.C1026n;
import Q5.C1028p;
import Q5.C1033v;
import Q5.C1035x;
import Q5.G;
import android.os.IInterface;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: renamed from: P5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1007b extends IInterface {
    void A0(O5.s sVar);

    void B1(float f10);

    I5.g C2(Q5.r rVar);

    I5.m D0(C1035x c1035x);

    boolean E2();

    void G(O5.w wVar);

    void G1(O5.j jVar);

    void L(O5.A a10);

    float M();

    void M1(float f10);

    void N3(@NonNull A5.b bVar);

    void P3(O5.k kVar);

    void T1(@NonNull A5.b bVar);

    I5.A W2(C1020h c1020h);

    boolean Y0(C1028p c1028p);

    void Y1();

    void Z(LatLngBounds latLngBounds);

    I5.j c0(C1033v c1033v);

    void c3(O5.v vVar);

    void e1(O5.r rVar);

    void g0(O5.u uVar);

    void g1(O5.D d10);

    @NonNull
    CameraPosition getCameraPosition();

    void i3(O5.x xVar);

    boolean isTrafficEnabled();

    void l3(O5.t tVar);

    I5.p m0(G g10);

    void n1(O5.B b10);

    void o0(O5.y yVar);

    float p3();

    void q3(A5.b bVar, int i10, O5.l lVar);

    InterfaceC0632d r1();

    I5.D s0(C1026n c1026n);

    @NonNull
    InterfaceC1010e s2();

    void setBuildingsEnabled(boolean z10);

    boolean setIndoorEnabled(boolean z10);

    void setMapType(int i10);

    void setMyLocationEnabled(boolean z10);

    void setTrafficEnabled(boolean z10);

    @NonNull
    InterfaceC1009d u();

    void u3(O5.z zVar, A5.c cVar);

    void w2(O5.C c10);

    void x0(int i10, int i11, int i12, int i13);
}
