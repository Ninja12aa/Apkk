package p136i9;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ModelStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\b\u0012\u0004\u0012\u00028\u00000\u00052\u00020\u0006B\u001f\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Li9/i;", "Li9/g;", "TModel", "Lg9/d;", "Li9/c;", "Li9/b;", "Li9/a;", "", Constants.NAME, "LJ9/a;", "_prefs", "<init>", "(Ljava/lang/String;LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class i<TModel extends g> implements p104g9.d<p136i9.c<TModel>>, p136i9.b<TModel>, p136i9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f28820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final J9.a f28821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p136i9.c<TModel>> f28822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f28823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28824e;

    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li9/g;", "TModel", "Li9/c;", "it", "", "invoke", "(Li9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p136i9.c<TModel>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TModel f28825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28826b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TModel tmodel, String str) {
            super(1);
            this.f28825a = tmodel;
            this.f28826b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            p136i9.c it = (p136i9.c) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.D(this.f28825a, this.f28826b);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li9/g;", "TModel", "Li9/c;", "it", "", "invoke", "(Li9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<p136i9.c<TModel>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TModel f28827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28828b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TModel tmodel, String str) {
            super(1);
            this.f28827a = tmodel;
            this.f28828b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            p136i9.c it = (p136i9.c) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.u(this.f28827a, this.f28828b);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li9/g;", "TModel", "Li9/c;", "it", "", "invoke", "(Li9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<p136i9.c<TModel>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f28829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28830b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, String str) {
            super(1);
            this.f28829a = hVar;
            this.f28830b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            p136i9.c it = (p136i9.c) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a(this.f28829a, this.f28830b);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ModelStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li9/g;", "TModel", "Li9/c;", "it", "", "invoke", "(Li9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<p136i9.c<TModel>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TModel f28831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28832b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(TModel tmodel, String str) {
            super(1);
            this.f28831a = tmodel;
            this.f28832b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            p136i9.c it = (p136i9.c) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            it.u(this.f28831a, this.f28832b);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public i(@Nullable String str, @Nullable J9.a aVar) {
        this.f28820a = str;
        this.f28821b = aVar;
        this.f28822c = new p104g9.b<>();
        this.f28823d = new ArrayList();
    }

    public /* synthetic */ i(String str, J9.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aVar);
    }

    public final void D() {
        if (this.f28820a == null || this.f28821b == null || !this.f28824e) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f28823d) {
            try {
                for (g gVar : this.f28823d) {
                    jSONArray.put(J(gVar, gVar.g0()));
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f28821b.f("OneSignal", "MODEL_STORE_" + this.f28820a, jSONArray.toString());
    }

    @Override // p136i9.b
    public final void F(@NotNull TModel model, @NotNull String tag) {
        Object next;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (this.f28823d) {
            try {
                Iterator it = this.f28823d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.a(((g) next).getId(), model.getId()));
                g gVar = (g) next;
                if (gVar != null) {
                    H(gVar, tag);
                }
                f(model, tag, null);
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void H(TModel tmodel, String str) {
        synchronized (this.f28823d) {
            this.f28823d.remove(tmodel);
            Intrinsics.checkNotNullParameter(this, "handler");
            tmodel.f28812d.t(this);
            D();
            Unit unit = Unit.f31176a;
        }
        this.f28822c.a(new d(tmodel, str));
    }

    public void I(@NotNull String tag, @NotNull ArrayList models) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (models) {
            try {
                l(tag);
                Iterator it = models.iterator();
                while (it.hasNext()) {
                    F((g) it.next(), tag);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public JSONObject J(@NotNull TModel model, @NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(json, "json");
        return json;
    }

    @Override // p136i9.a
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        D();
        this.f28822c.a(new c(args, tag));
    }

    public final void f(TModel tmodel, String str, Integer num) {
        synchronized (this.f28823d) {
            try {
                if (num != null) {
                    this.f28823d.add(num.intValue(), tmodel);
                } else {
                    this.f28823d.add(tmodel);
                }
                tmodel.getClass();
                Intrinsics.checkNotNullParameter(this, "handler");
                tmodel.f28812d.q(this);
                D();
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f28822c.a(new a(tmodel, str));
    }

    public final void l(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<g> listI0 = CollectionsKt.i0(this.f28823d);
        synchronized (this.f28823d) {
            this.f28823d.clear();
            D();
            Unit unit = Unit.f31176a;
        }
        for (g gVar : listI0) {
            gVar.getClass();
            Intrinsics.checkNotNullParameter(this, "handler");
            gVar.f28812d.t(this);
            this.f28822c.a(new b(gVar, tag));
        }
    }

    @Nullable
    public final TModel n(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator it = this.f28823d.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.a(((g) next).getId(), id2)) {
                return (TModel) next;
            }
        }
        next = null;
        return (TModel) next;
    }

    @Override // p104g9.d
    public final void q(Object obj) {
        p136i9.c<TModel> handler = (p136i9.c) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f28822c.q(handler);
    }

    @Override // p104g9.d
    public final void t(Object obj) {
        p136i9.c<TModel> handler = (p136i9.c) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f28822c.t(handler);
    }

    @NotNull
    public final Collection<TModel> u() {
        List listI0;
        synchronized (this.f28823d) {
            listI0 = CollectionsKt.i0(this.f28823d);
        }
        return listI0;
    }

    public final void v() {
        J9.a aVar;
        if (this.f28820a == null || (aVar = this.f28821b) == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray(aVar.b("OneSignal", "MODEL_STORE_" + this.f28820a, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
        synchronized (this.f28823d) {
            try {
                boolean zIsEmpty = this.f28823d.isEmpty();
                for (int length = jSONArray.length() - 1; -1 < length; length--) {
                    TModel tmodelS = s(jSONArray.getJSONObject(length));
                    if (tmodelS != null) {
                        ArrayList arrayList = this.f28823d;
                        if (arrayList == null || !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (Intrinsics.a(((g) it.next()).getId(), tmodelS.getId())) {
                                        S9.a.b("ModelStore<" + this.f28820a + ">: load - operation.id: " + tmodelS.getId() + " already exists in the store.");
                                        break;
                                    }
                                }
                            }
                        }
                        this.f28823d.add(0, tmodelS);
                        Intrinsics.checkNotNullParameter(this, "handler");
                        tmodelS.f28812d.q(this);
                        break;
                    }
                }
                this.f28824e = true;
                if (!zIsEmpty) {
                    D();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p136i9.b
    public final void x(@NotNull String id2, @NotNull String tag) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (this.f28823d) {
            try {
                Iterator it = this.f28823d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.a(((g) next).getId(), id2));
                g gVar = (g) next;
                if (gVar == null) {
                    return;
                }
                H(gVar, tag);
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
