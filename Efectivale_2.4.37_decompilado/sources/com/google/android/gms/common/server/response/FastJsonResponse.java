package com.google.android.gms.common.server.response;

import a2.k;
import a2.l;
import android.os.Parcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t1.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class FastJsonResponse {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @VisibleForTesting
    @SafeParcelable.Class
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final a CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        private final int f7537b;

        /* renamed from: e, reason: collision with root package name */
        protected final int f7538e;

        /* renamed from: f, reason: collision with root package name */
        protected final boolean f7539f;

        /* renamed from: g, reason: collision with root package name */
        protected final int f7540g;

        /* renamed from: h, reason: collision with root package name */
        protected final boolean f7541h;

        /* renamed from: i, reason: collision with root package name */
        protected final String f7542i;

        /* renamed from: j, reason: collision with root package name */
        protected final int f7543j;

        /* renamed from: k, reason: collision with root package name */
        protected final Class f7544k;

        /* renamed from: l, reason: collision with root package name */
        protected final String f7545l;

        /* renamed from: m, reason: collision with root package name */
        private zan f7546m;

        /* renamed from: n, reason: collision with root package name */
        private final FieldConverter f7547n;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Field(int i6, int i7, boolean z6, int i8, boolean z7, String str, int i9, String str2, zaa zaaVar) {
            this.f7537b = i6;
            this.f7538e = i7;
            this.f7539f = z6;
            this.f7540g = i8;
            this.f7541h = z7;
            this.f7542i = str;
            this.f7543j = i9;
            if (str2 == null) {
                this.f7544k = null;
                this.f7545l = null;
            } else {
                this.f7544k = SafeParcelResponse.class;
                this.f7545l = str2;
            }
            if (zaaVar == null) {
                this.f7547n = null;
            } else {
                this.f7547n = zaaVar.u0();
            }
        }

        public final boolean A0() {
            if (this.f7547n != null) {
                return true;
            }
            return false;
        }

        public int t0() {
            return this.f7543j;
        }

        public final String toString() {
            d.a a7 = t1.d.c(this).a("versionCode", Integer.valueOf(this.f7537b)).a("typeIn", Integer.valueOf(this.f7538e)).a("typeInArray", Boolean.valueOf(this.f7539f)).a("typeOut", Integer.valueOf(this.f7540g)).a("typeOutArray", Boolean.valueOf(this.f7541h)).a("outputFieldName", this.f7542i).a("safeParcelFieldId", Integer.valueOf(this.f7543j)).a("concreteTypeName", x0());
            Class cls = this.f7544k;
            if (cls != null) {
                a7.a("concreteType.class", cls.getCanonicalName());
            }
            FieldConverter fieldConverter = this.f7547n;
            if (fieldConverter != null) {
                a7.a("converterName", fieldConverter.getClass().getCanonicalName());
            }
            return a7.toString();
        }

        final zaa u0() {
            FieldConverter fieldConverter = this.f7547n;
            if (fieldConverter == null) {
                return null;
            }
            return zaa.t0(fieldConverter);
        }

        public final Object w0(Object obj) {
            t1.e.m(this.f7547n);
            return this.f7547n.j(obj);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i6) {
            int a7 = u1.b.a(parcel);
            u1.b.m(parcel, 1, this.f7537b);
            u1.b.m(parcel, 2, this.f7538e);
            u1.b.c(parcel, 3, this.f7539f);
            u1.b.m(parcel, 4, this.f7540g);
            u1.b.c(parcel, 5, this.f7541h);
            u1.b.v(parcel, 6, this.f7542i, false);
            u1.b.m(parcel, 7, t0());
            u1.b.v(parcel, 8, x0(), false);
            u1.b.t(parcel, 9, u0(), i6, false);
            u1.b.b(parcel, a7);
        }

        final String x0() {
            String str = this.f7545l;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final Map y0() {
            t1.e.m(this.f7545l);
            t1.e.m(this.f7546m);
            return (Map) t1.e.m(this.f7546m.u0(this.f7545l));
        }

        public final void z0(zan zanVar) {
            this.f7546m = zanVar;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @ShowFirstParty
    /* loaded from: classes.dex */
    public interface FieldConverter<I, O> {
        Object j(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final Object h(Field field, Object obj) {
        if (field.f7547n != null) {
            return field.w0(obj);
        }
        return obj;
    }

    private static final void i(StringBuilder sb, Field field, Object obj) {
        int i6 = field.f7538e;
        if (i6 != 11) {
            if (i6 == 7) {
                sb.append("\"");
                sb.append(k.a((String) obj));
                sb.append("\"");
                return;
            }
            sb.append(obj);
            return;
        }
        Class cls = field.f7544k;
        t1.e.m(cls);
        sb.append(((FastJsonResponse) cls.cast(obj)).toString());
    }

    public abstract Map a();

    /* JADX INFO: Access modifiers changed from: protected */
    public Object d(Field field) {
        boolean z6;
        String str = field.f7542i;
        if (field.f7544k != null) {
            if (e(str) == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            t1.e.s(z6, "Concrete field shouldn't be value object: %s", field.f7542i);
            try {
                return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
            } catch (Exception e6) {
                throw new RuntimeException(e6);
            }
        }
        return e(str);
    }

    protected abstract Object e(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean f(Field field) {
        if (field.f7540g == 11) {
            if (field.f7541h) {
                throw new UnsupportedOperationException("Concrete type arrays not supported");
            }
            throw new UnsupportedOperationException("Concrete types not supported");
        }
        return g(field.f7542i);
    }

    protected abstract boolean g(String str);

    public String toString() {
        Map a7 = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : a7.keySet()) {
            Field field = (Field) a7.get(str);
            if (f(field)) {
                Object h6 = h(field, d(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (h6 == null) {
                    sb.append("null");
                } else {
                    switch (field.f7540g) {
                        case 8:
                            sb.append("\"");
                            sb.append(a2.c.a((byte[]) h6));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(a2.c.b((byte[]) h6));
                            sb.append("\"");
                            break;
                        case 10:
                            l.a(sb, (HashMap) h6);
                            break;
                        default:
                            if (field.f7539f) {
                                ArrayList arrayList = (ArrayList) h6;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    if (i6 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i6);
                                    if (obj != null) {
                                        i(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                i(sb, field, h6);
                                break;
                            }
                    }
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
