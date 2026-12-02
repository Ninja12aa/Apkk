package p4;

import B4.b;
import E4.g;
import E4.h;
import G2.d;
import G2.e;
import M1.S;
import U3.p;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import g5.C1026t;
import g5.InterfaceC1010d;
import io.sentry.hints.j;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.util.EnumMap;
import k2.InterfaceC1369a;
import l3.q;
import o4.i;
import org.json.JSONObject;
import t1.C1704j;
import t1.G;
import t1.n;
import w3.c;
import y4.EnumC1927a;
import y4.f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1546a implements f, e, J0.e, p, InterfaceC1010d, InterfaceC1369a, c, S {

    /* renamed from: L, reason: collision with root package name */
    public static C1546a f12364L;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12365H;

    public /* synthetic */ C1546a(int i6) {
        this.f12365H = i6;
    }

    @Override // M1.S
    public void a(n nVar) {
        Log.e("G", "Got unexpected exception: " + nVar);
    }

    @Override // G2.e
    public d b(Context context, String str, G2.c cVar) {
        d dVar = new d();
        int d6 = cVar.d(context, str);
        dVar.f1090a = d6;
        if (d6 != 0) {
            dVar.f1092c = -1;
            return dVar;
        }
        int a6 = cVar.a(context, str, true);
        dVar.f1091b = a6;
        if (a6 != 0) {
            dVar.f1092c = 1;
        }
        return dVar;
    }

    @Override // k2.InterfaceC1369a
    public long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override // M1.S
    public void e(JSONObject jSONObject) {
        String str;
        Uri uri;
        Uri uri2 = null;
        if (jSONObject != null) {
            str = jSONObject.optString(User.JsonKeys.ID);
        } else {
            str = null;
        }
        if (str == null) {
            Log.w("G", "No user ID returned on Me request");
            return;
        }
        String optString = jSONObject.optString("link");
        String optString2 = jSONObject.optString("profile_picture", null);
        String optString3 = jSONObject.optString("first_name");
        String optString4 = jSONObject.optString("middle_name");
        String optString5 = jSONObject.optString("last_name");
        String optString6 = jSONObject.optString("name");
        if (optString != null) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        if (optString2 != null) {
            uri2 = Uri.parse(optString2);
        }
        C1704j.f12976f.f().a(new G(str, optString3, optString4, optString5, optString6, uri, uri2), true);
    }

    @Override // J0.e
    public void g() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y4.f
    public b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        int i6;
        int i7;
        byte[] bArr;
        int i8;
        b bVar;
        int i9;
        int i10;
        boolean z3;
        boolean z4;
        boolean z6;
        if (!str.isEmpty()) {
            if (enumC1927a == EnumC1927a.DATA_MATRIX) {
                g gVar = g.FORCE_NONE;
                g gVar2 = (g) enumMap.get(y4.b.DATA_MATRIX_SHAPE);
                if (gVar2 != null) {
                    gVar = gVar2;
                }
                if (enumMap.get(y4.b.MIN_SIZE) == null) {
                    if (enumMap.get(y4.b.MAX_SIZE) == null) {
                        int i11 = 0;
                        int i12 = 1;
                        E4.c[] cVarArr = {new Object(), new Object(), new h(i11), new h(i12), new Object(), new j(2)};
                        E4.d dVar = new E4.d(str);
                        dVar.f908b = gVar;
                        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
                            dVar.d((char) 236);
                            dVar.f913g = 2;
                            dVar.f910d += 7;
                        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
                            dVar.d((char) 237);
                            dVar.f913g = 2;
                            dVar.f910d += 7;
                        }
                        int i13 = 0;
                        while (dVar.b()) {
                            cVarArr[i13].l(dVar);
                            int i14 = dVar.f911e;
                            if (i14 >= 0) {
                                dVar.f911e = -1;
                                i13 = i14;
                            }
                        }
                        StringBuilder sb = dVar.f909c;
                        int length = sb.length();
                        dVar.c(sb.length());
                        int i15 = dVar.f912f.f920b;
                        if (length < i15 && i13 != 0 && i13 != 5 && i13 != 4) {
                            dVar.d((char) 254);
                        }
                        if (sb.length() < i15) {
                            sb.append((char) 129);
                        }
                        while (sb.length() < i15) {
                            int length2 = ((sb.length() + 1) * 149) % 253;
                            int i16 = length2 + 130;
                            if (i16 > 254) {
                                i16 = length2 - 124;
                            }
                            sb.append((char) i16);
                        }
                        String sb2 = sb.toString();
                        E4.f e5 = E4.f.e(sb2.length(), gVar);
                        int i17 = e5.f923e;
                        int i18 = e5.f922d;
                        int[] iArr = E4.e.f914a;
                        int length3 = sb2.length();
                        int i19 = e5.f920b;
                        int i20 = e5.f921c;
                        if (length3 == i19) {
                            StringBuilder sb3 = new StringBuilder(i19 + i20);
                            sb3.append(sb2);
                            int c6 = e5.c();
                            if (c6 == 1) {
                                sb3.append(E4.e.a(i20, sb2));
                            } else {
                                sb3.setLength(sb3.capacity());
                                int[] iArr2 = new int[c6];
                                int[] iArr3 = new int[c6];
                                int[] iArr4 = new int[c6];
                                int i21 = 0;
                                while (i21 < c6) {
                                    int i22 = i21 + 1;
                                    iArr2[i21] = e5.a(i22);
                                    iArr3[i21] = e5.f926h;
                                    iArr4[i21] = 0;
                                    if (i21 > 0) {
                                        iArr4[i21] = iArr4[i21 - 1] + iArr2[i21];
                                    }
                                    i21 = i22;
                                }
                                for (int i23 = 0; i23 < c6; i23++) {
                                    StringBuilder sb4 = new StringBuilder(iArr2[i23]);
                                    for (int i24 = i23; i24 < i19; i24 += c6) {
                                        sb4.append(sb2.charAt(i24));
                                    }
                                    String a6 = E4.e.a(iArr3[i23], sb4.toString());
                                    int i25 = i23;
                                    int i26 = 0;
                                    while (i25 < iArr3[i23] * c6) {
                                        sb3.setCharAt(i19 + i25, a6.charAt(i26));
                                        i25 += c6;
                                        i26++;
                                    }
                                }
                            }
                            String sb5 = sb3.toString();
                            int b6 = e5.b() * i18;
                            int d6 = e5.d() * i17;
                            E4.b bVar2 = new E4.b(sb5, b6, d6);
                            byte[] bArr2 = (byte[]) bVar2.f906d;
                            int i27 = 0;
                            int i28 = 0;
                            int i29 = 4;
                            while (true) {
                                if (i29 == d6 && i27 == 0) {
                                    int i30 = d6 - 1;
                                    bVar2.b(i30, i11, i28, i12);
                                    bVar2.b(i30, i12, i28, 2);
                                    bVar2.b(i30, 2, i28, 3);
                                    bVar2.b(i11, b6 - 2, i28, 4);
                                    int i31 = b6 - 1;
                                    bVar2.b(i11, i31, i28, 5);
                                    bVar2.b(i12, i31, i28, 6);
                                    bVar2.b(2, i31, i28, 7);
                                    bVar2.b(3, i31, i28, 8);
                                    i28++;
                                }
                                i6 = d6 - 2;
                                if (i29 == i6 && i27 == 0 && b6 % 4 != 0) {
                                    bVar2.b(d6 - 3, i11, i28, i12);
                                    bVar2.b(i6, i11, i28, 2);
                                    bVar2.b(d6 - 1, i11, i28, 3);
                                    bVar2.b(i11, b6 - 4, i28, 4);
                                    bVar2.b(i11, b6 - 3, i28, 5);
                                    bVar2.b(i11, b6 - 2, i28, 6);
                                    int i32 = b6 - 1;
                                    bVar2.b(i11, i32, i28, 7);
                                    bVar2.b(i12, i32, i28, 8);
                                    i28++;
                                }
                                if (i29 == i6 && i27 == 0 && b6 % 8 == 4) {
                                    bVar2.b(d6 - 3, i11, i28, i12);
                                    bVar2.b(i6, i11, i28, 2);
                                    bVar2.b(d6 - 1, i11, i28, 3);
                                    bVar2.b(i11, b6 - 2, i28, 4);
                                    int i33 = b6 - 1;
                                    bVar2.b(i11, i33, i28, 5);
                                    bVar2.b(i12, i33, i28, 6);
                                    i7 = 2;
                                    bVar2.b(2, i33, i28, 7);
                                    bVar2.b(3, i33, i28, 8);
                                    i28++;
                                } else {
                                    i7 = 2;
                                }
                                if (i29 == d6 + 4 && i27 == i7 && b6 % 8 == 0) {
                                    int i34 = d6 - 1;
                                    bVar2.b(i34, 0, i28, 1);
                                    int i35 = b6 - 1;
                                    bVar2.b(i34, i35, i28, i7);
                                    int i36 = b6 - 3;
                                    bVar2.b(0, i36, i28, 3);
                                    int i37 = b6 - 2;
                                    bArr = bArr2;
                                    bVar2.b(0, i37, i28, 4);
                                    bVar2.b(0, i35, i28, 5);
                                    bVar2.b(1, i36, i28, 6);
                                    bVar2.b(1, i37, i28, 7);
                                    bVar2.b(1, i35, i28, 8);
                                    i28++;
                                } else {
                                    bArr = bArr2;
                                }
                                while (true) {
                                    i8 = bVar2.f904b;
                                    if (i29 < d6 && i27 >= 0 && bArr[(i29 * i8) + i27] < 0) {
                                        bVar2.d(i29, i27, i28);
                                        i28++;
                                    }
                                    int i38 = i29 - 2;
                                    int i39 = i27 + 2;
                                    if (i38 < 0 || i39 >= b6) {
                                        break;
                                    }
                                    i29 = i38;
                                    i27 = i39;
                                }
                                int i40 = i29 - 1;
                                int i41 = i27 + 5;
                                while (true) {
                                    if (i40 >= 0 && i41 < b6 && bArr[(i40 * i8) + i41] < 0) {
                                        bVar2.d(i40, i41, i28);
                                        i28++;
                                    }
                                    int i42 = i40 + 2;
                                    int i43 = i41 - 2;
                                    if (i42 >= d6 || i43 < 0) {
                                        break;
                                    }
                                    i40 = i42;
                                    i41 = i43;
                                }
                                i29 = i40 + 5;
                                i27 = i41 - 1;
                                if (i29 >= d6 && i27 >= b6) {
                                    break;
                                }
                                i12 = 1;
                                i11 = 0;
                                bArr2 = bArr;
                            }
                            int i44 = b6 - 1;
                            int i45 = d6 - 1;
                            if (bArr[(i45 * i8) + i44] < 0) {
                                int i46 = (i45 * i8) + i44;
                                byte b7 = (byte) 1;
                                bArr[i46] = b7;
                                bArr[(i6 * i8) + (b6 - 2)] = b7;
                            }
                            int b8 = e5.b() * i18;
                            int d7 = e5.d() * i17;
                            boolean z7 = true;
                            K4.b bVar3 = new K4.b((e5.b() * i18) + (e5.b() << 1), (e5.d() * i17) + (e5.d() << 1));
                            int i47 = 0;
                            int i48 = 0;
                            while (i48 < d7) {
                                int i49 = i48 % i17;
                                if (i49 == 0) {
                                    int i50 = 0;
                                    int i51 = 0;
                                    while (i50 < (e5.b() * i18) + (e5.b() << 1)) {
                                        if (i50 % 2 == 0) {
                                            z6 = z7;
                                        } else {
                                            z6 = false;
                                        }
                                        bVar3.l(i51, i47, z6);
                                        i51++;
                                        i50++;
                                        z7 = true;
                                    }
                                    i47++;
                                }
                                int i52 = 0;
                                for (int i53 = 0; i53 < b8; i53++) {
                                    int i54 = i53 % i18;
                                    if (i54 == 0) {
                                        bVar3.l(i52, i47, true);
                                        i52++;
                                    }
                                    if (bArr[(i48 * i8) + i53] == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    bVar3.l(i52, i47, z3);
                                    int i55 = i52 + 1;
                                    if (i54 == i18 - 1) {
                                        if (i48 % 2 == 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        bVar3.l(i55, i47, z4);
                                        i52 += 2;
                                    } else {
                                        i52 = i55;
                                    }
                                }
                                int i56 = i47 + 1;
                                if (i49 == i17 - 1) {
                                    int i57 = 0;
                                    for (int i58 = 0; i58 < (e5.b() * i18) + (e5.b() << 1); i58++) {
                                        bVar3.l(i57, i56, true);
                                        i57++;
                                    }
                                    i47 += 2;
                                } else {
                                    i47 = i56;
                                }
                                i48++;
                                z7 = true;
                            }
                            int i59 = bVar3.f1685L;
                            int i60 = bVar3.f1686M;
                            int max = Math.max(200, i59);
                            int max2 = Math.max(200, i60);
                            int min = Math.min(max / i59, max2 / i60);
                            int i61 = (max - (i59 * min)) / 2;
                            int i62 = (max2 - (i60 * min)) / 2;
                            if (200 >= i60 && 200 >= i59) {
                                bVar = new b(200, 200);
                                i9 = i61;
                                i10 = i62;
                            } else {
                                bVar = new b(i59, i60);
                                i9 = 0;
                                i10 = 0;
                            }
                            int[] iArr5 = bVar.f668Q;
                            int length4 = iArr5.length;
                            for (int i63 = 0; i63 < length4; i63++) {
                                iArr5[i63] = 0;
                            }
                            int i64 = i10;
                            int i65 = 0;
                            while (i65 < i60) {
                                int i66 = i9;
                                int i67 = 0;
                                while (i67 < i59) {
                                    if (bVar3.c(i67, i65) == 1) {
                                        bVar.c(i66, i64, min, min);
                                    }
                                    i67++;
                                    i66 += min;
                                }
                                i65++;
                                i64 += min;
                            }
                            return bVar;
                        }
                        throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
                    }
                    throw new ClassCastException();
                }
                throw new ClassCastException();
            }
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(enumC1927a)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }

    @Override // w3.c
    public Object j(q qVar) {
        switch (this.f12365H) {
            case 12:
                return new Object();
            case 13:
                return new i((Context) qVar.a(Context.class));
            default:
                return new u4.d((o4.f) qVar.a(o4.f.class));
        }
    }

    @Override // J0.e
    public void k(int i6, Object obj) {
        String str;
        switch (i6) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i6 != 6 && i6 != 7 && i6 != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
    }

    @Override // U3.p
    public Object n() {
        return new ConcurrentHashMap();
    }

    @Override // g5.InterfaceC1010d
    public void t(ByteBuffer byteBuffer, X4.f fVar) {
        C1026t.f7652b.getClass();
        C1026t.c(byteBuffer);
    }

    public /* synthetic */ C1546a(int i6, Object obj) {
        this.f12365H = i6;
    }
}
