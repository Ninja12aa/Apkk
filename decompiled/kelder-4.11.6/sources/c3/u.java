package c3;

import B.B0;
import V2.A;
import V2.x;
import V2.y;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;
import e3.C1311f;
import java.util.Objects;

/* loaded from: classes.dex */
public final class u extends R2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6546d = 2;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6547e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(B0 b02, s sVar) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", 3);
        this.f6547e = sVar;
        Objects.requireNonNull(b02);
    }

    @Override // R2.b
    public final boolean K(int i5, Parcel parcel, Parcel parcel2) {
        d3.g gVar;
        A yVar;
        x vVar;
        V2.i gVar2;
        V2.l jVar;
        switch (this.f6546d) {
            case 0:
                if (i5 == 1) {
                    V2.f M5 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    boolean onMarkerClick = ((k) this.f6547e).onMarkerClick(new e3.o(M5));
                    parcel2.writeNoException();
                    parcel2.writeInt(onMarkerClick ? 1 : 0);
                    break;
                }
                break;
            case 1:
                if (i5 == 1) {
                    LatLng latLng = (LatLng) V2.r.a(parcel, LatLng.CREATOR);
                    V2.r.b(parcel);
                    ((j) this.f6547e).onMapLongClick(latLng);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 2:
                if (i5 == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder == null) {
                        gVar = null;
                    } else {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        gVar = queryLocalInterface instanceof d3.g ? (d3.g) queryLocalInterface : new d3.g(readStrongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate", 3);
                    }
                    V2.r.b(parcel);
                    ((s) this.f6547e).onMapReady(new o(gVar));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                l lVar = (l) this.f6547e;
                if (i5 == 1) {
                    V2.f M6 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    lVar.onMarkerDragStart(new e3.o(M6));
                } else if (i5 == 2) {
                    V2.f M7 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    lVar.onMarkerDrag(new e3.o(M7));
                } else if (i5 == 3) {
                    V2.f M8 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    lVar.onMarkerDragEnd(new e3.o(M8));
                }
                parcel2.writeNoException();
                break;
            case 4:
                if (i5 == 1) {
                    V2.f M9 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    ((g) this.f6547e).onInfoWindowClick(new e3.o(M9));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i5 == 1) {
                    V2.f M10 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    ((h) this.f6547e).a(new e3.o(M10));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                A3.c cVar = (A3.c) this.f6547e;
                if (i5 == 1) {
                    V2.f M11 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    O2.b bVar = new O2.b(null);
                    parcel2.writeNoException();
                    V2.r.d(parcel2, bVar);
                    break;
                } else if (i5 == 2) {
                    V2.f M12 = V2.e.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    O2.b bVar2 = new O2.b(null);
                    parcel2.writeNoException();
                    V2.r.d(parcel2, bVar2);
                    break;
                }
                break;
            case 7:
                if (i5 == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        yVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                        yVar = queryLocalInterface2 instanceof A ? (A) queryLocalInterface2 : new y(readStrongBinder2, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 3);
                    }
                    V2.r.b(parcel);
                    ((InterfaceC0746f) this.f6547e).onGroundOverlayClick(new e3.k(yVar));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 8:
                if (i5 == 1) {
                    IBinder readStrongBinder3 = parcel.readStrongBinder();
                    if (readStrongBinder3 == null) {
                        vVar = null;
                    } else {
                        IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                        vVar = queryLocalInterface3 instanceof x ? (x) queryLocalInterface3 : new V2.v(readStrongBinder3, "com.google.android.gms.maps.model.internal.ICircleDelegate", 3);
                    }
                    V2.r.b(parcel);
                    ((InterfaceC0745e) this.f6547e).onCircleClick(new C1311f(vVar));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 9:
                if (i5 == 1) {
                    IBinder readStrongBinder4 = parcel.readStrongBinder();
                    if (readStrongBinder4 == null) {
                        gVar2 = null;
                    } else {
                        IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                        gVar2 = queryLocalInterface4 instanceof V2.i ? (V2.i) queryLocalInterface4 : new V2.g(readStrongBinder4, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 3);
                    }
                    V2.r.b(parcel);
                    ((m) this.f6547e).onPolygonClick(new e3.t(gVar2));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 10:
                if (i5 == 1) {
                    IBinder readStrongBinder5 = parcel.readStrongBinder();
                    if (readStrongBinder5 == null) {
                        jVar = null;
                    } else {
                        IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                        jVar = queryLocalInterface5 instanceof V2.l ? (V2.l) queryLocalInterface5 : new V2.j(readStrongBinder5, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 3);
                    }
                    V2.r.b(parcel);
                    ((n) this.f6547e).onPolylineClick(new e3.v(jVar));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 11:
                io.flutter.plugins.googlemaps.c cVar2 = (io.flutter.plugins.googlemaps.c) this.f6547e;
                if (i5 == 1) {
                    Bitmap bitmap = (Bitmap) V2.r.a(parcel, Bitmap.CREATOR);
                    V2.r.b(parcel);
                    cVar2.a(bitmap);
                } else if (i5 == 2) {
                    O2.a M13 = O2.b.M(parcel.readStrongBinder());
                    V2.r.b(parcel);
                    cVar2.a((Bitmap) O2.b.N(M13));
                }
                parcel2.writeNoException();
                break;
            case 12:
                if (i5 == 1) {
                    int readInt = parcel.readInt();
                    V2.r.b(parcel);
                    ((InterfaceC0744d) this.f6547e).onCameraMoveStarted(readInt);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 13:
                if (i5 == 1) {
                    ((InterfaceC0743c) this.f6547e).onCameraMove();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 14:
                if (i5 == 1) {
                    ((InterfaceC0742b) this.f6547e).onCameraIdle();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i5 == 1) {
                    LatLng latLng2 = (LatLng) V2.r.a(parcel, LatLng.CREATOR);
                    V2.r.b(parcel);
                    ((i) this.f6547e).onMapClick(latLng2);
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, A3.c cVar) {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter", 3);
        this.f6547e = cVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, InterfaceC0742b interfaceC0742b) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", 3);
        this.f6547e = interfaceC0742b;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, InterfaceC0743c interfaceC0743c) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", 3);
        this.f6547e = interfaceC0743c;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, InterfaceC0744d interfaceC0744d) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", 3);
        this.f6547e = interfaceC0744d;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, InterfaceC0745e interfaceC0745e) {
        super("com.google.android.gms.maps.internal.IOnCircleClickListener", 3);
        this.f6547e = interfaceC0745e;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, InterfaceC0746f interfaceC0746f) {
        super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener", 3);
        this.f6547e = interfaceC0746f;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, g gVar) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowClickListener", 3);
        this.f6547e = gVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, h hVar) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowLongClickListener", 3);
        this.f6547e = hVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, i iVar) {
        super("com.google.android.gms.maps.internal.IOnMapClickListener", 3);
        this.f6547e = iVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, j jVar) {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener", 3);
        this.f6547e = jVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, k kVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", 3);
        this.f6547e = kVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, l lVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener", 3);
        this.f6547e = lVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, m mVar) {
        super("com.google.android.gms.maps.internal.IOnPolygonClickListener", 3);
        this.f6547e = mVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, n nVar) {
        super("com.google.android.gms.maps.internal.IOnPolylineClickListener", 3);
        this.f6547e = nVar;
        Objects.requireNonNull(oVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, io.flutter.plugins.googlemaps.c cVar) {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback", 3);
        this.f6547e = cVar;
        Objects.requireNonNull(oVar);
    }
}
