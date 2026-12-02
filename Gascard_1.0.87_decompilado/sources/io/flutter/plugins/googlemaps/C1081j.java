package io.flutter.plugins.googlemaps;

import B.AbstractC0025m0;
import O2.N6;
import O2.O6;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0718p;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0722u;
import b4.C0737c;
import b4.InterfaceC0735a;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import e4.C0925a;
import e4.C0926b;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p4.C1546a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1081j implements DefaultLifecycleObserver, InterfaceC1086m, io.flutter.plugin.platform.j, U2.a, U2.b, U2.d, U2.e {

    /* renamed from: A0, reason: collision with root package name */
    public List f8165A0;

    /* renamed from: B0, reason: collision with root package name */
    public List f8166B0;

    /* renamed from: C0, reason: collision with root package name */
    public List f8167C0;

    /* renamed from: D0, reason: collision with root package name */
    public String f8168D0;

    /* renamed from: E0, reason: collision with root package name */
    public boolean f8169E0;

    /* renamed from: F0, reason: collision with root package name */
    public ArrayList f8170F0;

    /* renamed from: H, reason: collision with root package name */
    public final int f8171H;

    /* renamed from: L, reason: collision with root package name */
    public final V0.a f8172L;

    /* renamed from: M, reason: collision with root package name */
    public final InterfaceC1012f f8173M;

    /* renamed from: Q, reason: collision with root package name */
    public final GoogleMapOptions f8174Q;

    /* renamed from: X, reason: collision with root package name */
    public U2.f f8175X;

    /* renamed from: Y, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f8176Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8177Z = false;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f8178a0 = false;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f8179b0 = false;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f8180c0 = true;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f8181d0 = true;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f8182e0 = false;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f8183f0 = true;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f8184g0 = false;
    public final float h0;

    /* renamed from: i0, reason: collision with root package name */
    public A f8185i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Context f8186j0;

    /* renamed from: k0, reason: collision with root package name */
    public final A2.f f8187k0;

    /* renamed from: l0, reason: collision with root package name */
    public final C1096x f8188l0;

    /* renamed from: m0, reason: collision with root package name */
    public final C1073f f8189m0;

    /* renamed from: n0, reason: collision with root package name */
    public final C1069d f8190n0;

    /* renamed from: o0, reason: collision with root package name */
    public final H0 f8191o0;

    /* renamed from: p0, reason: collision with root package name */
    public final C1069d f8192p0;

    /* renamed from: q0, reason: collision with root package name */
    public final C0926b f8193q0;

    /* renamed from: r0, reason: collision with root package name */
    public final e3.m f8194r0;

    /* renamed from: s0, reason: collision with root package name */
    public final C1090q f8195s0;
    public C0926b t0;

    /* renamed from: u0, reason: collision with root package name */
    public C0925a f8196u0;

    /* renamed from: v0, reason: collision with root package name */
    public List f8197v0;

    /* renamed from: w0, reason: collision with root package name */
    public List f8198w0;

    /* renamed from: x0, reason: collision with root package name */
    public List f8199x0;

    /* renamed from: y0, reason: collision with root package name */
    public List f8200y0;

    /* renamed from: z0, reason: collision with root package name */
    public List f8201z0;

    public C1081j(int i6, Context context, InterfaceC1012f interfaceC1012f, A2.f fVar, GoogleMapOptions googleMapOptions) {
        this.f8171H = i6;
        this.f8186j0 = context;
        this.f8174Q = googleMapOptions;
        this.f8175X = new U2.f(context, googleMapOptions);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.h0 = f2;
        this.f8173M = interfaceC1012f;
        V0.a aVar = new V0.a(interfaceC1012f, Integer.toString(i6));
        this.f8172L = aVar;
        N(interfaceC1012f, Integer.toString(i6), this);
        O(interfaceC1012f, Integer.toString(i6), this);
        AssetManager assets = context.getAssets();
        this.f8187k0 = fVar;
        C1073f c1073f = new C1073f(aVar, context);
        this.f8189m0 = c1073f;
        this.f8188l0 = new C1096x(aVar, c1073f, assets, f2, new C1546a(10));
        this.f8190n0 = new C1069d(aVar, f2, 1);
        this.f8191o0 = new H0(aVar, assets, f2);
        this.f8192p0 = new C1069d(aVar, f2, 0);
        this.f8193q0 = new C0926b();
        this.f8194r0 = new e3.m(aVar);
        this.f8195s0 = new C1090q(aVar, assets, f2);
    }

    public static TextureView C(ViewGroup viewGroup) {
        TextureView C6;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (C6 = C((ViewGroup) childAt)) != null) {
                return C6;
            }
        }
        return null;
    }

    public static void N(InterfaceC1012f interfaceC1012f, String str, C1081j c1081j) {
        String concat;
        if (str.isEmpty()) {
            concat = "";
        } else {
            concat = ".".concat(str);
        }
        String C6 = AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.waitForMap", concat);
        D d6 = D.f8017d;
        Object obj = null;
        O3.y yVar = new O3.y((Object) interfaceC1012f, C6, (Object) d6, obj);
        if (c1081j != null) {
            yVar.J(new C1098z(c1081j, 0));
        } else {
            yVar.J(null);
        }
        O3.y yVar2 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMapConfiguration", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar2.J(new C1098z(c1081j, 2));
        } else {
            yVar2.J(null);
        }
        O3.y yVar3 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateCircles", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar3.J(new C1098z(c1081j, 6));
        } else {
            yVar3.J(null);
        }
        O3.y yVar4 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateHeatmaps", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar4.J(new C1098z(c1081j, 7));
        } else {
            yVar4.J(null);
        }
        O3.y yVar5 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateClusterManagers", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar5.J(new C1098z(c1081j, 8));
        } else {
            yVar5.J(null);
        }
        O3.y yVar6 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMarkers", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar6.J(new C1098z(c1081j, 9));
        } else {
            yVar6.J(null);
        }
        O3.y yVar7 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolygons", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar7.J(new C1098z(c1081j, 10));
        } else {
            yVar7.J(null);
        }
        O3.y yVar8 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolylines", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar8.J(new C1098z(c1081j, 12));
        } else {
            yVar8.J(null);
        }
        O3.y yVar9 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateTileOverlays", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar9.J(new C1098z(c1081j, 13));
        } else {
            yVar9.J(null);
        }
        O3.y yVar10 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateGroundOverlays", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar10.J(new C1098z(c1081j, 14));
        } else {
            yVar10.J(null);
        }
        O3.y yVar11 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getScreenCoordinate", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar11.J(new C1098z(c1081j, 11));
        } else {
            yVar11.J(null);
        }
        O3.y yVar12 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getLatLng", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar12.J(new C1098z(c1081j, 15));
        } else {
            yVar12.J(null);
        }
        O3.y yVar13 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getVisibleRegion", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar13.J(new C1098z(c1081j, 16));
        } else {
            yVar13.J(null);
        }
        O3.y yVar14 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.moveCamera", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar14.J(new C1098z(c1081j, 17));
        } else {
            yVar14.J(null);
        }
        O3.y yVar15 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.animateCamera", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar15.J(new C1098z(c1081j, 18));
        } else {
            yVar15.J(null);
        }
        O3.y yVar16 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getZoomLevel", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar16.J(new C1098z(c1081j, 19));
        } else {
            yVar16.J(null);
        }
        O3.y yVar17 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.showInfoWindow", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar17.J(new C1098z(c1081j, 20));
        } else {
            yVar17.J(null);
        }
        O3.y yVar18 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.hideInfoWindow", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar18.J(new C1098z(c1081j, 21));
        } else {
            yVar18.J(null);
        }
        O3.y yVar19 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isInfoWindowShown", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar19.J(new C1098z(c1081j, 22));
        } else {
            yVar19.J(null);
        }
        O3.y yVar20 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.setStyle", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar20.J(new C1098z(c1081j, 1));
        } else {
            yVar20.J(null);
        }
        O3.y yVar21 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.didLastStyleSucceed", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar21.J(new C1098z(c1081j, 3));
        } else {
            yVar21.J(null);
        }
        O3.y yVar22 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.clearTileCache", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar22.J(new C1098z(c1081j, 4));
        } else {
            yVar22.J(null);
        }
        O3.y yVar23 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.takeSnapshot", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar23.J(new C1098z(c1081j, 5));
        } else {
            yVar23.J(null);
        }
    }

    public static void O(InterfaceC1012f interfaceC1012f, String str, final C1081j c1081j) {
        String concat;
        if (str.isEmpty()) {
            concat = "";
        } else {
            concat = ".".concat(str);
        }
        String C6 = AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areBuildingsEnabled", concat);
        D d6 = D.f8017d;
        Object obj = null;
        O3.y yVar = new O3.y((Object) interfaceC1012f, C6, (Object) d6, obj);
        if (c1081j != null) {
            yVar.J(new C1098z(c1081j, 23));
        } else {
            yVar.J(null);
        }
        O3.y yVar2 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areRotateGesturesEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i6 = 6;
            yVar2.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i7 = i6;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i7) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i8 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i9 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i10 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i11 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        O3.y yVar3 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomControlsEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i7 = 7;
            yVar3.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i7;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i8 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i9 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i10 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i11 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
        O3.y yVar4 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areScrollGesturesEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i8 = 8;
            yVar4.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i8;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i9 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i10 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i11 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar4.J(null);
        }
        O3.y yVar5 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areTiltGesturesEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar5.J(new C1098z(c1081j, 24));
        } else {
            yVar5.J(null);
        }
        O3.y yVar6 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomGesturesEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar6.J(new C1098z(c1081j, 25));
        } else {
            yVar6.J(null);
        }
        O3.y yVar7 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isCompassEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar7.J(new C1098z(c1081j, 26));
        } else {
            yVar7.J(null);
        }
        O3.y yVar8 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isLiteModeEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar8.J(new C1098z(c1081j, 27));
        } else {
            yVar8.J(null);
        }
        O3.y yVar9 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMapToolbarEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar9.J(new C1098z(c1081j, 28));
        } else {
            yVar9.J(null);
        }
        O3.y yVar10 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMyLocationButtonEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            yVar10.J(new C1098z(c1081j, 29));
        } else {
            yVar10.J(null);
        }
        O3.y yVar11 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isTrafficEnabled", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i9 = 0;
            yVar11.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i9;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i92 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i10 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i11 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar11.J(null);
        }
        O3.y yVar12 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getTileOverlayInfo", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i10 = 1;
            yVar12.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i10;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i92 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i102 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i11 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar12.J(null);
        }
        O3.y yVar13 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getGroundOverlayInfo", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i11 = 2;
            yVar13.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i11;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i92 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i102 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i112 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar13.J(null);
        }
        O3.y yVar14 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getZoomRange", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i12 = 3;
            yVar14.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i12;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i92 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i102 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i112 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar14.J(null);
        }
        O3.y yVar15 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getClusters", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i13 = 4;
            yVar15.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i13;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i92 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i102 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i112 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar15.J(null);
        }
        O3.y yVar16 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getCameraPosition", concat), (Object) d6, obj);
        if (c1081j != null) {
            final int i14 = 5;
            yVar16.J(new InterfaceC1008b(c1081j) { // from class: io.flutter.plugins.googlemaps.C

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1081j f8016L;

                {
                    this.f8016L = c1081j;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    io.sentry.internal.debugmeta.b bVar;
                    A.j J6;
                    int i72 = i14;
                    boolean z3 = true;
                    C1081j c1081j2 = this.f8016L;
                    switch (i72) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar);
                            } catch (Throwable th) {
                                arrayList = O6.b(th);
                            }
                            try {
                                V2.g gVar = (V2.g) bVar.f9933L;
                                Parcel n6 = gVar.n(gVar.o(), 17);
                                int i82 = M2.o.f2110a;
                                if (n6.readInt() == 0) {
                                    z3 = false;
                                }
                                n6.recycle();
                                arrayList.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList);
                                return;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c1081j2.H((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = O6.b(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1081j2.E((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = O6.b(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1081j2.I());
                            } catch (Throwable th4) {
                                arrayList4 = O6.b(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c1081j2.D((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = O6.b(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar2 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar2);
                                arrayList6.add(0, N6.a(bVar2.G()));
                            } catch (Throwable th6) {
                                arrayList6 = O6.b(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar3 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar3);
                                A.j J7 = bVar3.J();
                                J7.getClass();
                                try {
                                    V2.c cVar = (V2.c) J7.f24L;
                                    Parcel n7 = cVar.n(cVar.o(), 15);
                                    int i92 = M2.o.f2110a;
                                    if (n7.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n7.recycle();
                                    arrayList7.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = O6.b(th7);
                            }
                            aVar.K(arrayList7);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar4 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar4);
                                J6 = bVar4.J();
                                J6.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = O6.b(th8);
                            }
                            try {
                                V2.c cVar2 = (V2.c) J6.f24L;
                                Parcel n8 = cVar2.n(cVar2.o(), 9);
                                int i102 = M2.o.f2110a;
                                if (n8.readInt() == 0) {
                                    z3 = false;
                                }
                                n8.recycle();
                                arrayList8.add(0, Boolean.valueOf(z3));
                                aVar.K(arrayList8);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                io.sentry.internal.debugmeta.b bVar5 = c1081j2.f8176Y;
                                Objects.requireNonNull(bVar5);
                                A.j J8 = bVar5.J();
                                J8.getClass();
                                try {
                                    V2.c cVar3 = (V2.c) J8.f24L;
                                    Parcel n9 = cVar3.n(cVar3.o(), 12);
                                    int i112 = M2.o.f2110a;
                                    if (n9.readInt() == 0) {
                                        z3 = false;
                                    }
                                    n9.recycle();
                                    arrayList9.add(0, Boolean.valueOf(z3));
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (Throwable th9) {
                                arrayList9 = O6.b(th9);
                            }
                            aVar.K(arrayList9);
                            return;
                    }
                }
            });
        } else {
            yVar16.J(null);
        }
    }

    public final void A(N n6, Long l4) {
        if (this.f8176Y != null) {
            F2.a aVar = (F2.a) N6.b(n6, this.h0).f3867L;
            if (l4 != null) {
                io.sentry.internal.debugmeta.b bVar = this.f8176Y;
                int intValue = l4.intValue();
                bVar.getClass();
                try {
                    V2.g gVar = (V2.g) bVar.f9933L;
                    Parcel o6 = gVar.o();
                    M2.o.d(o6, aVar);
                    o6.writeInt(intValue);
                    M2.o.d(o6, null);
                    gVar.r(o6, 7);
                    return;
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
            io.sentry.internal.debugmeta.b bVar2 = this.f8176Y;
            bVar2.getClass();
            try {
                V2.g gVar2 = (V2.g) bVar2.f9933L;
                Parcel o7 = gVar2.o();
                M2.o.d(o7, aVar);
                gVar2.r(o7, 5);
                return;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new C1097y("GoogleMap uninitialized", "animateCamera called prior to map initialization", null);
    }

    public final void B() {
        if (!this.f8184g0) {
            this.f8184g0 = true;
            int i6 = this.f8171H;
            String num = Integer.toString(i6);
            InterfaceC1012f interfaceC1012f = this.f8173M;
            N(interfaceC1012f, num, null);
            O(interfaceC1012f, Integer.toString(i6), null);
            M(null);
            if (this.f8176Y == null) {
                Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            } else {
                C0925a c0925a = this.f8196u0;
                c0925a.f7358e = null;
                c0925a.f7359f = null;
                c0925a.f7356c = null;
            }
            L(null);
            if (this.f8176Y == null) {
                Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            } else {
                this.f8189m0.f8117Z = null;
            }
            U2.f fVar = this.f8175X;
            if (fVar != null) {
                fVar.b();
                this.f8175X = null;
            }
            AbstractC0718p abstractC0718p = ((C1087n) this.f8187k0.f35L).f8210H;
            if (abstractC0718p != null) {
                abstractC0718p.b(this);
            }
        }
    }

    public final ArrayList D(String str) {
        C1073f c1073f = this.f8189m0;
        C0737c c0737c = (C0737c) c1073f.f8112L.get(str);
        if (c0737c != null) {
            c4.e eVar = c0737c.f6254Q;
            Set p6 = eVar.f6443b.p(c1073f.f8115X.G().f6958L);
            ArrayList arrayList = new ArrayList(p6.size());
            Iterator it = p6.iterator();
            while (it.hasNext()) {
                arrayList.add(N6.d(str, (InterfaceC0735a) it.next()));
            }
            return arrayList;
        }
        throw new C1097y("Invalid clusterManagerId", AbstractC0025m0.C("getClusters called with invalid clusterManagerId:", str), null);
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [io.flutter.plugins.googlemaps.J, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10, types: [io.flutter.plugins.googlemaps.f0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, io.flutter.plugins.googlemaps.E] */
    /* JADX WARN: Type inference failed for: r9v8, types: [io.flutter.plugins.googlemaps.d0, java.lang.Object] */
    public final C1074f0 E(String str) {
        W2.j jVar;
        boolean z3;
        boolean z4;
        boolean z6;
        C1084k0 o6;
        l0 l0Var;
        double d6;
        C1090q c1090q = this.f8195s0;
        C1088o c1088o = (C1088o) c1090q.f8242a.get(str);
        if (c1088o == null) {
            jVar = null;
        } else {
            jVar = c1088o.f8230H;
        }
        if (jVar == null) {
            return null;
        }
        C1088o c1088o2 = (C1088o) c1090q.f8242a.get(str);
        if (c1088o2 == null) {
            z3 = false;
        } else {
            z3 = c1088o2.f8232M;
        }
        Double valueOf = Double.valueOf(1.0d);
        m0 m0Var = m0.NONE;
        ?? obj = new Object();
        obj.f8044a = new byte[]{0};
        if (m0Var != null) {
            obj.f8045b = m0Var;
            obj.f8046c = valueOf;
            obj.f8047d = null;
            obj.f8048e = null;
            ?? obj2 = new Object();
            obj2.f8021a = obj;
            M2.x xVar = jVar.f4848a;
            try {
                M2.v vVar = (M2.v) xVar;
                Parcel n6 = vVar.n(vVar.o(), 7);
                float readFloat = n6.readFloat();
                n6.recycle();
                Double valueOf2 = Double.valueOf(readFloat);
                try {
                    M2.v vVar2 = (M2.v) xVar;
                    Parcel n7 = vVar2.n(vVar2.o(), 8);
                    float readFloat2 = n7.readFloat();
                    n7.recycle();
                    Double valueOf3 = Double.valueOf(readFloat2);
                    try {
                        M2.v vVar3 = (M2.v) xVar;
                        Parcel n8 = vVar3.n(vVar3.o(), 12);
                        float readFloat3 = n8.readFloat();
                        n8.recycle();
                        Double valueOf4 = Double.valueOf(readFloat3);
                        try {
                            M2.v vVar4 = (M2.v) xVar;
                            Parcel n9 = vVar4.n(vVar4.o(), 18);
                            float readFloat4 = n9.readFloat();
                            n9.recycle();
                            Double valueOf5 = Double.valueOf(readFloat4);
                            try {
                                M2.v vVar5 = (M2.v) xVar;
                                Parcel n10 = vVar5.n(vVar5.o(), 14);
                                float readFloat5 = n10.readFloat();
                                n10.recycle();
                                Long valueOf6 = Long.valueOf(readFloat5);
                                try {
                                    M2.v vVar6 = (M2.v) xVar;
                                    Parcel n11 = vVar6.n(vVar6.o(), 16);
                                    int i6 = M2.o.f2110a;
                                    if (n11.readInt() != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    n11.recycle();
                                    Boolean valueOf7 = Boolean.valueOf(z4);
                                    try {
                                        M2.v vVar7 = (M2.v) xVar;
                                        Parcel n12 = vVar7.n(vVar7.o(), 23);
                                        if (n12.readInt() != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        n12.recycle();
                                        Boolean valueOf8 = Boolean.valueOf(z6);
                                        if (z3) {
                                            l0Var = N6.m(jVar.a());
                                            o6 = null;
                                        } else {
                                            o6 = N6.o(jVar.c());
                                            l0Var = null;
                                        }
                                        LatLng c6 = jVar.c();
                                        LatLngBounds a6 = jVar.a();
                                        LatLng latLng = a6.f6964L;
                                        double d7 = latLng.f6961H;
                                        LatLng latLng2 = a6.f6963H;
                                        double d8 = latLng2.f6961H;
                                        double d9 = 1.0d - ((c6.f6961H - d8) / (d7 - d8));
                                        double d10 = latLng2.f6962L;
                                        double d11 = latLng.f6962L;
                                        if (d10 <= d11) {
                                            d6 = d11 - d10;
                                        } else {
                                            d6 = 360.0d - (d10 - d11);
                                        }
                                        double d12 = d6;
                                        double d13 = c6.f6962L;
                                        if (d13 < d10) {
                                            d13 += 360.0d;
                                        }
                                        Double valueOf9 = Double.valueOf((d13 - d10) / d12);
                                        Double valueOf10 = Double.valueOf(d9);
                                        ?? obj3 = new Object();
                                        obj3.f8104a = valueOf9;
                                        obj3.f8105b = valueOf10;
                                        ?? obj4 = new Object();
                                        if (str != null) {
                                            obj4.f8118a = str;
                                            obj4.f8119b = obj2;
                                            obj4.f8120c = o6;
                                            obj4.f8121d = l0Var;
                                            obj4.f8122e = valueOf2;
                                            obj4.f8123f = valueOf3;
                                            obj4.f8124g = obj3;
                                            obj4.f8125h = valueOf5;
                                            obj4.f8126i = valueOf4;
                                            obj4.j = valueOf6;
                                            obj4.f8127k = valueOf7;
                                            obj4.f8128l = valueOf8;
                                            return obj4;
                                        }
                                        throw new IllegalStateException("Nonnull field \"groundOverlayId\" is null.");
                                    } catch (RemoteException e5) {
                                        throw new RuntimeException(e5);
                                    }
                                } catch (RemoteException e6) {
                                    throw new RuntimeException(e6);
                                }
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                        } catch (RemoteException e8) {
                            throw new RuntimeException(e8);
                        }
                    } catch (RemoteException e9) {
                        throw new RuntimeException(e9);
                    }
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (RemoteException e11) {
                throw new RuntimeException(e11);
            }
        }
        throw new IllegalStateException("Nonnull field \"bitmapScaling\" is null.");
    }

    public final C1084k0 F(t0 t0Var) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        if (bVar != null) {
            A2.f I4 = bVar.I();
            Point point = new Point(t0Var.f8267a.intValue(), t0Var.f8268b.intValue());
            try {
                V2.b bVar2 = (V2.b) I4.f35L;
                F2.b bVar3 = new F2.b(point);
                Parcel o6 = bVar2.o();
                M2.o.d(o6, bVar3);
                Parcel n6 = bVar2.n(o6, 1);
                LatLng latLng = (LatLng) M2.o.a(n6, LatLng.CREATOR);
                n6.recycle();
                return N6.o(latLng);
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        throw new C1097y("GoogleMap uninitialized", "getLatLng called prior to map initialization", null);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [io.flutter.plugins.googlemaps.t0, java.lang.Object] */
    public final t0 G(C1084k0 c1084k0) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        if (bVar != null) {
            A2.f I4 = bVar.I();
            LatLng n6 = N6.n(c1084k0);
            try {
                V2.b bVar2 = (V2.b) I4.f35L;
                Parcel o6 = bVar2.o();
                M2.o.c(o6, n6);
                Parcel n7 = bVar2.n(o6, 2);
                F2.a r6 = F2.b.r(n7.readStrongBinder());
                n7.recycle();
                Point point = (Point) F2.b.s(r6);
                Long valueOf = Long.valueOf(point.x);
                Long valueOf2 = Long.valueOf(point.y);
                ?? obj = new Object();
                obj.f8267a = valueOf;
                obj.f8268b = valueOf2;
                return obj;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        throw new C1097y("GoogleMap uninitialized", "getScreenCoordinate called prior to map initialization", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.flutter.plugins.googlemaps.y0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y0 H(String str) {
        W2.z zVar;
        boolean z3;
        e3.m mVar = this.f8194r0;
        if (str == null) {
            mVar.getClass();
        } else {
            I0 i02 = (I0) ((HashMap) mVar.f7337M).get(str);
            if (i02 != null) {
                zVar = i02.f8043H;
                if (zVar != null) {
                    return null;
                }
                try {
                    M2.l lVar = zVar.f4922a;
                    M2.j jVar = (M2.j) lVar;
                    Parcel n6 = jVar.n(jVar.o(), 11);
                    int i6 = M2.o.f2110a;
                    boolean z4 = false;
                    if (n6.readInt() != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    n6.recycle();
                    Boolean valueOf = Boolean.valueOf(z3);
                    try {
                        M2.j jVar2 = (M2.j) lVar;
                        Parcel n7 = jVar2.n(jVar2.o(), 13);
                        float readFloat = n7.readFloat();
                        n7.recycle();
                        Double valueOf2 = Double.valueOf(readFloat);
                        try {
                            M2.j jVar3 = (M2.j) lVar;
                            Parcel n8 = jVar3.n(jVar3.o(), 5);
                            float readFloat2 = n8.readFloat();
                            n8.recycle();
                            Double valueOf3 = Double.valueOf(readFloat2);
                            try {
                                M2.j jVar4 = (M2.j) lVar;
                                Parcel n9 = jVar4.n(jVar4.o(), 7);
                                if (n9.readInt() != 0) {
                                    z4 = true;
                                }
                                n9.recycle();
                                Boolean valueOf4 = Boolean.valueOf(z4);
                                ?? obj = new Object();
                                obj.f8310a = valueOf4;
                                obj.f8311b = valueOf;
                                obj.f8312c = valueOf2;
                                obj.f8313d = valueOf3;
                                return obj;
                            } catch (RemoteException e5) {
                                throw new RuntimeException(e5);
                            }
                        } catch (RemoteException e6) {
                            throw new RuntimeException(e6);
                        }
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            }
        }
        zVar = null;
        if (zVar != null) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [io.flutter.plugins.googlemaps.B0, java.lang.Object] */
    public final B0 I() {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        Objects.requireNonNull(bVar);
        try {
            V2.g gVar = (V2.g) bVar.f9933L;
            Parcel n6 = gVar.n(gVar.o(), 3);
            float readFloat = n6.readFloat();
            n6.recycle();
            Double valueOf = Double.valueOf(readFloat);
            io.sentry.internal.debugmeta.b bVar2 = this.f8176Y;
            Objects.requireNonNull(bVar2);
            try {
                V2.g gVar2 = (V2.g) bVar2.f9933L;
                Parcel n7 = gVar2.n(gVar2.o(), 2);
                float readFloat2 = n7.readFloat();
                n7.recycle();
                Double valueOf2 = Double.valueOf(readFloat2);
                ?? obj = new Object();
                obj.f8013a = valueOf;
                obj.f8014b = valueOf2;
                return obj;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void J(String str) {
        C1094v c1094v = (C1094v) this.f8188l0.f8297b.get(str);
        if (c1094v != null) {
            W2.n nVar = (W2.n) c1094v.f8282a.get();
            if (nVar == null) {
                return;
            }
            try {
                M2.a aVar = (M2.a) nVar.f4866a;
                aVar.r(aVar.o(), 12);
                return;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        throw new C1097y("Invalid markerId", "hideInfoWindow called with invalid markerId", null);
    }

    public final void K(N n6) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        if (bVar != null) {
            Q3.c b6 = N6.b(n6, this.h0);
            bVar.getClass();
            try {
                V2.g gVar = (V2.g) bVar.f9933L;
                F2.a aVar = (F2.a) b6.f3867L;
                Parcel o6 = gVar.o();
                M2.o.d(o6, aVar);
                gVar.r(o6, 4);
                return;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        throw new C1097y("GoogleMap uninitialized", "moveCamera called prior to map initialization", null);
    }

    public final void L(C1081j c1081j) {
        if (this.f8176Y == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            return;
        }
        C1073f c1073f = this.f8189m0;
        c1073f.f8116Y = c1081j;
        Iterator it = c1073f.f8112L.entrySet().iterator();
        while (it.hasNext()) {
            C0737c c0737c = (C0737c) ((Map.Entry) it.next()).getValue();
            C1081j c1081j2 = c1073f.f8116Y;
            c0737c.f6261d0 = c1073f;
            d4.i iVar = c0737c.f6255X;
            iVar.f7184p = c1073f;
            c0737c.f6260c0 = c1081j2;
            iVar.f7185q = c1081j2;
        }
    }

    public final void M(C1081j c1081j) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        if (bVar == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            return;
        }
        V2.g gVar = (V2.g) bVar.f9933L;
        try {
            if (c1081j == null) {
                Parcel o6 = gVar.o();
                M2.o.d(o6, null);
                gVar.r(o6, 96);
            } else {
                U2.j jVar = new U2.j(bVar, c1081j, 6);
                Parcel o7 = gVar.o();
                M2.o.d(o7, jVar);
                gVar.r(o7, 96);
            }
            io.sentry.internal.debugmeta.b bVar2 = this.f8176Y;
            V2.g gVar2 = (V2.g) bVar2.f9933L;
            try {
                if (c1081j == null) {
                    Parcel o8 = gVar2.o();
                    M2.o.d(o8, null);
                    gVar2.r(o8, 97);
                } else {
                    U2.j jVar2 = new U2.j(bVar2, c1081j, 7);
                    Parcel o9 = gVar2.o();
                    M2.o.d(o9, jVar2);
                    gVar2.r(o9, 97);
                }
                io.sentry.internal.debugmeta.b bVar3 = this.f8176Y;
                V2.g gVar3 = (V2.g) bVar3.f9933L;
                try {
                    if (c1081j == null) {
                        Parcel o10 = gVar3.o();
                        M2.o.d(o10, null);
                        gVar3.r(o10, 99);
                    } else {
                        U2.i iVar = new U2.i(bVar3, c1081j);
                        Parcel o11 = gVar3.o();
                        M2.o.d(o11, iVar);
                        gVar3.r(o11, 99);
                    }
                    io.sentry.internal.debugmeta.b bVar4 = this.f8176Y;
                    V2.g gVar4 = (V2.g) bVar4.f9933L;
                    try {
                        if (c1081j == null) {
                            Parcel o12 = gVar4.o();
                            M2.o.d(o12, null);
                            gVar4.r(o12, 85);
                        } else {
                            U2.j jVar3 = new U2.j(bVar4, c1081j, 4);
                            Parcel o13 = gVar4.o();
                            M2.o.d(o13, jVar3);
                            gVar4.r(o13, 85);
                        }
                        io.sentry.internal.debugmeta.b bVar5 = this.f8176Y;
                        V2.g gVar5 = (V2.g) bVar5.f9933L;
                        try {
                            if (c1081j == null) {
                                Parcel o14 = gVar5.o();
                                M2.o.d(o14, null);
                                gVar5.r(o14, 87);
                            } else {
                                U2.j jVar4 = new U2.j(bVar5, c1081j, 5);
                                Parcel o15 = gVar5.o();
                                M2.o.d(o15, jVar4);
                                gVar5.r(o15, 87);
                            }
                            io.sentry.internal.debugmeta.b bVar6 = this.f8176Y;
                            V2.g gVar6 = (V2.g) bVar6.f9933L;
                            try {
                                if (c1081j == null) {
                                    Parcel o16 = gVar6.o();
                                    M2.o.d(o16, null);
                                    gVar6.r(o16, 89);
                                } else {
                                    U2.j jVar5 = new U2.j(bVar6, c1081j, 3);
                                    Parcel o17 = gVar6.o();
                                    M2.o.d(o17, jVar5);
                                    gVar6.r(o17, 89);
                                }
                                io.sentry.internal.debugmeta.b bVar7 = this.f8176Y;
                                V2.g gVar7 = (V2.g) bVar7.f9933L;
                                try {
                                    if (c1081j == null) {
                                        Parcel o18 = gVar7.o();
                                        M2.o.d(o18, null);
                                        gVar7.r(o18, 28);
                                    } else {
                                        U2.j jVar6 = new U2.j(bVar7, c1081j, 8);
                                        Parcel o19 = gVar7.o();
                                        M2.o.d(o19, jVar6);
                                        gVar7.r(o19, 28);
                                    }
                                    io.sentry.internal.debugmeta.b bVar8 = this.f8176Y;
                                    V2.g gVar8 = (V2.g) bVar8.f9933L;
                                    try {
                                        if (c1081j == null) {
                                            Parcel o20 = gVar8.o();
                                            M2.o.d(o20, null);
                                            gVar8.r(o20, 29);
                                        } else {
                                            U2.j jVar7 = new U2.j(bVar8, c1081j, 0);
                                            Parcel o21 = gVar8.o();
                                            M2.o.d(o21, jVar7);
                                            gVar8.r(o21, 29);
                                        }
                                        io.sentry.internal.debugmeta.b bVar9 = this.f8176Y;
                                        V2.g gVar9 = (V2.g) bVar9.f9933L;
                                        try {
                                            if (c1081j == null) {
                                                Parcel o22 = gVar9.o();
                                                M2.o.d(o22, null);
                                                gVar9.r(o22, 83);
                                            } else {
                                                U2.j jVar8 = new U2.j(bVar9, c1081j, 2);
                                                Parcel o23 = gVar9.o();
                                                M2.o.d(o23, jVar8);
                                                gVar9.r(o23, 83);
                                            }
                                        } catch (RemoteException e5) {
                                            throw new RuntimeException(e5);
                                        }
                                    } catch (RemoteException e6) {
                                        throw new RuntimeException(e6);
                                    }
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (RemoteException e8) {
                                throw new RuntimeException(e8);
                            }
                        } catch (RemoteException e9) {
                            throw new RuntimeException(e9);
                        }
                    } catch (RemoteException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (RemoteException e11) {
                    throw new RuntimeException(e11);
                }
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        } catch (RemoteException e13) {
            throw new RuntimeException(e13);
        }
    }

    public final void P(List list, List list2, List list3) {
        C1069d c1069d = this.f8192p0;
        c1069d.a(list);
        HashMap hashMap = c1069d.f8099a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Z z3 = (Z) it.next();
            C1065b c1065b = (C1065b) hashMap.get(z3.f8085i);
            if (c1065b != null) {
                N6.e(z3, c1065b);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            C1065b c1065b2 = (C1065b) hashMap.remove((String) it2.next());
            if (c1065b2 != null) {
                try {
                    M2.s sVar = (M2.s) c1065b2.f8094a.f4834a;
                    sVar.r(sVar.o(), 1);
                    c1069d.f8100b.remove(c1065b2.f8095b);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
    }

    public final void Q(List list, List list2) {
        C1073f c1073f = this.f8189m0;
        c1073f.a(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C0737c c0737c = (C0737c) c1073f.f8112L.remove((String) it.next());
            if (c0737c != null) {
                c0737c.f6261d0 = null;
                d4.i iVar = c0737c.f6255X;
                iVar.f7184p = null;
                c0737c.f6260c0 = null;
                iVar.f7185q = null;
                c4.e eVar = c0737c.f6254Q;
                ((ReentrantReadWriteLock) eVar.f602a).writeLock().lock();
                try {
                    eVar.o();
                    eVar.m();
                    c0737c.a();
                } catch (Throwable th) {
                    eVar.m();
                    throw th;
                }
            }
        }
    }

    public final void R(List list, List list2, List list3) {
        C1090q c1090q = this.f8195s0;
        c1090q.a(list);
        HashMap hashMap = c1090q.f8242a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C1074f0 c1074f0 = (C1074f0) it.next();
            C1088o c1088o = (C1088o) hashMap.get(c1074f0.f8118a);
            if (c1088o != null) {
                N6.f(c1074f0, c1088o, c1090q.f8246e, c1090q.f8247f, c1090q.f8248g);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C1088o c1088o2 = (C1088o) hashMap.get(str);
            if (c1088o2 != null) {
                try {
                    M2.v vVar = (M2.v) c1088o2.f8230H.f4848a;
                    vVar.r(vVar.o(), 1);
                    hashMap.remove(str);
                    c1090q.f8243b.remove(c1088o2.f8231L);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
    }

    public final void S(List list, List list2, List list3) {
        C0926b c0926b = this.f8193q0;
        c0926b.b(list);
        HashMap hashMap = c0926b.f7361H;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C1076g0 c1076g0 = (C1076g0) it.next();
            C1091s c1091s = (C1091s) hashMap.get(c1076g0.f8135a);
            if (c1091s != null) {
                N6.g(c1076g0, c1091s);
                W2.z zVar = c1091s.f8266L;
                zVar.getClass();
                try {
                    M2.j jVar = (M2.j) zVar.f4922a;
                    jVar.r(jVar.o(), 2);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C1091s c1091s2 = (C1091s) hashMap.remove(str);
            if (c1091s2 != null) {
                W2.z zVar2 = c1091s2.f8266L;
                zVar2.getClass();
                try {
                    M2.j jVar2 = (M2.j) zVar2.f4922a;
                    jVar2.r(jVar2.o(), 1);
                    hashMap.remove(str);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
    }

    public final boolean T(String str) {
        W2.m mVar;
        boolean z3;
        if (str != null && !str.isEmpty()) {
            mVar = new W2.m(str);
        } else {
            mVar = null;
        }
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        Objects.requireNonNull(bVar);
        try {
            V2.g gVar = (V2.g) bVar.f9933L;
            Parcel o6 = gVar.o();
            M2.o.c(o6, mVar);
            Parcel n6 = gVar.n(o6, 91);
            if (n6.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            n6.recycle();
            this.f8169E0 = z3;
            return z3;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final void U(List list, List list2, List list3) {
        C1096x c1096x = this.f8188l0;
        c1096x.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1096x.a((q0) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            q0 q0Var = (q0) it2.next();
            C1546a c1546a = c1096x.f8304i;
            float f2 = c1096x.f8303h;
            AssetManager assetManager = c1096x.f8302g;
            String str = q0Var.f8259l;
            C1093u c1093u = (C1093u) c1096x.f8296a.get(str);
            if (c1093u != null) {
                if (!Objects.equals(q0Var.f8260m, c1093u.f8270b)) {
                    c1096x.c(str);
                    c1096x.a(q0Var);
                } else {
                    N6.i(q0Var, c1093u, assetManager, f2, c1546a);
                    C1094v c1094v = (C1094v) c1096x.f8297b.get(str);
                    if (c1094v != null) {
                        N6.i(q0Var, c1094v, assetManager, f2, c1546a);
                    }
                }
            }
        }
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            c1096x.c((String) it3.next());
        }
    }

    public final void V() {
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        Context context = this.f8186j0;
        if (context.checkPermission("android.permission.ACCESS_FINE_LOCATION", myPid, myUid) != 0 && context.checkPermission("android.permission.ACCESS_COARSE_LOCATION", Process.myPid(), Process.myUid()) != 0) {
            Log.e("GoogleMapController", "Cannot enable MyLocation layer as location permissions are not granted");
            return;
        }
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        boolean z3 = this.f8178a0;
        bVar.getClass();
        try {
            V2.g gVar = (V2.g) bVar.f9933L;
            Parcel o6 = gVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            gVar.r(o6, 22);
            A.j J6 = this.f8176Y.J();
            boolean z4 = this.f8179b0;
            J6.getClass();
            try {
                V2.c cVar = (V2.c) J6.f24L;
                Parcel o7 = cVar.o();
                o7.writeInt(z4 ? 1 : 0);
                cVar.r(o7, 3);
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void W(List list, List list2, List list3) {
        C1069d c1069d = this.f8190n0;
        c1069d.b(list);
        HashMap hashMap = c1069d.f8099a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            D0 d02 = (D0) hashMap.get(u0Var.f8273a);
            if (d02 != null) {
                N6.j(u0Var, d02);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            D0 d03 = (D0) hashMap.remove((String) it2.next());
            if (d03 != null) {
                try {
                    M2.d dVar = (M2.d) d03.f8018a.f4886a;
                    dVar.r(dVar.o(), 1);
                    c1069d.f8100b.remove(d03.f8019b);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
    }

    public final void X(List list, List list2, List list3) {
        H0 h0 = this.f8191o0;
        h0.a(list);
        HashMap hashMap = h0.f8035a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            v0 v0Var = (v0) it.next();
            F0 f02 = (F0) hashMap.get(v0Var.f8285a);
            if (f02 != null) {
                N6.k(v0Var, f02, h0.f8040f, h0.f8039e);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            F0 f03 = (F0) hashMap.remove((String) it2.next());
            if (f03 != null) {
                try {
                    M2.g gVar = (M2.g) f03.f8024a.f4898a;
                    gVar.r(gVar.o(), 1);
                    h0.f8036b.remove(f03.f8025b);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
    }

    public final void Y(List list, List list2, List list3) {
        I0 i02;
        e3.m mVar = this.f8194r0;
        mVar.u(list);
        HashMap hashMap = (HashMap) mVar.f7337M;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            z0 z0Var = (z0) it.next();
            I0 i03 = (I0) hashMap.get(z0Var.f8316a);
            if (i03 != null) {
                N6.l(z0Var, i03);
            }
        }
        if (list3 != null) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str != null && (i02 = (I0) hashMap.get(str)) != null) {
                    W2.z zVar = i02.f8043H;
                    zVar.getClass();
                    try {
                        M2.j jVar = (M2.j) zVar.f4922a;
                        jVar.r(jVar.o(), 1);
                        hashMap.remove(str);
                    } catch (RemoteException e5) {
                        throw new RuntimeException(e5);
                    }
                }
            }
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void a(int i6) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        bVar.getClass();
        try {
            V2.g gVar = (V2.g) bVar.f9933L;
            Parcel o6 = gVar.o();
            o6.writeInt(i6);
            gVar.r(o6, 16);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void b(float f2, float f6, float f7, float f8) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        if (bVar != null) {
            float f9 = this.h0;
            int i6 = (int) (f6 * f9);
            int i7 = (int) (f2 * f9);
            int i8 = (int) (f8 * f9);
            int i9 = (int) (f7 * f9);
            try {
                V2.g gVar = (V2.g) bVar.f9933L;
                Parcel o6 = gVar.o();
                o6.writeInt(i6);
                o6.writeInt(i7);
                o6.writeInt(i8);
                o6.writeInt(i9);
                gVar.r(o6, 39);
                return;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        ArrayList arrayList = this.f8170F0;
        if (arrayList == null) {
            this.f8170F0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        this.f8170F0.add(Float.valueOf(f2));
        this.f8170F0.add(Float.valueOf(f6));
        this.f8170F0.add(Float.valueOf(f7));
        this.f8170F0.add(Float.valueOf(f8));
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void c(boolean z3) {
        this.f8183f0 = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void d(boolean z3) {
        this.f8181d0 = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void e(boolean z3) {
        if (this.f8179b0 != z3) {
            this.f8179b0 = z3;
            if (this.f8176Y != null) {
                V();
            }
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void f(boolean z3) {
        A.j J6 = this.f8176Y.J();
        J6.getClass();
        try {
            V2.c cVar = (V2.c) J6.f24L;
            Parcel o6 = cVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            cVar.r(o6, 2);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void g(boolean z3) {
        A.j J6 = this.f8176Y.J();
        J6.getClass();
        try {
            V2.c cVar = (V2.c) J6.f24L;
            Parcel o6 = cVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            cVar.r(o6, 18);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // U2.e
    public final void h(W2.n nVar) {
        String a6 = nVar.a();
        LatLng b6 = nVar.b();
        C1096x c1096x = this.f8188l0;
        String str = (String) c1096x.f8298c.get(a6);
        if (str == null) {
            return;
        }
        V0.a aVar = c1096x.f8299d;
        C1084k0 o6 = N6.o(b6);
        F3.f fVar = new F3.f(11);
        String str2 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDrag" + ((String) aVar.f4559M);
        new O3.y(aVar.f4558L, str2, (Object) D.f8017d, (Object) null).H(new ArrayList(Arrays.asList(str, o6)), new O3.n(fVar, str2, 15));
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void i(boolean z3) {
        this.f8177Z = z3;
    }

    @Override // U2.e
    public final void j(W2.n nVar) {
        String a6 = nVar.a();
        LatLng b6 = nVar.b();
        C1096x c1096x = this.f8188l0;
        String str = (String) c1096x.f8298c.get(a6);
        if (str == null) {
            return;
        }
        V0.a aVar = c1096x.f8299d;
        C1084k0 o6 = N6.o(b6);
        F3.f fVar = new F3.f(11);
        String str2 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragStart" + ((String) aVar.f4559M);
        new O3.y(aVar.f4558L, str2, (Object) D.f8017d, (Object) null).H(new ArrayList(Arrays.asList(str, o6)), new O3.n(fVar, str2, 11));
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void k(boolean z3) {
        A.j J6 = this.f8176Y.J();
        J6.getClass();
        try {
            V2.c cVar = (V2.c) J6.f24L;
            Parcel o6 = cVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            cVar.r(o6, 4);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void l(boolean z3) {
        this.f8174Q.f6948d0 = Boolean.valueOf(z3);
    }

    @Override // U2.b
    public final void m(W2.n nVar) {
        String a6 = nVar.a();
        C1096x c1096x = this.f8188l0;
        String str = (String) c1096x.f8298c.get(a6);
        if (str == null) {
            return;
        }
        V0.a aVar = c1096x.f8299d;
        F3.f fVar = new F3.f(11);
        String str2 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onInfoWindowTap" + ((String) aVar.f4559M);
        new O3.y(aVar.f4558L, str2, (Object) D.f8017d, (Object) null).H(new ArrayList(Collections.singletonList(str)), new O3.n(fVar, str2, 5));
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void n(LatLngBounds latLngBounds) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        bVar.getClass();
        try {
            V2.g gVar = (V2.g) bVar.f9933L;
            Parcel o6 = gVar.o();
            M2.o.c(o6, latLngBounds);
            gVar.r(o6, 95);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(InterfaceC0722u interfaceC0722u) {
        if (this.f8184g0) {
            return;
        }
        this.f8175X.a(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(InterfaceC0722u interfaceC0722u) {
        U2.f fVar;
        interfaceC0722u.a().b(this);
        if (this.f8184g0 || (fVar = this.f8175X) == null) {
            return;
        }
        fVar.b();
        this.f8175X = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(InterfaceC0722u interfaceC0722u) {
        if (this.f8184g0) {
            return;
        }
        L4.a aVar = this.f8175X.f4425H;
        aVar.getClass();
        aVar.s(null, new F2.e(aVar, 1));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC0722u interfaceC0722u) {
        if (this.f8184g0) {
            return;
        }
        L4.a aVar = this.f8175X.f4425H;
        aVar.getClass();
        aVar.s(null, new F2.e(aVar, 1));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC0722u interfaceC0722u) {
        if (this.f8184g0) {
            return;
        }
        L4.a aVar = this.f8175X.f4425H;
        aVar.getClass();
        aVar.s(null, new F2.e(aVar, 0));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC0722u interfaceC0722u) {
        if (this.f8184g0) {
            return;
        }
        L4.a aVar = this.f8175X.f4425H;
        C1567k c1567k = (C1567k) aVar.f1918b;
        if (c1567k != null) {
            try {
                V2.h hVar = (V2.h) c1567k.f12439M;
                hVar.r(hVar.o(), 13);
                return;
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        }
        aVar.r(4);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void p(boolean z3) {
        A.j J6 = this.f8176Y.J();
        J6.getClass();
        try {
            V2.c cVar = (V2.c) J6.f24L;
            Parcel o6 = cVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            cVar.r(o6, 6);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void q(boolean z3) {
        if (this.f8178a0 != z3) {
            this.f8178a0 = z3;
            if (this.f8176Y != null) {
                V();
            }
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void r(boolean z3) {
        A.j J6 = this.f8176Y.J();
        J6.getClass();
        try {
            V2.c cVar = (V2.c) J6.f24L;
            Parcel o6 = cVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            cVar.r(o6, 5);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void s(String str) {
        if (this.f8176Y == null) {
            this.f8168D0 = str;
        } else {
            T(str);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void t(boolean z3) {
        if (this.f8180c0 != z3) {
            this.f8180c0 = z3;
            io.sentry.internal.debugmeta.b bVar = this.f8176Y;
            if (bVar != null) {
                A.j J6 = bVar.J();
                J6.getClass();
                try {
                    V2.c cVar = (V2.c) J6.f24L;
                    Parcel o6 = cVar.o();
                    int i6 = M2.o.f2110a;
                    o6.writeInt(z3 ? 1 : 0);
                    cVar.r(o6, 1);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void u(Float f2, Float f6) {
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        bVar.getClass();
        try {
            V2.g gVar = (V2.g) bVar.f9933L;
            gVar.r(gVar.o(), 94);
            if (f2 != null) {
                io.sentry.internal.debugmeta.b bVar2 = this.f8176Y;
                float floatValue = f2.floatValue();
                bVar2.getClass();
                try {
                    V2.g gVar2 = (V2.g) bVar2.f9933L;
                    Parcel o6 = gVar2.o();
                    o6.writeFloat(floatValue);
                    gVar2.r(o6, 92);
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
            if (f6 != null) {
                io.sentry.internal.debugmeta.b bVar3 = this.f8176Y;
                float floatValue2 = f6.floatValue();
                bVar3.getClass();
                try {
                    V2.g gVar3 = (V2.g) bVar3.f9933L;
                    Parcel o7 = gVar3.o();
                    o7.writeFloat(floatValue2);
                    gVar3.r(o7, 93);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void v(boolean z3) {
        this.f8182e0 = z3;
        io.sentry.internal.debugmeta.b bVar = this.f8176Y;
        if (bVar == null) {
            return;
        }
        bVar.Q(z3);
    }

    @Override // U2.e
    public final void w(W2.n nVar) {
        String a6 = nVar.a();
        LatLng b6 = nVar.b();
        C1096x c1096x = this.f8188l0;
        String str = (String) c1096x.f8298c.get(a6);
        if (str == null) {
            return;
        }
        V0.a aVar = c1096x.f8299d;
        C1084k0 o6 = N6.o(b6);
        F3.f fVar = new F3.f(11);
        String str2 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragEnd" + ((String) aVar.f4559M);
        new O3.y(aVar.f4558L, str2, (Object) D.f8017d, (Object) null).H(new ArrayList(Arrays.asList(str, o6)), new O3.n(fVar, str2, 2));
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1086m
    public final void x(boolean z3) {
        A.j J6 = this.f8176Y.J();
        J6.getClass();
        try {
            V2.c cVar = (V2.c) J6.f24L;
            Parcel o6 = cVar.o();
            int i6 = M2.o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            cVar.r(o6, 7);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // U2.d
    public final boolean y(W2.n nVar) {
        String a6 = nVar.a();
        C1096x c1096x = this.f8188l0;
        String str = (String) c1096x.f8298c.get(a6);
        if (str == null) {
            return false;
        }
        return c1096x.b(str);
    }

    @Override // U2.a
    public final void z() {
        this.f8189m0.z();
        F3.f fVar = new F3.f(11);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraIdle");
        sb.append((String) this.f8172L.f4559M);
        String sb2 = sb.toString();
        new O3.y(r2.f4558L, sb2, (Object) D.f8017d, (Object) null).H(null, new O3.n(fVar, sb2, 3));
    }
}
