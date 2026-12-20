package p275r5;

import android.accounts.Account;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p080f0.b;

/* JADX INFO: renamed from: r5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3236e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Account f35553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f35554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f35555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f35556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T5.a f35559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f35560h;

    /* JADX INFO: renamed from: r5.e$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Account f35561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f35562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f35563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f35564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final T5.a f35565e = T5.a.f7950b;
    }

    public C3236e(@NonNull Account account, @NonNull Set<Scope> set, @NonNull Map<p243p5.a<?>, A> map, int i10, View view, @NonNull String str, @NonNull String str2, T5.a aVar) {
        this(account, set, map, i10, view, str, str2, aVar, false);
    }

    public C3236e(Account account, @NonNull Set set, @NonNull Map map, int i10, View view, @NonNull String str, @NonNull String str2, T5.a aVar, boolean z10) {
        this.f35553a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f35554b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f35556d = map;
        this.f35557e = str;
        this.f35558f = str2;
        this.f35559g = aVar == null ? T5.a.f7950b : aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((A) it.next()).f35469a);
        }
        this.f35555c = Collections.unmodifiableSet(hashSet);
    }
}
