package r3;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: r3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1208b {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f15722a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f15723b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15724c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15725d;

    /* renamed from: e, reason: collision with root package name */
    public String f15726e;

    /* renamed from: f, reason: collision with root package name */
    public Account f15727f;

    /* renamed from: g, reason: collision with root package name */
    public String f15728g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f15729h;

    /* renamed from: i, reason: collision with root package name */
    public String f15730i;

    public C1208b() {
        this.f15722a = new HashSet();
        this.f15729h = new HashMap();
    }

    public final GoogleSignInOptions a() {
        Scope scope = GoogleSignInOptions.f9945C;
        HashSet hashSet = this.f15722a;
        if (hashSet.contains(scope)) {
            Scope scope2 = GoogleSignInOptions.f9944B;
            if (hashSet.contains(scope2)) {
                hashSet.remove(scope2);
            }
        }
        if (this.f15725d && (this.f15727f == null || !hashSet.isEmpty())) {
            this.f15722a.add(GoogleSignInOptions.f9943A);
        }
        return new GoogleSignInOptions(3, new ArrayList(hashSet), this.f15727f, this.f15725d, this.f15723b, this.f15724c, this.f15726e, this.f15728g, this.f15729h, this.f15730i);
    }

    public C1208b(GoogleSignInOptions googleSignInOptions) {
        this.f15722a = new HashSet();
        this.f15729h = new HashMap();
        D.g(googleSignInOptions);
        this.f15722a = new HashSet(googleSignInOptions.f9951b);
        this.f15723b = googleSignInOptions.f9954e;
        this.f15724c = googleSignInOptions.f9955f;
        this.f15725d = googleSignInOptions.f9953d;
        this.f15726e = googleSignInOptions.f9956t;
        this.f15727f = googleSignInOptions.f9952c;
        this.f15728g = googleSignInOptions.f9957u;
        this.f15729h = GoogleSignInOptions.j(googleSignInOptions.f9958v);
        this.f15730i = googleSignInOptions.f9959w;
    }
}
