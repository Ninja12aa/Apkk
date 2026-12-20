package O5;

import P5.InterfaceC1007b;
import Q5.C1013a;
import Q5.C1014b;
import Q5.C1019g;
import Q5.C1025m;
import Q5.C1027o;
import Q5.C1029q;
import Q5.C1032u;
import Q5.C1034w;
import Q5.C1037z;
import Q5.F;
import Q5.G;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
import p275r5.C3247p;

/* JADX INFO: renamed from: O5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C0977c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1007b f5484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1027o f5485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O5.i f5486c;

    /* JADX INFO: renamed from: O5.c$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface a {
    }

    /* JADX INFO: renamed from: O5.c$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface b {
    }

    /* JADX INFO: renamed from: O5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface InterfaceC0073c {
        void onCameraIdle();
    }

    /* JADX INFO: renamed from: O5.c$d */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface d {
        void onCameraMove();
    }

    /* JADX INFO: renamed from: O5.c$e */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface e {
        void onCameraMoveStarted(int i10);
    }

    /* JADX INFO: renamed from: O5.c$f */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface f {
        void onCircleClick(@NonNull C1019g c1019g);
    }

    /* JADX INFO: renamed from: O5.c$g */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface g {
        void onGroundOverlayClick(@NonNull C1025m c1025m);
    }

    /* JADX INFO: renamed from: O5.c$h */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface h {
        void onInfoWindowClick(@NonNull C1029q c1029q);
    }

    /* JADX INFO: renamed from: O5.c$i */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface i {
        void a(@NonNull C1029q c1029q);
    }

    /* JADX INFO: renamed from: O5.c$j */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface j {
        void onMapClick(@NonNull LatLng latLng);
    }

    /* JADX INFO: renamed from: O5.c$k */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface k {
        void onMapLongClick(@NonNull LatLng latLng);
    }

    /* JADX INFO: renamed from: O5.c$l */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface l {
        boolean onMarkerClick(@NonNull C1029q c1029q);
    }

    /* JADX INFO: renamed from: O5.c$m */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface m {
        void onMarkerDrag(@NonNull C1029q c1029q);

        void onMarkerDragEnd(@NonNull C1029q c1029q);

        void onMarkerDragStart(@NonNull C1029q c1029q);
    }

    /* JADX INFO: renamed from: O5.c$n */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface n {
        void onPolygonClick(@NonNull C1032u c1032u);
    }

    /* JADX INFO: renamed from: O5.c$o */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface o {
        void onPolylineClick(@NonNull C1034w c1034w);
    }

    /* JADX INFO: renamed from: O5.c$p */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public interface p {
    }

    public C0977c(@NonNull InterfaceC1007b interfaceC1007b) {
        new HashMap();
        new HashMap();
        C3247p.h(interfaceC1007b);
        this.f5484a = interfaceC1007b;
    }

    public final C1029q a(@NonNull Q5.r rVar) {
        if (rVar instanceof C1014b) {
            rVar.f6278q = 1;
        }
        try {
            C3247p.i(rVar, "MarkerOptions must not be null.");
            I5.g gVarC2 = this.f5484a.C2(rVar);
            if (gVarC2 != null) {
                return rVar.f6278q == 1 ? new C1013a(gVarC2) : new C1029q(gVarC2);
            }
            return null;
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final F b(@NonNull G g10) {
        try {
            C3247p.i(g10, "TileOverlayOptions must not be null.");
            I5.p pVarM0 = this.f5484a.m0(g10);
            if (pVarM0 != null) {
                return new F(pVarM0);
            }
            return null;
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @NonNull
    public final CameraPosition c() {
        try {
            return this.f5484a.getCameraPosition();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @NonNull
    public final O5.g d() {
        try {
            return new O5.g(this.f5484a.u());
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @NonNull
    public final O5.i e() {
        try {
            if (this.f5486c == null) {
                this.f5486c = new O5.i(this.f5484a.s2());
            }
            return this.f5486c;
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
