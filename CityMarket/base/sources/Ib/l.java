package Ib;

import com.onesignal.debug.LogLevel;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: UserManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LIb/l;", "LHb/a;", "Li9/e;", "LPb/a;", "LYb/b;", "_subscriptionManager", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "LNb/b;", "_customEventController", "LC9/a;", "_languageContext", "<init>", "(LYb/b;LPb/b;LWb/b;LNb/b;LC9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class l implements Hb.a, p136i9.e<Pb.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yb.b f3178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Pb.b f3179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Wb.b f3180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Nb.b f3181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C9.a f3182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p012ac.a> f3183f;

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lac/a;", "it", "", "invoke", "(Lac/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p012ac.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p012ac.c f3184a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p012ac.c cVar) {
            super(1);
            this.f3184a = cVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p012ac.a aVar) {
            p012ac.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.e(new p012ac.b(this.f3184a));
            return Unit.f31176a;
        }
    }

    public l(@NotNull Yb.b _subscriptionManager, @NotNull Pb.b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull Nb.b _customEventController, @NotNull C9.a _languageContext) {
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_customEventController, "_customEventController");
        Intrinsics.checkNotNullParameter(_languageContext, "_languageContext");
        this.f3178a = _subscriptionManager;
        this.f3179b = _identityModelStore;
        this.f3180c = _propertiesModelStore;
        this.f3181d = _customEventController;
        this.f3182e = _languageContext;
        this.f3183f = new p104g9.b<>();
        _identityModelStore.q(this);
    }

    @Override // p136i9.e
    public final void a(@NotNull p136i9.h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(args.f28817c, "onesignal_id")) {
            this.f3183f.a(new a(new p012ac.c(String.valueOf(args.f28819e), i())));
        }
    }

    @Override // Hb.a
    @NotNull
    public final String b() {
        p041c9.d dVar = p041c9.d.f16542a;
        Pb.b bVar = this.f3179b;
        String onesignalId = bVar.f().getOnesignalId();
        dVar.getClass();
        return p041c9.d.b(onesignalId) ? "" : bVar.f().getOnesignalId();
    }

    @Override // Hb.a
    public final void c(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3182e.c(value);
    }

    @Override // Hb.a
    public final void d(@NotNull Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        S9.a.f(LogLevel.DEBUG, "setTags(tags: " + tags + ')');
        if (p041c9.f.a("addTags", tags, true)) {
            return;
        }
        for (Map.Entry<String, String> entry : tags.entrySet()) {
            this.f3180c.f().getTags().put(entry.getKey(), entry.getValue());
        }
    }

    @Override // Hb.a
    public final void e(@NotNull Collection<String> labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        S9.a.f(LogLevel.DEBUG, "removeAliases(labels: " + labels + ')');
        if (p041c9.f.d("removeAliases: label", labels)) {
            return;
        }
        Collection<String> collection = labels;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a((String) it.next(), "onesignal_id")) {
                S9.a.f(LogLevel.ERROR, "Cannot remove 'onesignal_id' alias");
                return;
            }
        }
        Iterator<T> it2 = collection.iterator();
        while (it2.hasNext()) {
            this.f3179b.f().remove((String) it2.next());
        }
    }

    @Override // Hb.a
    public final void f(@NotNull Map<String, String> aliases) {
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        S9.a.f(LogLevel.DEBUG, "addAliases(aliases: " + aliases);
        if (p041c9.f.a("addAliases", aliases, false)) {
            return;
        }
        Iterator<Map.Entry<String, String>> it = aliases.entrySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.a(it.next().getKey(), "onesignal_id")) {
                S9.a.f(LogLevel.ERROR, "Cannot add 'onesignal_id' alias");
                return;
            }
        }
        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            this.f3179b.f().put(entry.getKey(), entry.getValue());
        }
    }

    @Override // Hb.a
    public final void g(@NotNull p012ac.a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f3183f.t(observer);
    }

    @Override // Hb.a
    public final void h(@NotNull String sms) {
        Intrinsics.checkNotNullParameter(sms, "sms");
        S9.a.f(LogLevel.DEBUG, "addSms(sms: " + sms + ')');
        p041c9.j.f16545a.getClass();
        if (p041c9.j.c(sms)) {
            this.f3178a.C(sms);
        } else {
            S9.a.f(LogLevel.ERROR, "Cannot add invalid sms number as subscription: ".concat(sms));
        }
    }

    @Override // Hb.a
    @NotNull
    public final String i() {
        String externalId = this.f3179b.f().getExternalId();
        return externalId == null ? "" : externalId;
    }

    @Override // p136i9.e
    public final void j(p136i9.g gVar, String tag) {
        Pb.a model = (Pb.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // Hb.a
    @NotNull
    public final Map<String, String> k() {
        return I.o(this.f3180c.f().getTags());
    }

    @Override // Hb.a
    @NotNull
    public final p028bc.b l() {
        return this.f3178a.E().a();
    }

    @Override // Hb.a
    public final void m(@NotNull p012ac.a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f3183f.q(observer);
    }

    @Override // Hb.a
    public final void n(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        S9.a.f(LogLevel.DEBUG, "addEmail(email: " + email + ')');
        p041c9.j.f16545a.getClass();
        if (p041c9.j.b(email)) {
            this.f3178a.y(email);
        } else {
            S9.a.f(LogLevel.ERROR, "Cannot add invalid email address as subscription: ".concat(email));
        }
    }

    @Override // Hb.a
    public final void o(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        S9.a.f(LogLevel.DEBUG, "removeEmail(email: " + email + ')');
        p041c9.j.f16545a.getClass();
        if (p041c9.j.b(email)) {
            this.f3178a.m(email);
        } else {
            S9.a.f(LogLevel.ERROR, "Cannot remove invalid email address as subscription: ".concat(email));
        }
    }

    @Override // Hb.a
    public final void p(@NotNull Collection<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        S9.a.f(LogLevel.DEBUG, "removeTags(keys: " + keys + ')');
        if (p041c9.f.d("removeTags: key", keys)) {
            return;
        }
        Iterator<T> it = keys.iterator();
        while (it.hasNext()) {
            this.f3180c.f().getTags().remove((String) it.next());
        }
    }

    @Override // Hb.a
    public final void q(@NotNull String name, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (p041c9.f.c(name, "trackEvent: name")) {
            return;
        }
        p041c9.i.f16544a.getClass();
        if (p041c9.i.c(map)) {
            this.f3181d.a(name, map);
        } else {
            S9.a.f(LogLevel.ERROR, "Custom event properties are not JSON-serializable");
        }
    }

    @Override // Hb.a
    public final void r(@NotNull String sms) {
        Intrinsics.checkNotNullParameter(sms, "sms");
        S9.a.f(LogLevel.DEBUG, "removeSms(sms: " + sms + ')');
        p041c9.j.f16545a.getClass();
        if (p041c9.j.c(sms)) {
            this.f3178a.g(sms);
        } else {
            S9.a.f(LogLevel.ERROR, "Cannot remove invalid sms number as subscription: ".concat(sms));
        }
    }
}
