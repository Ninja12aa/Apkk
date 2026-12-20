package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.MlKitException;
import io.flutter.plugins.firebase.analytics.Constants;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2179u2 implements G7.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final G7.c f18943A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final G7.c f18944A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final G7.c f18945B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final G7.c f18946B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final G7.c f18947C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final G7.c f18948C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final G7.c f18949D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final G7.c f18950D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final G7.c f18951E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final G7.c f18952E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final G7.c f18953F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final G7.c f18954F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final G7.c f18955G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final G7.c f18956G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final G7.c f18957H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final G7.c f18958H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final G7.c f18959I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final G7.c f18960I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final G7.c f18961J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final G7.c f18962J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final G7.c f18963K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final G7.c f18964K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final G7.c f18965L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final G7.c f18966L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final G7.c f18967M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final G7.c f18968M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final G7.c f18969N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final G7.c f18970N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final G7.c f18971O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final G7.c f18972O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final G7.c f18973P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public static final G7.c f18974P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final G7.c f18975Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final G7.c f18976Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final G7.c f18977R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final G7.c f18978R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final G7.c f18979S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public static final G7.c f18980S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final G7.c f18981T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public static final G7.c f18982T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final G7.c f18983U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final G7.c f18984U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final G7.c f18985V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final G7.c f18986V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final G7.c f18987W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final G7.c f18988W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final G7.c f18989X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final G7.c f18990X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final G7.c f18991Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public static final G7.c f18992Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final G7.c f18993Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public static final G7.c f18994Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2179u2 f18995a = new C2179u2();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final G7.c f18996a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final G7.c f18997a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f18998b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final G7.c f18999b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final G7.c f19000b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f19001c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final G7.c f19002c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final G7.c f19003c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f19004d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final G7.c f19005d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final G7.c f19006d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f19007e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final G7.c f19008e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final G7.c f19009e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G7.c f19010f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final G7.c f19011f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final G7.c f19012f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f19013g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final G7.c f19014g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final G7.c f19015g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f19016h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final G7.c f19017h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final G7.c f19018h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G7.c f19019i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final G7.c f19020i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final G7.c f19021i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G7.c f19022j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final G7.c f19023j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final G7.c f19024j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G7.c f19025k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final G7.c f19026k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final G7.c f19027k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G7.c f19028l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final G7.c f19029l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final G7.c f19030l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final G7.c f19031m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final G7.c f19032m0;
    public static final G7.c m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final G7.c f19033n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final G7.c f19034n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final G7.c f19035n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final G7.c f19036o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final G7.c f19037o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final G7.c f19038o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final G7.c f19039p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final G7.c f19040p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final G7.c f19041p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final G7.c f19042q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final G7.c f19043q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final G7.c f19044q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final G7.c f19045r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final G7.c f19046r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final G7.c f19047r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final G7.c f19048s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final G7.c f19049s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final G7.c f19050s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final G7.c f19051t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final G7.c f19052t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final G7.c f19053t1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final G7.c f19054u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final G7.c f19055u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final G7.c f19056u1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final G7.c f19057v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final G7.c f19058v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final G7.c f19059v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final G7.c f19060w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final G7.c f19061w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final G7.c f19062w1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final G7.c f19063x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final G7.c f19064x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final G7.c f19065x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final G7.c f19066y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final G7.c f19067y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final G7.c f19068y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final G7.c f19069z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final G7.c f19070z0;

    static {
        G7.c.b bVar = new G7.c.b("systemInfo");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f18998b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b(Constants.EVENT_NAME);
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f19001c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("isThickClient");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 37;
        f19004d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
        G7.c.b bVar4 = new G7.c.b("clientType");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 61;
        f19007e = androidx.camera.camera2.pipe.internal.j.h(c2203x4, bVar4);
        G7.c.b bVar5 = new G7.c.b("modelDownloadLogEvent");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 3;
        f19010f = androidx.camera.camera2.pipe.internal.j.h(c2203x5, bVar5);
        G7.c.b bVar6 = new G7.c.b("customModelLoadLogEvent");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 20;
        f19013g = androidx.camera.camera2.pipe.internal.j.h(c2203x6, bVar6);
        G7.c.b bVar7 = new G7.c.b("customModelInferenceLogEvent");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 4;
        f19016h = androidx.camera.camera2.pipe.internal.j.h(c2203x7, bVar7);
        G7.c.b bVar8 = new G7.c.b("customModelCreateLogEvent");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 29;
        f19019i = androidx.camera.camera2.pipe.internal.j.h(c2203x8, bVar8);
        G7.c.b bVar9 = new G7.c.b("onDeviceFaceDetectionLogEvent");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 5;
        f19022j = androidx.camera.camera2.pipe.internal.j.h(c2203x9, bVar9);
        G7.c.b bVar10 = new G7.c.b("onDeviceFaceLoadLogEvent");
        C2203x c2203x10 = new C2203x();
        c2203x10.f19104a = 59;
        f19025k = androidx.camera.camera2.pipe.internal.j.h(c2203x10, bVar10);
        G7.c.b bVar11 = new G7.c.b("onDeviceTextDetectionLogEvent");
        C2203x c2203x11 = new C2203x();
        c2203x11.f19104a = 6;
        f19028l = androidx.camera.camera2.pipe.internal.j.h(c2203x11, bVar11);
        G7.c.b bVar12 = new G7.c.b("onDeviceTextDetectionLoadLogEvent");
        C2203x c2203x12 = new C2203x();
        c2203x12.f19104a = 79;
        f19031m = androidx.camera.camera2.pipe.internal.j.h(c2203x12, bVar12);
        G7.c.b bVar13 = new G7.c.b("onDeviceBarcodeDetectionLogEvent");
        C2203x c2203x13 = new C2203x();
        c2203x13.f19104a = 7;
        f19033n = androidx.camera.camera2.pipe.internal.j.h(c2203x13, bVar13);
        G7.c.b bVar14 = new G7.c.b("onDeviceBarcodeLoadLogEvent");
        C2203x c2203x14 = new C2203x();
        c2203x14.f19104a = 58;
        f19036o = androidx.camera.camera2.pipe.internal.j.h(c2203x14, bVar14);
        G7.c.b bVar15 = new G7.c.b("onDeviceImageLabelCreateLogEvent");
        C2203x c2203x15 = new C2203x();
        c2203x15.f19104a = 48;
        f19039p = androidx.camera.camera2.pipe.internal.j.h(c2203x15, bVar15);
        G7.c.b bVar16 = new G7.c.b("onDeviceImageLabelLoadLogEvent");
        C2203x c2203x16 = new C2203x();
        c2203x16.f19104a = 49;
        f19042q = androidx.camera.camera2.pipe.internal.j.h(c2203x16, bVar16);
        G7.c.b bVar17 = new G7.c.b("onDeviceImageLabelDetectionLogEvent");
        C2203x c2203x17 = new C2203x();
        c2203x17.f19104a = 18;
        f19045r = androidx.camera.camera2.pipe.internal.j.h(c2203x17, bVar17);
        G7.c.b bVar18 = new G7.c.b("onDeviceObjectCreateLogEvent");
        C2203x c2203x18 = new C2203x();
        c2203x18.f19104a = 26;
        f19048s = androidx.camera.camera2.pipe.internal.j.h(c2203x18, bVar18);
        G7.c.b bVar19 = new G7.c.b("onDeviceObjectLoadLogEvent");
        C2203x c2203x19 = new C2203x();
        c2203x19.f19104a = 27;
        f19051t = androidx.camera.camera2.pipe.internal.j.h(c2203x19, bVar19);
        G7.c.b bVar20 = new G7.c.b("onDeviceObjectInferenceLogEvent");
        C2203x c2203x20 = new C2203x();
        c2203x20.f19104a = 28;
        f19054u = androidx.camera.camera2.pipe.internal.j.h(c2203x20, bVar20);
        G7.c.b bVar21 = new G7.c.b("onDevicePoseDetectionLogEvent");
        C2203x c2203x21 = new C2203x();
        c2203x21.f19104a = 44;
        f19057v = androidx.camera.camera2.pipe.internal.j.h(c2203x21, bVar21);
        G7.c.b bVar22 = new G7.c.b("onDeviceSegmentationLogEvent");
        C2203x c2203x22 = new C2203x();
        c2203x22.f19104a = 45;
        f19060w = androidx.camera.camera2.pipe.internal.j.h(c2203x22, bVar22);
        G7.c.b bVar23 = new G7.c.b("onDeviceSmartReplyLogEvent");
        C2203x c2203x23 = new C2203x();
        c2203x23.f19104a = 19;
        f19063x = androidx.camera.camera2.pipe.internal.j.h(c2203x23, bVar23);
        G7.c.b bVar24 = new G7.c.b("onDeviceLanguageIdentificationLogEvent");
        C2203x c2203x24 = new C2203x();
        c2203x24.f19104a = 21;
        f19066y = androidx.camera.camera2.pipe.internal.j.h(c2203x24, bVar24);
        G7.c.b bVar25 = new G7.c.b("onDeviceTranslationLogEvent");
        C2203x c2203x25 = new C2203x();
        c2203x25.f19104a = 22;
        f19069z = androidx.camera.camera2.pipe.internal.j.h(c2203x25, bVar25);
        G7.c.b bVar26 = new G7.c.b("cloudFaceDetectionLogEvent");
        C2203x c2203x26 = new C2203x();
        c2203x26.f19104a = 8;
        f18943A = androidx.camera.camera2.pipe.internal.j.h(c2203x26, bVar26);
        G7.c.b bVar27 = new G7.c.b("cloudCropHintDetectionLogEvent");
        C2203x c2203x27 = new C2203x();
        c2203x27.f19104a = 9;
        f18945B = androidx.camera.camera2.pipe.internal.j.h(c2203x27, bVar27);
        G7.c.b bVar28 = new G7.c.b("cloudDocumentTextDetectionLogEvent");
        C2203x c2203x28 = new C2203x();
        c2203x28.f19104a = 10;
        f18947C = androidx.camera.camera2.pipe.internal.j.h(c2203x28, bVar28);
        G7.c.b bVar29 = new G7.c.b("cloudImagePropertiesDetectionLogEvent");
        C2203x c2203x29 = new C2203x();
        c2203x29.f19104a = 11;
        f18949D = androidx.camera.camera2.pipe.internal.j.h(c2203x29, bVar29);
        G7.c.b bVar30 = new G7.c.b("cloudImageLabelDetectionLogEvent");
        C2203x c2203x30 = new C2203x();
        c2203x30.f19104a = 12;
        f18951E = androidx.camera.camera2.pipe.internal.j.h(c2203x30, bVar30);
        G7.c.b bVar31 = new G7.c.b("cloudLandmarkDetectionLogEvent");
        C2203x c2203x31 = new C2203x();
        c2203x31.f19104a = 13;
        f18953F = androidx.camera.camera2.pipe.internal.j.h(c2203x31, bVar31);
        G7.c.b bVar32 = new G7.c.b("cloudLogoDetectionLogEvent");
        C2203x c2203x32 = new C2203x();
        c2203x32.f19104a = 14;
        f18955G = androidx.camera.camera2.pipe.internal.j.h(c2203x32, bVar32);
        G7.c.b bVar33 = new G7.c.b("cloudSafeSearchDetectionLogEvent");
        C2203x c2203x33 = new C2203x();
        c2203x33.f19104a = 15;
        f18957H = androidx.camera.camera2.pipe.internal.j.h(c2203x33, bVar33);
        G7.c.b bVar34 = new G7.c.b("cloudTextDetectionLogEvent");
        C2203x c2203x34 = new C2203x();
        c2203x34.f19104a = 16;
        f18959I = androidx.camera.camera2.pipe.internal.j.h(c2203x34, bVar34);
        G7.c.b bVar35 = new G7.c.b("cloudWebSearchDetectionLogEvent");
        C2203x c2203x35 = new C2203x();
        c2203x35.f19104a = 17;
        f18961J = androidx.camera.camera2.pipe.internal.j.h(c2203x35, bVar35);
        G7.c.b bVar36 = new G7.c.b("automlImageLabelingCreateLogEvent");
        C2203x c2203x36 = new C2203x();
        c2203x36.f19104a = 23;
        f18963K = androidx.camera.camera2.pipe.internal.j.h(c2203x36, bVar36);
        G7.c.b bVar37 = new G7.c.b("automlImageLabelingLoadLogEvent");
        C2203x c2203x37 = new C2203x();
        c2203x37.f19104a = 24;
        f18965L = androidx.camera.camera2.pipe.internal.j.h(c2203x37, bVar37);
        G7.c.b bVar38 = new G7.c.b("automlImageLabelingInferenceLogEvent");
        C2203x c2203x38 = new C2203x();
        c2203x38.f19104a = 25;
        f18967M = androidx.camera.camera2.pipe.internal.j.h(c2203x38, bVar38);
        G7.c.b bVar39 = new G7.c.b("isModelDownloadedLogEvent");
        C2203x c2203x39 = new C2203x();
        c2203x39.f19104a = 39;
        f18969N = androidx.camera.camera2.pipe.internal.j.h(c2203x39, bVar39);
        G7.c.b bVar40 = new G7.c.b("deleteModelLogEvent");
        C2203x c2203x40 = new C2203x();
        c2203x40.f19104a = 40;
        f18971O = androidx.camera.camera2.pipe.internal.j.h(c2203x40, bVar40);
        G7.c.b bVar41 = new G7.c.b("aggregatedAutomlImageLabelingInferenceLogEvent");
        C2203x c2203x41 = new C2203x();
        c2203x41.f19104a = 30;
        f18973P = androidx.camera.camera2.pipe.internal.j.h(c2203x41, bVar41);
        G7.c.b bVar42 = new G7.c.b("aggregatedCustomModelInferenceLogEvent");
        C2203x c2203x42 = new C2203x();
        c2203x42.f19104a = 31;
        f18975Q = androidx.camera.camera2.pipe.internal.j.h(c2203x42, bVar42);
        G7.c.b bVar43 = new G7.c.b("aggregatedOnDeviceFaceDetectionLogEvent");
        C2203x c2203x43 = new C2203x();
        c2203x43.f19104a = 32;
        f18977R = androidx.camera.camera2.pipe.internal.j.h(c2203x43, bVar43);
        G7.c.b bVar44 = new G7.c.b("aggregatedOnDeviceBarcodeDetectionLogEvent");
        C2203x c2203x44 = new C2203x();
        c2203x44.f19104a = 33;
        f18979S = androidx.camera.camera2.pipe.internal.j.h(c2203x44, bVar44);
        G7.c.b bVar45 = new G7.c.b("aggregatedOnDeviceImageLabelDetectionLogEvent");
        C2203x c2203x45 = new C2203x();
        c2203x45.f19104a = 34;
        f18981T = androidx.camera.camera2.pipe.internal.j.h(c2203x45, bVar45);
        G7.c.b bVar46 = new G7.c.b("aggregatedOnDeviceObjectInferenceLogEvent");
        C2203x c2203x46 = new C2203x();
        c2203x46.f19104a = 35;
        f18983U = androidx.camera.camera2.pipe.internal.j.h(c2203x46, bVar46);
        G7.c.b bVar47 = new G7.c.b("aggregatedOnDeviceTextDetectionLogEvent");
        C2203x c2203x47 = new C2203x();
        c2203x47.f19104a = 36;
        f18985V = androidx.camera.camera2.pipe.internal.j.h(c2203x47, bVar47);
        G7.c.b bVar48 = new G7.c.b("aggregatedOnDevicePoseDetectionLogEvent");
        C2203x c2203x48 = new C2203x();
        c2203x48.f19104a = 46;
        f18987W = androidx.camera.camera2.pipe.internal.j.h(c2203x48, bVar48);
        G7.c.b bVar49 = new G7.c.b("aggregatedOnDeviceSegmentationLogEvent");
        C2203x c2203x49 = new C2203x();
        c2203x49.f19104a = 47;
        f18989X = androidx.camera.camera2.pipe.internal.j.h(c2203x49, bVar49);
        G7.c.b bVar50 = new G7.c.b("pipelineAccelerationInferenceEvents");
        C2203x c2203x50 = new C2203x();
        c2203x50.f19104a = 69;
        f18991Y = androidx.camera.camera2.pipe.internal.j.h(c2203x50, bVar50);
        G7.c.b bVar51 = new G7.c.b("remoteConfigLogEvent");
        C2203x c2203x51 = new C2203x();
        c2203x51.f19104a = 42;
        f18993Z = androidx.camera.camera2.pipe.internal.j.h(c2203x51, bVar51);
        G7.c.b bVar52 = new G7.c.b("inputImageConstructionLogEvent");
        C2203x c2203x52 = new C2203x();
        c2203x52.f19104a = 50;
        f18996a0 = androidx.camera.camera2.pipe.internal.j.h(c2203x52, bVar52);
        G7.c.b bVar53 = new G7.c.b("leakedHandleEvent");
        C2203x c2203x53 = new C2203x();
        c2203x53.f19104a = 51;
        f18999b0 = androidx.camera.camera2.pipe.internal.j.h(c2203x53, bVar53);
        G7.c.b bVar54 = new G7.c.b("cameraSourceLogEvent");
        C2203x c2203x54 = new C2203x();
        c2203x54.f19104a = 52;
        f19002c0 = androidx.camera.camera2.pipe.internal.j.h(c2203x54, bVar54);
        G7.c.b bVar55 = new G7.c.b("imageLabelOptionalModuleLogEvent");
        C2203x c2203x55 = new C2203x();
        c2203x55.f19104a = 53;
        f19005d0 = androidx.camera.camera2.pipe.internal.j.h(c2203x55, bVar55);
        G7.c.b bVar56 = new G7.c.b("languageIdentificationOptionalModuleLogEvent");
        C2203x c2203x56 = new C2203x();
        c2203x56.f19104a = 54;
        f19008e0 = androidx.camera.camera2.pipe.internal.j.h(c2203x56, bVar56);
        G7.c.b bVar57 = new G7.c.b("faceDetectionOptionalModuleLogEvent");
        C2203x c2203x57 = new C2203x();
        c2203x57.f19104a = 60;
        f19011f0 = androidx.camera.camera2.pipe.internal.j.h(c2203x57, bVar57);
        G7.c.b bVar58 = new G7.c.b("documentDetectionOptionalModuleLogEvent");
        C2203x c2203x58 = new C2203x();
        c2203x58.f19104a = 85;
        f19014g0 = androidx.camera.camera2.pipe.internal.j.h(c2203x58, bVar58);
        G7.c.b bVar59 = new G7.c.b("documentCroppingOptionalModuleLogEvent");
        C2203x c2203x59 = new C2203x();
        c2203x59.f19104a = 86;
        f19017h0 = androidx.camera.camera2.pipe.internal.j.h(c2203x59, bVar59);
        G7.c.b bVar60 = new G7.c.b("documentEnhancementOptionalModuleLogEvent");
        C2203x c2203x60 = new C2203x();
        c2203x60.f19104a = 87;
        f19020i0 = androidx.camera.camera2.pipe.internal.j.h(c2203x60, bVar60);
        G7.c.b bVar61 = new G7.c.b("nlClassifierOptionalModuleLogEvent");
        C2203x c2203x61 = new C2203x();
        c2203x61.f19104a = 55;
        f19023j0 = androidx.camera.camera2.pipe.internal.j.h(c2203x61, bVar61);
        G7.c.b bVar62 = new G7.c.b("nlClassifierClientLibraryLogEvent");
        C2203x c2203x62 = new C2203x();
        c2203x62.f19104a = 56;
        f19026k0 = androidx.camera.camera2.pipe.internal.j.h(c2203x62, bVar62);
        G7.c.b bVar63 = new G7.c.b("accelerationAllowlistLogEvent");
        C2203x c2203x63 = new C2203x();
        c2203x63.f19104a = 57;
        f19029l0 = androidx.camera.camera2.pipe.internal.j.h(c2203x63, bVar63);
        G7.c.b bVar64 = new G7.c.b("toxicityDetectionCreateEvent");
        C2203x c2203x64 = new C2203x();
        c2203x64.f19104a = 62;
        f19032m0 = androidx.camera.camera2.pipe.internal.j.h(c2203x64, bVar64);
        G7.c.b bVar65 = new G7.c.b("toxicityDetectionLoadEvent");
        C2203x c2203x65 = new C2203x();
        c2203x65.f19104a = 63;
        f19034n0 = androidx.camera.camera2.pipe.internal.j.h(c2203x65, bVar65);
        G7.c.b bVar66 = new G7.c.b("toxicityDetectionInferenceEvent");
        C2203x c2203x66 = new C2203x();
        c2203x66.f19104a = 64;
        f19037o0 = androidx.camera.camera2.pipe.internal.j.h(c2203x66, bVar66);
        G7.c.b bVar67 = new G7.c.b("barcodeDetectionOptionalModuleLogEvent");
        C2203x c2203x67 = new C2203x();
        c2203x67.f19104a = 65;
        f19040p0 = androidx.camera.camera2.pipe.internal.j.h(c2203x67, bVar67);
        G7.c.b bVar68 = new G7.c.b("customImageLabelOptionalModuleLogEvent");
        C2203x c2203x68 = new C2203x();
        c2203x68.f19104a = 66;
        f19043q0 = androidx.camera.camera2.pipe.internal.j.h(c2203x68, bVar68);
        G7.c.b bVar69 = new G7.c.b("codeScannerScanApiEvent");
        C2203x c2203x69 = new C2203x();
        c2203x69.f19104a = 67;
        f19046r0 = androidx.camera.camera2.pipe.internal.j.h(c2203x69, bVar69);
        G7.c.b bVar70 = new G7.c.b("codeScannerOptionalModuleEvent");
        C2203x c2203x70 = new C2203x();
        c2203x70.f19104a = 68;
        f19049s0 = androidx.camera.camera2.pipe.internal.j.h(c2203x70, bVar70);
        G7.c.b bVar71 = new G7.c.b("onDeviceExplicitContentCreateLogEvent");
        C2203x c2203x71 = new C2203x();
        c2203x71.f19104a = 70;
        f19052t0 = androidx.camera.camera2.pipe.internal.j.h(c2203x71, bVar71);
        G7.c.b bVar72 = new G7.c.b("onDeviceExplicitContentLoadLogEvent");
        C2203x c2203x72 = new C2203x();
        c2203x72.f19104a = 71;
        f19055u0 = androidx.camera.camera2.pipe.internal.j.h(c2203x72, bVar72);
        G7.c.b bVar73 = new G7.c.b("onDeviceExplicitContentInferenceLogEvent");
        C2203x c2203x73 = new C2203x();
        c2203x73.f19104a = 72;
        f19058v0 = androidx.camera.camera2.pipe.internal.j.h(c2203x73, bVar73);
        G7.c.b bVar74 = new G7.c.b("aggregatedOnDeviceExplicitContentLogEvent");
        C2203x c2203x74 = new C2203x();
        c2203x74.f19104a = 73;
        f19061w0 = androidx.camera.camera2.pipe.internal.j.h(c2203x74, bVar74);
        G7.c.b bVar75 = new G7.c.b("onDeviceFaceMeshCreateLogEvent");
        C2203x c2203x75 = new C2203x();
        c2203x75.f19104a = 74;
        f19064x0 = androidx.camera.camera2.pipe.internal.j.h(c2203x75, bVar75);
        G7.c.b bVar76 = new G7.c.b("onDeviceFaceMeshLoadLogEvent");
        C2203x c2203x76 = new C2203x();
        c2203x76.f19104a = 75;
        f19067y0 = androidx.camera.camera2.pipe.internal.j.h(c2203x76, bVar76);
        G7.c.b bVar77 = new G7.c.b("onDeviceFaceMeshLogEvent");
        C2203x c2203x77 = new C2203x();
        c2203x77.f19104a = 76;
        f19070z0 = androidx.camera.camera2.pipe.internal.j.h(c2203x77, bVar77);
        G7.c.b bVar78 = new G7.c.b("aggregatedOnDeviceFaceMeshLogEvent");
        C2203x c2203x78 = new C2203x();
        c2203x78.f19104a = 77;
        f18944A0 = androidx.camera.camera2.pipe.internal.j.h(c2203x78, bVar78);
        G7.c.b bVar79 = new G7.c.b("smartReplyOptionalModuleLogEvent");
        C2203x c2203x79 = new C2203x();
        c2203x79.f19104a = 78;
        f18946B0 = androidx.camera.camera2.pipe.internal.j.h(c2203x79, bVar79);
        G7.c.b bVar80 = new G7.c.b("textDetectionOptionalModuleLogEvent");
        C2203x c2203x80 = new C2203x();
        c2203x80.f19104a = 80;
        f18948C0 = androidx.camera.camera2.pipe.internal.j.h(c2203x80, bVar80);
        G7.c.b bVar81 = new G7.c.b("onDeviceImageQualityAnalysisCreateLogEvent");
        C2203x c2203x81 = new C2203x();
        c2203x81.f19104a = 81;
        f18950D0 = androidx.camera.camera2.pipe.internal.j.h(c2203x81, bVar81);
        G7.c.b bVar82 = new G7.c.b("onDeviceImageQualityAnalysisLoadLogEvent");
        C2203x c2203x82 = new C2203x();
        c2203x82.f19104a = 82;
        f18952E0 = androidx.camera.camera2.pipe.internal.j.h(c2203x82, bVar82);
        G7.c.b bVar83 = new G7.c.b("onDeviceImageQualityAnalysisLogEvent");
        C2203x c2203x83 = new C2203x();
        c2203x83.f19104a = 83;
        f18954F0 = androidx.camera.camera2.pipe.internal.j.h(c2203x83, bVar83);
        G7.c.b bVar84 = new G7.c.b("aggregatedOnDeviceImageQualityAnalysisLogEvent");
        C2203x c2203x84 = new C2203x();
        c2203x84.f19104a = 84;
        f18956G0 = androidx.camera.camera2.pipe.internal.j.h(c2203x84, bVar84);
        G7.c.b bVar85 = new G7.c.b("imageQualityAnalysisOptionalModuleLogEvent");
        C2203x c2203x85 = new C2203x();
        c2203x85.f19104a = 88;
        f18958H0 = androidx.camera.camera2.pipe.internal.j.h(c2203x85, bVar85);
        G7.c.b bVar86 = new G7.c.b("imageCaptioningOptionalModuleLogEvent");
        C2203x c2203x86 = new C2203x();
        c2203x86.f19104a = 89;
        f18960I0 = androidx.camera.camera2.pipe.internal.j.h(c2203x86, bVar86);
        G7.c.b bVar87 = new G7.c.b("onDeviceImageCaptioningCreateLogEvent");
        C2203x c2203x87 = new C2203x();
        c2203x87.f19104a = 90;
        f18962J0 = androidx.camera.camera2.pipe.internal.j.h(c2203x87, bVar87);
        G7.c.b bVar88 = new G7.c.b("onDeviceImageCaptioningLoadLogEvent");
        C2203x c2203x88 = new C2203x();
        c2203x88.f19104a = 91;
        f18964K0 = androidx.camera.camera2.pipe.internal.j.h(c2203x88, bVar88);
        G7.c.b bVar89 = new G7.c.b("onDeviceImageCaptioningInferenceLogEvent");
        C2203x c2203x89 = new C2203x();
        c2203x89.f19104a = 92;
        f18966L0 = androidx.camera.camera2.pipe.internal.j.h(c2203x89, bVar89);
        G7.c.b bVar90 = new G7.c.b("aggregatedOnDeviceImageCaptioningInferenceLogEvent");
        C2203x c2203x90 = new C2203x();
        c2203x90.f19104a = 93;
        f18968M0 = androidx.camera.camera2.pipe.internal.j.h(c2203x90, bVar90);
        G7.c.b bVar91 = new G7.c.b("onDeviceDocumentDetectionCreateLogEvent");
        C2203x c2203x91 = new C2203x();
        c2203x91.f19104a = 94;
        f18970N0 = androidx.camera.camera2.pipe.internal.j.h(c2203x91, bVar91);
        G7.c.b bVar92 = new G7.c.b("onDeviceDocumentDetectionLoadLogEvent");
        C2203x c2203x92 = new C2203x();
        c2203x92.f19104a = 95;
        f18972O0 = androidx.camera.camera2.pipe.internal.j.h(c2203x92, bVar92);
        G7.c.b bVar93 = new G7.c.b("onDeviceDocumentDetectionLogEvent");
        C2203x c2203x93 = new C2203x();
        c2203x93.f19104a = 96;
        f18974P0 = androidx.camera.camera2.pipe.internal.j.h(c2203x93, bVar93);
        G7.c.b bVar94 = new G7.c.b("aggregatedOnDeviceDocumentDetectionLogEvent");
        C2203x c2203x94 = new C2203x();
        c2203x94.f19104a = 97;
        f18976Q0 = androidx.camera.camera2.pipe.internal.j.h(c2203x94, bVar94);
        G7.c.b bVar95 = new G7.c.b("onDeviceDocumentCroppingCreateLogEvent");
        C2203x c2203x95 = new C2203x();
        c2203x95.f19104a = 98;
        f18978R0 = androidx.camera.camera2.pipe.internal.j.h(c2203x95, bVar95);
        G7.c.b bVar96 = new G7.c.b("onDeviceDocumentCroppingLoadLogEvent");
        C2203x c2203x96 = new C2203x();
        c2203x96.f19104a = 99;
        f18980S0 = androidx.camera.camera2.pipe.internal.j.h(c2203x96, bVar96);
        G7.c.b bVar97 = new G7.c.b("onDeviceDocumentCroppingLogEvent");
        C2203x c2203x97 = new C2203x();
        c2203x97.f19104a = 100;
        f18982T0 = androidx.camera.camera2.pipe.internal.j.h(c2203x97, bVar97);
        G7.c.b bVar98 = new G7.c.b("aggregatedOnDeviceDocumentCroppingLogEvent");
        C2203x c2203x98 = new C2203x();
        c2203x98.f19104a = 101;
        f18984U0 = androidx.camera.camera2.pipe.internal.j.h(c2203x98, bVar98);
        G7.c.b bVar99 = new G7.c.b("onDeviceDocumentEnhancementCreateLogEvent");
        C2203x c2203x99 = new C2203x();
        c2203x99.f19104a = MlKitException.MODEL_HASH_MISMATCH;
        f18986V0 = androidx.camera.camera2.pipe.internal.j.h(c2203x99, bVar99);
        G7.c.b bVar100 = new G7.c.b("onDeviceDocumentEnhancementLoadLogEvent");
        C2203x c2203x100 = new C2203x();
        c2203x100.f19104a = 103;
        f18988W0 = androidx.camera.camera2.pipe.internal.j.h(c2203x100, bVar100);
        G7.c.b bVar101 = new G7.c.b("onDeviceDocumentEnhancementLogEvent");
        C2203x c2203x101 = new C2203x();
        c2203x101.f19104a = 104;
        f18990X0 = androidx.camera.camera2.pipe.internal.j.h(c2203x101, bVar101);
        G7.c.b bVar102 = new G7.c.b("aggregatedOnDeviceDocumentEnhancementLogEvent");
        C2203x c2203x102 = new C2203x();
        c2203x102.f19104a = 105;
        f18992Y0 = androidx.camera.camera2.pipe.internal.j.h(c2203x102, bVar102);
        G7.c.b bVar103 = new G7.c.b("scannerAutoZoomEvent");
        C2203x c2203x103 = new C2203x();
        c2203x103.f19104a = 106;
        f18994Z0 = androidx.camera.camera2.pipe.internal.j.h(c2203x103, bVar103);
        G7.c.b bVar104 = new G7.c.b("lowLightAutoExposureComputationEvent");
        C2203x c2203x104 = new C2203x();
        c2203x104.f19104a = 107;
        f18997a1 = androidx.camera.camera2.pipe.internal.j.h(c2203x104, bVar104);
        G7.c.b bVar105 = new G7.c.b("lowLightFrameProcessEvent");
        C2203x c2203x105 = new C2203x();
        c2203x105.f19104a = 108;
        f19000b1 = androidx.camera.camera2.pipe.internal.j.h(c2203x105, bVar105);
        G7.c.b bVar106 = new G7.c.b("lowLightSceneDetectionEvent");
        C2203x c2203x106 = new C2203x();
        c2203x106.f19104a = 109;
        f19003c1 = androidx.camera.camera2.pipe.internal.j.h(c2203x106, bVar106);
        G7.c.b bVar107 = new G7.c.b("onDeviceStainRemovalLogEvent");
        C2203x c2203x107 = new C2203x();
        c2203x107.f19104a = 110;
        f19006d1 = androidx.camera.camera2.pipe.internal.j.h(c2203x107, bVar107);
        G7.c.b bVar108 = new G7.c.b("aggregatedOnDeviceStainRemovalLogEvent");
        C2203x c2203x108 = new C2203x();
        c2203x108.f19104a = 111;
        f19009e1 = androidx.camera.camera2.pipe.internal.j.h(c2203x108, bVar108);
        G7.c.b bVar109 = new G7.c.b("stainRemovalOptionalModuleLogEvent");
        C2203x c2203x109 = new C2203x();
        c2203x109.f19104a = 112;
        f19012f1 = androidx.camera.camera2.pipe.internal.j.h(c2203x109, bVar109);
        G7.c.b bVar110 = new G7.c.b("onDeviceShadowRemovalLogEvent");
        C2203x c2203x110 = new C2203x();
        c2203x110.f19104a = 113;
        f19015g1 = androidx.camera.camera2.pipe.internal.j.h(c2203x110, bVar110);
        G7.c.b bVar111 = new G7.c.b("aggregatedOnDeviceShadowRemovalLogEvent");
        C2203x c2203x111 = new C2203x();
        c2203x111.f19104a = 114;
        f19018h1 = androidx.camera.camera2.pipe.internal.j.h(c2203x111, bVar111);
        G7.c.b bVar112 = new G7.c.b("shadowRemovalOptionalModuleLogEvent");
        C2203x c2203x112 = new C2203x();
        c2203x112.f19104a = 115;
        f19021i1 = androidx.camera.camera2.pipe.internal.j.h(c2203x112, bVar112);
        G7.c.b bVar113 = new G7.c.b("onDeviceDigitalInkSegmentationLogEvent");
        C2203x c2203x113 = new C2203x();
        c2203x113.f19104a = 116;
        f19024j1 = androidx.camera.camera2.pipe.internal.j.h(c2203x113, bVar113);
        G7.c.b bVar114 = new G7.c.b("onDeviceDocumentScannerStartLogEvent");
        C2203x c2203x114 = new C2203x();
        c2203x114.f19104a = 117;
        f19027k1 = androidx.camera.camera2.pipe.internal.j.h(c2203x114, bVar114);
        G7.c.b bVar115 = new G7.c.b("onDeviceDocumentScannerFinishLogEvent");
        C2203x c2203x115 = new C2203x();
        c2203x115.f19104a = 118;
        f19030l1 = androidx.camera.camera2.pipe.internal.j.h(c2203x115, bVar115);
        G7.c.b bVar116 = new G7.c.b("onDeviceDocumentScannerUiStartLogEvent");
        C2203x c2203x116 = new C2203x();
        c2203x116.f19104a = 119;
        m1 = androidx.camera.camera2.pipe.internal.j.h(c2203x116, bVar116);
        G7.c.b bVar117 = new G7.c.b("onDeviceDocumentScannerUiFinishLogEvent");
        C2203x c2203x117 = new C2203x();
        c2203x117.f19104a = 120;
        f19035n1 = androidx.camera.camera2.pipe.internal.j.h(c2203x117, bVar117);
        G7.c.b bVar118 = new G7.c.b("documentScannerUiOptionalModuleSessionStartLogEvent");
        C2203x c2203x118 = new C2203x();
        c2203x118.f19104a = 121;
        f19038o1 = androidx.camera.camera2.pipe.internal.j.h(c2203x118, bVar118);
        G7.c.b bVar119 = new G7.c.b("documentScannerUiOptionalModuleSessionFinishLogEvent");
        C2203x c2203x119 = new C2203x();
        c2203x119.f19104a = 122;
        f19041p1 = androidx.camera.camera2.pipe.internal.j.h(c2203x119, bVar119);
        G7.c.b bVar120 = new G7.c.b("onDeviceDocumentScannerUiCreateLogEvent");
        C2203x c2203x120 = new C2203x();
        c2203x120.f19104a = 123;
        f19044q1 = androidx.camera.camera2.pipe.internal.j.h(c2203x120, bVar120);
        G7.c.b bVar121 = new G7.c.b("onDeviceSubjectSegmentationCreateLogEvent");
        C2203x c2203x121 = new C2203x();
        c2203x121.a(124);
        bVar121.b(c2203x121.b());
        f19047r1 = bVar121.a();
        G7.c.b bVarA = G7.c.a("onDeviceSubjectSegmentationLoadLogEvent");
        C2203x c2203x122 = new C2203x();
        c2203x122.a(125);
        bVarA.b(c2203x122.b());
        f19050s1 = bVarA.a();
        G7.c.b bVarA2 = G7.c.a("onDeviceSubjectSegmentationInferenceLogEvent");
        C2203x c2203x123 = new C2203x();
        c2203x123.a(WebSocketProtocol.PAYLOAD_SHORT);
        bVarA2.b(c2203x123.b());
        f19053t1 = bVarA2.a();
        G7.c.b bVarA3 = G7.c.a("aggregatedOnDeviceSubjectSegmentationLogEvent");
        C2203x c2203x124 = new C2203x();
        c2203x124.a(127);
        bVarA3.b(c2203x124.b());
        f19056u1 = bVarA3.a();
        G7.c.b bVarA4 = G7.c.a("subjectSegmentationOptionalModuleLogEvent");
        C2203x c2203x125 = new C2203x();
        c2203x125.a(128);
        bVarA4.b(c2203x125.b());
        f19059v1 = bVarA4.a();
        G7.c.b bVarA5 = G7.c.a("documentScannerUiModuleScreenViewEvent");
        C2203x c2203x126 = new C2203x();
        c2203x126.a(129);
        bVarA5.b(c2203x126.b());
        f19062w1 = bVarA5.a();
        G7.c.b bVarA6 = G7.c.a("documentScannerUiModuleScreenClickEvent");
        C2203x c2203x127 = new C2203x();
        c2203x127.a(130);
        bVarA6.b(c2203x127.b());
        f19065x1 = bVarA6.a();
        G7.c.b bVarA7 = G7.c.a("documentScannerUiModuleScreenErrorEvent");
        C2203x c2203x128 = new C2203x();
        c2203x128.a(131);
        bVarA7.b(c2203x128.b());
        f19068y1 = bVarA7.a();
    }

    private C2179u2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        F5 f10 = (F5) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f18998b, f10.f18628a);
        eVar2.add(f19001c, f10.f18629b);
        eVar2.add(f19004d, (Object) null);
        eVar2.add(f19007e, (Object) null);
        eVar2.add(f19010f, f10.f18630c);
        eVar2.add(f19013g, (Object) null);
        eVar2.add(f19016h, (Object) null);
        eVar2.add(f19019i, (Object) null);
        eVar2.add(f19022j, (Object) null);
        eVar2.add(f19025k, (Object) null);
        eVar2.add(f19028l, (Object) null);
        eVar2.add(f19031m, (Object) null);
        eVar2.add(f19033n, (Object) null);
        eVar2.add(f19036o, (Object) null);
        eVar2.add(f19039p, (Object) null);
        eVar2.add(f19042q, (Object) null);
        eVar2.add(f19045r, (Object) null);
        eVar2.add(f19048s, (Object) null);
        eVar2.add(f19051t, (Object) null);
        eVar2.add(f19054u, (Object) null);
        eVar2.add(f19057v, (Object) null);
        eVar2.add(f19060w, (Object) null);
        eVar2.add(f19063x, (Object) null);
        eVar2.add(f19066y, (Object) null);
        eVar2.add(f19069z, (Object) null);
        eVar2.add(f18943A, (Object) null);
        eVar2.add(f18945B, (Object) null);
        eVar2.add(f18947C, (Object) null);
        eVar2.add(f18949D, (Object) null);
        eVar2.add(f18951E, (Object) null);
        eVar2.add(f18953F, (Object) null);
        eVar2.add(f18955G, (Object) null);
        eVar2.add(f18957H, (Object) null);
        eVar2.add(f18959I, (Object) null);
        eVar2.add(f18961J, (Object) null);
        eVar2.add(f18963K, (Object) null);
        eVar2.add(f18965L, (Object) null);
        eVar2.add(f18967M, (Object) null);
        eVar2.add(f18969N, f10.f18631d);
        eVar2.add(f18971O, f10.f18632e);
        eVar2.add(f18973P, (Object) null);
        eVar2.add(f18975Q, (Object) null);
        eVar2.add(f18977R, (Object) null);
        eVar2.add(f18979S, (Object) null);
        eVar2.add(f18981T, (Object) null);
        eVar2.add(f18983U, (Object) null);
        eVar2.add(f18985V, (Object) null);
        eVar2.add(f18987W, (Object) null);
        eVar2.add(f18989X, (Object) null);
        eVar2.add(f18991Y, (Object) null);
        eVar2.add(f18993Z, (Object) null);
        eVar2.add(f18996a0, (Object) null);
        eVar2.add(f18999b0, f10.f18633f);
        eVar2.add(f19002c0, (Object) null);
        eVar2.add(f19005d0, (Object) null);
        eVar2.add(f19008e0, (Object) null);
        eVar2.add(f19011f0, (Object) null);
        eVar2.add(f19014g0, (Object) null);
        eVar2.add(f19017h0, (Object) null);
        eVar2.add(f19020i0, (Object) null);
        eVar2.add(f19023j0, (Object) null);
        eVar2.add(f19026k0, (Object) null);
        eVar2.add(f19029l0, (Object) null);
        eVar2.add(f19032m0, (Object) null);
        eVar2.add(f19034n0, (Object) null);
        eVar2.add(f19037o0, (Object) null);
        eVar2.add(f19040p0, (Object) null);
        eVar2.add(f19043q0, (Object) null);
        eVar2.add(f19046r0, (Object) null);
        eVar2.add(f19049s0, (Object) null);
        eVar2.add(f19052t0, (Object) null);
        eVar2.add(f19055u0, (Object) null);
        eVar2.add(f19058v0, (Object) null);
        eVar2.add(f19061w0, (Object) null);
        eVar2.add(f19064x0, (Object) null);
        eVar2.add(f19067y0, (Object) null);
        eVar2.add(f19070z0, (Object) null);
        eVar2.add(f18944A0, (Object) null);
        eVar2.add(f18946B0, (Object) null);
        eVar2.add(f18948C0, (Object) null);
        eVar2.add(f18950D0, (Object) null);
        eVar2.add(f18952E0, (Object) null);
        eVar2.add(f18954F0, (Object) null);
        eVar2.add(f18956G0, (Object) null);
        eVar2.add(f18958H0, (Object) null);
        eVar2.add(f18960I0, (Object) null);
        eVar2.add(f18962J0, (Object) null);
        eVar2.add(f18964K0, (Object) null);
        eVar2.add(f18966L0, (Object) null);
        eVar2.add(f18968M0, (Object) null);
        eVar2.add(f18970N0, (Object) null);
        eVar2.add(f18972O0, (Object) null);
        eVar2.add(f18974P0, (Object) null);
        eVar2.add(f18976Q0, (Object) null);
        eVar2.add(f18978R0, (Object) null);
        eVar2.add(f18980S0, (Object) null);
        eVar2.add(f18982T0, (Object) null);
        eVar2.add(f18984U0, (Object) null);
        eVar2.add(f18986V0, (Object) null);
        eVar2.add(f18988W0, (Object) null);
        eVar2.add(f18990X0, (Object) null);
        eVar2.add(f18992Y0, (Object) null);
        eVar2.add(f18994Z0, (Object) null);
        eVar2.add(f18997a1, (Object) null);
        eVar2.add(f19000b1, (Object) null);
        eVar2.add(f19003c1, (Object) null);
        eVar2.add(f19006d1, (Object) null);
        eVar2.add(f19009e1, (Object) null);
        eVar2.add(f19012f1, (Object) null);
        eVar2.add(f19015g1, (Object) null);
        eVar2.add(f19018h1, (Object) null);
        eVar2.add(f19021i1, (Object) null);
        eVar2.add(f19024j1, (Object) null);
        eVar2.add(f19027k1, (Object) null);
        eVar2.add(f19030l1, (Object) null);
        eVar2.add(m1, (Object) null);
        eVar2.add(f19035n1, (Object) null);
        eVar2.add(f19038o1, (Object) null);
        eVar2.add(f19041p1, (Object) null);
        eVar2.add(f19044q1, (Object) null);
        eVar2.add(f19047r1, (Object) null);
        eVar2.add(f19050s1, (Object) null);
        eVar2.add(f19053t1, (Object) null);
        eVar2.add(f19056u1, (Object) null);
        eVar2.add(f19059v1, (Object) null);
        eVar2.add(f19062w1, (Object) null);
        eVar2.add(f19065x1, (Object) null);
        eVar2.add(f19068y1, (Object) null);
    }
}
