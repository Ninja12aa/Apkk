package com.medallia.digital.mobilesdk;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.medallia.digital.mobilesdk.c7;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class k {

    /* renamed from: f, reason: collision with root package name */
    private static final String f23743f = "md_";

    /* renamed from: g, reason: collision with root package name */
    private static final String f23744g = "md_android_";

    /* renamed from: h, reason: collision with root package name */
    public static final int f23745h = 101;

    /* renamed from: a, reason: collision with root package name */
    private h f23746a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, Object> f23747b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private boolean f23748c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f23749d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23750e;

    k() {
    }

    i A(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().E())) {
            return null;
        }
        v1 E = this.f23746a.b().E();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().E().a(), a(jSONObject, E, groupType), groupType, Lifetime.Session);
    }

    i B(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().F())) {
            return null;
        }
        v1 F = this.f23746a.b().F();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().F().a(), a(jSONObject, F, groupType), groupType, Lifetime.Session);
    }

    i C(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().G())) {
            return null;
        }
        v1 G = this.f23746a.b().G();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().G().a(), a(jSONObject, G, groupType), groupType, Lifetime.Session);
    }

    i D(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().H())) {
            return null;
        }
        v1 H = this.f23746a.b().H();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().H().a(), a(jSONObject, H, groupType), groupType, Lifetime.Session);
    }

    i E(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().I())) {
            return null;
        }
        v1 I = this.f23746a.b().I();
        GroupType groupType = GroupType.appRating;
        return new i(this.f23746a.b().I().a(), a(jSONObject, I, groupType), groupType, Lifetime.Session);
    }

    i F(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().J())) {
            return null;
        }
        v1 J = this.f23746a.b().J();
        GroupType groupType = GroupType.appRating;
        return new i(this.f23746a.b().J().a(), a(jSONObject, J, groupType), groupType, Lifetime.Session);
    }

    i G(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().K())) {
            return null;
        }
        v1 K = this.f23746a.b().K();
        GroupType groupType = GroupType.appRating;
        return new i(this.f23746a.b().K().a(), a(jSONObject, K, groupType), groupType, Lifetime.Session);
    }

    i H(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().L())) {
            return null;
        }
        v1 L = this.f23746a.b().L();
        GroupType groupType = GroupType.appRating;
        return new i(this.f23746a.b().L().a(), a(jSONObject, L, groupType), groupType, Lifetime.Session);
    }

    i I(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().M())) {
            return null;
        }
        v1 M = this.f23746a.b().M();
        GroupType groupType = GroupType.appRating;
        return new i(this.f23746a.b().M().a(), a(jSONObject, M, groupType), groupType, Lifetime.Session);
    }

    i J(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().N())) {
            return null;
        }
        v1 N = this.f23746a.b().N();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().N().a(), a(jSONObject, N, groupType), groupType, Lifetime.Session);
    }

    i K(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().O())) {
            return null;
        }
        v1 O = this.f23746a.b().O();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().O().a(), a(jSONObject, O, groupType), groupType, Lifetime.Session);
    }

    i L(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().P())) {
            return null;
        }
        v1 P = this.f23746a.b().P();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().P().a(), a(jSONObject, P, groupType), groupType, Lifetime.Session);
    }

    i M(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().Q())) {
            return null;
        }
        v1 Q = this.f23746a.b().Q();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().Q().a(), a(jSONObject, Q, groupType), groupType, Lifetime.Session);
    }

    i N(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().R())) {
            return null;
        }
        v1 R = this.f23746a.b().R();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().R().a(), a(jSONObject, R, groupType), groupType, Lifetime.Application);
    }

    i O(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().S())) {
            return null;
        }
        v1 S = this.f23746a.b().S();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().S().a(), a(jSONObject, S, groupType), groupType, Lifetime.Session);
    }

    i P(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().T())) {
            return null;
        }
        v1 T = this.f23746a.b().T();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().T().a(), a(jSONObject, T, groupType), groupType, Lifetime.Application);
    }

    i Q(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().U())) {
            return null;
        }
        v1 U = this.f23746a.b().U();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().U().a(), a(jSONObject, U, groupType), groupType, Lifetime.Session);
    }

    i R(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().W())) {
            return null;
        }
        v1 W = this.f23746a.b().W();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().W().a(), a(jSONObject, W, groupType), groupType, Lifetime.Application);
    }

    i S(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().X())) {
            return null;
        }
        v1 X = this.f23746a.b().X();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().X().a(), a(jSONObject, X, groupType), groupType, Lifetime.Application);
    }

    i T(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().Y())) {
            return null;
        }
        v1 Y = this.f23746a.b().Y();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().Y().a(), a(jSONObject, Y, groupType), groupType, Lifetime.Session);
    }

    i U(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().a0())) {
            return null;
        }
        v1 a02 = this.f23746a.b().a0();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().a0().a(), a(jSONObject, a02, groupType), groupType, Lifetime.Session);
    }

    i V(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().c0())) {
            return null;
        }
        v1 c02 = this.f23746a.b().c0();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().c0().a(), a(jSONObject, c02, groupType), groupType, Lifetime.Session);
    }

    i W(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().f0())) {
            return null;
        }
        v1 f02 = this.f23746a.b().f0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().f0().a(), a(jSONObject, f02, groupType), groupType, Lifetime.Application);
    }

    i X(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().h0())) {
            return null;
        }
        v1 h02 = this.f23746a.b().h0();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().h0().a(), a(jSONObject, h02, groupType), groupType, Lifetime.Session);
    }

    i Y(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().g0())) {
            return null;
        }
        v1 g02 = this.f23746a.b().g0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().g0().a(), a(jSONObject, g02, groupType), groupType, Lifetime.Session);
    }

    i Z(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().i0())) {
            return null;
        }
        v1 i02 = this.f23746a.b().i0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().i0().a(), a(jSONObject, i02, groupType), groupType, Lifetime.Application);
    }

    i a() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().h())) {
            return null;
        }
        return new i(this.f23746a.b().h().a(), a((JSONObject) null, this.f23746a.b().h(), GroupType.feedback), GroupType.api, Lifetime.Application);
    }

    i a0(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().j0())) {
            return null;
        }
        v1 j02 = this.f23746a.b().j0();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().j0().a(), a(jSONObject, j02, groupType), groupType, Lifetime.Session);
    }

    i b() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().i())) {
            return null;
        }
        v1 i10 = this.f23746a.b().i();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().i().a(), a((JSONObject) null, i10, groupType), groupType, Lifetime.Application);
    }

    i b0(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().k0())) {
            return null;
        }
        v1 k02 = this.f23746a.b().k0();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().k0().a(), a(jSONObject, k02, groupType), groupType, Lifetime.Session);
    }

    i c() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().s())) {
            return null;
        }
        v1 s10 = this.f23746a.b().s();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().s().a(), a((JSONObject) null, s10, groupType), groupType, Lifetime.Session);
    }

    i c0(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().l0())) {
            return null;
        }
        v1 l02 = this.f23746a.b().l0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().l0().a(), a(jSONObject, l02, groupType), groupType, Lifetime.Application);
    }

    i d() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().V())) {
            return null;
        }
        v1 V = this.f23746a.b().V();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().V().a(), a((JSONObject) null, V, groupType), groupType, Lifetime.Application);
    }

    i e() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().Z())) {
            return null;
        }
        v1 Z = this.f23746a.b().Z();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().Z().a(), a((JSONObject) null, Z, groupType), groupType, Lifetime.Application);
    }

    i f() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().b0())) {
            return null;
        }
        v1 b02 = this.f23746a.b().b0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().b0().a(), a((JSONObject) null, b02, groupType), groupType, Lifetime.Application);
    }

    i g() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().d0())) {
            return null;
        }
        v1 d02 = this.f23746a.b().d0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().d0().a(), a((JSONObject) null, d02, groupType), groupType, Lifetime.Application);
    }

    i h() {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().e0())) {
            return null;
        }
        v1 e02 = this.f23746a.b().e0();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().e0().a(), a((JSONObject) null, e02, groupType), groupType, Lifetime.Application);
    }

    i i(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().k())) {
            return null;
        }
        v1 k10 = this.f23746a.b().k();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().k().a(), a(jSONObject, k10, groupType), groupType, Lifetime.Session);
    }

    i j(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().l())) {
            return null;
        }
        v1 l10 = this.f23746a.b().l();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().l().a(), a(jSONObject, l10, groupType), groupType, Lifetime.Session);
    }

    i k(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().m())) {
            return null;
        }
        v1 m10 = this.f23746a.b().m();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().m().a(), a(jSONObject, m10, groupType), groupType, Lifetime.Session);
    }

    i l(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().n())) {
            return null;
        }
        v1 n10 = this.f23746a.b().n();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().n().a(), a(jSONObject, n10, groupType), groupType, Lifetime.Session);
    }

    i m(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().o())) {
            return null;
        }
        v1 o10 = this.f23746a.b().o();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().o().a(), a(jSONObject, o10, groupType), groupType, Lifetime.Session);
    }

    i n(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().p())) {
            return null;
        }
        v1 p10 = this.f23746a.b().p();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().p().a(), a(jSONObject, p10, groupType), groupType, Lifetime.Session);
    }

    i o(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().q())) {
            return null;
        }
        v1 q10 = this.f23746a.b().q();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().q().a(), a(jSONObject, q10, groupType), groupType, Lifetime.Session);
    }

    i p(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().r())) {
            return null;
        }
        v1 r10 = this.f23746a.b().r();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().r().a(), a(jSONObject, r10, groupType), groupType, Lifetime.Session);
    }

    i q(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().t())) {
            return null;
        }
        v1 t10 = this.f23746a.b().t();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().t().a(), a(jSONObject, t10, groupType), groupType, Lifetime.Session);
    }

    i r(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().u())) {
            return null;
        }
        v1 u10 = this.f23746a.b().u();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().u().a(), a(jSONObject, u10, groupType), groupType, Lifetime.Session);
    }

    i s(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().v())) {
            return null;
        }
        v1 v10 = this.f23746a.b().v();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().v().a(), a(jSONObject, v10, groupType), groupType, Lifetime.Session);
    }

    i t(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().w())) {
            return null;
        }
        v1 w10 = this.f23746a.b().w();
        GroupType groupType = GroupType.error;
        return new i(this.f23746a.b().w().a(), a(jSONObject, w10, groupType), groupType, Lifetime.Session);
    }

    i u(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().x())) {
            return null;
        }
        v1 x10 = this.f23746a.b().x();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().x().a(), a(jSONObject, x10, groupType), groupType, Lifetime.Session);
    }

    i v(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().y())) {
            return null;
        }
        v1 y10 = this.f23746a.b().y();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().y().a(), a(jSONObject, y10, groupType), groupType, Lifetime.Session);
    }

    i w(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().z())) {
            return null;
        }
        v1 z10 = this.f23746a.b().z();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().z().a(), a(jSONObject, z10, groupType), groupType, Lifetime.Session);
    }

    i x(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().A())) {
            return null;
        }
        v1 A = this.f23746a.b().A();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().A().a(), a(jSONObject, A, groupType), groupType, Lifetime.Session);
    }

    i y(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().B())) {
            return null;
        }
        v1 B = this.f23746a.b().B();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().B().a(), a(jSONObject, B, groupType), groupType, Lifetime.Application);
    }

    i z(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().D())) {
            return null;
        }
        v1 D = this.f23746a.b().D();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().D().a(), a(jSONObject, D, groupType), groupType, Lifetime.Session);
    }

    i a(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().a())) {
            return null;
        }
        v1 a10 = this.f23746a.b().a();
        GroupType groupType = GroupType.api;
        return new i(this.f23746a.b().a().a(), a(jSONObject, a10, groupType), groupType, Lifetime.Session);
    }

    i b(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().b())) {
            return null;
        }
        v1 b10 = this.f23746a.b().b();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().b().a(), a(jSONObject, b10, groupType), groupType, Lifetime.Session);
    }

    i c(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().c())) {
            return null;
        }
        v1 c10 = this.f23746a.b().c();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().c().a(), a(jSONObject, c10, groupType), groupType, Lifetime.Session);
    }

    i d(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().d())) {
            return null;
        }
        v1 d10 = this.f23746a.b().d();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().d().a(), a(jSONObject, d10, groupType), groupType, Lifetime.Session);
    }

    i e(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().e())) {
            return null;
        }
        v1 e10 = this.f23746a.b().e();
        GroupType groupType = GroupType.feedback;
        return new i(this.f23746a.b().e().a(), a(jSONObject, e10, groupType), groupType, Lifetime.Session);
    }

    i f(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().f())) {
            return null;
        }
        v1 f10 = this.f23746a.b().f();
        GroupType groupType = GroupType.callback;
        return new i(this.f23746a.b().f().a(), a(jSONObject, f10, groupType), groupType, Lifetime.Session);
    }

    i g(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().g())) {
            return null;
        }
        v1 g10 = this.f23746a.b().g();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().g().a(), a(jSONObject, g10, groupType), groupType, Lifetime.Session);
    }

    i h(JSONObject jSONObject) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().j())) {
            return null;
        }
        v1 j10 = this.f23746a.b().j();
        GroupType groupType = GroupType.internalSdk;
        return new i(this.f23746a.b().j().a(), a(jSONObject, j10, groupType), groupType, Lifetime.Session);
    }

    i a(JSONObject jSONObject, String str, long j10) {
        h hVar = this.f23746a;
        if (hVar == null || hVar.b() == null || !a(this.f23746a.b().C())) {
            return null;
        }
        v1 C = this.f23746a.b().C();
        GroupType groupType = GroupType.error;
        return new i(a(jSONObject, C, groupType), groupType, Lifetime.Session, this.f23746a.b().C().a(), str, j10);
    }

    private String a(JSONObject jSONObject, String str) {
        try {
            return (str.contains(f23743f) && jSONObject != null && jSONObject.has("addOsType") && jSONObject.get("addOsType") != null && (jSONObject.get("addOsType") instanceof Boolean) && jSONObject.getBoolean("addOsType")) ? str.replace(f23743f, f23744g) : str;
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
            return str;
        }
    }

    private JSONObject a(JSONObject jSONObject, v1 v1Var, GroupType groupType) {
        char c10;
        Object a10;
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject(this.f23746a.a().toString());
            JSONObject jSONObject4 = new JSONObject(this.f23746a.c().toString());
            long currentTimeMillis = System.currentTimeMillis();
            while (jSONObject3.keys().hasNext()) {
                String next = jSONObject3.keys().next();
                String string = jSONObject3.getString(next);
                jSONObject3.remove(next);
                String a11 = a(jSONObject4, next);
                switch (string.hashCode()) {
                    case -1482972583:
                        if (string.equals("groupType")) {
                            c10 = 5;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -765692853:
                        if (string.equals("valueType")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 3373707:
                        if (string.equals(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 31228997:
                        if (string.equals("eventName")) {
                            c10 = '\b';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 55126294:
                        if (string.equals("timestamp")) {
                            c10 = 4;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 111972721:
                        if (string.equals("value")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 130957936:
                        if (string.equals("globalEnvironment")) {
                            c10 = '\t';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 607796817:
                        if (string.equals("sessionId")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 607796829:
                        if (string.equals("sessionIp")) {
                            c10 = 7;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1109191185:
                        if (string.equals("deviceId")) {
                            c10 = 6;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1182299953:
                        if (string.equals("isSampling")) {
                            c10 = '\n';
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                switch (c10) {
                    case 0:
                        a10 = c7.b().a(c7.a.SESSION_ID, "");
                        break;
                    case 1:
                        a10 = v1Var.a();
                        break;
                    case 2:
                        jSONObject2.put(a11, jSONObject);
                        if (jSONObject != null) {
                            JSONObject a12 = a(jSONObject4, jSONObject);
                            if (a12 != null) {
                                while (a12.keys().hasNext()) {
                                    String next2 = a12.keys().next();
                                    jSONObject2.put(next2, a12.get(next2));
                                    a12.remove(next2);
                                }
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 3:
                        a10 = ValueType.TypeString;
                        break;
                    case 4:
                        jSONObject2.put(a11, currentTimeMillis);
                        continue;
                    case 5:
                        jSONObject2.put(a11, groupType);
                        continue;
                    case 6:
                        a10 = c7.b().a(c7.a.DEVICE_ID, (String) null);
                        break;
                    case 7:
                    case '\b':
                    case '\t':
                        if (jSONObject4.getString(string) != null) {
                            a10 = jSONObject4.getString(string);
                            break;
                        } else {
                            z3.f("Analytics V2 parsing error externalDataJson key is null");
                            jSONObject2.put(a11, "");
                            break;
                        }
                    case '\n':
                        if (this.f23748c) {
                            jSONObject2.put(a11, v1Var.d());
                            break;
                        } else {
                            continue;
                        }
                }
                jSONObject2.put(a11, a10);
            }
            if (v1Var.b() != null && !v1Var.b().isEmpty()) {
                Iterator<String> it = v1Var.b().iterator();
                while (it.hasNext()) {
                    String next3 = it.next();
                    if (this.f23746a.d().has(next3) && this.f23746a.d().get(next3) != null) {
                        JSONObject jSONObject5 = new JSONObject(this.f23746a.d().getJSONObject(next3).toString());
                        while (jSONObject5.keys().hasNext()) {
                            String next4 = jSONObject5.keys().next();
                            String a13 = a(jSONObject4, jSONObject5.getString(next4));
                            Object byName = CollectorsInfrastructure.getInstance().getByName(next4);
                            if (byName == null && next4 != null) {
                                byName = this.f23747b.get(next4.toLowerCase());
                            }
                            jSONObject2.put(a13, byName);
                            jSONObject5.remove(next4);
                        }
                    }
                }
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return jSONObject2;
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        StringBuilder sb2;
        if (jSONObject2 == null) {
            return null;
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next.contains(f23743f)) {
                str = a(jSONObject, next);
            } else {
                if (jSONObject != null) {
                    try {
                        if (jSONObject.has("addOsType") && jSONObject.get("addOsType") != null && (jSONObject.get("addOsType") instanceof Boolean) && jSONObject.getBoolean("addOsType")) {
                            sb2 = new StringBuilder();
                            sb2.append(f23744g);
                            sb2.append(next);
                            str = sb2.toString();
                        }
                    } catch (JSONException e10) {
                        z3.c(e10.getMessage());
                        str = "";
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(f23743f);
                sb3.append(next);
                sb2 = sb3;
                str = sb2.toString();
            }
            try {
                jSONObject3.put(str, jSONObject2.get(next));
            } catch (JSONException e11) {
                z3.c(e11.getMessage());
            }
        }
        return jSONObject3;
    }

    private void a(int i10) {
        String str;
        if (!this.f23748c) {
            this.f23749d = true;
            z3.e("Sampling events mechanism is disabled");
            return;
        }
        z3.e("Sampling events mechanism is enabled");
        if (i10 == 0) {
            this.f23749d = false;
            str = "Sampling events mechanism shouldCollectEvents:false, samplePercent:0";
        } else {
            int nextInt = new SecureRandom().nextInt(101);
            this.f23749d = i10 >= nextInt;
            str = "Sampling events mechanism shouldCollectEvents: " + this.f23749d + ", samplePercent: " + i10 + ", random: " + nextInt;
        }
        z3.b(str);
        CollectorsInfrastructure.getInstance().setIsSessionSampledEventsCollector(this.f23749d);
        CollectorsInfrastructure.getInstance().setSessionPercentageSampledEventsCollector(i10);
    }

    void a(h hVar, HashMap<String, Object> hashMap, j jVar) {
        int i10;
        this.f23746a = hVar;
        this.f23747b = hashMap;
        if (jVar != null) {
            this.f23750e = jVar.e();
            this.f23748c = jVar.f();
            i10 = jVar.d();
        } else {
            i10 = 0;
        }
        a(i10);
    }

    boolean a(v1 v1Var) {
        if (v1Var == null || !this.f23750e) {
            z3.e("shouldReportAnalyticsV2: false");
            return false;
        }
        if (this.f23748c && v1Var.d()) {
            z3.e("shouldReportAnalyticsV2 event: " + v1Var.a() + " shouldCollectEvents: " + this.f23749d);
            return this.f23749d;
        }
        z3.e("shouldReportAnalyticsV2 event: " + v1Var.a() + " isAnalyticsEnabled: " + v1Var.c());
        return v1Var.c();
    }
}
