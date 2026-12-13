package n7;

import G6.m;
import J5.B;
import R2.C;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.AbstractC0404o;
import e7.w;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractActivityC0918A;
import l0.C0925H;
import l0.C0930M;
import o0.C1022c;
import q.f1;
import r2.AbstractC1192f;
import t.o;
import u3.k;

/* renamed from: n7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1012c implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public AbstractActivityC0918A f14396a;

    /* renamed from: b, reason: collision with root package name */
    public C1011b f14397b;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0404o f14399d;

    /* renamed from: e, reason: collision with root package name */
    public C1022c f14400e;

    /* renamed from: f, reason: collision with root package name */
    public KeyguardManager f14401f;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f14398c = new AtomicBoolean(false);

    /* renamed from: t, reason: collision with root package name */
    public final m f14402t = new m(this, 1);

    public static void a(Z6.f fVar, final C1012c c1012c) {
        C1018i c1018i = C1018i.f14434d;
        Object obj = null;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.isDeviceSupported", (Object) c1018i, obj, 16);
        if (c1012c != null) {
            final int i9 = 0;
            b9.F(new Z6.b(c1012c) { // from class: n7.h

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1012c f14433b;

                {
                    this.f14433b = c1012c;
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj2, C c3) {
                    KeyguardManager keyguardManager;
                    boolean z8;
                    boolean z9;
                    AbstractC0404o abstractC0404o;
                    boolean z10;
                    C1022c c1022c;
                    switch (i9) {
                        case 0:
                            C1012c c1012c2 = this.f14433b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                keyguardManager = c1012c2.f14401f;
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.w(th);
                            }
                            if (!(keyguardManager == null ? false : keyguardManager.isDeviceSecure())) {
                                C1022c c1022c2 = c1012c2.f14400e;
                                if (c1022c2 != null && c1022c2.a(255) == 0) {
                                }
                                z8 = false;
                                arrayList.add(0, Boolean.valueOf(z8));
                                c3.h(arrayList);
                                break;
                            }
                            z8 = true;
                            arrayList.add(0, Boolean.valueOf(z8));
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1012c c1012c3 = this.f14433b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                C1022c c1022c3 = c1012c3.f14400e;
                                arrayList2.add(0, Boolean.valueOf((c1022c3 == null || c1022c3.a(255) == 12) ? false : true));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1012c c1012c4 = this.f14433b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1012c4.b());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC1192f.w(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1012c c1012c5 = this.f14433b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                c1012c5.getClass();
                                ArrayList arrayList5 = new ArrayList();
                                if (c1012c5.f14400e.a(255) == 0) {
                                    arrayList5.add(EnumC1013d.WEAK);
                                }
                                if (c1012c5.f14400e.a(15) == 0) {
                                    arrayList5.add(EnumC1013d.STRONG);
                                }
                                arrayList4.add(0, arrayList5);
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1192f.w(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        default:
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj2;
                            C1014e c1014e = (C1014e) arrayList7.get(0);
                            C1016g c1016g = (C1016g) arrayList7.get(1);
                            w wVar = new w(arrayList6, c3, 27);
                            C1012c c1012c6 = this.f14433b;
                            AtomicBoolean atomicBoolean = c1012c6.f14398c;
                            if (atomicBoolean.get()) {
                                wVar.h(EnumC1015f.ERROR_ALREADY_IN_PROGRESS);
                                break;
                            } else {
                                AbstractActivityC0918A abstractActivityC0918A = c1012c6.f14396a;
                                if (abstractActivityC0918A == null || abstractActivityC0918A.isFinishing()) {
                                    wVar.h(EnumC1015f.ERROR_NO_ACTIVITY);
                                    break;
                                } else if (c1012c6.f14396a == null) {
                                    wVar.h(EnumC1015f.ERROR_NOT_FRAGMENT_ACTIVITY);
                                    break;
                                } else {
                                    KeyguardManager keyguardManager2 = c1012c6.f14401f;
                                    if (!((keyguardManager2 == null ? false : keyguardManager2.isDeviceSecure()) || ((c1022c = c1012c6.f14400e) != null && c1022c.a(255) == 0))) {
                                        wVar.h(EnumC1015f.ERROR_NOT_AVAILABLE);
                                        break;
                                    } else {
                                        atomicBoolean.set(true);
                                        D0.b bVar = new D0.b(14, c1012c6, wVar);
                                        if (!c1014e.f14407a.booleanValue()) {
                                            if (Build.VERSION.SDK_INT < 30) {
                                                KeyguardManager keyguardManager3 = c1012c6.f14401f;
                                                if (keyguardManager3 != null) {
                                                    z10 = keyguardManager3.isDeviceSecure();
                                                    if (z10) {
                                                        z9 = true;
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            } else {
                                                C1022c c1022c4 = c1012c6.f14400e;
                                                if (c1022c4 != null && c1022c4.a(32768) == 0) {
                                                    z10 = true;
                                                    if (z10) {
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            }
                                            abstractC0404o = c1012c6.f14399d;
                                            AbstractActivityC0918A abstractActivityC0918A2 = c1012c6.f14396a;
                                            C1011b c1011b = new C1011b(abstractC0404o, abstractActivityC0918A2, c1014e, c1016g, bVar, z9);
                                            c1012c6.f14397b = c1011b;
                                            if (abstractC0404o == null) {
                                                abstractC0404o.a(c1011b);
                                            } else {
                                                abstractActivityC0918A2.getApplication().registerActivityLifecycleCallbacks(c1011b);
                                            }
                                            C0925H c0925h = new C0925H(abstractActivityC0918A2, c1011b.f14386A, c1011b);
                                            c1011b.f14388C = c0925h;
                                            c0925h.a(c1011b.f14394y);
                                            break;
                                        }
                                        z9 = false;
                                        abstractC0404o = c1012c6.f14399d;
                                        AbstractActivityC0918A abstractActivityC0918A22 = c1012c6.f14396a;
                                        C1011b c1011b2 = new C1011b(abstractC0404o, abstractActivityC0918A22, c1014e, c1016g, bVar, z9);
                                        c1012c6.f14397b = c1011b2;
                                        if (abstractC0404o == null) {
                                        }
                                        C0925H c0925h2 = new C0925H(abstractActivityC0918A22, c1011b2.f14386A, c1011b2);
                                        c1011b2.f14388C = c0925h2;
                                        c0925h2.a(c1011b2.f14394y);
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.deviceCanSupportBiometrics", (Object) c1018i, obj, 16);
        if (c1012c != null) {
            final int i10 = 1;
            b10.F(new Z6.b(c1012c) { // from class: n7.h

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1012c f14433b;

                {
                    this.f14433b = c1012c;
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj2, C c3) {
                    KeyguardManager keyguardManager;
                    boolean z8;
                    boolean z9;
                    AbstractC0404o abstractC0404o;
                    boolean z10;
                    C1022c c1022c;
                    switch (i10) {
                        case 0:
                            C1012c c1012c2 = this.f14433b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                keyguardManager = c1012c2.f14401f;
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.w(th);
                            }
                            if (!(keyguardManager == null ? false : keyguardManager.isDeviceSecure())) {
                                C1022c c1022c2 = c1012c2.f14400e;
                                if (c1022c2 != null && c1022c2.a(255) == 0) {
                                }
                                z8 = false;
                                arrayList.add(0, Boolean.valueOf(z8));
                                c3.h(arrayList);
                                break;
                            }
                            z8 = true;
                            arrayList.add(0, Boolean.valueOf(z8));
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1012c c1012c3 = this.f14433b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                C1022c c1022c3 = c1012c3.f14400e;
                                arrayList2.add(0, Boolean.valueOf((c1022c3 == null || c1022c3.a(255) == 12) ? false : true));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1012c c1012c4 = this.f14433b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1012c4.b());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC1192f.w(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1012c c1012c5 = this.f14433b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                c1012c5.getClass();
                                ArrayList arrayList5 = new ArrayList();
                                if (c1012c5.f14400e.a(255) == 0) {
                                    arrayList5.add(EnumC1013d.WEAK);
                                }
                                if (c1012c5.f14400e.a(15) == 0) {
                                    arrayList5.add(EnumC1013d.STRONG);
                                }
                                arrayList4.add(0, arrayList5);
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1192f.w(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        default:
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj2;
                            C1014e c1014e = (C1014e) arrayList7.get(0);
                            C1016g c1016g = (C1016g) arrayList7.get(1);
                            w wVar = new w(arrayList6, c3, 27);
                            C1012c c1012c6 = this.f14433b;
                            AtomicBoolean atomicBoolean = c1012c6.f14398c;
                            if (atomicBoolean.get()) {
                                wVar.h(EnumC1015f.ERROR_ALREADY_IN_PROGRESS);
                                break;
                            } else {
                                AbstractActivityC0918A abstractActivityC0918A = c1012c6.f14396a;
                                if (abstractActivityC0918A == null || abstractActivityC0918A.isFinishing()) {
                                    wVar.h(EnumC1015f.ERROR_NO_ACTIVITY);
                                    break;
                                } else if (c1012c6.f14396a == null) {
                                    wVar.h(EnumC1015f.ERROR_NOT_FRAGMENT_ACTIVITY);
                                    break;
                                } else {
                                    KeyguardManager keyguardManager2 = c1012c6.f14401f;
                                    if (!((keyguardManager2 == null ? false : keyguardManager2.isDeviceSecure()) || ((c1022c = c1012c6.f14400e) != null && c1022c.a(255) == 0))) {
                                        wVar.h(EnumC1015f.ERROR_NOT_AVAILABLE);
                                        break;
                                    } else {
                                        atomicBoolean.set(true);
                                        D0.b bVar = new D0.b(14, c1012c6, wVar);
                                        if (!c1014e.f14407a.booleanValue()) {
                                            if (Build.VERSION.SDK_INT < 30) {
                                                KeyguardManager keyguardManager3 = c1012c6.f14401f;
                                                if (keyguardManager3 != null) {
                                                    z10 = keyguardManager3.isDeviceSecure();
                                                    if (z10) {
                                                        z9 = true;
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            } else {
                                                C1022c c1022c4 = c1012c6.f14400e;
                                                if (c1022c4 != null && c1022c4.a(32768) == 0) {
                                                    z10 = true;
                                                    if (z10) {
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            }
                                            abstractC0404o = c1012c6.f14399d;
                                            AbstractActivityC0918A abstractActivityC0918A22 = c1012c6.f14396a;
                                            C1011b c1011b2 = new C1011b(abstractC0404o, abstractActivityC0918A22, c1014e, c1016g, bVar, z9);
                                            c1012c6.f14397b = c1011b2;
                                            if (abstractC0404o == null) {
                                                abstractC0404o.a(c1011b2);
                                            } else {
                                                abstractActivityC0918A22.getApplication().registerActivityLifecycleCallbacks(c1011b2);
                                            }
                                            C0925H c0925h2 = new C0925H(abstractActivityC0918A22, c1011b2.f14386A, c1011b2);
                                            c1011b2.f14388C = c0925h2;
                                            c0925h2.a(c1011b2.f14394y);
                                            break;
                                        }
                                        z9 = false;
                                        abstractC0404o = c1012c6.f14399d;
                                        AbstractActivityC0918A abstractActivityC0918A222 = c1012c6.f14396a;
                                        C1011b c1011b22 = new C1011b(abstractC0404o, abstractActivityC0918A222, c1014e, c1016g, bVar, z9);
                                        c1012c6.f14397b = c1011b22;
                                        if (abstractC0404o == null) {
                                        }
                                        C0925H c0925h22 = new C0925H(abstractActivityC0918A222, c1011b22.f14386A, c1011b22);
                                        c1011b22.f14388C = c0925h22;
                                        c0925h22.a(c1011b22.f14394y);
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.stopAuthentication", (Object) c1018i, obj, 16);
        if (c1012c != null) {
            final int i11 = 2;
            b11.F(new Z6.b(c1012c) { // from class: n7.h

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1012c f14433b;

                {
                    this.f14433b = c1012c;
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj2, C c3) {
                    KeyguardManager keyguardManager;
                    boolean z8;
                    boolean z9;
                    AbstractC0404o abstractC0404o;
                    boolean z10;
                    C1022c c1022c;
                    switch (i11) {
                        case 0:
                            C1012c c1012c2 = this.f14433b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                keyguardManager = c1012c2.f14401f;
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.w(th);
                            }
                            if (!(keyguardManager == null ? false : keyguardManager.isDeviceSecure())) {
                                C1022c c1022c2 = c1012c2.f14400e;
                                if (c1022c2 != null && c1022c2.a(255) == 0) {
                                }
                                z8 = false;
                                arrayList.add(0, Boolean.valueOf(z8));
                                c3.h(arrayList);
                                break;
                            }
                            z8 = true;
                            arrayList.add(0, Boolean.valueOf(z8));
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1012c c1012c3 = this.f14433b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                C1022c c1022c3 = c1012c3.f14400e;
                                arrayList2.add(0, Boolean.valueOf((c1022c3 == null || c1022c3.a(255) == 12) ? false : true));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1012c c1012c4 = this.f14433b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1012c4.b());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC1192f.w(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1012c c1012c5 = this.f14433b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                c1012c5.getClass();
                                ArrayList arrayList5 = new ArrayList();
                                if (c1012c5.f14400e.a(255) == 0) {
                                    arrayList5.add(EnumC1013d.WEAK);
                                }
                                if (c1012c5.f14400e.a(15) == 0) {
                                    arrayList5.add(EnumC1013d.STRONG);
                                }
                                arrayList4.add(0, arrayList5);
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1192f.w(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        default:
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj2;
                            C1014e c1014e = (C1014e) arrayList7.get(0);
                            C1016g c1016g = (C1016g) arrayList7.get(1);
                            w wVar = new w(arrayList6, c3, 27);
                            C1012c c1012c6 = this.f14433b;
                            AtomicBoolean atomicBoolean = c1012c6.f14398c;
                            if (atomicBoolean.get()) {
                                wVar.h(EnumC1015f.ERROR_ALREADY_IN_PROGRESS);
                                break;
                            } else {
                                AbstractActivityC0918A abstractActivityC0918A = c1012c6.f14396a;
                                if (abstractActivityC0918A == null || abstractActivityC0918A.isFinishing()) {
                                    wVar.h(EnumC1015f.ERROR_NO_ACTIVITY);
                                    break;
                                } else if (c1012c6.f14396a == null) {
                                    wVar.h(EnumC1015f.ERROR_NOT_FRAGMENT_ACTIVITY);
                                    break;
                                } else {
                                    KeyguardManager keyguardManager2 = c1012c6.f14401f;
                                    if (!((keyguardManager2 == null ? false : keyguardManager2.isDeviceSecure()) || ((c1022c = c1012c6.f14400e) != null && c1022c.a(255) == 0))) {
                                        wVar.h(EnumC1015f.ERROR_NOT_AVAILABLE);
                                        break;
                                    } else {
                                        atomicBoolean.set(true);
                                        D0.b bVar = new D0.b(14, c1012c6, wVar);
                                        if (!c1014e.f14407a.booleanValue()) {
                                            if (Build.VERSION.SDK_INT < 30) {
                                                KeyguardManager keyguardManager3 = c1012c6.f14401f;
                                                if (keyguardManager3 != null) {
                                                    z10 = keyguardManager3.isDeviceSecure();
                                                    if (z10) {
                                                        z9 = true;
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            } else {
                                                C1022c c1022c4 = c1012c6.f14400e;
                                                if (c1022c4 != null && c1022c4.a(32768) == 0) {
                                                    z10 = true;
                                                    if (z10) {
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            }
                                            abstractC0404o = c1012c6.f14399d;
                                            AbstractActivityC0918A abstractActivityC0918A222 = c1012c6.f14396a;
                                            C1011b c1011b22 = new C1011b(abstractC0404o, abstractActivityC0918A222, c1014e, c1016g, bVar, z9);
                                            c1012c6.f14397b = c1011b22;
                                            if (abstractC0404o == null) {
                                                abstractC0404o.a(c1011b22);
                                            } else {
                                                abstractActivityC0918A222.getApplication().registerActivityLifecycleCallbacks(c1011b22);
                                            }
                                            C0925H c0925h22 = new C0925H(abstractActivityC0918A222, c1011b22.f14386A, c1011b22);
                                            c1011b22.f14388C = c0925h22;
                                            c0925h22.a(c1011b22.f14394y);
                                            break;
                                        }
                                        z9 = false;
                                        abstractC0404o = c1012c6.f14399d;
                                        AbstractActivityC0918A abstractActivityC0918A2222 = c1012c6.f14396a;
                                        C1011b c1011b222 = new C1011b(abstractC0404o, abstractActivityC0918A2222, c1014e, c1016g, bVar, z9);
                                        c1012c6.f14397b = c1011b222;
                                        if (abstractC0404o == null) {
                                        }
                                        C0925H c0925h222 = new C0925H(abstractActivityC0918A2222, c1011b222.f14386A, c1011b222);
                                        c1011b222.f14388C = c0925h222;
                                        c0925h222.a(c1011b222.f14394y);
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) fVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.getEnrolledBiometrics", (Object) c1018i, obj, 16);
        if (c1012c != null) {
            final int i12 = 3;
            b12.F(new Z6.b(c1012c) { // from class: n7.h

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1012c f14433b;

                {
                    this.f14433b = c1012c;
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj2, C c3) {
                    KeyguardManager keyguardManager;
                    boolean z8;
                    boolean z9;
                    AbstractC0404o abstractC0404o;
                    boolean z10;
                    C1022c c1022c;
                    switch (i12) {
                        case 0:
                            C1012c c1012c2 = this.f14433b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                keyguardManager = c1012c2.f14401f;
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.w(th);
                            }
                            if (!(keyguardManager == null ? false : keyguardManager.isDeviceSecure())) {
                                C1022c c1022c2 = c1012c2.f14400e;
                                if (c1022c2 != null && c1022c2.a(255) == 0) {
                                }
                                z8 = false;
                                arrayList.add(0, Boolean.valueOf(z8));
                                c3.h(arrayList);
                                break;
                            }
                            z8 = true;
                            arrayList.add(0, Boolean.valueOf(z8));
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1012c c1012c3 = this.f14433b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                C1022c c1022c3 = c1012c3.f14400e;
                                arrayList2.add(0, Boolean.valueOf((c1022c3 == null || c1022c3.a(255) == 12) ? false : true));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1012c c1012c4 = this.f14433b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1012c4.b());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC1192f.w(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1012c c1012c5 = this.f14433b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                c1012c5.getClass();
                                ArrayList arrayList5 = new ArrayList();
                                if (c1012c5.f14400e.a(255) == 0) {
                                    arrayList5.add(EnumC1013d.WEAK);
                                }
                                if (c1012c5.f14400e.a(15) == 0) {
                                    arrayList5.add(EnumC1013d.STRONG);
                                }
                                arrayList4.add(0, arrayList5);
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1192f.w(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        default:
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj2;
                            C1014e c1014e = (C1014e) arrayList7.get(0);
                            C1016g c1016g = (C1016g) arrayList7.get(1);
                            w wVar = new w(arrayList6, c3, 27);
                            C1012c c1012c6 = this.f14433b;
                            AtomicBoolean atomicBoolean = c1012c6.f14398c;
                            if (atomicBoolean.get()) {
                                wVar.h(EnumC1015f.ERROR_ALREADY_IN_PROGRESS);
                                break;
                            } else {
                                AbstractActivityC0918A abstractActivityC0918A = c1012c6.f14396a;
                                if (abstractActivityC0918A == null || abstractActivityC0918A.isFinishing()) {
                                    wVar.h(EnumC1015f.ERROR_NO_ACTIVITY);
                                    break;
                                } else if (c1012c6.f14396a == null) {
                                    wVar.h(EnumC1015f.ERROR_NOT_FRAGMENT_ACTIVITY);
                                    break;
                                } else {
                                    KeyguardManager keyguardManager2 = c1012c6.f14401f;
                                    if (!((keyguardManager2 == null ? false : keyguardManager2.isDeviceSecure()) || ((c1022c = c1012c6.f14400e) != null && c1022c.a(255) == 0))) {
                                        wVar.h(EnumC1015f.ERROR_NOT_AVAILABLE);
                                        break;
                                    } else {
                                        atomicBoolean.set(true);
                                        D0.b bVar = new D0.b(14, c1012c6, wVar);
                                        if (!c1014e.f14407a.booleanValue()) {
                                            if (Build.VERSION.SDK_INT < 30) {
                                                KeyguardManager keyguardManager3 = c1012c6.f14401f;
                                                if (keyguardManager3 != null) {
                                                    z10 = keyguardManager3.isDeviceSecure();
                                                    if (z10) {
                                                        z9 = true;
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            } else {
                                                C1022c c1022c4 = c1012c6.f14400e;
                                                if (c1022c4 != null && c1022c4.a(32768) == 0) {
                                                    z10 = true;
                                                    if (z10) {
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            }
                                            abstractC0404o = c1012c6.f14399d;
                                            AbstractActivityC0918A abstractActivityC0918A2222 = c1012c6.f14396a;
                                            C1011b c1011b222 = new C1011b(abstractC0404o, abstractActivityC0918A2222, c1014e, c1016g, bVar, z9);
                                            c1012c6.f14397b = c1011b222;
                                            if (abstractC0404o == null) {
                                                abstractC0404o.a(c1011b222);
                                            } else {
                                                abstractActivityC0918A2222.getApplication().registerActivityLifecycleCallbacks(c1011b222);
                                            }
                                            C0925H c0925h222 = new C0925H(abstractActivityC0918A2222, c1011b222.f14386A, c1011b222);
                                            c1011b222.f14388C = c0925h222;
                                            c0925h222.a(c1011b222.f14394y);
                                            break;
                                        }
                                        z9 = false;
                                        abstractC0404o = c1012c6.f14399d;
                                        AbstractActivityC0918A abstractActivityC0918A22222 = c1012c6.f14396a;
                                        C1011b c1011b2222 = new C1011b(abstractC0404o, abstractActivityC0918A22222, c1014e, c1016g, bVar, z9);
                                        c1012c6.f14397b = c1011b2222;
                                        if (abstractC0404o == null) {
                                        }
                                        C0925H c0925h2222 = new C0925H(abstractActivityC0918A22222, c1011b2222.f14386A, c1011b2222);
                                        c1011b2222.f14388C = c0925h2222;
                                        c0925h2222.a(c1011b2222.f14394y);
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) fVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.authenticate", (Object) c1018i, obj, 16);
        if (c1012c == null) {
            b13.F(null);
        } else {
            final int i13 = 4;
            b13.F(new Z6.b(c1012c) { // from class: n7.h

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1012c f14433b;

                {
                    this.f14433b = c1012c;
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj2, C c3) {
                    KeyguardManager keyguardManager;
                    boolean z8;
                    boolean z9;
                    AbstractC0404o abstractC0404o;
                    boolean z10;
                    C1022c c1022c;
                    switch (i13) {
                        case 0:
                            C1012c c1012c2 = this.f14433b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                keyguardManager = c1012c2.f14401f;
                            } catch (Throwable th) {
                                arrayList = AbstractC1192f.w(th);
                            }
                            if (!(keyguardManager == null ? false : keyguardManager.isDeviceSecure())) {
                                C1022c c1022c2 = c1012c2.f14400e;
                                if (c1022c2 != null && c1022c2.a(255) == 0) {
                                }
                                z8 = false;
                                arrayList.add(0, Boolean.valueOf(z8));
                                c3.h(arrayList);
                                break;
                            }
                            z8 = true;
                            arrayList.add(0, Boolean.valueOf(z8));
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1012c c1012c3 = this.f14433b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                C1022c c1022c3 = c1012c3.f14400e;
                                arrayList2.add(0, Boolean.valueOf((c1022c3 == null || c1022c3.a(255) == 12) ? false : true));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1192f.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1012c c1012c4 = this.f14433b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c1012c4.b());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC1192f.w(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1012c c1012c5 = this.f14433b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                c1012c5.getClass();
                                ArrayList arrayList5 = new ArrayList();
                                if (c1012c5.f14400e.a(255) == 0) {
                                    arrayList5.add(EnumC1013d.WEAK);
                                }
                                if (c1012c5.f14400e.a(15) == 0) {
                                    arrayList5.add(EnumC1013d.STRONG);
                                }
                                arrayList4.add(0, arrayList5);
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1192f.w(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        default:
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj2;
                            C1014e c1014e = (C1014e) arrayList7.get(0);
                            C1016g c1016g = (C1016g) arrayList7.get(1);
                            w wVar = new w(arrayList6, c3, 27);
                            C1012c c1012c6 = this.f14433b;
                            AtomicBoolean atomicBoolean = c1012c6.f14398c;
                            if (atomicBoolean.get()) {
                                wVar.h(EnumC1015f.ERROR_ALREADY_IN_PROGRESS);
                                break;
                            } else {
                                AbstractActivityC0918A abstractActivityC0918A = c1012c6.f14396a;
                                if (abstractActivityC0918A == null || abstractActivityC0918A.isFinishing()) {
                                    wVar.h(EnumC1015f.ERROR_NO_ACTIVITY);
                                    break;
                                } else if (c1012c6.f14396a == null) {
                                    wVar.h(EnumC1015f.ERROR_NOT_FRAGMENT_ACTIVITY);
                                    break;
                                } else {
                                    KeyguardManager keyguardManager2 = c1012c6.f14401f;
                                    if (!((keyguardManager2 == null ? false : keyguardManager2.isDeviceSecure()) || ((c1022c = c1012c6.f14400e) != null && c1022c.a(255) == 0))) {
                                        wVar.h(EnumC1015f.ERROR_NOT_AVAILABLE);
                                        break;
                                    } else {
                                        atomicBoolean.set(true);
                                        D0.b bVar = new D0.b(14, c1012c6, wVar);
                                        if (!c1014e.f14407a.booleanValue()) {
                                            if (Build.VERSION.SDK_INT < 30) {
                                                KeyguardManager keyguardManager3 = c1012c6.f14401f;
                                                if (keyguardManager3 != null) {
                                                    z10 = keyguardManager3.isDeviceSecure();
                                                    if (z10) {
                                                        z9 = true;
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            } else {
                                                C1022c c1022c4 = c1012c6.f14400e;
                                                if (c1022c4 != null && c1022c4.a(32768) == 0) {
                                                    z10 = true;
                                                    if (z10) {
                                                    }
                                                }
                                                z10 = false;
                                                if (z10) {
                                                }
                                            }
                                            abstractC0404o = c1012c6.f14399d;
                                            AbstractActivityC0918A abstractActivityC0918A22222 = c1012c6.f14396a;
                                            C1011b c1011b2222 = new C1011b(abstractC0404o, abstractActivityC0918A22222, c1014e, c1016g, bVar, z9);
                                            c1012c6.f14397b = c1011b2222;
                                            if (abstractC0404o == null) {
                                                abstractC0404o.a(c1011b2222);
                                            } else {
                                                abstractActivityC0918A22222.getApplication().registerActivityLifecycleCallbacks(c1011b2222);
                                            }
                                            C0925H c0925h2222 = new C0925H(abstractActivityC0918A22222, c1011b2222.f14386A, c1011b2222);
                                            c1011b2222.f14388C = c0925h2222;
                                            c0925h2222.a(c1011b2222.f14394y);
                                            break;
                                        }
                                        z9 = false;
                                        abstractC0404o = c1012c6.f14399d;
                                        AbstractActivityC0918A abstractActivityC0918A222222 = c1012c6.f14396a;
                                        C1011b c1011b22222 = new C1011b(abstractC0404o, abstractActivityC0918A222222, c1014e, c1016g, bVar, z9);
                                        c1012c6.f14397b = c1011b22222;
                                        if (abstractC0404o == null) {
                                        }
                                        C0925H c0925h22222 = new C0925H(abstractActivityC0918A222222, c1011b22222.f14386A, c1011b22222);
                                        c1011b22222.f14388C = c0925h22222;
                                        c0925h22222.a(c1011b22222.f14394y);
                                    }
                                }
                            }
                            break;
                    }
                }
            });
        }
    }

    public final Boolean b() {
        try {
            C1011b c1011b = this.f14397b;
            AtomicBoolean atomicBoolean = this.f14398c;
            if (c1011b != null && atomicBoolean.get()) {
                C1011b c1011b2 = this.f14397b;
                C0925H c0925h = c1011b2.f14388C;
                if (c0925h != null) {
                    C0930M c0930m = c0925h.f13749a;
                    if (c0930m == null) {
                        Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
                    } else {
                        o oVar = (o) c0930m.C("androidx.biometric.BiometricFragment");
                        if (oVar == null) {
                            Log.e("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
                        } else {
                            oVar.Z(3);
                        }
                    }
                    c1011b2.f14388C = null;
                }
                this.f14397b = null;
            }
            atomicBoolean.set(false);
            return Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        f1 f1Var = (f1) bVar;
        f1Var.a(this.f14402t);
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) f1Var.f15288a;
        if (abstractActivityC0918A != null) {
            this.f14396a = abstractActivityC0918A;
            Context baseContext = abstractActivityC0918A.getBaseContext();
            this.f14400e = new C1022c(new k(abstractActivityC0918A));
            this.f14401f = (KeyguardManager) baseContext.getSystemService("keyguard");
        }
        this.f14399d = ((HiddenLifecycleReference) f1Var.f15289b).getLifecycle();
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        a(aVar.f7108c, this);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f14399d = null;
        this.f14396a = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f14399d = null;
        this.f14396a = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        a(aVar.f7108c, null);
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        f1 f1Var = (f1) bVar;
        f1Var.a(this.f14402t);
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) f1Var.f15288a;
        if (abstractActivityC0918A != null) {
            this.f14396a = abstractActivityC0918A;
            Context baseContext = abstractActivityC0918A.getBaseContext();
            this.f14400e = new C1022c(new k(abstractActivityC0918A));
            this.f14401f = (KeyguardManager) baseContext.getSystemService("keyguard");
        }
        this.f14399d = ((HiddenLifecycleReference) f1Var.f15289b).getLifecycle();
    }
}
