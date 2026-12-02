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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Account f14652a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f14653b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f14654c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f14655d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14656e;

    /* renamed from: f, reason: collision with root package name */
    private final View f14657f;

    /* renamed from: g, reason: collision with root package name */
    private final String f14658g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14659h;

    /* renamed from: i, reason: collision with root package name */
    private final q2.a f14660i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f14661j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Account f14662a;

        /* renamed from: b, reason: collision with root package name */
        private k.b f14663b;

        /* renamed from: c, reason: collision with root package name */
        private String f14664c;

        /* renamed from: d, reason: collision with root package name */
        private String f14665d;

        /* renamed from: e, reason: collision with root package name */
        private final q2.a f14666e = q2.a.f14368m;

        public c a() {
            return new c(this.f14662a, this.f14663b, null, 0, null, this.f14664c, this.f14665d, this.f14666e, false);
        }

        public a b(String str) {
            this.f14664c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f14663b == null) {
                this.f14663b = new k.b();
            }
            this.f14663b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f14662a = account;
            return this;
        }

        public final a e(String str) {
            this.f14665d = str;
            return this;
        }
    }

    public c(Account account, Set set, Map map, int i6, View view, String str, String str2, q2.a aVar, boolean z6) {
        Set unmodifiableSet;
        this.f14652a = account;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.f14653b = unmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f14655d = map;
        this.f14657f = view;
        this.f14656e = i6;
        this.f14658g = str;
        this.f14659h = str2;
        this.f14660i = aVar == null ? q2.a.f14368m : aVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f14654c = DesugarCollections.unmodifiableSet(hashSet);
        } else {
            android.support.v4.media.session.a.a(it.next());
            throw null;
        }
    }

    public Account a() {
        return this.f14652a;
    }

    public Account b() {
        Account account = this.f14652a;
        if (account != null) {
            return account;
        }
        return new Account("<<default account>>", "com.google");
    }

    public Set c() {
        return this.f14654c;
    }

    public String d() {
        return this.f14658g;
    }

    public Set e() {
        return this.f14653b;
    }

    public final q2.a f() {
        return this.f14660i;
    }

    public final Integer g() {
        return this.f14661j;
    }

    public final String h() {
        return this.f14659h;
    }

    public final Map i() {
        return this.f14655d;
    }

    public final void j(Integer num) {
        this.f14661j = num;
    }
}
