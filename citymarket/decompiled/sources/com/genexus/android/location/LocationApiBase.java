package com.genexus.android.location;

import aa.g;
import aa.k;
import android.content.Intent;
import android.location.Location;
import com.genexus.android.core.activities.d0;
import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.m;
import com.genexus.android.location.LocationApiBase;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.q;
import i4.c0;
import i4.e;
import java.util.List;
import org.json.JSONArray;
import q5.s0;
import u3.g0;
import x3.v;
import z5.f;

/* loaded from: classes.dex */
public class LocationApiBase extends h {
    public static final a Companion = new a(null);
    private static final String METHOD_CLEAR_LOCATION_HISTORY = "ClearLocationHistory";
    private static final String METHOD_CLEAR_PROXIMITY_ALERTS = "ClearProximityAlerts";
    private static final String METHOD_END_TRACKING = "EndTracking";
    private static final String METHOD_GEOCODE_ADDRESS_GEOLOCATION = "GetLocation";
    private static final String METHOD_GEOCODE_ADDRESS_MAPS = "GeocodeAddress";
    private static final String METHOD_GET_CURRENT_PROXIMITY_ALERT = "GetCurrentProximityAlert";
    private static final String METHOD_GET_DISTANCE = "GetDistance";
    private static final String METHOD_GET_LATITUDE = "GetLatitude";
    private static final String METHOD_GET_LOCATION_GEOLOCATION = "GetMyLocation";
    private static final String METHOD_GET_LOCATION_HISTORY = "GetLocationHistory";
    private static final String METHOD_GET_LOCATION_MAPS = "GetLocation";
    private static final String METHOD_GET_LONGITUDE = "GetLongitude";
    private static final String METHOD_GET_PROXIMITY_ALERTS = "GetProximityAlerts";
    private static final String METHOD_PICK_LOCATION = "PickLocation";
    private static final String METHOD_REVERSE_GEOCODE_GEOLOCATION = "GetAddress";
    private static final String METHOD_REVERSE_GEOCODE_MAPS = "ReverseGeocode";
    private static final String METHOD_SET_PROXIMITY_ALERTS = "SetProximityAlerts";
    private static final String METHOD_START_TRACKING = "StartTracking";
    private static final String PROPERTY_AUTHORIZATION_STATUS = "AuthorizationStatus";
    private static final String PROPERTY_AUTHORIZED = "Authorized";
    private static final String PROPERTY_SERVICE_ENABLED = "ServiceEnabled";
    private static final String[] requestPermissions;
    private static final String[] requiredPermissions;
    private static final String[] trackingPermissions;
    private final h4.d apiType;
    private final b geocodeAddressListener;
    private final h.d methodClearLocationHistoryHandler;
    private final h.d methodClearProximityAlertsHandler;
    private final h.d methodEndTrackingHandler;
    private final h.d methodGeocodeAddressHandler;
    private final h.d methodGetCurrentProximityAlertHandler;
    private final h.d methodGetDistanceHandler;
    private final h.d methodGetLatitudeHandler;
    private final h.d methodGetLocationHandler;
    private final h.d methodGetLocationHistoryHandler;
    private final h.d methodGetLongitudeHandler;
    private final h.d methodGetProximityAlertsHandler;
    private final h.e methodPickLocationHandler;
    private final h.d methodReverseGeocodeHandler;
    private final h.d methodSetProximityAlertsHandler;
    private final h.d methodStartTrackingHandler;
    private final h.d propertyAuthorizationStatusHandler;
    private final h.d propertyAuthorizedHandler;
    private final h.d propertyServiceEnabledHandler;
    private final d reverseGeocodeListener;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public static final class b implements i4.b {
        b() {
        }

        @Override // i4.b
        public void onError(String str) {
            LocationApiBase.this.continueCurrent(new JSONArray());
        }

        @Override // i4.b
        public void onGeocode(List list) {
            LocationApiBase.this.continueCurrent(i4.a.f29245a.a(list).q(LocationApiBase.this.apiType));
        }
    }

    public static final class c implements h.e {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7746a;

        c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
        
            if (r3 != null) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x001b, code lost:
        
            if (r3 != null) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
        
            r2.f7747b.getActivity().startActivityForResult(r3, 30);
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
        
            return com.genexus.android.core.externalapi.m.f7137g;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
        
            return com.genexus.android.core.externalapi.m.f7138h;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final m b(String str, e eVar, boolean z10, int i10) {
            Intent j10;
            if (f.d(LocationApiBase.this.getContext())) {
                this.f7746a = true;
                j10 = f.a(LocationApiBase.this.getActivity(), str, eVar, z10, i10);
            } else {
                this.f7746a = false;
                j10 = d0.j(LocationApiBase.this.getActivity(), str, eVar, z10, i10);
            }
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public m a(int i10, int i11, Intent intent) {
            m.a aVar;
            if (i11 == -1 && intent != null) {
                String b10 = this.f7746a ? f.b(LocationApiBase.this.getContext(), i11, intent) : intent.getStringExtra(FirebaseAnalytics.Param.LOCATION);
                if (v.d(b10)) {
                    if (LocationApiBase.this.apiType == h4.d.GEOLOCATION) {
                        aVar = m.f7135e;
                        k.c(b10);
                    } else {
                        i4.d v10 = x3.c.v(b10);
                        if (v10 != null) {
                            b10 = x3.c.e(v10.b(), v10.a());
                            aVar = m.f7135e;
                        }
                    }
                    return aVar.i(b10);
                }
            }
            if (this.f7746a && i11 == f.c()) {
                g0.f34465j.d("Call to PlacePicker returned with RESULT_ERROR. Is 'Google Places API for Android' enabled in the Developer Console?");
            }
            return m.f7138h;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(List list) {
            k.f(list, "parameters");
            Object obj = list.get(0);
            k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.base.model.Entity");
            r3.b bVar = (r3.b) obj;
            String k10 = bVar.k("InitialLocation");
            if (LocationApiBase.this.apiType == h4.d.MAPS) {
                k10 = x3.c.i(k10);
            }
            return b(k10, e.f29257c.a(bVar.y("MapType")), bVar.R("ShowMyLocation"), 0);
        }
    }

    public static final class d implements i4.b {
        d() {
        }

        @Override // i4.b
        public void onError(String str) {
            LocationApiBase.this.continueCurrent(new JSONArray());
        }

        @Override // i4.b
        public void onGeocode(List list) {
            LocationApiBase.this.continueCurrent(i4.a.f29245a.a(list).l());
        }
    }

    static {
        String[] m10 = g0.f34464i.m();
        k.e(m10, "Location.requiredPermissions");
        requiredPermissions = m10;
        String[] B = g0.f34464i.B();
        k.e(B, "Location.requestPermissions");
        requestPermissions = B;
        String[] j10 = g0.f34464i.j();
        k.e(j10, "Location.trackingPermissions");
        trackingPermissions = j10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationApiBase(h4.d dVar, final x2.m mVar) {
        super(mVar);
        k.f(dVar, "apiType");
        k.f(mVar, "action");
        this.apiType = dVar;
        h.d dVar2 = new h.d() { // from class: q5.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m111methodGetLocationHandler$lambda1;
                m111methodGetLocationHandler$lambda1 = LocationApiBase.m111methodGetLocationHandler$lambda1(LocationApiBase.this, mVar, list);
                return m111methodGetLocationHandler$lambda1;
            }
        };
        this.methodGetLocationHandler = dVar2;
        h.d dVar3 = new h.d() { // from class: q5.p
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m117methodStartTrackingHandler$lambda3;
                m117methodStartTrackingHandler$lambda3 = LocationApiBase.m117methodStartTrackingHandler$lambda3(list);
                return m117methodStartTrackingHandler$lambda3;
            }
        };
        this.methodStartTrackingHandler = dVar3;
        h.d dVar4 = new h.d() { // from class: q5.q
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m106methodEndTrackingHandler$lambda4;
                m106methodEndTrackingHandler$lambda4 = LocationApiBase.m106methodEndTrackingHandler$lambda4(list);
                return m106methodEndTrackingHandler$lambda4;
            }
        };
        this.methodEndTrackingHandler = dVar4;
        h.d dVar5 = new h.d() { // from class: q5.b
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m112methodGetLocationHistoryHandler$lambda5;
                m112methodGetLocationHistoryHandler$lambda5 = LocationApiBase.m112methodGetLocationHistoryHandler$lambda5(LocationApiBase.this, list);
                return m112methodGetLocationHistoryHandler$lambda5;
            }
        };
        this.methodGetLocationHistoryHandler = dVar5;
        h.d dVar6 = new h.d() { // from class: q5.c
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m104methodClearLocationHistoryHandler$lambda6;
                m104methodClearLocationHistoryHandler$lambda6 = LocationApiBase.m104methodClearLocationHistoryHandler$lambda6(list);
                return m104methodClearLocationHistoryHandler$lambda6;
            }
        };
        this.methodClearLocationHistoryHandler = dVar6;
        h.d dVar7 = new h.d() { // from class: q5.d
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m109methodGetDistanceHandler$lambda7;
                m109methodGetDistanceHandler$lambda7 = LocationApiBase.m109methodGetDistanceHandler$lambda7(LocationApiBase.this, list);
                return m109methodGetDistanceHandler$lambda7;
            }
        };
        this.methodGetDistanceHandler = dVar7;
        h.d dVar8 = new h.d() { // from class: q5.e
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m110methodGetLatitudeHandler$lambda8;
                m110methodGetLatitudeHandler$lambda8 = LocationApiBase.m110methodGetLatitudeHandler$lambda8(LocationApiBase.this, list);
                return m110methodGetLatitudeHandler$lambda8;
            }
        };
        this.methodGetLatitudeHandler = dVar8;
        h.d dVar9 = new h.d() { // from class: q5.f
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m113methodGetLongitudeHandler$lambda9;
                m113methodGetLongitudeHandler$lambda9 = LocationApiBase.m113methodGetLongitudeHandler$lambda9(LocationApiBase.this, list);
                return m113methodGetLongitudeHandler$lambda9;
            }
        };
        this.methodGetLongitudeHandler = dVar9;
        h.d dVar10 = new h.d() { // from class: q5.g
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m115methodReverseGeocodeHandler$lambda10;
                m115methodReverseGeocodeHandler$lambda10 = LocationApiBase.m115methodReverseGeocodeHandler$lambda10(LocationApiBase.this, list);
                return m115methodReverseGeocodeHandler$lambda10;
            }
        };
        this.methodReverseGeocodeHandler = dVar10;
        this.reverseGeocodeListener = new d();
        h.d dVar11 = new h.d() { // from class: q5.h
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m107methodGeocodeAddressHandler$lambda11;
                m107methodGeocodeAddressHandler$lambda11 = LocationApiBase.m107methodGeocodeAddressHandler$lambda11(LocationApiBase.this, list);
                return m107methodGeocodeAddressHandler$lambda11;
            }
        };
        this.methodGeocodeAddressHandler = dVar11;
        this.geocodeAddressListener = new b();
        h.d dVar12 = new h.d() { // from class: q5.i
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m116methodSetProximityAlertsHandler$lambda14;
                m116methodSetProximityAlertsHandler$lambda14 = LocationApiBase.m116methodSetProximityAlertsHandler$lambda14(list);
                return m116methodSetProximityAlertsHandler$lambda14;
            }
        };
        this.methodSetProximityAlertsHandler = dVar12;
        h.d dVar13 = new h.d() { // from class: q5.j
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m114methodGetProximityAlertsHandler$lambda15;
                m114methodGetProximityAlertsHandler$lambda15 = LocationApiBase.m114methodGetProximityAlertsHandler$lambda15(LocationApiBase.this, list);
                return m114methodGetProximityAlertsHandler$lambda15;
            }
        };
        this.methodGetProximityAlertsHandler = dVar13;
        h.d dVar14 = new h.d() { // from class: q5.k
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m108methodGetCurrentProximityAlertHandler$lambda16;
                m108methodGetCurrentProximityAlertHandler$lambda16 = LocationApiBase.m108methodGetCurrentProximityAlertHandler$lambda16(LocationApiBase.this, list);
                return m108methodGetCurrentProximityAlertHandler$lambda16;
            }
        };
        this.methodGetCurrentProximityAlertHandler = dVar14;
        h.d dVar15 = new h.d() { // from class: q5.l
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m105methodClearProximityAlertsHandler$lambda17;
                m105methodClearProximityAlertsHandler$lambda17 = LocationApiBase.m105methodClearProximityAlertsHandler$lambda17(list);
                return m105methodClearProximityAlertsHandler$lambda17;
            }
        };
        this.methodClearProximityAlertsHandler = dVar15;
        c cVar = new c();
        this.methodPickLocationHandler = cVar;
        h.d dVar16 = new h.d() { // from class: q5.m
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m120propertyServiceEnabledHandler$lambda18;
                m120propertyServiceEnabledHandler$lambda18 = LocationApiBase.m120propertyServiceEnabledHandler$lambda18(list);
                return m120propertyServiceEnabledHandler$lambda18;
            }
        };
        this.propertyServiceEnabledHandler = dVar16;
        h.d dVar17 = new h.d() { // from class: q5.n
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m119propertyAuthorizedHandler$lambda19;
                m119propertyAuthorizedHandler$lambda19 = LocationApiBase.m119propertyAuthorizedHandler$lambda19(list);
                return m119propertyAuthorizedHandler$lambda19;
            }
        };
        this.propertyAuthorizedHandler = dVar17;
        h.d dVar18 = new h.d() { // from class: q5.o
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m118propertyAuthorizationStatusHandler$lambda20;
                m118propertyAuthorizationStatusHandler$lambda20 = LocationApiBase.m118propertyAuthorizationStatusHandler$lambda20(list);
                return m118propertyAuthorizationStatusHandler$lambda20;
            }
        };
        this.propertyAuthorizationStatusHandler = dVar18;
        h4.d dVar19 = h4.d.GEOLOCATION;
        String str = dVar == dVar19 ? METHOD_GET_LOCATION_GEOLOCATION : "GetLocation";
        String str2 = dVar == dVar19 ? METHOD_REVERSE_GEOCODE_GEOLOCATION : METHOD_REVERSE_GEOCODE_MAPS;
        String str3 = dVar != dVar19 ? METHOD_GEOCODE_ADDRESS_MAPS : "GetLocation";
        String[] strArr = trackingPermissions;
        String[] strArr2 = requestPermissions;
        addMethodHandlerRequestingPermissions(METHOD_START_TRACKING, 1, strArr, strArr2, dVar3);
        addMethodHandlerRequestingPermissions(METHOD_START_TRACKING, 4, strArr, strArr2, dVar3);
        addMethodHandlerRequestingPermissions(METHOD_START_TRACKING, 5, strArr, strArr2, dVar3);
        addMethodHandlerRequestingPermissions(METHOD_SET_PROXIMITY_ALERTS, 1, strArr2, dVar12);
        String[] strArr3 = requiredPermissions;
        String str4 = str;
        addMethodHandlerRequestingPermissions(str4, 3, strArr3, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, dVar2);
        addMethodHandlerRequestingPermissions(str4, 4, strArr3, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, dVar2);
        addMethodHandler(str2, 1, dVar10);
        addMethodHandler(str3, 1, dVar11);
        addMethodHandler(METHOD_END_TRACKING, 0, dVar4);
        addMethodHandler(METHOD_GET_LOCATION_HISTORY, 1, dVar5);
        addMethodHandler(METHOD_CLEAR_LOCATION_HISTORY, 0, dVar6);
        addMethodHandler(METHOD_GET_DISTANCE, 2, dVar7);
        addMethodHandler(METHOD_GET_LATITUDE, 1, dVar8);
        addMethodHandler(METHOD_GET_LONGITUDE, 1, dVar9);
        addMethodHandler(METHOD_GET_PROXIMITY_ALERTS, 0, dVar13);
        addMethodHandler(METHOD_GET_CURRENT_PROXIMITY_ALERT, 0, dVar14);
        addMethodHandler(METHOD_CLEAR_PROXIMITY_ALERTS, 0, dVar15);
        addMethodHandler(METHOD_PICK_LOCATION, 1, cVar);
        addReadonlyPropertyHandler(PROPERTY_SERVICE_ENABLED, dVar16);
        addReadonlyPropertyHandler(PROPERTY_AUTHORIZED, dVar17);
        addReadonlyPropertyHandler(PROPERTY_AUTHORIZATION_STATUS, dVar18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void continueCurrent(JSONArray jSONArray) {
        x2.m action = getAction();
        if (action != null) {
            action.Y(q.b.I(jSONArray));
            x2.d.o(action.b(), true, action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodClearLocationHistoryHandler$lambda-6, reason: not valid java name */
    public static final m m104methodClearLocationHistoryHandler$lambda6(List list) {
        g0.f34464i.n();
        return m.f7135e.i(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodClearProximityAlertsHandler$lambda-17, reason: not valid java name */
    public static final m m105methodClearProximityAlertsHandler$lambda17(List list) {
        g0.f34464i.v();
        return m.f7135e.i(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodEndTrackingHandler$lambda-4, reason: not valid java name */
    public static final m m106methodEndTrackingHandler$lambda4(List list) {
        g0.f34464i.D(true);
        return m.f7135e.i(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGeocodeAddressHandler$lambda-11, reason: not valid java name */
    public static final m m107methodGeocodeAddressHandler$lambda11(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        k.f(list, "parameters");
        g0.f34464i.i(String.valueOf(list.get(0)), locationApiBase.geocodeAddressListener);
        return m.f7137g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetCurrentProximityAlertHandler$lambda-16, reason: not valid java name */
    public static final m m108methodGetCurrentProximityAlertHandler$lambda16(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        c0 w10 = g0.f34464i.w();
        if (w10 == null) {
            w10 = c0.a();
        }
        return m.f7135e.i(w10.s(locationApiBase.apiType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetDistanceHandler$lambda-7, reason: not valid java name */
    public static final m m109methodGetDistanceHandler$lambda7(LocationApiBase locationApiBase, List list) {
        String i10;
        String i11;
        k.f(locationApiBase, "this$0");
        k.f(list, "parameters");
        h4.d dVar = locationApiBase.apiType;
        h4.d dVar2 = h4.d.GEOLOCATION;
        if (dVar == dVar2) {
            i10 = list.get(0).toString();
        } else {
            i10 = x3.c.i(list.get(0).toString());
            k.e(i10, "geopointToGeolocation(parameters[0].toString())");
        }
        if (locationApiBase.apiType == dVar2) {
            i11 = list.get(1).toString();
        } else {
            i11 = x3.c.i(list.get(1).toString());
            k.e(i11, "geopointToGeolocation(parameters[1].toString())");
        }
        return m.f7135e.i(Integer.valueOf(x3.c.k(i10, i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetLatitudeHandler$lambda-8, reason: not valid java name */
    public static final m m110methodGetLatitudeHandler$lambda8(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        k.f(list, "parameters");
        Double n10 = locationApiBase.apiType == h4.d.GEOLOCATION ? x3.c.n(list.get(0).toString()) : x3.c.l(list.get(0).toString());
        k.e(n10, "if (apiType == LocationA…parameters[0].toString())");
        return m.f7135e.i(Double.valueOf(n10.doubleValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetLocationHandler$lambda-1, reason: not valid java name */
    public static final m m111methodGetLocationHandler$lambda1(LocationApiBase locationApiBase, x2.m mVar, List list) {
        k.f(locationApiBase, "this$0");
        k.f(mVar, "$action");
        k.f(list, "parameters");
        int parseInt = Integer.parseInt(list.get(0).toString());
        int parseInt2 = Integer.parseInt(list.get(1).toString());
        boolean parseBoolean = Boolean.parseBoolean(list.get(2).toString());
        boolean parseBoolean2 = list.size() == 4 ? Boolean.parseBoolean(list.get(3).toString()) : false;
        if (!g0.f34464i.isEnabled() && !parseBoolean2) {
            g0.f34468m.d(g0.f34473r.q(s0.f32955c));
            return m.f7138h;
        }
        s5.k kVar = new s5.k(parseInt, parseInt2, parseBoolean, parseBoolean2, true, locationApiBase.apiType);
        kVar.f(mVar);
        kVar.h();
        return m.f7137g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetLocationHistoryHandler$lambda-5, reason: not valid java name */
    public static final m m112methodGetLocationHistoryHandler$lambda5(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        k.f(list, "parameters");
        return m.f7135e.i(g0.f34464i.l(g0.f34473r.getDate(String.valueOf(list.get(0)))).t(locationApiBase.apiType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetLongitudeHandler$lambda-9, reason: not valid java name */
    public static final m m113methodGetLongitudeHandler$lambda9(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        k.f(list, "parameters");
        Double q10 = locationApiBase.apiType == h4.d.GEOLOCATION ? x3.c.q(list.get(0).toString()) : x3.c.m(list.get(0).toString());
        k.e(q10, "if (apiType == LocationA…parameters[0].toString())");
        return m.f7135e.i(Double.valueOf(q10.doubleValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetProximityAlertsHandler$lambda-15, reason: not valid java name */
    public static final m m114methodGetProximityAlertsHandler$lambda15(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        return m.f7135e.i(g0.f34464i.d().t(locationApiBase.apiType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodReverseGeocodeHandler$lambda-10, reason: not valid java name */
    public static final m m115methodReverseGeocodeHandler$lambda10(LocationApiBase locationApiBase, List list) {
        k.f(locationApiBase, "this$0");
        k.f(list, "parameters");
        h4.d dVar = locationApiBase.apiType;
        h4.d dVar2 = h4.d.GEOLOCATION;
        String valueOf = String.valueOf(list.get(0));
        if (dVar != dVar2) {
            valueOf = x3.c.i(valueOf);
            k.e(valueOf, "geopointToGeolocation(parameters[0].toString())");
        }
        Location o10 = x3.c.o(valueOf);
        k.e(o10, "getLocationFromString(locationString)");
        g0.f34464i.u(o10, locationApiBase.reverseGeocodeListener);
        return m.f7137g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodSetProximityAlertsHandler$lambda-14, reason: not valid java name */
    public static final m m116methodSetProximityAlertsHandler$lambda14(List list) {
        k.f(list, "parameters");
        Object obj = list.get(0);
        k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.base.model.EntityList");
        r3.f fVar = (r3.f) obj;
        fVar.H(q.a.SDT);
        return m.f7135e.i(Boolean.valueOf(g0.f34464i.o(i4.d0.f29256a.a(fVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodStartTrackingHandler$lambda-3, reason: not valid java name */
    public static final m m117methodStartTrackingHandler$lambda3(List list) {
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        boolean z10;
        k.f(list, "parameters");
        if (list.size() == 1) {
            r3.b bVar = (r3.b) list.get(0);
            if (bVar != null) {
                int y10 = bVar.y("ChangesInterval") * 1000;
                int y11 = bVar.y("Distance");
                int y12 = bVar.y("ActionTimeInterval");
                String k10 = bVar.k("Action");
                k.e(k10, "it.optStringProperty(Con…ACKING_PARAMETERS_ACTION)");
                int y13 = bVar.y("Accuracy");
                z10 = bVar.R("UseForegroundService");
                i11 = y11;
                i10 = y10;
                i12 = y12;
                str = k10;
                i13 = y13;
                g0.f34464i.g(i13, i10, i11, i12, str, z10);
                return m.f7135e.i(Boolean.TRUE);
            }
            str = "";
            i13 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        } else {
            int parseInt = Integer.parseInt(list.get(0).toString());
            int parseInt2 = Integer.parseInt(list.get(1).toString());
            String obj = list.get(2).toString();
            int parseInt3 = Integer.parseInt(list.get(3).toString());
            if (list.size() == 5) {
                i13 = Integer.parseInt(list.get(4).toString());
                i10 = parseInt;
                i11 = parseInt2;
                str = obj;
                i12 = parseInt3;
            } else {
                i10 = parseInt;
                i11 = parseInt2;
                str = obj;
                i12 = parseInt3;
                i13 = 0;
            }
        }
        z10 = false;
        g0.f34464i.g(i13, i10, i11, i12, str, z10);
        return m.f7135e.i(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: propertyAuthorizationStatusHandler$lambda-20, reason: not valid java name */
    public static final m m118propertyAuthorizationStatusHandler$lambda20(List list) {
        return m.f7135e.i(Integer.valueOf(g0.f34464i.e()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: propertyAuthorizedHandler$lambda-19, reason: not valid java name */
    public static final m m119propertyAuthorizedHandler$lambda19(List list) {
        return m.f7135e.i(Boolean.valueOf(g0.f34464i.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: propertyServiceEnabledHandler$lambda-18, reason: not valid java name */
    public static final m m120propertyServiceEnabledHandler$lambda18(List list) {
        return m.f7135e.i(Boolean.valueOf(g0.f34464i.isEnabled()));
    }
}
