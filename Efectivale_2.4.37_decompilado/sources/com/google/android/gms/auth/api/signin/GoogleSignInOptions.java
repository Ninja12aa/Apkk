package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: o, reason: collision with root package name */
    public static final GoogleSignInOptions f6932o;

    /* renamed from: p, reason: collision with root package name */
    public static final GoogleSignInOptions f6933p;

    /* renamed from: q, reason: collision with root package name */
    public static final Scope f6934q = new Scope("profile");

    /* renamed from: r, reason: collision with root package name */
    public static final Scope f6935r = new Scope("email");

    /* renamed from: s, reason: collision with root package name */
    public static final Scope f6936s = new Scope("openid");

    /* renamed from: t, reason: collision with root package name */
    public static final Scope f6937t;

    /* renamed from: u, reason: collision with root package name */
    public static final Scope f6938u;

    /* renamed from: v, reason: collision with root package name */
    private static final Comparator f6939v;

    /* renamed from: b, reason: collision with root package name */
    final int f6940b;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f6941e;

    /* renamed from: f, reason: collision with root package name */
    private Account f6942f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6943g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f6944h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f6945i;

    /* renamed from: j, reason: collision with root package name */
    private String f6946j;

    /* renamed from: k, reason: collision with root package name */
    private String f6947k;

    /* renamed from: l, reason: collision with root package name */
    private ArrayList f6948l;

    /* renamed from: m, reason: collision with root package name */
    private String f6949m;

    /* renamed from: n, reason: collision with root package name */
    private Map f6950n;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        private boolean f6952b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6953c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6954d;

        /* renamed from: e, reason: collision with root package name */
        private String f6955e;

        /* renamed from: f, reason: collision with root package name */
        private Account f6956f;

        /* renamed from: g, reason: collision with root package name */
        private String f6957g;

        /* renamed from: i, reason: collision with root package name */
        private String f6959i;

        /* renamed from: a, reason: collision with root package name */
        private Set f6951a = new HashSet();

        /* renamed from: h, reason: collision with root package name */
        private Map f6958h = new HashMap();

        public GoogleSignInOptions a() {
            if (this.f6951a.contains(GoogleSignInOptions.f6938u)) {
                Set set = this.f6951a;
                Scope scope = GoogleSignInOptions.f6937t;
                if (set.contains(scope)) {
                    this.f6951a.remove(scope);
                }
            }
            if (this.f6954d && (this.f6956f == null || !this.f6951a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f6951a), this.f6956f, this.f6954d, this.f6952b, this.f6953c, this.f6955e, this.f6957g, this.f6958h, this.f6959i);
        }

        public a b() {
            this.f6951a.add(GoogleSignInOptions.f6936s);
            return this;
        }

        public a c() {
            this.f6951a.add(GoogleSignInOptions.f6934q);
            return this;
        }

        public a d(Scope scope, Scope... scopeArr) {
            this.f6951a.add(scope);
            this.f6951a.addAll(Arrays.asList(scopeArr));
            return this;
        }
    }

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f6937t = scope;
        f6938u = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.b();
        aVar.c();
        f6932o = aVar.a();
        a aVar2 = new a();
        aVar2.d(scope, new Scope[0]);
        f6933p = aVar2.a();
        CREATOR = new c();
        f6939v = new b();
    }

    private static Map A0(List list) {
        HashMap hashMap = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                hashMap.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.t0()), googleSignInOptionsExtensionParcelable);
            }
        }
        return hashMap;
    }

    public Account R() {
        return this.f6942f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0048, code lost:
    
        if (r1.equals(r4.R()) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.f6948l.size() <= 0 && googleSignInOptions.f6948l.size() <= 0 && this.f6941e.size() == googleSignInOptions.v0().size() && this.f6941e.containsAll(googleSignInOptions.v0())) {
                Account account = this.f6942f;
                if (account == null) {
                    if (googleSignInOptions.R() == null) {
                    }
                }
                if (TextUtils.isEmpty(this.f6946j)) {
                    if (TextUtils.isEmpty(googleSignInOptions.w0())) {
                    }
                } else if (!this.f6946j.equals(googleSignInOptions.w0())) {
                }
                if (this.f6945i == googleSignInOptions.x0() && this.f6943g == googleSignInOptions.y0() && this.f6944h == googleSignInOptions.z0()) {
                    if (TextUtils.equals(this.f6949m, googleSignInOptions.u0())) {
                        return true;
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f6941e;
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(((Scope) arrayList2.get(i6)).t0());
        }
        Collections.sort(arrayList);
        n1.a aVar = new n1.a();
        aVar.a(arrayList);
        aVar.a(this.f6942f);
        aVar.a(this.f6946j);
        aVar.c(this.f6945i);
        aVar.c(this.f6943g);
        aVar.c(this.f6944h);
        aVar.a(this.f6949m);
        return aVar.b();
    }

    public ArrayList t0() {
        return this.f6948l;
    }

    public String u0() {
        return this.f6949m;
    }

    public ArrayList v0() {
        return new ArrayList(this.f6941e);
    }

    public String w0() {
        return this.f6946j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f6940b);
        u1.b.z(parcel, 2, v0(), false);
        u1.b.t(parcel, 3, R(), i6, false);
        u1.b.c(parcel, 4, y0());
        u1.b.c(parcel, 5, z0());
        u1.b.c(parcel, 6, x0());
        u1.b.v(parcel, 7, w0(), false);
        u1.b.v(parcel, 8, this.f6947k, false);
        u1.b.z(parcel, 9, t0(), false);
        u1.b.v(parcel, 10, u0(), false);
        u1.b.b(parcel, a7);
    }

    public boolean x0() {
        return this.f6945i;
    }

    public boolean y0() {
        return this.f6943g;
    }

    public boolean z0() {
        return this.f6944h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleSignInOptions(int i6, ArrayList arrayList, Account account, boolean z6, boolean z7, boolean z8, String str, String str2, ArrayList arrayList2, String str3) {
        this(i6, arrayList, account, z6, z7, z8, str, str2, A0(arrayList2), str3);
    }

    private GoogleSignInOptions(int i6, ArrayList arrayList, Account account, boolean z6, boolean z7, boolean z8, String str, String str2, Map map, String str3) {
        this.f6940b = i6;
        this.f6941e = arrayList;
        this.f6942f = account;
        this.f6943g = z6;
        this.f6944h = z7;
        this.f6945i = z8;
        this.f6946j = str;
        this.f6947k = str2;
        this.f6948l = new ArrayList(map.values());
        this.f6950n = map;
        this.f6949m = str3;
    }
}
