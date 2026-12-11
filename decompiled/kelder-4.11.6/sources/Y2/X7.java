package Y2;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import j2.InterfaceC1469e;
import x4.C1885b;

/* loaded from: classes.dex */
public final class X7 implements Configurator, InterfaceC1469e {

    /* renamed from: T, reason: collision with root package name */
    public static X7 f4622T;

    /* renamed from: U, reason: collision with root package name */
    public static final X7 f4623U = new X7(1);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4624S;

    public /* synthetic */ X7(int i5) {
        this.f4624S = i5;
    }

    public static synchronized void a() {
        synchronized (X7.class) {
            if (f4622T == null) {
                f4622T = new X7(0);
            }
        }
    }

    @Override // j2.InterfaceC1469e
    public Object apply(Object obj) {
        switch (this.f4624S) {
        }
        return (byte[]) obj;
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(C5.class, C0583y2.f4978a);
        encoderConfig.registerEncoder(C0525r7.class, C0540t4.f4888a);
        encoderConfig.registerEncoder(D5.class, C0592z2.f5053a);
        encoderConfig.registerEncoder(H5.class, B2.f4186a);
        encoderConfig.registerEncoder(F5.class, A2.f4174a);
        encoderConfig.registerEncoder(G5.class, C2.f4451a);
        encoderConfig.registerEncoder(W4.class, R1.f4573a);
        encoderConfig.registerEncoder(V4.class, Q1.f4569a);
        encoderConfig.registerEncoder(C0506p5.class, C0485n2.f4810a);
        encoderConfig.registerEncoder(AbstractC0418f7.class, C0397d4.f4689a);
        encoderConfig.registerEncoder(U4.class, P1.f4560a);
        encoderConfig.registerEncoder(T4.class, O1.f4555a);
        encoderConfig.registerEncoder(AbstractC0489n6.class, C0477m3.f4805a);
        encoderConfig.registerEncoder(L7.class, C0413f2.f4699a);
        encoderConfig.registerEncoder(C0470l5.class, C0440i2.f4744a);
        encoderConfig.registerEncoder(AbstractC0443i5.class, C0404e2.f4693a);
        encoderConfig.registerEncoder(AbstractC0498o6.class, C0486n3.f4820a);
        encoderConfig.registerEncoder(C0382b7.class, C0370a4.f4640a);
        encoderConfig.registerEncoder(C0400d7.class, C0379b4.f4652a);
        encoderConfig.registerEncoder(C0373a7.class, Z3.f4632a);
        encoderConfig.registerEncoder(L5.class, I2.f4504a);
        encoderConfig.registerEncoder(K7.class, C0573x1.f4923a);
        encoderConfig.registerEncoder(M5.class, J2.f4508a);
        encoderConfig.registerEncoder(AbstractC0569w6.class, C0557v3.f4911a);
        encoderConfig.registerEncoder(AbstractC0596z6.class, C0584y3.f5047a);
        encoderConfig.registerEncoder(AbstractC0587y6.class, C0575x3.f4925a);
        encoderConfig.registerEncoder(AbstractC0578x6.class, C0566w3.f4918a);
        encoderConfig.registerEncoder(J6.class, H3.f4500a);
        encoderConfig.registerEncoder(K6.class, I3.f4505a);
        encoderConfig.registerEncoder(M6.class, K3.f4514a);
        encoderConfig.registerEncoder(L6.class, J3.f4509a);
        encoderConfig.registerEncoder(K5.class, H2.f4499a);
        encoderConfig.registerEncoder(N6.class, L3.f4527a);
        encoderConfig.registerEncoder(O6.class, N3.f4553a);
        encoderConfig.registerEncoder(P6.class, O3.f4557a);
        encoderConfig.registerEncoder(Q6.class, P3.f4562a);
        encoderConfig.registerEncoder(U6.class, S3.f4584a);
        encoderConfig.registerEncoder(T6.class, T3.f4588a);
        encoderConfig.registerEncoder(I6.class, D3.f4465a);
        encoderConfig.registerEncoder(AbstractC0541t5.class, C0529s2.f4881a);
        encoderConfig.registerEncoder(G6.class, F3.f4478a);
        encoderConfig.registerEncoder(E6.class, E3.f4472a);
        encoderConfig.registerEncoder(H6.class, G3.f4494a);
        encoderConfig.registerEncoder(AbstractC0409e7.class, C0388c4.f4672a);
        encoderConfig.registerEncoder(AbstractC0579x7.class, C0594z4.f5055a);
        encoderConfig.registerEncoder(I4.class, C1.f4450a);
        encoderConfig.registerEncoder(G4.class, A1.f4173a);
        encoderConfig.registerEncoder(F4.class, C0591z1.f5052a);
        encoderConfig.registerEncoder(H4.class, B1.f4185a);
        encoderConfig.registerEncoder(K4.class, E1.f4470a);
        encoderConfig.registerEncoder(J4.class, D1.f4463a);
        encoderConfig.registerEncoder(L4.class, F1.f4476a);
        encoderConfig.registerEncoder(N4.class, G1.f4492a);
        encoderConfig.registerEncoder(O4.class, H1.f4498a);
        encoderConfig.registerEncoder(P4.class, J1.f4507a);
        encoderConfig.registerEncoder(Q4.class, K1.f4512a);
        encoderConfig.registerEncoder(B0.class, C0537t1.f4885a);
        encoderConfig.registerEncoder(D0.class, C0555v1.f4909a);
        encoderConfig.registerEncoder(C0.class, C0546u1.f4903a);
        encoderConfig.registerEncoder(AbstractC0523r5.class, C0512q2.f4849a);
        encoderConfig.registerEncoder(X4.class, S1.f4582a);
        encoderConfig.registerEncoder(P.class, F0.f4475a);
        encoderConfig.registerEncoder(O.class, H0.f4497a);
        encoderConfig.registerEncoder(C0425g5.class, C0386c2.f4664a);
        encoderConfig.registerEncoder(S.class, I0.f4503a);
        encoderConfig.registerEncoder(Q.class, J0.f4506a);
        encoderConfig.registerEncoder(AbstractC0402e0.class, U0.f4600a);
        encoderConfig.registerEncoder(AbstractC0393d0.class, V0.f4607a);
        encoderConfig.registerEncoder(U.class, K0.f4511a);
        encoderConfig.registerEncoder(T.class, L0.f4524a);
        encoderConfig.registerEncoder(AbstractC0456k0.class, C0367a1.f4637a);
        encoderConfig.registerEncoder(AbstractC0447j0.class, C0376b1.f4649a);
        encoderConfig.registerEncoder(AbstractC0492o0.class, C0403e1.f4692a);
        encoderConfig.registerEncoder(AbstractC0483n0.class, C0412f1.f4698a);
        encoderConfig.registerEncoder(A0.class, C0519r1.f4855a);
        encoderConfig.registerEncoder(C0590z0.class, C0528s1.f4875a);
        encoderConfig.registerEncoder(AbstractC0510q0.class, C0421g1.f4713a);
        encoderConfig.registerEncoder(AbstractC0501p0.class, C0439i1.f4743a);
        encoderConfig.registerEncoder(AbstractC0527s0.class, C0448j1.f4754a);
        encoderConfig.registerEncoder(AbstractC0518r0.class, C0457k1.f4772a);
        encoderConfig.registerEncoder(F7.class, C0424g4.f4716a);
        encoderConfig.registerEncoder(AbstractC0588y7.class, T1.f4586a);
        encoderConfig.registerEncoder(C7.class, G2.f4493a);
        encoderConfig.registerEncoder(B7.class, F2.f4477a);
        encoderConfig.registerEncoder(AbstractC0597z7.class, C0422g2.f4714a);
        encoderConfig.registerEncoder(E7.class, C0415f4.f4701a);
        encoderConfig.registerEncoder(D7.class, C0406e4.f4695a);
        encoderConfig.registerEncoder(G7.class, C0433h4.f4733a);
        encoderConfig.registerEncoder(A7.class, C0494o2.f4833a);
        encoderConfig.registerEncoder(J7.class, B4.f4188a);
        encoderConfig.registerEncoder(I7.class, C4.f4453a);
        encoderConfig.registerEncoder(H7.class, A4.f4176a);
        encoderConfig.registerEncoder(AbstractC0436h7.class, C0451j4.f4756a);
        encoderConfig.registerEncoder(AbstractC0515q5.class, C0503p2.f4838a);
        encoderConfig.registerEncoder(AbstractC0550u5.class, C0538t2.f4886a);
        encoderConfig.registerEncoder(E4.class, C0582y1.f4927a);
        encoderConfig.registerEncoder(AbstractC0479m5.class, C0458k2.f4773a);
        encoderConfig.registerEncoder(AbstractC0532s5.class, C0520r2.f4859a);
        encoderConfig.registerEncoder(AbstractC0434h5.class, C0395d2.f4687a);
        encoderConfig.registerEncoder(Z4.class, V1.f4608a);
        encoderConfig.registerEncoder(AbstractC0371a5.class, W1.f4614a);
        encoderConfig.registerEncoder(Y4.class, U1.f4601a);
        encoderConfig.registerEncoder(AbstractC0380b5.class, X1.f4619a);
        encoderConfig.registerEncoder(J5.class, E2.f4471a);
        encoderConfig.registerEncoder(I5.class, D2.f4464a);
        encoderConfig.registerEncoder(N.class, E0.f4469a);
        encoderConfig.registerEncoder(AbstractC0552u7.class, C0567w4.f4919a);
        encoderConfig.registerEncoder(AbstractC0570w7.class, C0585y4.f5048a);
        encoderConfig.registerEncoder(AbstractC0561v7.class, C0576x4.f4926a);
        encoderConfig.registerEncoder(D4.class, C0564w1.f4916a);
        encoderConfig.registerEncoder(C1885b.class, N1.f4551a);
        encoderConfig.registerEncoder(S4.class, M1.f4533a);
        encoderConfig.registerEncoder(R4.class, L1.f4525a);
        encoderConfig.registerEncoder(AbstractC0462k6.class, C0441i3.f4749a);
        encoderConfig.registerEncoder(AbstractC0480m6.class, C0459k3.f4774a);
        encoderConfig.registerEncoder(AbstractC0471l6.class, C0450j3.f4755a);
        encoderConfig.registerEncoder(AbstractC0384c0.class, S0.f4581a);
        encoderConfig.registerEncoder(AbstractC0375b0.class, T0.f4585a);
        encoderConfig.registerEncoder(AbstractC0507p6.class, C0495o3.f4834a);
        encoderConfig.registerEncoder(AbstractC0533s6.class, C0521r3.f4860a);
        encoderConfig.registerEncoder(AbstractC0516q6.class, C0504p3.f4839a);
        encoderConfig.registerEncoder(AbstractC0524r6.class, C0513q3.f4850a);
        encoderConfig.registerEncoder(AbstractC0420g0.class, W0.f4613a);
        encoderConfig.registerEncoder(AbstractC0411f0.class, X0.f4618a);
        encoderConfig.registerEncoder(AbstractC0481m7.class, C0496o4.f4835a);
        encoderConfig.registerEncoder(AbstractC0472l7.class, C0487n4.f4821a);
        encoderConfig.registerEncoder(AbstractC0534s7.class, C0549u4.f4906a);
        encoderConfig.registerEncoder(AbstractC0543t7.class, C0558v4.f4912a);
        encoderConfig.registerEncoder(A6.class, C0593z3.f5054a);
        encoderConfig.registerEncoder(D6.class, C3.f4452a);
        encoderConfig.registerEncoder(B6.class, A3.f4175a);
        encoderConfig.registerEncoder(C6.class, B3.f4187a);
        encoderConfig.registerEncoder(AbstractC0497o5.class, C0476m2.f4804a);
        encoderConfig.registerEncoder(AbstractC0474m0.class, C0385c1.f4663a);
        encoderConfig.registerEncoder(AbstractC0465l0.class, C0394d1.f4686a);
        encoderConfig.registerEncoder(AbstractC0488n5.class, C0467l2.f4796a);
        encoderConfig.registerEncoder(AbstractC0452j5.class, C0431h2.f4731a);
        encoderConfig.registerEncoder(AbstractC0542t6.class, C0530s3.f4882a);
        encoderConfig.registerEncoder(AbstractC0560v6.class, C0548u3.f4905a);
        encoderConfig.registerEncoder(AbstractC0551u6.class, C0539t3.f4887a);
        encoderConfig.registerEncoder(AbstractC0438i0.class, Y0.f4625a);
        encoderConfig.registerEncoder(AbstractC0429h0.class, Z0.f4629a);
        encoderConfig.registerEncoder(AbstractC0372a6.class, Y2.f4627a);
        encoderConfig.registerEncoder(AbstractC0381b6.class, Z2.f4631a);
        encoderConfig.registerEncoder(AbstractC0390c6.class, C0369a3.f4639a);
        encoderConfig.registerEncoder(Y.class, O0.f4554a);
        encoderConfig.registerEncoder(X.class, P0.f4559a);
        encoderConfig.registerEncoder(X5.class, V2.f4609a);
        encoderConfig.registerEncoder(Y5.class, W2.f4615a);
        encoderConfig.registerEncoder(Z5.class, X2.f4620a);
        encoderConfig.registerEncoder(W.class, M0.f4532a);
        encoderConfig.registerEncoder(V.class, N0.f4550a);
        encoderConfig.registerEncoder(AbstractC0399d6.class, C0378b3.f4651a);
        encoderConfig.registerEncoder(AbstractC0408e6.class, C0387c3.f4671a);
        encoderConfig.registerEncoder(AbstractC0417f6.class, C0396d3.f4688a);
        encoderConfig.registerEncoder(AbstractC0426g6.class, C0405e3.f4694a);
        encoderConfig.registerEncoder(AbstractC0366a0.class, Q0.f4568a);
        encoderConfig.registerEncoder(Z.class, R0.f4572a);
        encoderConfig.registerEncoder(AbstractC0454j7.class, C0460k4.f4775a);
        encoderConfig.registerEncoder(AbstractC0445i7.class, C0469l4.f4797a);
        encoderConfig.registerEncoder(AbstractC0559v5.class, C0547u2.f4904a);
        encoderConfig.registerEncoder(AbstractC0577x5.class, C0565w2.f4917a);
        encoderConfig.registerEncoder(AbstractC0568w5.class, C0556v2.f4910a);
        encoderConfig.registerEncoder(AbstractC0586y5.class, C0574x2.f4924a);
        encoderConfig.registerEncoder(V6.class, U3.f4603a);
        encoderConfig.registerEncoder(W6.class, V3.f4610a);
        encoderConfig.registerEncoder(AbstractC0563w0.class, C0484n1.f4809a);
        encoderConfig.registerEncoder(AbstractC0554v0.class, C0493o1.f4832a);
        encoderConfig.registerEncoder(AbstractC0490n7.class, C0505p4.f4840a);
        encoderConfig.registerEncoder(R6.class, Q3.f4571a);
        encoderConfig.registerEncoder(S6.class, R3.f4575a);
        encoderConfig.registerEncoder(AbstractC0545u0.class, C0466l1.f4795a);
        encoderConfig.registerEncoder(AbstractC0536t0.class, C0475m1.f4803a);
        encoderConfig.registerEncoder(AbstractC0463k7.class, C0478m4.f4806a);
        encoderConfig.registerEncoder(W5.class, M2.f4534a);
        encoderConfig.registerEncoder(V5.class, U2.f4602a);
        encoderConfig.registerEncoder(S5.class, R2.f4574a);
        encoderConfig.registerEncoder(R5.class, Q2.f4570a);
        encoderConfig.registerEncoder(T5.class, S2.f4583a);
        encoderConfig.registerEncoder(U5.class, T2.f4587a);
        encoderConfig.registerEncoder(Q5.class, P2.f4561a);
        encoderConfig.registerEncoder(N5.class, L2.f4526a);
        encoderConfig.registerEncoder(P5.class, O2.f4556a);
        encoderConfig.registerEncoder(O5.class, N2.f4552a);
        encoderConfig.registerEncoder(AbstractC0444i6.class, C0423g3.f4715a);
        encoderConfig.registerEncoder(AbstractC0407e5.class, C0368a2.f4638a);
        encoderConfig.registerEncoder(AbstractC0435h6.class, C0414f3.f4700a);
        encoderConfig.registerEncoder(AbstractC0453j6.class, C0432h3.f4732a);
        encoderConfig.registerEncoder(AbstractC0398d5.class, Z1.f4630a);
        encoderConfig.registerEncoder(AbstractC0416f5.class, C0377b2.f4650a);
        encoderConfig.registerEncoder(AbstractC0427g7.class, C0442i4.f4750a);
        encoderConfig.registerEncoder(X6.class, W3.f4616a);
        encoderConfig.registerEncoder(AbstractC0517q7.class, C0531s4.f4883a);
        encoderConfig.registerEncoder(Z6.class, Y3.f4628a);
        encoderConfig.registerEncoder(Y6.class, X3.f4621a);
        encoderConfig.registerEncoder(AbstractC0499o7.class, C0514q4.f4851a);
        encoderConfig.registerEncoder(AbstractC0581y0.class, C0502p1.f4837a);
        encoderConfig.registerEncoder(AbstractC0572x0.class, C0511q1.f4848a);
        encoderConfig.registerEncoder(AbstractC0508p7.class, C0522r4.f4861a);
        encoderConfig.registerEncoder(AbstractC0389c5.class, Y1.f4626a);
    }
}
