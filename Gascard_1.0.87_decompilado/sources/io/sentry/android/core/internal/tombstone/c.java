package io.sentry.android.core.internal.tombstone;

import F3.f;
import O2.K6;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f1.C0934b;
import f1.C0937e;
import f1.C0938f;
import f1.C0939g;
import f1.EnumC0933a;
import f1.EnumC0935c;
import f1.EnumC0936d;
import io.sentry.C1174q;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.s;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import n1.h;
import p4.C1546a;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final InputStream f9222H;

    /* renamed from: L, reason: collision with root package name */
    public final List f9223L;

    /* renamed from: M, reason: collision with root package name */
    public final List f9224M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f9225Q;

    /* renamed from: X, reason: collision with root package name */
    public final HashMap f9226X;

    public c(InputStream inputStream, List list, List list2, String str) {
        HashMap hashMap = new HashMap();
        this.f9226X = hashMap;
        this.f9222H = inputStream;
        this.f9223L = list;
        this.f9224M = list2;
        this.f9225Q = str;
        hashMap.put("SIGILL", "IllegalInstruction");
        hashMap.put("SIGTRAP", "Trap");
        hashMap.put("SIGABRT", "Abort");
        hashMap.put("SIGBUS", "BusError");
        hashMap.put("SIGFPE", "FloatingPointException");
        hashMap.put("SIGSEGV", "Segfault");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0065. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, io.sentry.protocol.SentryException] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object, io.sentry.protocol.k] */
    /* JADX WARN: Type inference failed for: r1v6, types: [io.sentry.protocol.DebugMeta, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [io.sentry.protocol.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20, types: [io.sentry.protocol.r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.lang.Object, io.sentry.android.core.internal.tombstone.b] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, io.sentry.protocol.Message] */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.sentry.protocol.u, java.lang.Object] */
    public final SentryEvent a() {
        c cVar;
        Boolean R3;
        boolean z3;
        boolean z4;
        DebugImage a6;
        Map map;
        int i6;
        DebugImage a7;
        String str;
        K4.b bVar;
        ArrayList arrayList;
        K4.b bVar2;
        K4.b bVar3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        K4.b bVar4;
        K4.b bVar5;
        K4.b bVar6;
        K4.b bVar7;
        InputStream inputStream = this.f9222H;
        if (inputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            K4.b bVar8 = new K4.b(byteArrayOutputStream.toByteArray());
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            String str2 = "";
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            String str3 = "";
            E4.b bVar9 = null;
            while (true) {
                int i10 = bVar8.i();
                if (i10 != 0) {
                    int i11 = i10 >>> 3;
                    String str4 = str2;
                    int i12 = i10 & 7;
                    int i13 = i9;
                    switch (i11) {
                        case 1:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 0, i12);
                            EnumC0933a.a((int) bVar.j());
                            i9 = i13;
                            break;
                        case 2:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            bVar.h();
                            i9 = i13;
                            break;
                        case 3:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            bVar.h();
                            i9 = i13;
                            break;
                        case 4:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            bVar.h();
                            i9 = i13;
                            break;
                        case 5:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 0, i12);
                            i8 = (int) bVar.j();
                            i9 = i13;
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 0, i12);
                            i9 = (int) bVar.j();
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 0, i12);
                            bVar.j();
                            i9 = i13;
                            break;
                        case 8:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            bVar.h();
                            i9 = i13;
                            break;
                        case 9:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            arrayList4.add(bVar.h());
                            i9 = i13;
                            break;
                        case 10:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            K4.b g6 = bVar.g();
                            String str5 = str4;
                            String str6 = str5;
                            int i14 = 0;
                            int i15 = 0;
                            while (true) {
                                int i16 = g6.i();
                                if (i16 != 0) {
                                    int i17 = i16 >>> 3;
                                    int i18 = i16 & 7;
                                    switch (i17) {
                                        case 1:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            i14 = (int) bVar2.j();
                                            break;
                                        case 2:
                                            bVar2 = g6;
                                            K4.b.b(i17, 2, i18);
                                            str5 = bVar2.h();
                                            break;
                                        case 3:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            i15 = (int) bVar2.j();
                                            break;
                                        case 4:
                                            bVar2 = g6;
                                            K4.b.b(i17, 2, i18);
                                            str6 = bVar2.h();
                                            break;
                                        case 5:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            bVar2.e();
                                            break;
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            bVar2.j();
                                            break;
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            bVar2.j();
                                            break;
                                        case 8:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            bVar2.e();
                                            break;
                                        case 9:
                                            bVar2 = g6;
                                            K4.b.b(i17, 0, i18);
                                            bVar2.j();
                                            break;
                                        case 10:
                                            bVar2 = g6;
                                            K4.b.b(i17, 2, i18);
                                            K6.b(bVar2.g());
                                            break;
                                        default:
                                            g6.m(i18);
                                            bVar2 = g6;
                                            break;
                                    }
                                    g6 = bVar2;
                                } else {
                                    bVar9 = new E4.b(i14, i15, str5, str6);
                                    i9 = i13;
                                    break;
                                }
                            }
                        case 11:
                        case 12:
                        case 13:
                        default:
                            bVar8.m(i12);
                            bVar = bVar8;
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 14:
                            bVar = bVar8;
                            arrayList = arrayList5;
                            K4.b.b(i11, 2, i12);
                            str3 = bVar.h();
                            i9 = i13;
                            break;
                        case 15:
                            bVar = bVar8;
                            int i19 = 2;
                            K4.b.b(i11, 2, i12);
                            K4.b g7 = bVar.g();
                            while (true) {
                                int i20 = g7.i();
                                if (i20 != 0) {
                                    int i21 = i20 >>> 3;
                                    int i22 = i20 & 7;
                                    if (i21 != 1) {
                                        if (i21 != i19) {
                                            g7.m(i22);
                                        } else {
                                            K4.b.b(i21, i19, i22);
                                            K4.b g8 = g7.g();
                                            while (true) {
                                                int i23 = g8.i();
                                                if (i23 != 0) {
                                                    int i24 = i23 >>> 3;
                                                    int i25 = i23 & 7;
                                                    K4.b bVar10 = g7;
                                                    if (i24 != 1) {
                                                        if (i24 != i19) {
                                                            if (i24 != 3) {
                                                                g8.m(i25);
                                                                arrayList3 = arrayList5;
                                                            } else {
                                                                K4.b.b(i24, i19, i25);
                                                                K4.b g9 = g8.g();
                                                                ArrayList arrayList10 = new ArrayList();
                                                                ArrayList arrayList11 = new ArrayList();
                                                                while (true) {
                                                                    int i26 = g9.i();
                                                                    if (i26 != 0) {
                                                                        int i27 = i26 >>> 3;
                                                                        ArrayList arrayList12 = arrayList5;
                                                                        int i28 = i26 & 7;
                                                                        switch (i27) {
                                                                            case 1:
                                                                                bVar4 = g9;
                                                                                K4.b.b(i27, 0, i28);
                                                                                bVar4.j();
                                                                                break;
                                                                            case 2:
                                                                                bVar4 = g9;
                                                                                K4.b.b(i27, 0, i28);
                                                                                bVar4.j();
                                                                                break;
                                                                            case 3:
                                                                                bVar4 = g9;
                                                                                K4.b.b(i27, 0, i28);
                                                                                bVar4.j();
                                                                                break;
                                                                            case 4:
                                                                                bVar4 = g9;
                                                                                K4.b.b(i27, 2, i28);
                                                                                arrayList10.add(K6.a(bVar4.g()));
                                                                                break;
                                                                            case 5:
                                                                                bVar4 = g9;
                                                                                K4.b.b(i27, 0, i28);
                                                                                bVar4.j();
                                                                                break;
                                                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                                                bVar4 = g9;
                                                                                K4.b.b(i27, 2, i28);
                                                                                arrayList11.add(K6.a(bVar4.g()));
                                                                                break;
                                                                            default:
                                                                                g9.m(i28);
                                                                                bVar4 = g9;
                                                                                break;
                                                                        }
                                                                        g9 = bVar4;
                                                                        arrayList5 = arrayList12;
                                                                    } else {
                                                                        arrayList3 = arrayList5;
                                                                        Collections.unmodifiableList(arrayList10);
                                                                        Collections.unmodifiableList(arrayList11);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            arrayList3 = arrayList5;
                                                            K4.b.b(i24, 0, i25);
                                                            EnumC0936d.a((int) g8.j());
                                                        }
                                                    } else {
                                                        arrayList3 = arrayList5;
                                                        K4.b.b(i24, 0, i25);
                                                        EnumC0935c.a((int) g8.j());
                                                    }
                                                    g7 = bVar10;
                                                    arrayList5 = arrayList3;
                                                    i19 = 2;
                                                }
                                            }
                                        }
                                        bVar3 = g7;
                                        arrayList2 = arrayList5;
                                    } else {
                                        bVar3 = g7;
                                        arrayList2 = arrayList5;
                                        K4.b.b(i21, i19, i22);
                                        bVar3.h();
                                    }
                                    g7 = bVar3;
                                    arrayList5 = arrayList2;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList6.add(new C1546a(9));
                                    i9 = i13;
                                    break;
                                }
                            }
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            bVar = bVar8;
                            K4.b.b(i11, 2, i12);
                            K6.c(bVar.g(), hashMap);
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 17:
                            bVar = bVar8;
                            K4.b.b(i11, 2, i12);
                            K4.b g10 = bVar.g();
                            long j = 0;
                            long j6 = 0;
                            long j7 = 0;
                            String str7 = str4;
                            String str8 = str7;
                            boolean z6 = false;
                            while (true) {
                                int i29 = g10.i();
                                if (i29 != 0) {
                                    int i30 = i29 >>> 3;
                                    int i31 = i29 & 7;
                                    switch (i30) {
                                        case 1:
                                            K4.b.b(i30, 0, i31);
                                            j = g10.j();
                                            break;
                                        case 2:
                                            K4.b.b(i30, 0, i31);
                                            j6 = g10.j();
                                            break;
                                        case 3:
                                            K4.b.b(i30, 0, i31);
                                            j7 = g10.j();
                                            break;
                                        case 4:
                                            K4.b.b(i30, 0, i31);
                                            z6 = g10.e();
                                            break;
                                        case 5:
                                            K4.b.b(i30, 0, i31);
                                            g10.e();
                                            break;
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            K4.b.b(i30, 0, i31);
                                            g10.e();
                                            break;
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            K4.b.b(i30, 2, i31);
                                            str7 = g10.h();
                                            break;
                                        case 8:
                                            K4.b.b(i30, 2, i31);
                                            str8 = g10.h();
                                            break;
                                        case 9:
                                            K4.b.b(i30, 0, i31);
                                            g10.j();
                                            break;
                                        default:
                                            g10.m(i31);
                                            break;
                                    }
                                } else {
                                    arrayList7.add(new C0937e(j, j6, j7, z6, str7, str8));
                                    arrayList = arrayList5;
                                    i9 = i13;
                                    break;
                                }
                            }
                        case 18:
                            bVar = bVar8;
                            K4.b.b(i11, 2, i12);
                            K4.b g11 = bVar.g();
                            ArrayList arrayList13 = new ArrayList();
                            while (true) {
                                int i32 = g11.i();
                                if (i32 != 0) {
                                    int i33 = i32 >>> 3;
                                    int i34 = i32 & 7;
                                    if (i33 != 1) {
                                        if (i33 != 2) {
                                            g11.m(i34);
                                            bVar5 = g11;
                                        } else {
                                            K4.b.b(i33, 2, i34);
                                            K4.b g12 = g11.g();
                                            while (true) {
                                                int i35 = g12.i();
                                                if (i35 != 0) {
                                                    int i36 = i35 >>> 3;
                                                    int i37 = i35 & 7;
                                                    switch (i36) {
                                                        case 1:
                                                            bVar6 = g11;
                                                            K4.b.b(i36, 2, i37);
                                                            g12.h();
                                                            break;
                                                        case 2:
                                                            bVar6 = g11;
                                                            K4.b.b(i36, 0, i37);
                                                            g12.j();
                                                            break;
                                                        case 3:
                                                            bVar6 = g11;
                                                            K4.b.b(i36, 0, i37);
                                                            g12.j();
                                                            break;
                                                        case 4:
                                                            bVar6 = g11;
                                                            K4.b.b(i36, 0, i37);
                                                            g12.j();
                                                            break;
                                                        case 5:
                                                            bVar6 = g11;
                                                            K4.b.b(i36, 2, i37);
                                                            g12.h();
                                                            break;
                                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                            bVar6 = g11;
                                                            K4.b.b(i36, 2, i37);
                                                            g12.h();
                                                            break;
                                                        default:
                                                            g12.m(i37);
                                                            bVar6 = g11;
                                                            break;
                                                    }
                                                    g11 = bVar6;
                                                } else {
                                                    bVar5 = g11;
                                                    arrayList13.add(new Object());
                                                }
                                            }
                                        }
                                    } else {
                                        bVar5 = g11;
                                        K4.b.b(i33, 2, i34);
                                        bVar5.h();
                                    }
                                    g11 = bVar5;
                                } else {
                                    io.sentry.hints.j jVar = new io.sentry.hints.j(10);
                                    Collections.unmodifiableList(arrayList13);
                                    arrayList8.add(jVar);
                                    arrayList = arrayList5;
                                    i9 = i13;
                                    break;
                                }
                            }
                        case 19:
                            bVar = bVar8;
                            K4.b.b(i11, 2, i12);
                            K4.b g13 = bVar.g();
                            while (true) {
                                int i38 = g13.i();
                                if (i38 != 0) {
                                    int i39 = i38 >>> 3;
                                    int i40 = i38 & 7;
                                    if (i39 != 1) {
                                        if (i39 != 2) {
                                            if (i39 != 3) {
                                                if (i39 != 4) {
                                                    g13.m(i40);
                                                } else {
                                                    K4.b.b(i39, 0, i40);
                                                    g13.j();
                                                }
                                            } else {
                                                K4.b.b(i39, 2, i40);
                                                g13.h();
                                            }
                                        } else {
                                            K4.b.b(i39, 2, i40);
                                            g13.h();
                                        }
                                    } else {
                                        K4.b.b(i39, 0, i40);
                                        g13.j();
                                    }
                                } else {
                                    arrayList9.add(new Object());
                                    arrayList = arrayList5;
                                    i9 = i13;
                                    break;
                                }
                            }
                        case 20:
                            bVar = bVar8;
                            K4.b.b(i11, 0, i12);
                            bVar.j();
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 21:
                            bVar = bVar8;
                            int i41 = 2;
                            K4.b.b(i11, 2, i12);
                            K4.b g14 = bVar.g();
                            while (true) {
                                int i42 = g14.i();
                                if (i42 != 0) {
                                    int i43 = i42 >>> 3;
                                    int i44 = i42 & 7;
                                    if (i43 != 1) {
                                        if (i43 != i41) {
                                            g14.m(i44);
                                        } else {
                                            K4.b.b(i43, i41, i44);
                                            g14.f();
                                        }
                                    } else {
                                        K4.b.b(i43, i41, i44);
                                        g14.f();
                                    }
                                    i41 = 2;
                                } else {
                                    arrayList5.add(new f(10));
                                    arrayList = arrayList5;
                                    i9 = i13;
                                    break;
                                }
                            }
                        case 22:
                            bVar = bVar8;
                            K4.b.b(i11, 0, i12);
                            i7 = (int) bVar.j();
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 23:
                            bVar = bVar8;
                            K4.b.b(i11, 0, i12);
                            bVar.e();
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 24:
                            bVar = bVar8;
                            K4.b.b(i11, 0, i12);
                            EnumC0933a.a((int) bVar.j());
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 25:
                            bVar = bVar8;
                            K4.b.b(i11, 2, i12);
                            K6.c(bVar.g(), hashMap2);
                            arrayList = arrayList5;
                            i9 = i13;
                            break;
                        case 26:
                            K4.b.b(i11, 2, i12);
                            K4.b g15 = bVar8.g();
                            ArrayList arrayList14 = new ArrayList();
                            while (true) {
                                int i45 = g15.i();
                                if (i45 != 0) {
                                    int i46 = i45 >>> 3;
                                    K4.b bVar11 = bVar8;
                                    int i47 = i45 & 7;
                                    if (i46 != 1) {
                                        if (i46 != 2) {
                                            g15.m(i47);
                                            bVar7 = g15;
                                        } else {
                                            K4.b.b(i46, 2, i47);
                                            K4.b g16 = g15.g();
                                            while (true) {
                                                int i48 = g16.i();
                                                if (i48 != 0) {
                                                    int i49 = i48 >>> 3;
                                                    int i50 = i48 & 7;
                                                    K4.b bVar12 = g15;
                                                    if (i49 != 1) {
                                                        if (i49 != 2) {
                                                            if (i49 != 3) {
                                                                g16.m(i50);
                                                            } else {
                                                                K4.b.b(i49, 0, i50);
                                                                g16.j();
                                                            }
                                                        } else {
                                                            K4.b.b(i49, 0, i50);
                                                            g16.j();
                                                        }
                                                    } else {
                                                        K4.b.b(i49, 2, i50);
                                                        K6.a(g16.g());
                                                    }
                                                    g15 = bVar12;
                                                } else {
                                                    bVar7 = g15;
                                                    arrayList14.add(new h(10));
                                                }
                                            }
                                        }
                                    } else {
                                        bVar7 = g15;
                                        K4.b.b(i46, 0, i47);
                                        bVar7.j();
                                    }
                                    g15 = bVar7;
                                    bVar8 = bVar11;
                                } else {
                                    bVar = bVar8;
                                    Collections.unmodifiableList(arrayList14);
                                    arrayList = arrayList5;
                                    i9 = i13;
                                    break;
                                }
                            }
                    }
                    str2 = str4;
                    bVar8 = bVar;
                    arrayList5 = arrayList;
                } else {
                    String str9 = str2;
                    int i51 = i9;
                    List unmodifiableList = Collections.unmodifiableList(arrayList4);
                    Collections.unmodifiableList(arrayList5);
                    Collections.unmodifiableList(arrayList6);
                    Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                    Collections.unmodifiableMap(hashMap2);
                    List unmodifiableList2 = Collections.unmodifiableList(arrayList7);
                    Collections.unmodifiableList(arrayList8);
                    Collections.unmodifiableList(arrayList9);
                    SentryEvent sentryEvent = new SentryEvent();
                    sentryEvent.setLevel(SentryLevel.FATAL);
                    sentryEvent.setPlatform("native");
                    ?? obj = new Object();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = unmodifiableList.iterator();
                    if (it.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it.next());
                            if (it.hasNext()) {
                                sb.append((CharSequence) " ");
                            }
                        }
                    }
                    String sb2 = sb.toString();
                    if (bVar9 != null) {
                        Locale locale = Locale.ROOT;
                        if (!str3.isEmpty()) {
                            str = str3.concat(": ");
                        } else {
                            str = str9;
                        }
                        obj.f10019H = str + "Fatal signal " + ((String) bVar9.f905c) + " (" + bVar9.f903a + "), " + ((String) bVar9.f906d) + " (" + bVar9.f904b + "), pid = " + i8 + " (" + sb2 + ")";
                    } else {
                        Locale locale2 = Locale.ROOT;
                        obj.f10019H = "Fatal exit pid = " + i8 + " (" + sb2 + ")";
                    }
                    sentryEvent.setMessage(obj);
                    ArrayList arrayList15 = new ArrayList();
                    Iterator it2 = unmodifiableList2.iterator();
                    b bVar13 = null;
                    while (it2.hasNext()) {
                        C0937e c0937e = (C0937e) it2.next();
                        boolean z7 = c0937e.f7398d;
                        long j8 = c0937e.f7396b;
                        long j9 = c0937e.f7395a;
                        Map map2 = unmodifiableMap;
                        Iterator it3 = it2;
                        long j10 = c0937e.f7397c;
                        String str10 = c0937e.f7400f;
                        String str11 = c0937e.f7399e;
                        if (!z7 || str11.isEmpty()) {
                            map = map2;
                            bVar13 = bVar13;
                        } else {
                            map = map2;
                            bVar13 = bVar13;
                            if (!str11.startsWith("/dev/")) {
                                bVar13 = bVar13;
                                if (!str10.isEmpty()) {
                                    if (bVar13 != null && bVar13.f9215a.equals(str11) && bVar13.f9216b.equals(str10)) {
                                        bVar13.f9218d = Math.max(bVar13.f9218d, j8);
                                        bVar13.f9219e = j9;
                                        bVar13.f9220f = j8;
                                        bVar13.f9221g = j10;
                                        bVar13 = bVar13;
                                    } else {
                                        if (bVar13 != null && (a7 = bVar13.a()) != null) {
                                            arrayList15.add(a7);
                                        }
                                        ?? obj2 = new Object();
                                        obj2.f9215a = str11;
                                        obj2.f9216b = str10;
                                        obj2.f9217c = j9;
                                        obj2.f9218d = j8;
                                        obj2.f9219e = j9;
                                        obj2.f9220f = j8;
                                        obj2.f9221g = j10;
                                        bVar13 = obj2;
                                    }
                                } else if (bVar13 != null) {
                                    long j11 = i7;
                                    i6 = i8;
                                    if (bVar13.f9215a.equals(str11)) {
                                        long j12 = bVar13.f9220f;
                                        if (j9 >= j12) {
                                            long j13 = bVar13.f9221g;
                                            if (j10 >= j13) {
                                                long j14 = (j9 - j12) - (j10 - (j13 + (j12 - bVar13.f9219e)));
                                                if (j11 <= 0) {
                                                    j11 = 4096;
                                                }
                                                long max = Math.max(j11, 16384L);
                                                if (j14 >= (-max) && j14 <= max) {
                                                    bVar13.f9218d = Math.max(bVar13.f9218d, j8);
                                                    bVar13.f9219e = j9;
                                                    bVar13.f9220f = j8;
                                                    bVar13.f9221g = j10;
                                                }
                                            }
                                        }
                                    }
                                    it2 = it3;
                                    unmodifiableMap = map;
                                    i8 = i6;
                                    bVar13 = bVar13;
                                }
                            }
                        }
                        i6 = i8;
                        it2 = it3;
                        unmodifiableMap = map;
                        i8 = i6;
                        bVar13 = bVar13;
                    }
                    Map map3 = unmodifiableMap;
                    int i52 = i8;
                    if (bVar13 != null && (a6 = bVar13.a()) != null) {
                        arrayList15.add(a6);
                    }
                    ?? obj3 = new Object();
                    obj3.b(arrayList15);
                    sentryEvent.setDebugMeta(obj3);
                    ?? obj4 = new Object();
                    if (bVar9 != null) {
                        String str12 = (String) bVar9.f905c;
                        obj4.f10035H = str12;
                        cVar = this;
                        obj4.f10036L = (String) cVar.f9226X.get(str12);
                        ?? obj5 = new Object();
                        obj5.f10128H = a.TOMBSTONE.getValue();
                        obj5.f10131Q = Boolean.FALSE;
                        obj5.f10134Z = Boolean.TRUE;
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("number", Integer.valueOf(bVar9.f903a));
                        hashMap3.put("name", (String) bVar9.f905c);
                        hashMap3.put("code", Integer.valueOf(bVar9.f904b));
                        hashMap3.put("code_name", (String) bVar9.f906d);
                        obj5.f10132X = new HashMap(hashMap3);
                        obj4.f10040Y = obj5;
                    } else {
                        cVar = this;
                    }
                    obj4.f10038Q = Long.valueOf(i51);
                    ArrayList arrayList16 = new ArrayList(1);
                    arrayList16.add(obj4);
                    sentryEvent.setExceptions(arrayList16);
                    List<SentryException> exceptions = sentryEvent.getExceptions();
                    Objects.requireNonNull(exceptions);
                    SentryException sentryException = exceptions.get(0);
                    ArrayList arrayList17 = new ArrayList();
                    Iterator it4 = map3.entrySet().iterator();
                    while (it4.hasNext()) {
                        C0939g c0939g = (C0939g) ((Map.Entry) it4.next()).getValue();
                        ?? obj6 = new Object();
                        obj6.f10213H = Long.valueOf(((Integer) r5.getKey()).intValue());
                        obj6.f10215M = c0939g.f7404b;
                        ArrayList arrayList18 = new ArrayList();
                        Iterator it5 = c0939g.f7406d.iterator();
                        while (it5.hasNext()) {
                            C0934b c0934b = (C0934b) it5.next();
                            String str13 = c0934b.f7393d;
                            long j15 = c0934b.f7391b;
                            String str14 = c0934b.f7392c;
                            Iterator it6 = it4;
                            if (str13.endsWith("libart.so") || (str13.startsWith("<anonymous") && str14.isEmpty())) {
                                it4 = it6;
                            } else {
                                ?? obj7 = new Object();
                                obj7.f10198e0 = str13;
                                obj7.f10191X = str14;
                                Iterator it7 = it5;
                                obj7.f10202j0 = String.format("0x%x", Long.valueOf(j15));
                                if (!c0934b.f7394e.isEmpty()) {
                                    long j16 = c0934b.f7390a;
                                    if (j15 >= j16) {
                                        obj7.h0 = String.format("0x%x", Long.valueOf(j15 - j16));
                                    }
                                }
                                if (str14.isEmpty()) {
                                    R3 = Boolean.FALSE;
                                } else {
                                    R3 = C1174q.R(str14, cVar.f9223L, cVar.f9224M);
                                }
                                String str15 = cVar.f9225Q;
                                if (str15 != null && str13.startsWith(str15)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if ((R3 != null && R3.booleanValue()) || z3) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                obj7.f10197d0 = Boolean.valueOf(z4);
                                arrayList18.add(0, obj7);
                                it4 = it6;
                                it5 = it7;
                            }
                        }
                        Iterator it8 = it4;
                        ?? obj8 = new Object();
                        obj8.f10208H = arrayList18;
                        obj8.f10211Q = s.NONE;
                        HashMap hashMap4 = new HashMap();
                        for (C0938f c0938f : c0939g.f7405c) {
                            hashMap4.put(c0938f.f7401a, String.format("0x%x", Long.valueOf(c0938f.f7402b)));
                        }
                        obj8.f10209L = hashMap4;
                        obj6.f10221b0 = obj8;
                        int i53 = c0939g.f7403a;
                        if (i51 == i53) {
                            obj6.f10217X = Boolean.TRUE;
                            sentryException.f10039X = obj8;
                        }
                        int i54 = i52;
                        if (i54 == i53) {
                            obj6.f10215M = "main";
                            obj6.f10220a0 = Boolean.TRUE;
                        }
                        arrayList17.add(obj6);
                        i52 = i54;
                        it4 = it8;
                    }
                    sentryEvent.setThreads(arrayList17);
                    return sentryEvent;
                }
            }
        } else {
            throw new IOException("No InputStream provided; use parse(Tombstone) instead.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f9222H;
        if (inputStream != null) {
            inputStream.close();
        }
    }
}
