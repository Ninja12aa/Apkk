package X2;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import e1.C1297j;
import j2.InterfaceC1469e;

/* loaded from: classes.dex */
public final class P4 implements Configurator, InterfaceC1469e {

    /* renamed from: T, reason: collision with root package name */
    public static P4 f3708T;

    /* renamed from: U, reason: collision with root package name */
    public static final P4 f3709U = new P4(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ P4 f3710V = new P4(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ P4 f3711W = new P4(3);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3712S;

    public /* synthetic */ P4(int i5) {
        this.f3712S = i5;
    }

    public static synchronized void a() {
        synchronized (P4.class) {
            if (f3708T == null) {
                f3708T = new P4(0);
            }
        }
    }

    @Override // j2.InterfaceC1469e
    public Object apply(Object obj) {
        switch (this.f3712S) {
        }
        return (byte[]) obj;
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(C0286m3.class, C0254h1.f3884a);
        encoderConfig.registerEncoder(C0287m4.class, C0291n2.f3981a);
        encoderConfig.registerEncoder(AbstractC0292n3.class, C0260i1.f3937a);
        encoderConfig.registerEncoder(AbstractC0310q3.class, C0272k1.f3944a);
        encoderConfig.registerEncoder(AbstractC0298o3.class, C0266j1.f3941a);
        encoderConfig.registerEncoder(AbstractC0304p3.class, C0278l1.f3957a);
        encoderConfig.registerEncoder(Q2.class, J0.f3673a);
        encoderConfig.registerEncoder(P2.class, I0.f3665a);
        encoderConfig.registerEncoder(AbstractC0238e3.class, C0212a1.f3769a);
        encoderConfig.registerEncoder(AbstractC0251g4.class, C0243f2.f3812a);
        encoderConfig.registerEncoder(O2.class, H0.f3662a);
        encoderConfig.registerEncoder(N2.class, G0.f3660a);
        encoderConfig.registerEncoder(AbstractC0363z3.class, C0343w1.f4020a);
        encoderConfig.registerEncoder(G4.class, U0.f3733a);
        encoderConfig.registerEncoder(AbstractC0220b3.class, X0.f3749a);
        encoderConfig.registerEncoder(Y2.class, T0.f3729a);
        encoderConfig.registerEncoder(A3.class, C0349x1.f4023a);
        encoderConfig.registerEncoder(AbstractC0239e4.class, C0225c2.f3793a);
        encoderConfig.registerEncoder(AbstractC0245f4.class, C0231d2.f3798a);
        encoderConfig.registerEncoder(AbstractC0233d4.class, C0219b2.f3783a);
        encoderConfig.registerEncoder(AbstractC0333u3.class, C0313r1.f4005a);
        encoderConfig.registerEncoder(F4.class, C0307q0.f4001a);
        encoderConfig.registerEncoder(AbstractC0339v3.class, C0319s1.f4008a);
        encoderConfig.registerEncoder(I3.class, F1.f3659a);
        encoderConfig.registerEncoder(L3.class, I1.f3666a);
        encoderConfig.registerEncoder(K3.class, H1.f3663a);
        encoderConfig.registerEncoder(J3.class, G1.f3661a);
        encoderConfig.registerEncoder(T3.class, R1.f3720a);
        encoderConfig.registerEncoder(U3.class, S1.f3726a);
        encoderConfig.registerEncoder(W3.class, U1.f3734a);
        encoderConfig.registerEncoder(V3.class, T1.f3730a);
        encoderConfig.registerEncoder(AbstractC0327t3.class, C0308q1.f4002a);
        encoderConfig.registerEncoder(X3.class, V1.f3740a);
        encoderConfig.registerEncoder(Y3.class, W1.f3744a);
        encoderConfig.registerEncoder(Z3.class, X1.f3750a);
        encoderConfig.registerEncoder(AbstractC0215a4.class, Y1.f3755a);
        encoderConfig.registerEncoder(AbstractC0227c4.class, Z1.f3761a);
        encoderConfig.registerEncoder(AbstractC0221b4.class, C0213a2.f3770a);
        encoderConfig.registerEncoder(S3.class, N1.f3698a);
        encoderConfig.registerEncoder(AbstractC0268j3.class, C0242f1.f3811a);
        encoderConfig.registerEncoder(Q3.class, P1.f3707a);
        encoderConfig.registerEncoder(P3.class, O1.f3703a);
        encoderConfig.registerEncoder(R3.class, Q1.f3715a);
        encoderConfig.registerEncoder(C1297j.class, C0237e2.f3801a);
        encoderConfig.registerEncoder(AbstractC0322s4.class, C0326t2.f4012a);
        encoderConfig.registerEncoder(C2.class, C0336v0.f4016a);
        encoderConfig.registerEncoder(A2.class, C0324t0.f4010a);
        encoderConfig.registerEncoder(AbstractC0362z2.class, C0318s0.f4007a);
        encoderConfig.registerEncoder(B2.class, C0330u0.f4013a);
        encoderConfig.registerEncoder(E2.class, C0348x0.f4022a);
        encoderConfig.registerEncoder(D2.class, C0342w0.f4019a);
        encoderConfig.registerEncoder(F2.class, C0354y0.f4024a);
        encoderConfig.registerEncoder(G2.class, C0360z0.f4027a);
        encoderConfig.registerEncoder(H2.class, A0.f3648a);
        encoderConfig.registerEncoder(I2.class, B0.f3650a);
        encoderConfig.registerEncoder(J2.class, C0.f3652a);
        encoderConfig.registerEncoder(H.class, C0283m0.f3963a);
        encoderConfig.registerEncoder(J.class, C0295o0.f3995a);
        encoderConfig.registerEncoder(I.class, C0289n0.f3979a);
        encoderConfig.registerEncoder(AbstractC0256h3.class, C0230d1.f3797a);
        encoderConfig.registerEncoder(R2.class, K0.f3676a);
        encoderConfig.registerEncoder(AbstractC0270k.class, L.f3679a);
        encoderConfig.registerEncoder(AbstractC0264j.class, M.f3683a);
        encoderConfig.registerEncoder(W2.class, Q0.f3714a);
        encoderConfig.registerEncoder(AbstractC0282m.class, N.f3696a);
        encoderConfig.registerEncoder(AbstractC0276l.class, O.f3701a);
        encoderConfig.registerEncoder(AbstractC0317s.class, U.f3732a);
        encoderConfig.registerEncoder(r.class, V.f3738a);
        encoderConfig.registerEncoder(AbstractC0294o.class, P.f3705a);
        encoderConfig.registerEncoder(AbstractC0288n.class, Q.f3713a);
        encoderConfig.registerEncoder(AbstractC0353y.class, C0211a0.f3768a);
        encoderConfig.registerEncoder(AbstractC0347x.class, C0217b0.f3781a);
        encoderConfig.registerEncoder(G4.l.class, C0235e0.f3799a);
        encoderConfig.registerEncoder(B.class, C0241f0.f3810a);
        encoderConfig.registerEncoder(G.class, C0271k0.f3943a);
        encoderConfig.registerEncoder(F.class, C0277l0.f3956a);
        encoderConfig.registerEncoder(C.class, C0247g0.f3829a);
        encoderConfig.registerEncoder(G4.v.class, C0253h0.f3845a);
        encoderConfig.registerEncoder(E.class, C0259i0.f3936a);
        encoderConfig.registerEncoder(D.class, C0265j0.f3940a);
        encoderConfig.registerEncoder(A4.class, C0261i2.f3938a);
        encoderConfig.registerEncoder(AbstractC0328t4.class, L0.f3680a);
        encoderConfig.registerEncoder(AbstractC0352x4.class, C0302p1.f3999a);
        encoderConfig.registerEncoder(AbstractC0346w4.class, C0296o1.f3996a);
        encoderConfig.registerEncoder(AbstractC0334u4.class, V0.f3739a);
        encoderConfig.registerEncoder(AbstractC0364z4.class, C0255h2.f3932a);
        encoderConfig.registerEncoder(AbstractC0358y4.class, C0249g2.f3831a);
        encoderConfig.registerEncoder(B4.class, C0267j2.f3942a);
        encoderConfig.registerEncoder(AbstractC0340v4.class, C0218b1.f3782a);
        encoderConfig.registerEncoder(E4.class, C0338v2.f4018a);
        encoderConfig.registerEncoder(D4.class, C0344w2.f4021a);
        encoderConfig.registerEncoder(C4.class, C0332u2.f4015a);
        encoderConfig.registerEncoder(AbstractC0257h4.class, C0273k2.f3945a);
        encoderConfig.registerEncoder(C0250g3.class, C0224c1.f3785a);
        encoderConfig.registerEncoder(AbstractC0274k3.class, C0248g1.f3830a);
        encoderConfig.registerEncoder(AbstractC0356y2.class, C0312r0.f4004a);
        encoderConfig.registerEncoder(AbstractC0226c3.class, Y0.f3754a);
        encoderConfig.registerEncoder(AbstractC0262i3.class, C0236e1.f3800a);
        encoderConfig.registerEncoder(X2.class, R0.f3719a);
        encoderConfig.registerEncoder(T2.class, N0.f3697a);
        encoderConfig.registerEncoder(U2.class, O0.f3702a);
        encoderConfig.registerEncoder(S2.class, M0.f3684a);
        encoderConfig.registerEncoder(V2.class, P0.f3706a);
        encoderConfig.registerEncoder(AbstractC0321s3.class, C0290n1.f3980a);
        encoderConfig.registerEncoder(AbstractC0315r3.class, C0284m1.f3964a);
        encoderConfig.registerEncoder(AbstractC0258i.class, K.f3675a);
        encoderConfig.registerEncoder(AbstractC0305p4.class, C0309q2.f4003a);
        encoderConfig.registerEncoder(AbstractC0316r4.class, C0320s2.f4009a);
        encoderConfig.registerEncoder(AbstractC0311q4.class, C0314r2.f4006a);
        encoderConfig.registerEncoder(AbstractC0350x2.class, C0301p0.f3998a);
        encoderConfig.registerEncoder(M2.class, F0.f3658a);
        encoderConfig.registerEncoder(L2.class, E0.f3656a);
        encoderConfig.registerEncoder(K2.class, D0.f3654a);
        encoderConfig.registerEncoder(AbstractC0345w3.class, C0325t1.f4011a);
        encoderConfig.registerEncoder(AbstractC0357y3.class, C0337v1.f4017a);
        encoderConfig.registerEncoder(AbstractC0351x3.class, C0331u1.f4014a);
        encoderConfig.registerEncoder(AbstractC0306q.class, S.f3724a);
        encoderConfig.registerEncoder(AbstractC0300p.class, T.f3728a);
        encoderConfig.registerEncoder(B3.class, C0355y1.f4025a);
        encoderConfig.registerEncoder(E3.class, B1.f3651a);
        encoderConfig.registerEncoder(C3.class, C0361z1.f4028a);
        encoderConfig.registerEncoder(D3.class, A1.f3649a);
        encoderConfig.registerEncoder(AbstractC0329u.class, W.f3742a);
        encoderConfig.registerEncoder(AbstractC0323t.class, X.f3748a);
        encoderConfig.registerEncoder(AbstractC0269j4.class, C0285m2.f3965a);
        encoderConfig.registerEncoder(AbstractC0263i4.class, C0279l2.f3958a);
        encoderConfig.registerEncoder(AbstractC0293n4.class, C0297o2.f3997a);
        encoderConfig.registerEncoder(AbstractC0299o4.class, C0303p2.f4000a);
        encoderConfig.registerEncoder(M3.class, J1.f3674a);
        encoderConfig.registerEncoder(O3.class, M1.f3685a);
        encoderConfig.registerEncoder(N3.class, K1.f3677a);
        encoderConfig.registerEncoder(androidx.datastore.preferences.protobuf.m0.class, L1.f3681a);
        encoderConfig.registerEncoder(A.class, C0223c0.f3784a);
        encoderConfig.registerEncoder(AbstractC0359z.class, C0229d0.f3796a);
        encoderConfig.registerEncoder(AbstractC0232d3.class, Z0.f3760a);
        encoderConfig.registerEncoder(Z2.class, W0.f3743a);
        encoderConfig.registerEncoder(F3.class, C1.f3653a);
        encoderConfig.registerEncoder(H3.class, E1.f3657a);
        encoderConfig.registerEncoder(G3.class, D1.f3655a);
        encoderConfig.registerEncoder(AbstractC0341w.class, Y.f3753a);
        encoderConfig.registerEncoder(AbstractC0335v.class, Z.f3759a);
    }
}
