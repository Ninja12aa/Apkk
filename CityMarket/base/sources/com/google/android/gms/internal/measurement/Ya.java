package com.google.android.gms.internal.measurement;

import W5.C1246k;
import W5.InterfaceC1238c;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.AbstractRunnableC2402a;
import com.google.common.util.concurrent.ListenableFuture;
import p227o5.C3125b;
import p227o5.C3127d;
import p259q5.AbstractC3218t;
import p259q5.C3201k;
import p259q5.C3203l;
import p259q5.C3211p;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ya implements Ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W9 f17837a;

    public Ya(W9 w10) {
        w10.getClass();
        this.f17837a = w10;
    }

    public static AbstractRunnableC2402a.C0241a e(Task task) {
        final C1712ja c1712ja = new C1712ja(task, null);
        task.b(com.google.common.util.concurrent.C.a(), new OnCompleteListener() { // from class: com.google.android.gms.internal.measurement.ka
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task2) {
                boolean zJ = task2.j();
                C1712ja c1712ja2 = c1712ja;
                if (zJ) {
                    c1712ja2.cancel(false);
                    return;
                }
                if (task2.isSuccessful()) {
                    c1712ja2.n(task2.getResult());
                    return;
                }
                Exception exception = task2.getException();
                if (exception == null) {
                    throw new IllegalStateException();
                }
                c1712ja2.o(exception);
            }
        });
        return com.google.common.util.concurrent.t.a(c1712ja, p243p5.b.class, new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Wa
            @Override // com.google.common.util.concurrent.j
            public final ListenableFuture apply(Object obj) {
                p243p5.b bVar = (p243p5.b) obj;
                throw new Va(bVar.f34408a.f17122a, bVar.getMessage(), bVar);
            }
        }, com.google.common.util.concurrent.C.a());
    }

    @Override // com.google.android.gms.internal.measurement.Ua
    public final AbstractRunnableC2402a.C0241a a(final String str) {
        str.getClass();
        W9 w10 = this.f17837a;
        w10.getClass();
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        final String str2 = null;
        final String str3 = "";
        aVarA.f35175a = new InterfaceC3213q(str, str3, str2) { // from class: com.google.android.gms.internal.measurement.N9

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f17590a;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                int i10 = W9.f17797k;
                V9 v10 = new V9(c1246k, null);
                C1594ca c1594ca = (C1594ca) ((C1611da) bVar).y();
                Parcel parcelM3 = c1594ca.M3();
                Q4.c(parcelM3, v10);
                parcelM3.writeString(this.f17590a);
                parcelM3.writeString("");
                parcelM3.writeString(null);
                c1594ca.T3(11, parcelM3);
            }
        };
        return e(w10.h(0, aVarA.a()).g(com.google.common.util.concurrent.C.a(), new InterfaceC1238c(this) { // from class: com.google.android.gms.internal.measurement.Xa
            @Override // W5.InterfaceC1238c
            public final Object then(Task task) {
                O1 o1P;
                C1863s9 c1863s9 = (C1863s9) task.getResult();
                Qa qaE = Ra.E();
                String str4 = c1863s9.f18345a;
                qaE.m();
                ((Ra) qaE.f17495b).F(str4);
                qaE.m();
                ((Ra) qaE.f17495b).H(c1863s9.f18347c);
                qaE.m();
                ((Ra) qaE.f17495b).K(c1863s9.f18350f);
                qaE.m();
                ((Ra) qaE.f17495b).L(c1863s9.f18351g);
                byte[] bArr = c1863s9.f18346b;
                if (bArr != null) {
                    C1737l1 c1737l1I = AbstractC1754m1.i(0, bArr.length, bArr);
                    qaE.m();
                    ((Ra) qaE.f17495b).G(c1737l1I);
                }
                for (C1830q9 c1830q9 : c1863s9.f18348d) {
                    for (C1982z9 c1982z9 : c1830q9.f18272b) {
                        int i10 = c1982z9.f18550g;
                        String str5 = c1982z9.f18544a;
                        if (i10 == 1) {
                            Sa saE = Ta.E();
                            saE.s(str5);
                            if (i10 != 1) {
                                throw new IllegalArgumentException("Not a long type");
                            }
                            saE.m();
                            ((Ta) saE.f17495b).H(c1982z9.f18545b);
                            o1P = saE.p();
                        } else if (i10 == 2) {
                            Sa saE2 = Ta.E();
                            saE2.s(str5);
                            if (i10 != 2) {
                                throw new IllegalArgumentException("Not a boolean type");
                            }
                            saE2.m();
                            ((Ta) saE2.f17495b).I(c1982z9.f18546c);
                            o1P = saE2.p();
                        } else if (i10 == 3) {
                            Sa saE3 = Ta.E();
                            saE3.s(str5);
                            if (i10 != 3) {
                                throw new IllegalArgumentException("Not a double type");
                            }
                            saE3.m();
                            ((Ta) saE3.f17495b).J(c1982z9.f18547d);
                            o1P = saE3.p();
                        } else if (i10 == 4) {
                            Sa saE4 = Ta.E();
                            saE4.s(str5);
                            if (i10 != 4) {
                                throw new IllegalArgumentException("Not a String type");
                            }
                            String str6 = c1982z9.f18548e;
                            C3247p.h(str6);
                            saE4.m();
                            ((Ta) saE4.f17495b).K(str6);
                            o1P = saE4.p();
                        } else {
                            if (i10 != 5) {
                                throw new IllegalArgumentException(p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 24), "Unrecognized flag type: ", i10));
                            }
                            Sa saE5 = Ta.E();
                            saE5.s(str5);
                            if (i10 != 5) {
                                throw new IllegalArgumentException("Not a bytes type");
                            }
                            byte[] bArr2 = c1982z9.f18549f;
                            C3247p.h(bArr2);
                            C1737l1 c1737l1I2 = AbstractC1754m1.i(0, bArr2.length, bArr2);
                            saE5.m();
                            ((Ta) saE5.f17495b).L(c1737l1I2);
                            o1P = saE5.p();
                        }
                        qaE.m();
                        ((Ra) qaE.f17495b).I((Ta) o1P);
                    }
                    String[] strArr = c1830q9.f18273c;
                    if (strArr != null) {
                        for (String str7 : strArr) {
                            qaE.m();
                            ((Ra) qaE.f17495b).J(str7);
                        }
                    }
                }
                return (Ra) qaE.p();
            }
        }));
    }

    @Override // com.google.android.gms.internal.measurement.Ua
    public final AbstractRunnableC2402a.C0241a b(String str) {
        str.getClass();
        return e(this.f17837a.i(str));
    }

    @Override // com.google.android.gms.internal.measurement.Ua
    public final AbstractRunnableC2402a.C0241a c(final Pa pa2) {
        final W9 w10 = this.f17837a;
        w10.getClass();
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.measurement.P9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                int i10 = W9.f17797k;
                V9 v10 = new V9(c1246k, null);
                C1594ca c1594ca = (C1594ca) ((C1611da) bVar).y();
                byte[] bArrB = pa2.b();
                Parcel parcelM3 = c1594ca.M3();
                Q4.c(parcelM3, v10);
                parcelM3.writeByteArray(bArrB);
                c1594ca.T3(31, parcelM3);
            }
        };
        aVarA.f35177c = new C3127d[]{C1965y9.f18491a};
        aVarA.f35176b = false;
        return e(w10.h(0, aVarA.a()).h(com.google.common.util.concurrent.C.a(), new InterfaceC1238c() { // from class: com.google.android.gms.internal.measurement.Q9
            @Override // W5.InterfaceC1238c
            public final Object then(Task task) {
                Exception exception = task.getException();
                if (exception == null) {
                    return task;
                }
                int i10 = 0;
                while (true) {
                    Object[] objArr = {p243p5.r.class, p243p5.b.class, p243p5.b.class};
                    while (i10 < 3) {
                        Object obj = objArr[i10];
                        if (obj instanceof Class) {
                            if (((Class) obj).isInstance(exception)) {
                                break;
                            }
                            i10++;
                        } else {
                            if (obj.equals(exception)) {
                                break;
                            }
                            i10++;
                        }
                    }
                    Pa pa3 = pa2;
                    W9 w11 = w10;
                    if (i10 == 0) {
                        return w11.i(pa3.y());
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            return task;
                        }
                        Status status = ((p243p5.b) exception).f34408a;
                        if (status.f17122a == 17) {
                            C3125b c3125b = status.f17125d;
                            return (c3125b == null || c3125b.f33888b != 26) ? task : w11.i(pa3.y());
                        }
                        i10 = 3;
                    } else {
                        if (((p243p5.b) exception).f34408a.f17122a == 29514) {
                            return w11.i(pa3.y());
                        }
                        i10 = 2;
                    }
                }
            }
        }));
    }

    @Override // com.google.android.gms.internal.measurement.Ua
    public final AbstractRunnableC2402a.C0241a d(Mc mc2) throws Throwable {
        final String string;
        String simpleName = C1611da.class.getSimpleName();
        final W9 w10 = this.f17837a;
        final C3201k c3201kA = C3203l.a(w10.f34427g, mc2, simpleName);
        String strA = p370x5.e.a();
        if (strA == null) {
            string = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = strA.length() + 1;
            int iIdentityHashCode = System.identityHashCode(C1611da.class);
            StringBuilder sb2 = new StringBuilder(length + String.valueOf(iIdentityHashCode).length());
            sb2.append(strA);
            sb2.append('|');
            sb2.append(iIdentityHashCode);
            string = sb2.toString();
        }
        InterfaceC3213q interfaceC3213q = new InterfaceC3213q() { // from class: com.google.android.gms.internal.measurement.S9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                C1594ca c1594ca = (C1594ca) ((C1611da) bVar).y();
                M9 m10 = new M9(w10, c3201kA);
                Parcel parcelM3 = c1594ca.M3();
                parcelM3.writeString(string);
                Q4.c(parcelM3, m10);
                c1594ca.T3(28, parcelM3);
            }
        };
        T9 t10 = new InterfaceC3213q() { // from class: com.google.android.gms.internal.measurement.T9
            @Override // p259q5.InterfaceC3213q
            public final /* synthetic */ void b(p5.a.b bVar, C1246k c1246k) {
                int i10 = W9.f17797k;
            }
        };
        C3211p.a aVar = new C3211p.a(null);
        aVar.f35158d = c3201kA;
        aVar.f35155a = interfaceC3213q;
        aVar.f35156b = t10;
        aVar.f35159e = new C3127d[]{C1965y9.f18492b};
        aVar.f35160f = false;
        return e(w10.f(aVar.a()));
    }

    @Override // com.google.android.gms.internal.measurement.Ua
    public final AbstractRunnableC2402a.C0241a zzd() {
        final W9 w10 = this.f17837a;
        w10.getClass();
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.measurement.R9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                C1594ca c1594ca = (C1594ca) ((C1611da) bVar).y();
                K9 k10 = new K9(w10, c1246k);
                Parcel parcelM3 = c1594ca.M3();
                Q4.c(parcelM3, k10);
                c1594ca.T3(27, parcelM3);
            }
        };
        aVarA.f35177c = new C3127d[]{C1965y9.f18493c};
        aVarA.f35176b = false;
        return e(w10.h(0, aVarA.a()));
    }
}
