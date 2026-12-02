package com.google.android.gms.common.server.response;

import a2.k;
import a2.l;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import u1.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@VisibleForTesting
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new e();

    /* renamed from: b, reason: collision with root package name */
    private final int f7548b;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f7549e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7550f = 2;

    /* renamed from: g, reason: collision with root package name */
    private final zan f7551g;

    /* renamed from: h, reason: collision with root package name */
    private final String f7552h;

    /* renamed from: i, reason: collision with root package name */
    private int f7553i;

    /* renamed from: j, reason: collision with root package name */
    private int f7554j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SafeParcelResponse(int i6, Parcel parcel, zan zanVar) {
        String t02;
        this.f7548b = i6;
        this.f7549e = (Parcel) t1.e.m(parcel);
        this.f7551g = zanVar;
        if (zanVar == null) {
            t02 = null;
        } else {
            t02 = zanVar.t0();
        }
        this.f7552h = t02;
        this.f7553i = 2;
    }

    private final void k(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).t0(), entry);
        }
        sb.append('{');
        int M = u1.a.M(parcel);
        boolean z6 = false;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(u1.a.u(C));
            if (entry2 != null) {
                if (z6) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.A0()) {
                    int i6 = field.f7540g;
                    switch (i6) {
                        case 0:
                            n(sb, field, FastJsonResponse.h(field, Integer.valueOf(u1.a.E(parcel, C))));
                            break;
                        case 1:
                            n(sb, field, FastJsonResponse.h(field, u1.a.c(parcel, C)));
                            break;
                        case 2:
                            n(sb, field, FastJsonResponse.h(field, Long.valueOf(u1.a.H(parcel, C))));
                            break;
                        case 3:
                            n(sb, field, FastJsonResponse.h(field, Float.valueOf(u1.a.A(parcel, C))));
                            break;
                        case 4:
                            n(sb, field, FastJsonResponse.h(field, Double.valueOf(u1.a.y(parcel, C))));
                            break;
                        case 5:
                            n(sb, field, FastJsonResponse.h(field, u1.a.a(parcel, C)));
                            break;
                        case 6:
                            n(sb, field, FastJsonResponse.h(field, Boolean.valueOf(u1.a.v(parcel, C))));
                            break;
                        case 7:
                            n(sb, field, FastJsonResponse.h(field, u1.a.o(parcel, C)));
                            break;
                        case 8:
                        case 9:
                            n(sb, field, FastJsonResponse.h(field, u1.a.g(parcel, C)));
                            break;
                        case 10:
                            Bundle f6 = u1.a.f(parcel, C);
                            HashMap hashMap = new HashMap();
                            for (String str2 : f6.keySet()) {
                                hashMap.put(str2, (String) t1.e.m(f6.getString(str2)));
                            }
                            n(sb, field, FastJsonResponse.h(field, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i6);
                    }
                } else if (field.f7541h) {
                    sb.append("[");
                    switch (field.f7540g) {
                        case 0:
                            a2.b.f(sb, u1.a.j(parcel, C));
                            break;
                        case 1:
                            a2.b.h(sb, u1.a.d(parcel, C));
                            break;
                        case 2:
                            a2.b.g(sb, u1.a.k(parcel, C));
                            break;
                        case 3:
                            a2.b.e(sb, u1.a.i(parcel, C));
                            break;
                        case 4:
                            a2.b.d(sb, u1.a.h(parcel, C));
                            break;
                        case 5:
                            a2.b.h(sb, u1.a.b(parcel, C));
                            break;
                        case 6:
                            a2.b.i(sb, u1.a.e(parcel, C));
                            break;
                        case 7:
                            a2.b.j(sb, u1.a.p(parcel, C));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] m6 = u1.a.m(parcel, C);
                            int length = m6.length;
                            for (int i7 = 0; i7 < length; i7++) {
                                if (i7 > 0) {
                                    sb.append(",");
                                }
                                m6[i7].setDataPosition(0);
                                k(sb, field.y0(), m6[i7]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.f7540g) {
                        case 0:
                            sb.append(u1.a.E(parcel, C));
                            break;
                        case 1:
                            sb.append(u1.a.c(parcel, C));
                            break;
                        case 2:
                            sb.append(u1.a.H(parcel, C));
                            break;
                        case 3:
                            sb.append(u1.a.A(parcel, C));
                            break;
                        case 4:
                            sb.append(u1.a.y(parcel, C));
                            break;
                        case 5:
                            sb.append(u1.a.a(parcel, C));
                            break;
                        case 6:
                            sb.append(u1.a.v(parcel, C));
                            break;
                        case 7:
                            String o6 = u1.a.o(parcel, C);
                            sb.append("\"");
                            sb.append(k.a(o6));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] g6 = u1.a.g(parcel, C);
                            sb.append("\"");
                            sb.append(a2.c.a(g6));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] g7 = u1.a.g(parcel, C);
                            sb.append("\"");
                            sb.append(a2.c.b(g7));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle f7 = u1.a.f(parcel, C);
                            Set<String> keySet = f7.keySet();
                            sb.append("{");
                            boolean z7 = true;
                            for (String str3 : keySet) {
                                if (!z7) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(k.a(f7.getString(str3)));
                                sb.append("\"");
                                z7 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel l6 = u1.a.l(parcel, C);
                            l6.setDataPosition(0);
                            k(sb, field.y0(), l6);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z6 = true;
            }
        }
        if (parcel.dataPosition() == M) {
            sb.append('}');
            return;
        }
        throw new a.C0170a("Overread allowed size end=" + M, parcel);
    }

    private static final void l(StringBuilder sb, int i6, Object obj) {
        switch (i6) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(k.a(t1.e.m(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(a2.c.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(a2.c.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                l.a(sb, (HashMap) t1.e.m(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i6);
        }
    }

    private static final void n(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (field.f7539f) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (i6 != 0) {
                    sb.append(",");
                }
                l(sb, field.f7538e, arrayList.get(i6));
            }
            sb.append("]");
            return;
        }
        l(sb, field.f7538e, obj);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map a() {
        zan zanVar = this.f7551g;
        if (zanVar == null) {
            return null;
        }
        return zanVar.u0((String) t1.e.m(this.f7552h));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object e(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean g(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel j() {
        int i6 = this.f7553i;
        if (i6 != 0) {
            if (i6 == 1) {
                u1.b.b(this.f7549e, this.f7554j);
                this.f7553i = 2;
            }
        } else {
            int a7 = u1.b.a(this.f7549e);
            this.f7554j = a7;
            u1.b.b(this.f7549e, a7);
            this.f7553i = 2;
        }
        return this.f7549e;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        t1.e.n(this.f7551g, "Cannot convert to JSON on client side.");
        Parcel j6 = j();
        j6.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        k(sb, (Map) t1.e.m(this.f7551g.u0((String) t1.e.m(this.f7552h))), j6);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        zan zanVar;
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7548b);
        u1.b.s(parcel, 2, j(), false);
        int i7 = this.f7550f;
        if (i7 != 0) {
            if (i7 != 1) {
                zanVar = this.f7551g;
            } else {
                zanVar = this.f7551g;
            }
        } else {
            zanVar = null;
        }
        u1.b.t(parcel, 3, zanVar, i6, false);
        u1.b.b(parcel, a7);
    }
}
