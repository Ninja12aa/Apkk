package p2;

import B.E0;
import B.InterfaceC0019j0;
import B.w0;
import android.accounts.Account;
import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import io.sentry.util.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import o0.C1492b;
import q2.C1567k;
import v.i;
import v2.v;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1540b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12350a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12351b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12352c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12353d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12354e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12355f;

    /* renamed from: g, reason: collision with root package name */
    public Object f12356g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12357h;

    /* renamed from: i, reason: collision with root package name */
    public Object f12358i;

    public C1540b() {
        this.f12353d = new HashSet();
        this.f12358i = new HashMap();
    }

    public GoogleSignInOptions a() {
        HashSet hashSet = (HashSet) this.f12353d;
        if (hashSet.contains(GoogleSignInOptions.f6505i0)) {
            Scope scope = GoogleSignInOptions.h0;
            if (hashSet.contains(scope)) {
                hashSet.remove(scope);
            }
        }
        if (this.f12352c && (((Account) this.f12357h) == null || !hashSet.isEmpty())) {
            hashSet.add(GoogleSignInOptions.f6504g0);
        }
        return new GoogleSignInOptions(3, new ArrayList(hashSet), (Account) this.f12357h, this.f12352c, this.f12350a, this.f12351b, (String) this.f12354e, (String) this.f12355f, (HashMap) this.f12358i, (String) this.f12356g);
    }

    public void b() {
        w0 w0Var = (w0) this.f12356g;
        if (w0Var != null) {
            w0Var.E();
            this.f12356g = null;
        }
        q qVar = (q) this.f12358i;
        if (qVar != null) {
            ((AtomicBoolean) qVar.f10418M).set(false);
            this.f12358i = null;
        }
        c();
        E0 e02 = (E0) this.f12357h;
        if (e02 != null) {
            e02.a();
            this.f12357h = null;
        }
    }

    public void c() {
        boolean isEmpty;
        C1567k c1567k = (C1567k) this.f12355f;
        while (true) {
            synchronized (c1567k.f12439M) {
                isEmpty = ((ArrayDeque) c1567k.f12438L).isEmpty();
            }
            if (!isEmpty) {
                ((InterfaceC0019j0) c1567k.i()).close();
            } else {
                return;
            }
        }
    }

    public C1540b(GoogleSignInOptions googleSignInOptions) {
        this.f12353d = new HashSet();
        this.f12358i = new HashMap();
        v.g(googleSignInOptions);
        this.f12353d = new HashSet(googleSignInOptions.f6508L);
        this.f12350a = googleSignInOptions.f6511X;
        this.f12351b = googleSignInOptions.f6512Y;
        this.f12352c = googleSignInOptions.f6510Q;
        this.f12354e = googleSignInOptions.f6513Z;
        this.f12357h = googleSignInOptions.f6509M;
        this.f12355f = googleSignInOptions.f6514a0;
        this.f12358i = GoogleSignInOptions.c(googleSignInOptions.f6515b0);
        this.f12356g = googleSignInOptions.f6516c0;
    }

    public C1540b(i iVar, J.i iVar2) {
        boolean z3;
        this.f12350a = false;
        this.f12351b = false;
        this.f12352c = false;
        this.f12353d = iVar;
        this.f12354e = iVar2;
        int[] iArr = (int[]) iVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i6 : iArr) {
                if (i6 == 4) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        this.f12351b = z3;
        this.f12352c = AbstractC1880a.f13997a.b(ZslDisablerQuirk.class) != null;
        this.f12355f = new C1567k(new C1492b(24));
    }
}
