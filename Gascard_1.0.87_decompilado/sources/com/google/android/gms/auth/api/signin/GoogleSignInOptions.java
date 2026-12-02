package com.google.android.gms.auth.api.signin;

import O2.AbstractC0332r8;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p2.C1542d;
import p2.C1543e;
import q2.C1557a;
import t2.InterfaceC1706b;
import t2.InterfaceC1707c;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractC1868a implements InterfaceC1707c, InterfaceC1706b, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: d0, reason: collision with root package name */
    public static final GoogleSignInOptions f6501d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final GoogleSignInOptions f6502e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final Scope f6503f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final Scope f6504g0;
    public static final Scope h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final Scope f6505i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final C1542d f6506j0;

    /* renamed from: H, reason: collision with root package name */
    public final int f6507H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f6508L;

    /* renamed from: M, reason: collision with root package name */
    public final Account f6509M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f6510Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f6511X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f6512Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f6513Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f6514a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f6515b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f6516c0;

    static {
        Scope scope = new Scope(1, "profile");
        f6503f0 = new Scope(1, User.JsonKeys.EMAIL);
        Scope scope2 = new Scope(1, "openid");
        f6504g0 = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        h0 = scope3;
        f6505i0 = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f6505i0)) {
            Scope scope4 = h0;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f6501d0 = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, hashMap, null);
        HashSet hashSet2 = new HashSet();
        HashMap hashMap2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f6505i0)) {
            Scope scope5 = h0;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        f6502e0 = new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, hashMap2, null);
        CREATOR = new C1543e(1);
        f6506j0 = new C1542d(1);
    }

    public GoogleSignInOptions(int i6, ArrayList arrayList, Account account, boolean z3, boolean z4, boolean z6, String str, String str2, HashMap hashMap, String str3) {
        this.f6507H = i6;
        this.f6508L = arrayList;
        this.f6509M = account;
        this.f6510Q = z3;
        this.f6511X = z4;
        this.f6512Y = z6;
        this.f6513Z = str;
        this.f6514a0 = str2;
        this.f6515b0 = new ArrayList(hashMap.values());
        this.f6516c0 = str3;
    }

    public static GoogleSignInOptions b(String str) {
        String str2;
        Account account;
        String str3;
        String str4 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(1, jSONArray.getString(i6)));
        }
        if (jSONObject.has("accountName")) {
            str2 = jSONObject.optString("accountName");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            account = new Account(str2, "com.google");
        } else {
            account = null;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        boolean z3 = jSONObject.getBoolean("idTokenRequested");
        boolean z4 = jSONObject.getBoolean("serverAuthRequested");
        boolean z6 = jSONObject.getBoolean("forceCodeForRefreshToken");
        if (jSONObject.has("serverClientId")) {
            str3 = jSONObject.optString("serverClientId");
        } else {
            str3 = null;
        }
        if (jSONObject.has("hostedDomain")) {
            str4 = jSONObject.optString("hostedDomain");
        }
        return new GoogleSignInOptions(3, arrayList, account, z3, z4, z6, str3, str4, new HashMap(), null);
    }

    public static HashMap c(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1557a c1557a = (C1557a) it.next();
                hashMap.put(Integer.valueOf(c1557a.f12410L), c1557a);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        String str = this.f6513Z;
        ArrayList arrayList = this.f6508L;
        if (obj != null) {
            try {
                GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
                ArrayList arrayList2 = googleSignInOptions.f6508L;
                String str2 = googleSignInOptions.f6513Z;
                Account account = googleSignInOptions.f6509M;
                if (this.f6515b0.isEmpty() && googleSignInOptions.f6515b0.isEmpty() && arrayList.size() == new ArrayList(arrayList2).size() && arrayList.containsAll(new ArrayList(arrayList2))) {
                    Account account2 = this.f6509M;
                    if (account2 == null) {
                        if (account != null) {
                            return false;
                        }
                    } else if (!account2.equals(account)) {
                        return false;
                    }
                    if (TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            return false;
                        }
                    } else if (!str.equals(str2)) {
                        return false;
                    }
                    if (this.f6512Y == googleSignInOptions.f6512Y && this.f6510Q == googleSignInOptions.f6510Q && this.f6511X == googleSignInOptions.f6511X) {
                        if (TextUtils.equals(this.f6516c0, googleSignInOptions.f6516c0)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            } catch (ClassCastException unused) {
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f6508L;
        int size = arrayList2.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(((Scope) arrayList2.get(i7)).f6530L);
        }
        Collections.sort(arrayList);
        int hashCode3 = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f6509M;
        if (account == null) {
            hashCode = 0;
        } else {
            hashCode = account.hashCode();
        }
        int i8 = (hashCode3 + hashCode) * 31;
        String str = this.f6513Z;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i9 = (((((((i8 + hashCode2) * 31) + (this.f6512Y ? 1 : 0)) * 31) + (this.f6510Q ? 1 : 0)) * 31) + (this.f6511X ? 1 : 0)) * 31;
        String str2 = this.f6516c0;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return i9 + i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6507H);
        AbstractC0332r8.j(parcel, 2, new ArrayList(this.f6508L));
        AbstractC0332r8.f(parcel, 3, this.f6509M, i6);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f6510Q ? 1 : 0);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f6511X ? 1 : 0);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f6512Y ? 1 : 0);
        AbstractC0332r8.g(parcel, 7, this.f6513Z);
        AbstractC0332r8.g(parcel, 8, this.f6514a0);
        AbstractC0332r8.j(parcel, 9, this.f6515b0);
        AbstractC0332r8.g(parcel, 10, this.f6516c0);
        AbstractC0332r8.m(parcel, l4);
    }
}
