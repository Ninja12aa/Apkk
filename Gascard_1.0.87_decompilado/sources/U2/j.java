package U2;

import M2.o;
import M2.s;
import M2.u;
import M2.x;
import O2.N6;
import O3.n;
import O3.y;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import com.google.android.gms.maps.model.LatLng;
import e3.m;
import e4.C0925a;
import e4.C0926b;
import io.flutter.plugins.googlemaps.A;
import io.flutter.plugins.googlemaps.C1069d;
import io.flutter.plugins.googlemaps.C1073f;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1084k0;
import io.flutter.plugins.googlemaps.C1090q;
import io.flutter.plugins.googlemaps.C1096x;
import io.flutter.plugins.googlemaps.D;
import io.flutter.plugins.googlemaps.H0;
import io.flutter.plugins.googlemaps.L;
import io.flutter.plugins.googlemaps.TextureViewSurfaceTextureListenerC1079i;
import io.flutter.plugins.googlemaps.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import q2.C1567k;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends H2.c {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4430f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1081j f4431g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(io.sentry.internal.debugmeta.b bVar, C1081j c1081j, int i6) {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener", 4);
        this.f4430f = i6;
        switch (i6) {
            case 2:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener", 4);
                return;
            case 3:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnCircleClickListener", 4);
                return;
            case 4:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnPolygonClickListener", 4);
                return;
            case 5:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnPolylineClickListener", 4);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", 4);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnCameraMoveListener", 4);
                return;
            case 8:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                super("com.google.android.gms.maps.internal.IOnMapClickListener", 4);
                return;
            default:
                this.f4431g = c1081j;
                Objects.requireNonNull(bVar);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // H2.c
    public final boolean p(int i6, Parcel parcel, Parcel parcel2) {
        V2.g gVar;
        boolean z3;
        Object aVar;
        Object aVar2;
        Object aVar3;
        Object aVar4;
        switch (this.f4430f) {
            case 0:
                if (i6 == 1) {
                    LatLng latLng = (LatLng) o.a(parcel, LatLng.CREATOR);
                    o.b(parcel);
                    V0.a aVar5 = this.f4431g.f8172L;
                    C1084k0 o6 = N6.o(latLng);
                    F3.f fVar = new F3.f(11);
                    String str = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onLongPress" + ((String) aVar5.f4559M);
                    new y(aVar5.f4558L, str, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(o6)), new n(fVar, str, 8));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 1:
                if (i6 == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder == null) {
                        gVar = 0;
                    } else {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        if (queryLocalInterface instanceof V2.g) {
                            gVar = (V2.g) queryLocalInterface;
                        } else {
                            gVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate", 4);
                        }
                    }
                    o.b(parcel);
                    io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(gVar);
                    C1081j c1081j = this.f4431g;
                    c1081j.f8176Y = bVar;
                    C1090q c1090q = c1081j.f8195s0;
                    m mVar = c1081j.f8194r0;
                    C0926b c0926b = c1081j.f8193q0;
                    C1069d c1069d = c1081j.f8192p0;
                    H0 h0 = c1081j.f8191o0;
                    C1069d c1069d2 = c1081j.f8190n0;
                    C1096x c1096x = c1081j.f8188l0;
                    C1073f c1073f = c1081j.f8189m0;
                    boolean z4 = c1081j.f8181d0;
                    try {
                        V2.g gVar2 = (V2.g) bVar.f9933L;
                        Parcel o7 = gVar2.o();
                        o7.writeInt(z4 ? 1 : 0);
                        Parcel n6 = gVar2.n(o7, 20);
                        n6.readInt();
                        n6.recycle();
                        c1081j.f8176Y.Q(c1081j.f8182e0);
                        io.sentry.internal.debugmeta.b bVar2 = c1081j.f8176Y;
                        boolean z6 = c1081j.f8183f0;
                        bVar2.getClass();
                        try {
                            V2.g gVar3 = (V2.g) bVar2.f9933L;
                            Parcel o8 = gVar3.o();
                            o8.writeInt(z6 ? 1 : 0);
                            gVar3.r(o8, 41);
                            f fVar2 = c1081j.f8175X;
                            if (fVar2 != null) {
                                TextureView C6 = C1081j.C(fVar2);
                                if (C6 == null) {
                                    Log.i("GoogleMapController", "No TextureView found. Likely using the LEGACY renderer.");
                                } else {
                                    Log.i("GoogleMapController", "Installing custom TextureView driven invalidator.");
                                    C6.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC1079i(C6.getSurfaceTextureListener(), c1081j.f8175X));
                                }
                            }
                            A a6 = c1081j.f8185i0;
                            if (a6 != null) {
                                a6.e();
                                c1081j.f8185i0 = null;
                            }
                            c1081j.M(c1081j);
                            C0926b c0926b2 = new C0926b(bVar);
                            c1081j.t0 = c0926b2;
                            c1081j.f8196u0 = new C0925a(c0926b2);
                            c1081j.V();
                            C0925a c0925a = c1081j.f8196u0;
                            c1096x.f8300e = c0925a;
                            c1073f.f8114Q = c1081j.t0;
                            c1073f.f8115X = bVar;
                            c1069d2.f8103e = bVar;
                            h0.f8038d = bVar;
                            c1069d.f8103e = bVar;
                            c0926b.f7362L = bVar;
                            mVar.f7336L = bVar;
                            c1090q.f8245d = bVar;
                            if (c1081j.f8176Y == null) {
                                Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
                            } else {
                                c0925a.f7358e = c1081j;
                                c0925a.f7359f = c1081j;
                                c0925a.f7356c = c1081j;
                            }
                            c1081j.L(c1081j);
                            if (c1081j.f8176Y == null) {
                                Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
                            } else {
                                c1073f.f8117Z = c1081j;
                            }
                            List list = c1081j.f8198w0;
                            if (list != null) {
                                c1073f.a(list);
                            }
                            List list2 = c1081j.f8197v0;
                            if (list2 != null) {
                                c1096x.getClass();
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    c1096x.a((q0) it.next());
                                }
                            }
                            List list3 = c1081j.f8199x0;
                            if (list3 != null) {
                                c1069d2.b(list3);
                            }
                            List list4 = c1081j.f8200y0;
                            if (list4 != null) {
                                h0.a(list4);
                            }
                            List list5 = c1081j.f8201z0;
                            if (list5 != null) {
                                c1069d.a(list5);
                            }
                            List list6 = c1081j.f8165A0;
                            if (list6 != null) {
                                c0926b.b(list6);
                            }
                            List list7 = c1081j.f8166B0;
                            if (list7 != null) {
                                mVar.u(list7);
                            }
                            List list8 = c1081j.f8167C0;
                            if (list8 != null) {
                                c1090q.a(list8);
                            }
                            ArrayList arrayList = c1081j.f8170F0;
                            if (arrayList != null && arrayList.size() == 4) {
                                z3 = true;
                                c1081j.b(((Float) c1081j.f8170F0.get(0)).floatValue(), ((Float) c1081j.f8170F0.get(1)).floatValue(), ((Float) c1081j.f8170F0.get(2)).floatValue(), ((Float) c1081j.f8170F0.get(3)).floatValue());
                            } else {
                                z3 = true;
                            }
                            String str2 = c1081j.f8168D0;
                            if (str2 != null) {
                                c1081j.T(str2);
                                c1081j.f8168D0 = null;
                            }
                            parcel2.writeNoException();
                            return z3;
                        } catch (RemoteException e5) {
                            throw new RuntimeException(e5);
                        }
                    } catch (RemoteException e6) {
                        throw new RuntimeException(e6);
                    }
                }
                return false;
            case 2:
                if (i6 == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        aVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                        if (queryLocalInterface2 instanceof x) {
                            aVar = (x) queryLocalInterface2;
                        } else {
                            aVar = new H2.a(readStrongBinder2, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 4);
                        }
                    }
                    o.b(parcel);
                    v.g(aVar);
                    C1090q c1090q2 = this.f4431g.f8195s0;
                    try {
                        M2.v vVar = (M2.v) aVar;
                        Parcel n7 = vVar.n(vVar.o(), 2);
                        String readString = n7.readString();
                        n7.recycle();
                        String str3 = (String) c1090q2.f8243b.get(readString);
                        if (str3 != null) {
                            V0.a aVar6 = c1090q2.f8244c;
                            F3.f fVar3 = new F3.f(11);
                            String str4 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onGroundOverlayTap" + ((String) aVar6.f4559M);
                            new y(aVar6.f4558L, str4, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(str3)), new n(fVar3, str4, 6));
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                }
                return false;
            case 3:
                if (i6 == 1) {
                    IBinder readStrongBinder3 = parcel.readStrongBinder();
                    if (readStrongBinder3 == null) {
                        aVar2 = null;
                    } else {
                        IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                        if (queryLocalInterface3 instanceof u) {
                            aVar2 = (u) queryLocalInterface3;
                        } else {
                            aVar2 = new H2.a(readStrongBinder3, "com.google.android.gms.maps.model.internal.ICircleDelegate", 4);
                        }
                    }
                    o.b(parcel);
                    v.g(aVar2);
                    C1069d c1069d3 = this.f4431g.f8192p0;
                    try {
                        s sVar = (s) aVar2;
                        Parcel n8 = sVar.n(sVar.o(), 2);
                        String readString2 = n8.readString();
                        n8.recycle();
                        String str5 = (String) c1069d3.f8100b.get(readString2);
                        if (str5 != null) {
                            V0.a aVar7 = c1069d3.f8101c;
                            F3.f fVar4 = new F3.f(11);
                            String str6 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCircleTap" + ((String) aVar7.f4559M);
                            new y(aVar7.f4558L, str6, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(str5)), new n(fVar4, str6, 4));
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e8) {
                        throw new RuntimeException(e8);
                    }
                }
                return false;
            case 4:
                if (i6 == 1) {
                    IBinder readStrongBinder4 = parcel.readStrongBinder();
                    if (readStrongBinder4 == null) {
                        aVar3 = null;
                    } else {
                        IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                        if (queryLocalInterface4 instanceof M2.f) {
                            aVar3 = (M2.f) queryLocalInterface4;
                        } else {
                            aVar3 = new H2.a(readStrongBinder4, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 4);
                        }
                    }
                    o.b(parcel);
                    v.g(aVar3);
                    C1069d c1069d4 = this.f4431g.f8190n0;
                    try {
                        M2.d dVar = (M2.d) aVar3;
                        Parcel n9 = dVar.n(dVar.o(), 2);
                        String readString3 = n9.readString();
                        n9.recycle();
                        String str7 = (String) c1069d4.f8100b.get(readString3);
                        if (str7 != null) {
                            V0.a aVar8 = c1069d4.f8101c;
                            F3.f fVar5 = new F3.f(11);
                            String str8 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolygonTap" + ((String) aVar8.f4559M);
                            new y(aVar8.f4558L, str8, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(str7)), new n(fVar5, str8, 16));
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e9) {
                        throw new RuntimeException(e9);
                    }
                }
                return false;
            case 5:
                if (i6 == 1) {
                    IBinder readStrongBinder5 = parcel.readStrongBinder();
                    if (readStrongBinder5 == null) {
                        aVar4 = null;
                    } else {
                        IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                        if (queryLocalInterface5 instanceof M2.i) {
                            aVar4 = (M2.i) queryLocalInterface5;
                        } else {
                            aVar4 = new H2.a(readStrongBinder5, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 4);
                        }
                    }
                    o.b(parcel);
                    v.g(aVar4);
                    H0 h02 = this.f4431g.f8191o0;
                    try {
                        M2.g gVar4 = (M2.g) aVar4;
                        Parcel n10 = gVar4.n(gVar4.o(), 2);
                        String readString4 = n10.readString();
                        n10.recycle();
                        String str9 = (String) h02.f8036b.get(readString4);
                        if (str9 != null) {
                            V0.a aVar9 = h02.f8037c;
                            F3.f fVar6 = new F3.f(11);
                            String str10 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolylineTap" + ((String) aVar9.f4559M);
                            new y(aVar9.f4558L, str10, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(str9)), new n(fVar6, str10, 9));
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e10) {
                        throw new RuntimeException(e10);
                    }
                }
                return false;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i6 == 1) {
                    parcel.readInt();
                    o.b(parcel);
                    V0.a aVar10 = this.f4431g.f8172L;
                    F3.f fVar7 = new F3.f(11);
                    String str11 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMoveStarted" + ((String) aVar10.f4559M);
                    new y(aVar10.f4558L, str11, (Object) D.f8017d, (Object) null).H(null, new n(fVar7, str11, 12));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (i6 == 1) {
                    C1081j c1081j2 = this.f4431g;
                    if (c1081j2.f8177Z) {
                        V0.a aVar11 = c1081j2.f8172L;
                        L a7 = N6.a(c1081j2.f8176Y.G());
                        F3.f fVar8 = new F3.f(11);
                        String str12 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMove" + ((String) aVar11.f4559M);
                        new y(aVar11.f4558L, str12, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(a7)), new n(fVar8, str12, 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            default:
                if (i6 == 1) {
                    LatLng latLng2 = (LatLng) o.a(parcel, LatLng.CREATOR);
                    o.b(parcel);
                    V0.a aVar12 = this.f4431g.f8172L;
                    C1084k0 o9 = N6.o(latLng2);
                    F3.f fVar9 = new F3.f(11);
                    String str13 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onTap" + ((String) aVar12.f4559M);
                    new y(aVar12.f4558L, str13, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(o9)), new n(fVar9, str13, 13));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(C1567k c1567k, C1081j c1081j) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", 4);
        this.f4430f = 1;
        this.f4431g = c1081j;
    }
}
