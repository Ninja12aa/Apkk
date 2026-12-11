package I3;

import B.AbstractC0012e;
import B.AbstractC0020i;
import B.B0;
import B.C0015f0;
import B.InterfaceC0021i0;
import B.W;
import B.u0;
import C.p;
import D.C0073c;
import D.InterfaceC0110v;
import D.O;
import F.e;
import F.h;
import F.i;
import F.s;
import H1.C0145b;
import H1.InterfaceC0152i;
import H1.M;
import H1.w;
import I.c;
import K0.g;
import M.b;
import T3.d;
import W2.u;
import X2.D2;
import X2.D3;
import Y2.A;
import Y2.AbstractC0535t;
import Y2.F6;
import Y2.Q7;
import Y2.g8;
import Y2.r;
import Z3.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0966u1;
import com.google.android.gms.internal.measurement.C0993x1;
import com.google.android.gms.internal.measurement.R1;
import com.google.android.gms.internal.measurement.T1;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.G;
import g3.InterfaceC1412w;
import h0.C1434e;
import h0.C1436g;
import io.flutter.Build;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k3.InterfaceC1492e;
import kotlin.jvm.internal.l;
import mx.kelder.R;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a implements e, InterfaceC0152i, InterfaceC1492e, Q7, P2.e, T0.a, d, InterfaceC1412w {

    /* renamed from: T, reason: collision with root package name */
    public static a f2109T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ a f2110U = new a(19);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ a f2111V = new a(20);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ a f2112W = new a(21);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ a f2113X = new a(22);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ a f2114Y = new a(23);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ a f2115Z = new a(24);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ a f2116a0 = new a(25);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ a f2117b0 = new a(26);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ a f2118c0 = new a(27);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ a f2119d0 = new a(28);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ a f2120e0 = new a(29);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2121S;

    public /* synthetic */ a(int i5) {
        this.f2121S = i5;
    }

    public static final B0 c(JSONObject jSONObject) {
        String optString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i5);
            String permission = optJSONObject.optString("permission");
            l.e(permission, "permission");
            if (permission.length() != 0 && !permission.equals("installed") && (optString = optJSONObject.optString("status")) != null) {
                int hashCode = optString.hashCode();
                if (hashCode != -1309235419) {
                    if (hashCode != 280295099) {
                        if (hashCode == 568196142 && optString.equals("declined")) {
                            arrayList2.add(permission);
                        }
                    } else if (optString.equals("granted")) {
                        arrayList.add(permission);
                    }
                } else if (optString.equals("expired")) {
                    arrayList3.add(permission);
                }
            }
        }
        B0 b02 = new B0(10, false);
        b02.f63T = arrayList;
        b02.f64U = arrayList2;
        b02.f65V = arrayList3;
        return b02;
    }

    public static long g() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }

    public static final boolean k() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public Object d(Object obj) {
        u0 u0Var;
        Bitmap createBitmap;
        i iVar;
        u0 u0Var2 = null;
        int i5 = 2;
        switch (this.f2121S) {
            case 1:
                b bVar = (b) obj;
                try {
                    try {
                        int i6 = bVar.f2372c;
                        Object obj2 = bVar.f2370a;
                        int i7 = bVar.f2375f;
                        if (i6 == 35) {
                            InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) obj2;
                            boolean z2 = i7 % 180 != 0;
                            u0Var = new u0(AbstractC0012e.a(z2 ? interfaceC0021i0.getHeight() : interfaceC0021i0.getWidth(), z2 ? interfaceC0021i0.getWidth() : interfaceC0021i0.getHeight(), 1, 2));
                            try {
                                W d4 = ImageProcessingUtil.d(interfaceC0021i0, u0Var, ByteBuffer.allocateDirect(interfaceC0021i0.getWidth() * interfaceC0021i0.getHeight() * 4), i7, false);
                                interfaceC0021i0.close();
                                if (d4 == null) {
                                    throw new C0015f0("Can't covert YUV to RGB", null);
                                }
                                createBitmap = D2.a(d4);
                                d4.close();
                            } catch (UnsupportedOperationException e6) {
                                e = e6;
                                throw new C0015f0("Can't convert " + (bVar.f2372c == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                            } catch (Throwable th) {
                                th = th;
                                u0Var2 = u0Var;
                                if (u0Var2 != null) {
                                    u0Var2.close();
                                }
                                throw th;
                            }
                        } else {
                            if (i6 != 256) {
                                throw new IllegalArgumentException("Invalid postview image format : " + bVar.f2372c);
                            }
                            InterfaceC0021i0 interfaceC0021i02 = (InterfaceC0021i0) obj2;
                            Bitmap a3 = D2.a(interfaceC0021i02);
                            interfaceC0021i02.close();
                            Matrix matrix = new Matrix();
                            matrix.postRotate(i7);
                            u0Var = null;
                            createBitmap = Bitmap.createBitmap(a3, 0, 0, a3.getWidth(), a3.getHeight(), matrix, true);
                        }
                        if (u0Var != null) {
                            u0Var.close();
                        }
                        return createBitmap;
                    } catch (UnsupportedOperationException e7) {
                        e = e7;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            default:
                C.d dVar = (C.d) obj;
                InterfaceC0021i0 interfaceC0021i03 = dVar.f411b;
                p pVar = dVar.f410a;
                if (D2.c(interfaceC0021i03.v())) {
                    try {
                        h hVar = i.f1432b;
                        ByteBuffer y6 = interfaceC0021i03.e()[0].y();
                        y6.rewind();
                        byte[] bArr = new byte[y6.capacity()];
                        y6.get(bArr);
                        i iVar2 = new i(new g(new ByteArrayInputStream(bArr)));
                        interfaceC0021i03.e()[0].y().rewind();
                        iVar = iVar2;
                    } catch (IOException e8) {
                        throw new C0015f0("Failed to extract EXIF data.", e8);
                    }
                } else {
                    iVar = null;
                }
                if (((ImageCaptureRotationOptionQuirk) J.b.f2134a.c(ImageCaptureRotationOptionQuirk.class)) != null) {
                    C0073c c0073c = O.f950i;
                } else if (D2.c(interfaceC0021i03.v())) {
                    v0.e.f(iVar, "JPEG image must have exif.");
                    Size size = new Size(interfaceC0021i03.getWidth(), interfaceC0021i03.getHeight());
                    int b2 = pVar.f453d - iVar.b();
                    Size size2 = s.c(s.h(b2)) ? new Size(size.getHeight(), size.getWidth()) : size;
                    Matrix a6 = s.a(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), b2, false);
                    RectF rectF = new RectF(pVar.f452c);
                    a6.mapRect(rectF);
                    rectF.sort();
                    Rect rect = new Rect();
                    rectF.round(rect);
                    int b4 = iVar.b();
                    Matrix matrix2 = new Matrix(pVar.f455f);
                    matrix2.postConcat(a6);
                    InterfaceC0110v bVar2 = interfaceC0021i03.g() instanceof c ? ((c) interfaceC0021i03.g()).f2064a : new K3.b(i5);
                    interfaceC0021i03.v();
                    return new b(interfaceC0021i03, iVar, interfaceC0021i03.v(), size2, rect, b4, matrix2, bVar2);
                }
                Rect rect2 = pVar.f452c;
                InterfaceC0110v bVar3 = interfaceC0021i03.g() instanceof c ? ((c) interfaceC0021i03.g()).f2064a : new K3.b(i5);
                int i8 = pVar.f453d;
                Matrix matrix3 = pVar.f455f;
                Size size3 = new Size(interfaceC0021i03.getWidth(), interfaceC0021i03.getHeight());
                if (D2.c(interfaceC0021i03.v())) {
                    v0.e.f(iVar, "JPEG image must have Exif.");
                }
                return new b(interfaceC0021i03, iVar, interfaceC0021i03.v(), size3, rect2, i8, matrix3, bVar3);
        }
    }

    public synchronized M e() {
        M m6;
        try {
            if (M.f1874e == null) {
                R0.b a3 = R0.b.a(w.a());
                l.e(a3, "getInstance(applicationContext)");
                M.f1874e = new M(a3, new C0145b(1));
            }
            m6 = M.f1874e;
            if (m6 == null) {
                l.k("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m6;
    }

    @Override // Y2.Q7
    public Object f(Object obj) {
        switch (this.f2121S) {
            case 8:
                return new O3.a((g8) obj);
            default:
                F6 f6 = (F6) obj;
                List d4 = Q3.e.d(f6.f4480T);
                String str = f6.f4482V;
                if (D3.b(str)) {
                    str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                }
                String str2 = str;
                Rect b2 = Q3.e.b(d4);
                String str3 = f6.f4484X;
                if (D3.b(str3)) {
                    str3 = "und";
                }
                String str4 = str3;
                float f7 = f6.f4480T.f4491W;
                r rVar = AbstractC0535t.f4884T;
                return new O3.a(str2, b2, d4, str4, f6.f4483W, f7, A.f4167W);
        }
    }

    @Override // H1.InterfaceC0152i
    public String h() {
        return "oauth/access_token";
    }

    @Override // T0.a
    public CharSequence i(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return listPreference.f6216S.getString(R.string.not_set);
        }
        return null;
    }

    @Override // P2.e
    public P2.d j(Context context, String str, P2.c cVar) {
        P2.d dVar = new P2.d();
        dVar.f2855a = cVar.b(context, str);
        int i5 = 1;
        int a3 = cVar.a(context, str, true);
        dVar.f2856b = a3;
        int i6 = dVar.f2855a;
        if (i6 == 0) {
            i6 = 0;
            if (a3 == 0) {
                i5 = 0;
                dVar.f2857c = i5;
                return dVar;
            }
        }
        if (i6 >= a3) {
            i5 = -1;
        }
        dVar.f2857c = i5;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v40 */
    @Override // T3.d
    public W3.b n(String str, int i5, EnumMap enumMap) {
        int i6;
        int i7;
        int i8;
        int i9;
        char c6;
        char c7;
        int i10;
        byte[] bArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        W3.b bVar;
        int i17;
        int i18;
        boolean z2;
        int i19;
        int i20 = 0;
        int i21 = 14;
        int i22 = 4;
        int i23 = 2;
        int i24 = 1;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i5 != 6) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(AbstractC0020i.t(i5)));
        }
        Z3.g gVar = Z3.g.f5096S;
        Z3.g gVar2 = (Z3.g) enumMap.get(T3.a.f3094U);
        if (gVar2 != null) {
            gVar = gVar2;
        }
        if (enumMap.get(T3.a.f3095V) != null) {
            throw new ClassCastException();
        }
        if (enumMap.get(T3.a.f3096W) != null) {
            throw new ClassCastException();
        }
        int i25 = 3;
        Z3.c[] cVarArr = {new K3.b(i21), new u(i21), new Z3.h(i20), new Z3.h(i24), new E1.g(15), new L3.a(i21)};
        Z3.d dVar = new Z3.d(str);
        dVar.f5077b = gVar;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 236);
            dVar.f5082g = 2;
            dVar.f5079d += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            dVar.d((char) 237);
            dVar.f5082g = 2;
            dVar.f5079d += 7;
        }
        int i26 = 0;
        while (dVar.b()) {
            cVarArr[i26].e(dVar);
            int i27 = dVar.f5080e;
            if (i27 >= 0) {
                dVar.f5080e = -1;
                i26 = i27;
            }
        }
        StringBuilder sb = dVar.f5078c;
        int length = sb.length();
        dVar.c(sb.length());
        int i28 = dVar.f5081f.f5089b;
        if (length < i28 && i26 != 0 && i26 != 5 && i26 != 4) {
            dVar.d((char) 254);
        }
        if (sb.length() < i28) {
            sb.append((char) 129);
        }
        while (sb.length() < i28) {
            int length2 = ((sb.length() + 1) * 149) % 253;
            int i29 = length2 + 130;
            if (i29 > 254) {
                i29 = length2 - 124;
            }
            sb.append((char) i29);
        }
        String sb2 = sb.toString();
        f e6 = f.e(sb2.length(), gVar);
        int[] iArr = Z3.e.f5083a;
        int length3 = sb2.length();
        int i30 = e6.f5089b;
        if (length3 != i30) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        int i31 = e6.f5090c;
        StringBuilder sb3 = new StringBuilder(i30 + i31);
        sb3.append(sb2);
        int c8 = e6.c();
        if (c8 == 1) {
            sb3.append(Z3.e.a(i31, sb2));
        } else {
            sb3.setLength(sb3.capacity());
            int[] iArr2 = new int[c8];
            int[] iArr3 = new int[c8];
            int[] iArr4 = new int[c8];
            int i32 = 0;
            while (i32 < c8) {
                int i33 = i32 + 1;
                iArr2[i32] = e6.a(i33);
                iArr3[i32] = e6.f5095h;
                iArr4[i32] = 0;
                if (i32 > 0) {
                    iArr4[i32] = iArr4[i32 - 1] + iArr2[i32];
                }
                i32 = i33;
            }
            for (int i34 = 0; i34 < c8; i34++) {
                StringBuilder sb4 = new StringBuilder(iArr2[i34]);
                for (int i35 = i34; i35 < i30; i35 += c8) {
                    sb4.append(sb2.charAt(i35));
                }
                String a3 = Z3.e.a(iArr3[i34], sb4.toString());
                int i36 = i34;
                int i37 = 0;
                while (i36 < iArr3[i34] * c8) {
                    sb3.setCharAt(i30 + i36, a3.charAt(i37));
                    i36 += c8;
                    i37++;
                }
            }
        }
        String sb5 = sb3.toString();
        int b2 = e6.b();
        int i38 = e6.f5091d;
        int d4 = e6.d();
        int i39 = e6.f5092e;
        Z3.b bVar2 = new Z3.b(sb5, b2 * i38, d4 * i39);
        int i40 = 0;
        int i41 = 0;
        int i42 = 4;
        while (true) {
            i6 = bVar2.f5073b;
            i7 = bVar2.f5072a;
            if (i42 == i7 && i40 == 0) {
                int i43 = i7 - 1;
                bVar2.b(i43, i20, i41, i24);
                bVar2.b(i43, i24, i41, i23);
                int i44 = i25;
                bVar2.b(i43, i23, i41, i44);
                bVar2.b(i20, i6 - 2, i41, i22);
                int i45 = i6 - 1;
                i8 = i22;
                bVar2.b(i20, i45, i41, 5);
                bVar2.b(i24, i45, i41, 6);
                bVar2.b(i23, i45, i41, 7);
                bVar2.b(i44, i45, i41, 8);
                i41++;
            } else {
                i8 = i22;
            }
            i9 = i7 - 2;
            if (i42 == i9 && i40 == 0 && i6 % 4 != 0) {
                bVar2.b(i7 - 3, i20, i41, i24);
                bVar2.b(i9, i20, i41, i23);
                bVar2.b(i7 - 1, i20, i41, 3);
                bVar2.b(i20, i6 - 4, i41, i8);
                bVar2.b(i20, i6 - 3, i41, 5);
                bVar2.b(i20, i6 - 2, i41, 6);
                int i46 = i6 - 1;
                bVar2.b(i20, i46, i41, 7);
                c6 = '\b';
                bVar2.b(i24, i46, i41, 8);
                i41++;
            } else {
                c6 = '\b';
            }
            if (i42 != i9 || i40 != 0) {
                c7 = c6;
            } else if (i6 % 8 == 4) {
                bVar2.b(i7 - 3, i20, i41, i24);
                bVar2.b(i9, i20, i41, i23);
                bVar2.b(i7 - 1, i20, i41, 3);
                bVar2.b(i20, i6 - 2, i41, 4);
                int i47 = i6 - 1;
                bVar2.b(i20, i47, i41, 5);
                bVar2.b(i24, i47, i41, 6);
                bVar2.b(i23, i47, i41, 7);
                c7 = '\b';
                bVar2.b(3, i47, i41, 8);
                i41++;
            } else {
                c7 = '\b';
            }
            if (i42 != i7 + 4 || i40 != i23) {
                i10 = i23;
            } else if (i6 % 8 == 0) {
                int i48 = i7 - 1;
                bVar2.b(i48, 0, i41, i24);
                int i49 = i6 - 1;
                bVar2.b(i48, i49, i41, i23);
                i10 = i23;
                int i50 = i6 - 3;
                bVar2.b(0, i50, i41, 3);
                int i51 = i6 - 2;
                bVar2.b(0, i51, i41, 4);
                bVar2.b(0, i49, i41, 5);
                bVar2.b(1, i50, i41, 6);
                bVar2.b(1, i51, i41, 7);
                bVar2.b(1, i49, i41, 8);
                i41++;
                while (true) {
                    bArr = (byte[]) bVar2.f5075d;
                    if (i42 < i7 && i40 >= 0 && bArr[(i42 * i6) + i40] < 0) {
                        bVar2.d(i42, i40, i41);
                        i41++;
                    }
                    i11 = i42 - 2;
                    i12 = i40 + 2;
                    if (i11 < 0 || i12 >= i6) {
                        break;
                    }
                    i42 = i11;
                    i40 = i12;
                }
                i13 = i42 - 1;
                i14 = i40 + 5;
                while (true) {
                    if (i13 >= 0 && i14 < i6 && bArr[(i13 * i6) + i14] < 0) {
                        bVar2.d(i13, i14, i41);
                        i41++;
                    }
                    i15 = i13 + 2;
                    i16 = i14 - 2;
                    if (i15 >= i7 || i16 < 0) {
                        break;
                    }
                    i13 = i15;
                    i14 = i16;
                }
                i42 = i13 + 5;
                i40 = i14 - 1;
                if (i42 < i7 && i40 >= i6) {
                    break;
                }
                i24 = 1;
                i23 = i10;
                i20 = 0;
                i22 = 4;
                i25 = 3;
            } else {
                i10 = i23;
            }
            while (true) {
                bArr = (byte[]) bVar2.f5075d;
                if (i42 < i7) {
                    bVar2.d(i42, i40, i41);
                    i41++;
                }
                i11 = i42 - 2;
                i12 = i40 + 2;
                if (i11 < 0) {
                    break;
                }
                break;
                i42 = i11;
                i40 = i12;
            }
            i13 = i42 - 1;
            i14 = i40 + 5;
            while (true) {
                if (i13 >= 0) {
                    bVar2.d(i13, i14, i41);
                    i41++;
                }
                i15 = i13 + 2;
                i16 = i14 - 2;
                if (i15 >= i7) {
                    break;
                }
                break;
                i13 = i15;
                i14 = i16;
            }
            i42 = i13 + 5;
            i40 = i14 - 1;
            if (i42 < i7) {
            }
            i24 = 1;
            i23 = i10;
            i20 = 0;
            i22 = 4;
            i25 = 3;
        }
        int i52 = i6 - 1;
        int i53 = i7 - 1;
        if (bArr[(i53 * i6) + i52] < 0) {
            int i54 = (i53 * i6) + i52;
            byte b4 = (byte) 1;
            bArr[i54] = b4;
            bArr[(i9 * i6) + (i6 - 2)] = b4;
        }
        int b6 = e6.b() * i38;
        int d6 = e6.d() * i39;
        B2.r rVar = new B2.r((e6.b() * i38) + (e6.b() << 1), (e6.d() * i39) + (e6.d() << 1));
        int i55 = 0;
        int i56 = 0;
        while (i56 < d6) {
            int i57 = i56 % i39;
            if (i57 == 0) {
                int i58 = 0;
                int i59 = 0;
                while (true) {
                    z2 = true;
                    if (i58 >= (e6.b() * i38) + (e6.b() << 1)) {
                        break;
                    }
                    rVar.c(i59, i58 % 2 == 0, i55);
                    i59++;
                    i58++;
                }
                i55++;
            } else {
                z2 = true;
            }
            int i60 = 0;
            int i61 = 0;
            ?? r15 = z2;
            while (i60 < b6) {
                int i62 = i60 % i38;
                if (i62 == 0) {
                    rVar.c(i61, r15, i55);
                    i61 += r15;
                }
                rVar.c(i61, bArr[(i56 * i6) + i60] == r15 ? r15 : false, i55);
                int i63 = i61 + 1;
                boolean z6 = r15;
                if (i62 == i38 - 1) {
                    rVar.c(i63, i56 % 2 == 0 ? z6 : false, i55);
                    i61 += 2;
                } else {
                    i61 = i63;
                }
                i60++;
                r15 = z6;
            }
            boolean z7 = r15;
            int i64 = i55 + 1;
            if (i57 == i39 - 1) {
                int i65 = 0;
                for (int i66 = 0; i66 < (e6.b() * i38) + (e6.b() << 1); i66 += z7 ? 1 : 0) {
                    rVar.c(i65, z7, i64);
                    i65 += z7 ? 1 : 0;
                }
                i19 = z7 ? 1 : 0;
                i55 += 2;
            } else {
                i19 = z7 ? 1 : 0;
                i55 = i64;
            }
            i56 += i19;
        }
        int i67 = rVar.f378b;
        int max = Math.max(200, i67);
        int i68 = rVar.f379c;
        int max2 = Math.max(200, i68);
        int min = Math.min(max / i67, max2 / i68);
        int i69 = (max - (i67 * min)) / 2;
        int i70 = (max2 - (i68 * min)) / 2;
        if (200 < i68 || 200 < i67) {
            bVar = new W3.b(i67, i68);
            i17 = 0;
            i18 = 0;
        } else {
            bVar = new W3.b(200, 200);
            i17 = i69;
            i18 = i70;
        }
        int[] iArr5 = bVar.f3630V;
        int length4 = iArr5.length;
        for (int i71 = 0; i71 < length4; i71++) {
            iArr5[i71] = 0;
        }
        int i72 = i18;
        int i73 = 0;
        while (i73 < i68) {
            int i74 = i17;
            int i75 = 0;
            while (i75 < i67) {
                if (rVar.a(i75, i73) == 1) {
                    bVar.f(i74, i72, min, min);
                }
                i75++;
                i74 += min;
            }
            i73++;
            i72 += min;
        }
        return bVar;
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // H1.InterfaceC0152i
    public String q() {
        return "fb_extend_sso_token";
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f2121S) {
            case LTE_CA_VALUE:
                return new Boolean(((Boolean) C0993x1.f7659a.get()).booleanValue());
            case 20:
                List list = G.f9110a;
                return (String) C0966u1.f7588a.get();
            case Build.API_LEVELS.API_21 /* 21 */:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(10000L, "measurement.upload.max_conversions_per_day", 68).get()).longValue());
            case Build.API_LEVELS.API_22 /* 22 */:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(44, "measurement.sgtm.service_upload_apps_list", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING).get();
            case Build.API_LEVELS.API_23 /* 23 */:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(1800000L, "measurement.sgtm.batch.retry_interval", 41).get();
            case 24:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(5000L, "measurement.sgtm.upload.min_delay_after_startup", 50).get();
            case 25:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(43200000L, "measurement.upload.backoff_period", 63).get();
            case Build.API_LEVELS.API_26 /* 26 */:
                List list7 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(500L, "measurement.upload.minimum_delay", 28).get();
            case Build.API_LEVELS.API_27 /* 27 */:
                List list8 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(8, "measurement.config.url_scheme", "https").get();
            case Build.API_LEVELS.API_28 /* 28 */:
                List list9 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(4L, "measurement.lifetimevalue.max_currency_tracked", 17).get()).longValue());
            default:
                List list10 = G.f9110a;
                R1.f7106T.get();
                return (String) T1.f7127a.i(5, "measurement.test.string_flag", "---").get();
        }
    }

    public a() {
        this.f2121S = 16;
        new C1434e(0);
        new C1436g();
    }

    @Override // F.e
    public void a() {
    }

    @Override // F.e
    public void close() {
    }

    @Override // F.e
    public void b(String str) {
    }
}
