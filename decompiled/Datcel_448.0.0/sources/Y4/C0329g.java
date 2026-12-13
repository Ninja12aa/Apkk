package Y4;

import X4.AbstractC0315o;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzahn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* renamed from: Y4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0329g extends AbstractC0315o {
    public static final Parcelable.Creator<C0329g> CREATOR = new C0325c(1);

    /* renamed from: a, reason: collision with root package name */
    public zzahn f7965a;

    /* renamed from: b, reason: collision with root package name */
    public C0326d f7966b;

    /* renamed from: c, reason: collision with root package name */
    public String f7967c;

    /* renamed from: d, reason: collision with root package name */
    public String f7968d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f7969e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f7970f;

    /* renamed from: t, reason: collision with root package name */
    public String f7971t;

    /* renamed from: u, reason: collision with root package name */
    public Boolean f7972u;

    /* renamed from: v, reason: collision with root package name */
    public C0330h f7973v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f7974w;

    /* renamed from: x, reason: collision with root package name */
    public X4.K f7975x;

    /* renamed from: y, reason: collision with root package name */
    public y f7976y;

    /* renamed from: z, reason: collision with root package name */
    public List f7977z;

    public C0329g(Q4.i iVar, ArrayList arrayList) {
        iVar.b();
        this.f7967c = iVar.f5449b;
        this.f7968d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f7971t = "2";
        k(arrayList);
    }

    @Override // X4.E
    public final String a() {
        return this.f7966b.f7952a;
    }

    @Override // X4.E
    public final Uri b() {
        return this.f7966b.b();
    }

    @Override // X4.E
    public final boolean c() {
        return this.f7966b.f7959u;
    }

    @Override // X4.E
    public final String d() {
        return this.f7966b.f7958t;
    }

    @Override // X4.E
    public final String e() {
        return this.f7966b.f7957f;
    }

    @Override // X4.E
    public final String f() {
        return this.f7966b.f7954c;
    }

    @Override // X4.E
    public final String g() {
        return this.f7966b.f7953b;
    }

    @Override // X4.AbstractC0315o
    public final String h() {
        Map map;
        zzahn zzahnVar = this.f7965a;
        if (zzahnVar == null || zzahnVar.zzc() == null || (map = (Map) x.a(this.f7965a.zzc()).f7564b.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // X4.AbstractC0315o
    public final boolean i() {
        String str;
        Boolean bool = this.f7972u;
        if (bool == null || bool.booleanValue()) {
            zzahn zzahnVar = this.f7965a;
            if (zzahnVar != null) {
                Map map = (Map) x.a(zzahnVar.zzc()).f7564b.get("firebase");
                str = map != null ? (String) map.get("sign_in_provider") : null;
            } else {
                str = StringUtils.EMPTY;
            }
            boolean z8 = true;
            if (this.f7969e.size() > 1 || (str != null && str.equals("custom"))) {
                z8 = false;
            }
            this.f7972u = Boolean.valueOf(z8);
        }
        return this.f7972u.booleanValue();
    }

    @Override // X4.AbstractC0315o
    public final synchronized C0329g k(ArrayList arrayList) {
        try {
            com.google.android.gms.common.internal.D.g(arrayList);
            this.f7969e = new ArrayList(arrayList.size());
            this.f7970f = new ArrayList(arrayList.size());
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                X4.E e9 = (X4.E) arrayList.get(i9);
                if (e9.g().equals("firebase")) {
                    this.f7966b = (C0326d) e9;
                } else {
                    this.f7970f.add(e9.g());
                }
                this.f7969e.add((C0326d) e9);
            }
            if (this.f7966b == null) {
                this.f7966b = (C0326d) this.f7969e.get(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // X4.AbstractC0315o
    public final void l(ArrayList arrayList) {
        y yVar;
        if (arrayList.isEmpty()) {
            yVar = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                X4.t tVar = (X4.t) it.next();
                if (tVar instanceof X4.z) {
                    arrayList2.add((X4.z) tVar);
                } else if (tVar instanceof X4.C) {
                    arrayList3.add((X4.C) tVar);
                }
            }
            yVar = new y(arrayList2, arrayList3);
        }
        this.f7976y = yVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f7965a, i9, false);
        p8.a.K(parcel, 2, this.f7966b, i9, false);
        p8.a.L(parcel, 3, this.f7967c, false);
        p8.a.L(parcel, 4, this.f7968d, false);
        p8.a.O(parcel, 5, this.f7969e, false);
        p8.a.M(parcel, 6, this.f7970f);
        p8.a.L(parcel, 7, this.f7971t, false);
        boolean i10 = i();
        p8.a.Q(parcel, 8, 4);
        parcel.writeInt(i10 ? 1 : 0);
        p8.a.K(parcel, 9, this.f7973v, i9, false);
        boolean z8 = this.f7974w;
        p8.a.Q(parcel, 10, 4);
        parcel.writeInt(z8 ? 1 : 0);
        p8.a.K(parcel, 11, this.f7975x, i9, false);
        p8.a.K(parcel, 12, this.f7976y, i9, false);
        p8.a.O(parcel, 13, this.f7977z, false);
        p8.a.S(R8, parcel);
    }
}
