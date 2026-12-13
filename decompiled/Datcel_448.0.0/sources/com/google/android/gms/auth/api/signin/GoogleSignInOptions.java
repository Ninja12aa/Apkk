package com.google.android.gms.auth.api.signin;

import B.g;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import o3.s;
import org.json.JSONArray;
import org.json.JSONObject;
import p8.a;
import s3.C1236a;
import v3.AbstractC1390a;

@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractC1390a implements e, ReflectedParcelable {

    /* renamed from: A, reason: collision with root package name */
    public static final Scope f9943A;

    /* renamed from: B, reason: collision with root package name */
    public static final Scope f9944B;

    /* renamed from: C, reason: collision with root package name */
    public static final Scope f9945C;
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: D, reason: collision with root package name */
    public static final g f9946D;

    /* renamed from: x, reason: collision with root package name */
    public static final GoogleSignInOptions f9947x;

    /* renamed from: y, reason: collision with root package name */
    public static final GoogleSignInOptions f9948y;

    /* renamed from: z, reason: collision with root package name */
    public static final Scope f9949z;

    /* renamed from: a, reason: collision with root package name */
    public final int f9950a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9951b;

    /* renamed from: c, reason: collision with root package name */
    public final Account f9952c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9953d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9954e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9955f;

    /* renamed from: t, reason: collision with root package name */
    public final String f9956t;

    /* renamed from: u, reason: collision with root package name */
    public final String f9957u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f9958v;

    /* renamed from: w, reason: collision with root package name */
    public final String f9959w;

    static {
        Scope scope = new Scope(1, "profile");
        f9949z = new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        f9943A = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f9944B = scope3;
        f9945C = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f9945C)) {
            Scope scope4 = f9944B;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f9947x = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, hashMap, null);
        HashSet hashSet2 = new HashSet();
        HashMap hashMap2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f9945C)) {
            Scope scope5 = f9944B;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        f9948y = new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, hashMap2, null);
        CREATOR = new s(15);
        f9946D = new g(8);
    }

    public GoogleSignInOptions(int i9, ArrayList arrayList, Account account, boolean z8, boolean z9, boolean z10, String str, String str2, HashMap hashMap, String str3) {
        this.f9950a = i9;
        this.f9951b = arrayList;
        this.f9952c = account;
        this.f9953d = z8;
        this.f9954e = z9;
        this.f9955f = z10;
        this.f9956t = str;
        this.f9957u = str2;
        this.f9958v = new ArrayList(hashMap.values());
        this.f9959w = str3;
    }

    public static GoogleSignInOptions i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            hashSet.add(new Scope(1, jSONArray.getString(i9)));
        }
        String optString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(optString) ? new Account(optString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    public static HashMap j(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1236a c1236a = (C1236a) it.next();
                hashMap.put(Integer.valueOf(c1236a.f15992b), c1236a);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0043, code lost:
    
        if (r4.equals(r3) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        String str = this.f9956t;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            String str2 = googleSignInOptions.f9956t;
            Account account = googleSignInOptions.f9952c;
            if (this.f9958v.isEmpty() && googleSignInOptions.f9958v.isEmpty()) {
                ArrayList arrayList = this.f9951b;
                if (arrayList.size() == googleSignInOptions.h().size() && arrayList.containsAll(googleSignInOptions.h())) {
                    Account account2 = this.f9952c;
                    if (account2 == null) {
                        if (account == null) {
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        if (TextUtils.isEmpty(str2)) {
                        }
                    } else if (!str.equals(str2)) {
                    }
                    if (this.f9955f == googleSignInOptions.f9955f && this.f9953d == googleSignInOptions.f9953d && this.f9954e == googleSignInOptions.f9954e) {
                        if (TextUtils.equals(this.f9959w, googleSignInOptions.f9959w)) {
                            return true;
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public final ArrayList h() {
        return new ArrayList(this.f9951b);
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f9951b;
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(((Scope) arrayList2.get(i9)).f9973b);
        }
        Collections.sort(arrayList);
        int hashCode = arrayList.hashCode() + (1 * 31);
        Account account = this.f9952c;
        int hashCode2 = (hashCode * 31) + (account == null ? 0 : account.hashCode());
        String str = this.f9956t;
        int hashCode3 = (((((((hashCode2 * 31) + (str == null ? 0 : str.hashCode())) * 31) + (this.f9955f ? 1 : 0)) * 31) + (this.f9953d ? 1 : 0)) * 31) + (this.f9954e ? 1 : 0);
        String str2 = this.f9959w;
        return (hashCode3 * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.Q(parcel, 1, 4);
        parcel.writeInt(this.f9950a);
        a.O(parcel, 2, h(), false);
        a.K(parcel, 3, this.f9952c, i9, false);
        a.Q(parcel, 4, 4);
        parcel.writeInt(this.f9953d ? 1 : 0);
        a.Q(parcel, 5, 4);
        parcel.writeInt(this.f9954e ? 1 : 0);
        a.Q(parcel, 6, 4);
        parcel.writeInt(this.f9955f ? 1 : 0);
        a.L(parcel, 7, this.f9956t, false);
        a.L(parcel, 8, this.f9957u, false);
        a.O(parcel, 9, this.f9958v, false);
        a.L(parcel, 10, this.f9959w, false);
        a.S(R8, parcel);
    }
}
