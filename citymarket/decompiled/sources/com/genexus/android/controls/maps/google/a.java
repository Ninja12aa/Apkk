package com.genexus.android.controls.maps.google;

import aa.x;
import android.graphics.Bitmap;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Dot;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.firebase.analytics.FirebaseAnalytics;
import i4.a0;
import i4.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import u3.q;
import z5.d;

/* loaded from: classes.dex */
public class a extends z5.d {

    /* renamed from: n, reason: collision with root package name */
    private final GoogleMap f6475n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(GoogleMap googleMap, MapView mapView, h4.b bVar) {
        super(mapView, bVar);
        aa.k.f(googleMap, "googleMap");
        aa.k.f(mapView, "mapView");
        aa.k.f(bVar, "definition");
        this.f6475n = googleMap;
    }

    private final List n0(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i11 + 1;
            float f10 = iArr[i10] * 5;
            arrayList.add(i11 % 2 == 0 ? f10 == 5.0f ? new Dot() : new Dash(f10) : new Gap(f10));
            i10++;
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u0(a0 a0Var, a aVar, Marker marker) {
        aa.k.f(a0Var, "$clickListener");
        aa.k.f(aVar, "this$0");
        aa.k.f(marker, "marker");
        return a0Var.a(aVar.I(aVar.v(marker)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(a0 a0Var, a aVar, Polyline polyline) {
        aa.k.f(a0Var, "$clickListener");
        aa.k.f(aVar, "this$0");
        aa.k.f(polyline, "line");
        a0Var.a(aVar.I(aVar.v(polyline)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(a0 a0Var, a aVar, Polygon polygon) {
        aa.k.f(a0Var, "$clickListener");
        aa.k.f(aVar, "this$0");
        aa.k.f(polygon, "polygon");
        a0Var.a(aVar.I(aVar.v(polygon)));
    }

    @Override // i4.f
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public void i(GoogleMap.OnMarkerDragListener onMarkerDragListener) {
        aa.k.f(onMarkerDragListener, "dragListener");
        this.f6475n.setOnMarkerDragListener(onMarkerDragListener);
    }

    @Override // z5.d
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public void a0(Polyline polyline, List list) {
        aa.k.f(polyline, "line");
        aa.k.f(list, "points");
        polyline.setPoints(i.e(list));
    }

    @Override // z5.d
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void b0(Marker marker, double d10, double d11, Float f10, Boolean bool, w.a aVar, n9.m mVar) {
        aa.k.f(marker, "marker");
        marker.setPosition(new LatLng(d10, d11));
        if (f10 != null) {
            marker.setRotation(f10.floatValue());
        }
        if (bool != null) {
            bool.booleanValue();
            marker.setFlat(bool.booleanValue());
        }
        if (aVar != null) {
            marker.setIcon(s0(aVar));
        }
        if (mVar != null) {
            marker.setAnchor(((Number) mVar.c()).floatValue(), ((Number) mVar.d()).floatValue());
        }
    }

    @Override // z5.d
    public z5.k D() {
        return new t2.a(H());
    }

    @Override // z5.d
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public void c0(Marker marker, i4.m mVar) {
        aa.k.f(marker, "marker");
        aa.k.f(mVar, FirebaseAnalytics.Param.LOCATION);
        marker.setPosition(new LatLng(mVar.b(), mVar.a()));
    }

    @Override // z5.d
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public void d0(Polygon polygon, List list) {
        aa.k.f(polygon, "polygon");
        aa.k.f(list, "points");
        polygon.setPoints(i.e(list));
    }

    @Override // z5.d
    public void Q(final a0 a0Var) {
        aa.k.f(a0Var, "clickListener");
        this.f6475n.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() { // from class: t2.c
            @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
            public final boolean onMarkerClick(Marker marker) {
                boolean u02;
                u02 = com.genexus.android.controls.maps.google.a.u0(a0.this, this, marker);
                return u02;
            }
        });
        this.f6475n.setOnPolylineClickListener(new GoogleMap.OnPolylineClickListener() { // from class: t2.d
            @Override // com.google.android.gms.maps.GoogleMap.OnPolylineClickListener
            public final void onPolylineClick(Polyline polyline) {
                com.genexus.android.controls.maps.google.a.v0(a0.this, this, polyline);
            }
        });
        this.f6475n.setOnPolygonClickListener(new GoogleMap.OnPolygonClickListener() { // from class: t2.e
            @Override // com.google.android.gms.maps.GoogleMap.OnPolygonClickListener
            public final void onPolygonClick(Polygon polygon) {
                com.genexus.android.controls.maps.google.a.w0(a0.this, this, polygon);
            }
        });
    }

    @Override // z5.d
    public void W(j4.e eVar, boolean z10) {
        aa.k.f(eVar, "line");
        Object obj = eVar.f29519e;
        aa.k.d(obj, "null cannot be cast to non-null type com.google.android.gms.maps.model.Polyline");
        ((Polyline) obj).setVisible(z10);
    }

    @Override // z5.d
    public void X(j4.c cVar, boolean z10) {
        aa.k.f(cVar, "point");
        Object obj = cVar.f29519e;
        aa.k.d(obj, "null cannot be cast to non-null type com.google.android.gms.maps.model.Marker");
        ((Marker) obj).setVisible(z10);
    }

    @Override // z5.d
    public void Y(j4.d dVar, boolean z10) {
        aa.k.f(dVar, "polygon");
        Object obj = dVar.f29519e;
        aa.k.d(obj, "null cannot be cast to non-null type com.google.android.gms.maps.model.Polygon");
        ((Polygon) obj).setVisible(z10);
    }

    @Override // z5.d
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public Polyline x(String str, List list, Float f10, Integer num, int[] iArr, boolean z10) {
        aa.k.f(str, "id");
        aa.k.f(list, "points");
        Polyline addPolyline = this.f6475n.addPolyline(l0(str, list, f10, num, iArr, z10));
        aa.k.e(addPolyline, "googleMap.addPolyline(options)");
        if (!O(addPolyline)) {
            addPolyline.setTag(str);
        }
        return addPolyline;
    }

    @Override // z5.d
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public Marker y(String str, double d10, double d11) {
        aa.k.f(str, "id");
        return z(str, new i(d10, d11), false, null);
    }

    @Override // z5.d
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public Marker z(String str, i4.m mVar, boolean z10, w.a aVar) {
        aa.k.f(str, "id");
        aa.k.f(mVar, "mapLocation");
        Marker addMarker = this.f6475n.addMarker(m0(str, mVar, z10, aVar));
        if (!O(addMarker) && addMarker != null) {
            addMarker.setTag(str);
        }
        aa.k.c(addMarker);
        return addMarker;
    }

    @Override // z5.d
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public Polygon B(String str, List list, List list2, Integer num, Integer num2, Float f10, int[] iArr, boolean z10) {
        aa.k.f(str, "id");
        aa.k.f(list, "outter");
        Polygon addPolygon = this.f6475n.addPolygon(o0(str, list, list2, f10, num, num2, iArr, z10));
        aa.k.e(addPolygon, "googleMap.addPolygon(options)");
        if (!O(addPolygon)) {
            addPolygon.setTag(str);
        }
        return addPolygon;
    }

    public PolylineOptions l0(String str, List list, Float f10, Integer num, int[] iArr, boolean z10) {
        aa.k.f(str, "id");
        aa.k.f(list, "locationList");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i4.m mVar = (i4.m) it.next();
            arrayList.add(new LatLng(mVar.b(), mVar.a()));
        }
        PolylineOptions geodesic = new PolylineOptions().addAll(arrayList).geodesic(z10);
        aa.k.e(geodesic, "PolylineOptions().addAll…tLngs).geodesic(geodesic)");
        if (num == null && f10 == null && iArr == null && F() != null) {
            b.b(F(), geodesic);
        } else {
            if (num != null) {
                geodesic.color(num.intValue());
            }
            if (f10 != null) {
                geodesic.width(f10.floatValue());
            }
            if (iArr != null) {
                geodesic.pattern(n0(iArr));
            }
        }
        return geodesic;
    }

    public MarkerOptions m0(String str, i4.m mVar, boolean z10, w.a aVar) {
        aa.k.f(str, "id");
        aa.k.f(mVar, "mapLocation");
        MarkerOptions position = new MarkerOptions().draggable(z10).position(new LatLng(mVar.b(), mVar.a()));
        aa.k.e(position, "MarkerOptions()\n        …, mapLocation.longitude))");
        if (aVar != null) {
            position.icon(s0(aVar));
        }
        return position;
    }

    public PolygonOptions o0(String str, List list, List list2, Float f10, Integer num, Integer num2, int[] iArr, boolean z10) {
        aa.k.f(str, "id");
        aa.k.f(list, "outter");
        List f11 = list2 != null ? i.f(list2) : null;
        if (f11 == null) {
            f11 = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i4.m mVar = (i4.m) it.next();
            arrayList.add(new LatLng(mVar.b(), mVar.a()));
        }
        int i10 = 0;
        f11.add(0, arrayList);
        PolygonOptions polygonOptions = new PolygonOptions();
        Iterator it2 = f11.iterator();
        while (it2.hasNext()) {
            int i11 = i10 + 1;
            it2.next();
            if (i10 == 0) {
                polygonOptions.addAll((Iterable) f11.get(i10));
            } else {
                polygonOptions.addHole((Iterable) f11.get(i10));
            }
            i10 = i11;
        }
        polygonOptions.geodesic(z10);
        if (num == null && num2 == null && f10 == null && iArr == null && G() != null) {
            b.a(G(), polygonOptions);
        } else {
            if (num2 != null) {
                polygonOptions.fillColor(num2.intValue());
            }
            if (num != null) {
                polygonOptions.strokeColor(num.intValue());
            }
            if (f10 != null) {
                polygonOptions.strokeWidth(f10.floatValue());
            }
            if (iArr != null) {
                polygonOptions.strokePattern(n0(iArr));
            }
        }
        return polygonOptions;
    }

    @Override // i4.f
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public String h(Marker marker) {
        aa.k.f(marker, "marker");
        return (String) marker.getTag();
    }

    @Override // i4.f
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public double d(Marker marker) {
        aa.k.f(marker, "marker");
        return marker.getRotation();
    }

    protected final GoogleMap r0() {
        return this.f6475n;
    }

    public BitmapDescriptor s0(w.a aVar) {
        if (aVar != null) {
            Integer num = aVar.f29278a;
            if (num != null && (num == null || num.intValue() != 0)) {
                Integer num2 = aVar.f29278a;
                aa.k.e(num2, "pin.resourceId");
                return BitmapDescriptorFactory.fromResource(num2.intValue());
            }
            Bitmap bitmap = aVar.f29279b;
            if (bitmap != null) {
                return BitmapDescriptorFactory.fromBitmap(bitmap);
            }
        }
        return BitmapDescriptorFactory.defaultMarker();
    }

    @Override // i4.f
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public i4.m l(Marker marker) {
        aa.k.f(marker, "marker");
        return new i(marker.getPosition().latitude, marker.getPosition().longitude);
    }

    @Override // i4.f
    public String v(Object obj) {
        Object tag;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Marker) {
            tag = ((Marker) obj).getTag();
        } else if (obj instanceof Polyline) {
            tag = ((Polyline) obj).getTag();
        } else {
            if (!(obj instanceof Polygon)) {
                throw new d.b(obj.getClass().toString());
            }
            tag = ((Polygon) obj).getTag();
        }
        String str = (String) tag;
        if (str != null && str.length() != 0) {
            q qVar = g0.f34465j;
            x xVar = x.f550a;
            String format = String.format("Feature key '%s' found", Arrays.copyOf(new Object[]{str}, 1));
            aa.k.e(format, "format(format, *args)");
            qVar.b(format);
        }
        return str;
    }

    @Override // z5.d
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void S(Polyline polyline) {
        aa.k.f(polyline, "line");
        polyline.remove();
    }

    @Override // z5.d
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public void T(Marker marker) {
        aa.k.f(marker, "marker");
        marker.remove();
    }

    @Override // z5.d
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public void U(Polygon polygon) {
        aa.k.f(polygon, "polygon");
        polygon.remove();
    }
}
