package t1;

import android.accounts.Account;
import android.view.View;
import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Account f14650a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f14651b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f14652c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f14653d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14654e;

    /* renamed from: f, reason: collision with root package name */
    private final View f14655f;

    /* renamed from: g, reason: collision with root package name */
    private final String f14656g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14657h;

    /* renamed from: i, reason: collision with root package name */
    private final q2.a f14658i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f14659j;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Account f14660a;

        /* renamed from: b, reason: collision with root package name */
        private k.b f14661b;

        /* renamed from: c, reason: collision with root package name */
        private String f14662c;

        /* renamed from: d, reason: collision with root package name */
        private String f14663d;

        /* renamed from: e, reason: collision with root package name */
        private final q2.a f14664e = q2.a.f14365m;

        public c a() {
            return new c(this.f14660a, this.f14661b, null, 0, null, this.f14662c, this.f14663d, this.f14664e, false);
        }

        public a b(String str) {
            this.f14662c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f14661b == null) {
                this.f14661b = new k.b();
            }
            this.f14661b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f14660a = account;
            return this;
        }

        public final a e(String str) {
            this.f14663d = str;
            return this;
        }
    }

    public c(Account account, Set set, Map map, int i6, View view, String str, String str2, q2.a aVar, boolean z6) {
        Set unmodifiableSet;
        this.f14650a = account;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.f14651b = unmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f14653d = map;
        this.f14655f = view;
        this.f14654e = i6;
        this.f14656g = str;
        this.f14657h = str2;
        this.f14658i = aVar == null ? q2.a.f14365m : aVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f14652c = DesugarCollections.unmodifiableSet(hashSet);
        } else {
            android.support.v4.media.session.a.a(it.next());
            throw null;
        }
    }

    public Account a() {
        return this.f14650a;
    }

    public Account b() {
        Account account = this.f14650a;
        if (account != null) {
            return account;
        }
        return new Account("<<default account>>", "com.google");
    }

    public Set c() {
        return this.f14652c;
    }

    public String d() {
        return this.f14656g;
    }

    public Set e() {
        return this.f14651b;
    }

    public final q2.a f() {
        return this.f14658i;
    }

    public final Integer g() {
        return this.f14659j;
    }

    public final String h() {
        return this.f14657h;
    }

    public final Map i() {
        return this.f14653d;
    }

    public final void j(Integer num) {
        this.f14659j = num;
    }
}
