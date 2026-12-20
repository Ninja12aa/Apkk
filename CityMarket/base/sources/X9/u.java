package X9;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.F;
import com.onesignal.inAppMessages.InAppMessageActionUrlType;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.jvm.internal.P;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\nB¯\u0001\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"LX9/u;", "LW9/d;", "LM9/b;", "LYb/a;", "Li9/e;", "Lt9/a;", "Lea/a;", "Loa/b;", "LFb/a;", "Ln9/d;", "LQb/a;", "Ln9/e;", "_applicationService", "LFb/b;", "_sessionService", "LAb/a;", "_influenceManager", "Lt9/b;", "_configModelStore", "LHb/a;", "_userManager", "LPb/b;", "_identityModelStore", "LYb/b;", "_subscriptionManager", "LCb/a;", "_outcomeEventsController", "Lna/a;", "_state", "Lga/a;", "_prefs", "Lla/a;", "_repository", "LY9/b;", "_backend", "Loa/a;", "_triggerController", "Loa/d;", "_triggerModelStore", "Lba/a;", "_displayer", "Lea/b;", "_lifecycle", "LC9/a;", "_languageContext", "LN9/a;", "_time", "Lf9/c;", "_consistencyManager", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "<init>", "(Ln9/e;LFb/b;LAb/a;Lt9/b;LHb/a;LPb/b;LYb/b;LCb/a;Lna/a;Lga/a;Lla/a;LY9/b;Loa/a;Loa/d;Lba/a;Lea/b;LC9/a;LN9/a;Lf9/c;LQb/c;Lu9/d;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class u implements W9.d, M9.b, Yb.a, p136i9.e<p311t9.a>, p074ea.a, p232oa.b, Fb.a, p215n9.d, Qb.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f9717A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f9718B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NotNull
    public final ArrayList f9719C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public final Ce.d f9720D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public final ArrayList f9721E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public final Ce.d f9722F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @Nullable
    public volatile Long f9723G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @Nullable
    public volatile String f9724H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @Nullable
    public volatile p057d9.b f9725I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f9726J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    @NotNull
    public final Set<String> f9727K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    @NotNull
    public final a f9728L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f9729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Fb.b f9730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Ab.a f9731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.b f9732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Hb.a f9733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Pb.b f9734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Yb.b f9735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Cb.a f9736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p216na.a f9737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p105ga.a f9738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p185la.a f9739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Y9.b f9740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final p232oa.a f9741m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final p232oa.d f9742n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final p026ba.a f9743o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final p074ea.b f9744p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final C9.a f9745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final N9.a f9746r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final p088f9.c f9747s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final Qb.c f9748t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final p327u9.d f9749u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final p104g9.b<W9.c> f9750v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final p104g9.b<W9.b> f9751w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public List<C1277a> f9752x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f9753y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f9754z;

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"X9/u$a", "Li9/e;", "LPb/a;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements p136i9.e<Pb.a> {

        /* JADX INFO: renamed from: X9.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InAppMessagesManager.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$identityModelChangeHandler$1$onModelUpdated$1", f = "InAppMessagesManager.kt", l = {169, 170, 172}, m = "invokeSuspend")
        public static final class C0132a extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ u f9757b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f9758c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0132a(u uVar, String str, p045cd.b<? super C0132a> bVar) {
                super(1, bVar);
                this.f9757b = uVar;
                this.f9758c = str;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
                return new C0132a(this.f9757b, this.f9758c, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(p045cd.b<? super Unit> bVar) {
                return ((C0132a) create(bVar)).invokeSuspend(Unit.f31176a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0049  */
            /* JADX WARN: Code duplicated, block: B:22:0x0051 A[RETURN] */
            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                p057d9.b bVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f9756a;
                u uVar = this.f9757b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        kotlin.q.b(obj);
                    } else if (i10 == 2) {
                        kotlin.q.b(obj);
                        bVar = (p057d9.b) obj;
                        if (bVar != null) {
                            this.f9756a = 3;
                            if (u.F(uVar, bVar, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.q.b(obj);
                    }
                    return Unit.f31176a;
                }
                kotlin.q.b(obj);
                p088f9.c cVar = uVar.f9747s;
                p057d9.a aVar = new p057d9.a(this.f9758c);
                this.f9756a = 1;
                obj = cVar.b(aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                this.f9756a = 2;
                obj = ((InterfaceC3302s) obj).E(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bVar = (p057d9.b) obj;
                if (bVar != null) {
                    this.f9756a = 3;
                    if (u.F(uVar, bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f31176a;
            }
        }

        public a() {
        }

        @Override // p136i9.e
        public final void a(@NotNull p136i9.h args, @NotNull String tag) {
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (Intrinsics.a(args.f28817c, "onesignal_id")) {
                Object obj = args.f28818d;
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = args.f28819e;
                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj2;
                p041c9.d.f16542a.getClass();
                if (!p041c9.d.b((String) obj) || p041c9.d.b(str)) {
                    return;
                }
                F.g(new C0132a(u.this, str, null));
            }
        }

        @Override // p136i9.e
        public final void j(p136i9.g gVar, String tag) {
            Pb.a model = (Pb.a) gVar;
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(tag, "tag");
            u.this.f9724H = null;
            u.this.f9725I = null;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onJwtUpdated$1", f = "InAppMessagesManager.kt", l = {446}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9759a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p057d9.b f9761c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p057d9.b bVar, p045cd.b<? super b> bVar2) {
            super(1, bVar2);
            this.f9761c = bVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new b(this.f9761c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9759a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f9759a = 1;
                if (u.F(u.this, this.f9761c, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageActionOccurredOnMessage$1", f = "InAppMessagesManager.kt", l = {827, 828, 830, 832}, m = "invokeSuspend")
    public static final class c extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X9.c f9763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1277a f9764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u f9765d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(X9.c cVar, C1277a c1277a, u uVar, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f9763b = cVar;
            this.f9764c = c1277a;
            this.f9765d = uVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new c(this.f9763b, this.f9764c, this.f9765d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x0066  */
        /* JADX WARN: Code duplicated, block: B:31:0x006c  */
        /* JADX WARN: Code duplicated, block: B:34:0x008a  */
        /* JADX WARN: Code duplicated, block: B:37:0x0098 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:35:0x0090, B:37:0x0098, B:40:0x009d, B:43:0x00a5, B:46:0x00ac, B:47:0x00b4, B:48:0x00b8), top: B:60:0x0090 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00da  */
        /* JADX WARN: Code duplicated, block: B:56:0x00f2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:63:0x00b8 A[ADDED_TO_REGION, SYNTHETIC] */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            X9.i iVar;
            String str;
            ArrayList arrayList;
            JSONObject jsonObject;
            Hb.a aVar;
            JSONArray jSONArray;
            Iterator<String> itKeys;
            String next;
            Object objOpt;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9762a;
            C1277a c1277a = this.f9764c;
            u uVar = this.f9765d;
            X9.c cVar = this.f9763b;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else if (i10 == 2) {
                    kotlin.q.b(obj);
                    u.G(uVar, cVar);
                    this.f9762a = 3;
                    if (u.J(uVar, c1277a, cVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    uVar.getClass();
                    iVar = cVar.f9645g;
                    if (iVar != null) {
                        jsonObject = iVar.f9666a;
                        aVar = uVar.f9733e;
                        if (jsonObject != null) {
                            p041c9.i.f16544a.getClass();
                            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                            itKeys = jsonObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            while (itKeys.hasNext()) {
                                next = itKeys.next();
                                objOpt = jsonObject.opt(next);
                                if (objOpt instanceof JSONArray) {
                                }
                                S9.a.i("Omitting key '" + next + "'! sendTags DO NOT supported nested values!", null);
                            }
                            aVar.d(linkedHashMap);
                        }
                        jSONArray = iVar.f9667b;
                        if (jSONArray != null) {
                            p041c9.i.f16544a.getClass();
                            aVar.p(p041c9.i.e(jSONArray));
                        }
                    }
                    str = c1277a.f9625a;
                    arrayList = cVar.f9643e;
                    this.f9762a = 4;
                    if (u.H(uVar, str, arrayList, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i10 == 3) {
                    kotlin.q.b(obj);
                    uVar.getClass();
                    iVar = cVar.f9645g;
                    if (iVar != null) {
                        jsonObject = iVar.f9666a;
                        aVar = uVar.f9733e;
                        if (jsonObject != null) {
                            p041c9.i.f16544a.getClass();
                            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                            itKeys = jsonObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            while (itKeys.hasNext()) {
                                next = itKeys.next();
                                try {
                                    objOpt = jsonObject.opt(next);
                                    if (!(objOpt instanceof JSONArray) || (objOpt instanceof JSONObject)) {
                                        S9.a.i("Omitting key '" + next + "'! sendTags DO NOT supported nested values!", null);
                                    } else if (jsonObject.isNull(next) || "".equals(objOpt)) {
                                        linkedHashMap2.put(next, "");
                                    } else {
                                        linkedHashMap2.put(next, objOpt.toString());
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                            aVar.d(linkedHashMap2);
                        }
                        jSONArray = iVar.f9667b;
                        if (jSONArray != null) {
                            p041c9.i.f16544a.getClass();
                            aVar.p(p041c9.i.e(jSONArray));
                        }
                    }
                    str = c1277a.f9625a;
                    arrayList = cVar.f9643e;
                    this.f9762a = 4;
                    if (u.H(uVar, str, arrayList, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            if (c1277a.f9633i) {
                z10 = false;
            } else {
                c1277a.f9633i = true;
                z10 = true;
            }
            cVar.f9646h = z10;
            this.f9762a = 1;
            if (u.I(uVar, c1277a, cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ArrayList arrayList2 = cVar.f9644f;
            this.f9762a = 2;
            if (u.E(uVar, c1277a, arrayList2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            u.G(uVar, cVar);
            this.f9762a = 3;
            if (u.J(uVar, c1277a, cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            uVar.getClass();
            iVar = cVar.f9645g;
            if (iVar != null) {
                jsonObject = iVar.f9666a;
                aVar = uVar.f9733e;
                if (jsonObject != null) {
                    p041c9.i.f16544a.getClass();
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    itKeys = jsonObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    while (itKeys.hasNext()) {
                        next = itKeys.next();
                        objOpt = jsonObject.opt(next);
                        if (objOpt instanceof JSONArray) {
                        }
                        S9.a.i("Omitting key '" + next + "'! sendTags DO NOT supported nested values!", null);
                    }
                    aVar.d(linkedHashMap3);
                }
                jSONArray = iVar.f9667b;
                if (jSONArray != null) {
                    p041c9.i.f16544a.getClass();
                    aVar.p(p041c9.i.e(jSONArray));
                }
            }
            str = c1277a.f9625a;
            arrayList = cVar.f9643e;
            this.f9762a = 4;
            if (u.H(uVar, str, arrayList, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageActionOccurredOnPreview$1", f = "InAppMessagesManager.kt", l = {814, 815}, m = "invokeSuspend")
    public static final class d extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X9.c f9767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1277a f9768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u f9769d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(X9.c cVar, C1277a c1277a, u uVar, p045cd.b<? super d> bVar) {
            super(1, bVar);
            this.f9767b = cVar;
            this.f9768c = c1277a;
            this.f9769d = uVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new d(this.f9767b, this.f9768c, this.f9769d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:25:0x0066  */
        /* JADX WARN: Instruction removed from duplicated block: B:22:0x004b, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:25:0x0066, please report this as an issue */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            ArrayList arrayList;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9766a;
            C1277a c1277a = this.f9768c;
            u uVar = this.f9769d;
            X9.c cVar = this.f9767b;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                u.G(uVar, cVar);
                if (cVar.f9645g != null) {
                    S9.a.b("InAppMessagesManager.logInAppMessagePreviewActions: Tags detected inside of the action click payload, ignoring because action came from IAM preview:: " + cVar.f9645g);
                }
                arrayList = cVar.f9643e;
                if (arrayList.size() > 0) {
                    S9.a.b("InAppMessagesManager.logInAppMessagePreviewActions: Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: " + arrayList);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            if (c1277a.f9633i) {
                z10 = false;
            } else {
                c1277a.f9633i = true;
                z10 = true;
            }
            cVar.f9646h = z10;
            this.f9766a = 1;
            if (u.I(uVar, c1277a, cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ArrayList arrayList2 = cVar.f9644f;
            this.f9766a = 2;
            if (u.E(uVar, c1277a, arrayList2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            u.G(uVar, cVar);
            if (cVar.f9645g != null) {
                S9.a.b("InAppMessagesManager.logInAppMessagePreviewActions: Tags detected inside of the action click payload, ignoring because action came from IAM preview:: " + cVar.f9645g);
            }
            arrayList = cVar.f9643e;
            if (arrayList.size() > 0) {
                S9.a.b("InAppMessagesManager.logInAppMessagePreviewActions: Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: " + arrayList);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessagePageChanged$1", f = "InAppMessagesManager.kt", l = {845}, m = "invokeSuspend")
    public static final class e extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9770a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1277a f9772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ X9.g f9773d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C1277a c1277a, X9.g gVar, p045cd.b<? super e> bVar) {
            super(1, bVar);
            this.f9772c = c1277a;
            this.f9773d = gVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new e(this.f9772c, this.f9773d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9770a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f9770a = 1;
                if (u.K(u.this, this.f9772c, this.f9773d, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageWasDismissed$1", f = "InAppMessagesManager.kt", l = {859}, m = "invokeSuspend")
    public static final class f extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9774a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1277a f9776c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C1277a c1277a, p045cd.b<? super f> bVar) {
            super(1, bVar);
            this.f9776c = c1277a;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new f(this.f9776c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((f) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9774a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f9774a = 1;
                if (u.this.Q(this.f9776c, false, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LW9/c;", "it", "", "invoke", "(LW9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<W9.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1277a f9777a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C1277a c1277a) {
            super(1);
            this.f9777a = c1277a;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(W9.c cVar) {
            W9.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.d(new X9.e(this.f9777a));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageWasDisplayed$2", f = "InAppMessagesManager.kt", l = {792}, m = "invokeSuspend")
    public static final class h extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9778a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f9780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1277a f9781d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, C1277a c1277a, p045cd.b<? super h> bVar) {
            super(1, bVar);
            this.f9780c = str;
            this.f9781d = c1277a;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new h(this.f9780c, this.f9781d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((h) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9778a;
            C1277a c1277a = this.f9781d;
            u uVar = u.this;
            try {
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    Y9.b bVar = uVar.f9740l;
                    String appId = uVar.f9732d.f().getAppId();
                    String id2 = uVar.f9735g.E().a().getId();
                    String str = this.f9780c;
                    String str2 = c1277a.f9625a;
                    this.f9778a = 1;
                    if (bVar.f(appId, id2, str, str2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                uVar.f9738j.a(uVar.f9754z);
            } catch (p120h9.a unused) {
                uVar.f9754z.remove(c1277a.f9625a);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LW9/c;", "it", "", "invoke", "(LW9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<W9.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1277a f9782a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C1277a c1277a) {
            super(1);
            this.f9782a = c1277a;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(W9.c cVar) {
            W9.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.g(new X9.e(this.f9782a));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LW9/c;", "it", "", "invoke", "(LW9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<W9.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1277a f9783a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C1277a c1277a) {
            super(1);
            this.f9783a = c1277a;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(W9.c cVar) {
            W9.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.h(new X9.e(this.f9783a));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onTriggerChanged$1", f = "InAppMessagesManager.kt", l = {907}, m = "invokeSuspend")
    public static final class k extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9784a;

        public k(p045cd.b<? super k> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new k(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((k) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9784a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f9784a = 1;
                if (u.this.N(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onTriggerConditionChanged$1", f = "InAppMessagesManager.kt", l = {895}, m = "invokeSuspend")
    public static final class l extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9786a;

        public l(p045cd.b<? super l> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new l(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((l) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9786a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f9786a = 1;
                if (u.this.N(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$paused$1", f = "InAppMessagesManager.kt", l = {}, m = "invokeSuspend")
    public static final class m extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {
        public m(p045cd.b<? super m> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new m(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((m) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            u.this.f9743o.b();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$paused$2", f = "InAppMessagesManager.kt", l = {1130, 209, 210}, m = "invokeSuspend")
    public static final class n extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ce.d f9789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u f9790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9791c;

        /* JADX INFO: compiled from: InAppMessagesManager.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LX9/a;", "it", "", "invoke", "(LX9/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<C1277a, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ u f9793a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(u uVar) {
                super(1);
                this.f9793a = uVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002d  */
            @Override // p174kotlin.jvm.functions.Function1
            public final Boolean invoke(C1277a c1277a) {
                boolean z10;
                C1277a it = c1277a;
                Intrinsics.checkNotNullParameter(it, "it");
                u uVar = this.f9793a;
                if (uVar.f9741m.B(it)) {
                    Date date = it.f9634j;
                    z10 = (date == null ? false : date.before(new Date())) || uVar.f9753y.contains(it.f9625a);
                }
                return Boolean.valueOf(z10);
            }
        }

        public n(p045cd.b<? super n> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new n(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((n) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0060 A[RETURN] */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Ce.d dVar;
            u uVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9791c;
            u uVar2 = u.this;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        uVar = this.f9790b;
                        dVar = this.f9789a;
                        kotlin.q.b(obj);
                    } else if (i10 == 2) {
                        kotlin.q.b(obj);
                        this.f9791c = 3;
                        if (uVar2.M(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.q.b(obj);
                    }
                    return Unit.f31176a;
                }
                kotlin.q.b(obj);
                Ce.d dVar2 = uVar2.f9720D;
                this.f9789a = dVar2;
                this.f9790b = uVar2;
                this.f9791c = 1;
                if (dVar2.a(this, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dVar = dVar2;
                uVar = uVar2;
                p174kotlin.collections.u.u(uVar.f9719C, new a(uVar));
                dVar.b(null);
                this.f9789a = null;
                this.f9790b = null;
                this.f9791c = 2;
                if (uVar2.N(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                this.f9791c = 3;
                if (uVar2.M(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            } catch (Throwable th) {
                dVar.b(null);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: InAppMessagesManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$start$1", f = "InAppMessagesManager.kt", l = {239, 242}, m = "invokeSuspend")
    public static final class o extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f9794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9795b;

        public o(p045cd.b<? super o> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return u.this.new o(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((o) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0050 A[LOOP:0: B:18:0x004a->B:20:0x0050, LOOP_END] */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ArrayList arrayList;
            Iterator it;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9795b;
            u uVar = u.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList = this.f9794a;
                    kotlin.q.b(obj);
                }
                arrayList.addAll((Collection) obj);
                it = uVar.f9721E.iterator();
                while (it.hasNext()) {
                    ((C1277a) it.next()).f9631g = false;
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            p185la.a aVar = uVar.f9739k;
            this.f9795b = 1;
            if (aVar.c(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ArrayList arrayList2 = uVar.f9721E;
            this.f9794a = arrayList2;
            this.f9795b = 2;
            Object objB = uVar.f9739k.b(this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList = arrayList2;
            obj = objB;
            arrayList.addAll((Collection) obj);
            it = uVar.f9721E.iterator();
            while (it.hasNext()) {
                ((C1277a) it.next()).f9631g = false;
            }
            return Unit.f31176a;
        }
    }

    public u(@NotNull p215n9.e _applicationService, @NotNull Fb.b _sessionService, @NotNull Ab.a _influenceManager, @NotNull p311t9.b _configModelStore, @NotNull Hb.a _userManager, @NotNull Pb.b _identityModelStore, @NotNull Yb.b _subscriptionManager, @NotNull Cb.a _outcomeEventsController, @NotNull p216na.a _state, @NotNull p105ga.a _prefs, @NotNull p185la.a _repository, @NotNull Y9.b _backend, @NotNull p232oa.a _triggerController, @NotNull p232oa.d _triggerModelStore, @NotNull p026ba.a _displayer, @NotNull p074ea.b _lifecycle, @NotNull C9.a _languageContext, @NotNull N9.a _time, @NotNull p088f9.c _consistencyManager, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_sessionService, "_sessionService");
        Intrinsics.checkNotNullParameter(_influenceManager, "_influenceManager");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_userManager, "_userManager");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        Intrinsics.checkNotNullParameter(_outcomeEventsController, "_outcomeEventsController");
        Intrinsics.checkNotNullParameter(_state, "_state");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        Intrinsics.checkNotNullParameter(_repository, "_repository");
        Intrinsics.checkNotNullParameter(_backend, "_backend");
        Intrinsics.checkNotNullParameter(_triggerController, "_triggerController");
        Intrinsics.checkNotNullParameter(_triggerModelStore, "_triggerModelStore");
        Intrinsics.checkNotNullParameter(_displayer, "_displayer");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(_languageContext, "_languageContext");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_consistencyManager, "_consistencyManager");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f9729a = _applicationService;
        this.f9730b = _sessionService;
        this.f9731c = _influenceManager;
        this.f9732d = _configModelStore;
        this.f9733e = _userManager;
        this.f9734f = _identityModelStore;
        this.f9735g = _subscriptionManager;
        this.f9736h = _outcomeEventsController;
        this.f9737i = _state;
        this.f9738j = _prefs;
        this.f9739k = _repository;
        this.f9740l = _backend;
        this.f9741m = _triggerController;
        this.f9742n = _triggerModelStore;
        this.f9743o = _displayer;
        this.f9744p = _lifecycle;
        this.f9745q = _languageContext;
        this.f9746r = _time;
        this.f9747s = _consistencyManager;
        this.f9748t = _jwtTokenStore;
        this.f9749u = _identityVerificationService;
        this.f9750v = new p104g9.b<>();
        this.f9751w = new p104g9.b<>();
        this.f9752x = new ArrayList();
        this.f9753y = new LinkedHashSet();
        this.f9754z = new LinkedHashSet();
        this.f9717A = new LinkedHashSet();
        this.f9718B = new LinkedHashSet();
        this.f9719C = new ArrayList();
        this.f9720D = Ce.e.a();
        this.f9721E = new ArrayList();
        this.f9722F = Ce.e.a();
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.f9727K = setSynchronizedSet;
        this.f9728L = new a();
    }

    public static final Object E(u uVar, C1277a c1277a, ArrayList arrayList, p077ed.i iVar) {
        uVar.getClass();
        if (arrayList.isEmpty()) {
            return Unit.f31176a;
        }
        S9.a.b("InAppMessagesManager.beginProcessingPrompts: IAM showing prompts from IAM: " + c1277a);
        uVar.f9743o.b();
        Object objU = uVar.U(c1277a, arrayList, iVar);
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ef A[Catch: all -> 0x00ec, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00ec, blocks: (B:35:0x00c0, B:37:0x00ca, B:39:0x00e5, B:43:0x00ef), top: B:84:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x0157 A[Catch: all -> 0x01a5, TryCatch #0 {all -> 0x01a5, blocks: (B:57:0x014f, B:59:0x0157, B:60:0x016e, B:62:0x0174, B:65:0x018c, B:68:0x01a7, B:69:0x01ac), top: B:81:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0174 A[Catch: all -> 0x01a5, TryCatch #0 {all -> 0x01a5, blocks: (B:57:0x014f, B:59:0x0157, B:60:0x016e, B:62:0x0174, B:65:0x018c, B:68:0x01a7, B:69:0x01ac), top: B:81:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011e, code lost:
    
        if (r1 == r10) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013c, code lost:
    
        if (r1 == r10) goto L83;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0157, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [oa.a] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.Collection, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v14, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v5, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object F(X9.u r20, p057d9.b r21, p077ed.c r22) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X9.u.F(X9.u, d9.b, ed.c):java.lang.Object");
    }

    public static final void G(u uVar, X9.c cVar) {
        uVar.getClass();
        String str = cVar.f9642d;
        if (str == null || str.length() <= 0) {
            return;
        }
        InAppMessageActionUrlType inAppMessageActionUrlType = cVar.f9641c;
        InAppMessageActionUrlType inAppMessageActionUrlType2 = InAppMessageActionUrlType.BROWSER;
        p215n9.e eVar = uVar.f9729a;
        String url = cVar.f9642d;
        if (inAppMessageActionUrlType != inAppMessageActionUrlType2) {
            if (inAppMessageActionUrlType == InAppMessageActionUrlType.IN_APP_WEBVIEW) {
                p010aa.b bVar = p010aa.b.f10650a;
                Context context = eVar.f();
                bVar.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(context, "context");
                aa.b.a aVar = new aa.b.a(url, true, context);
                aVar.f36613a = context.getApplicationContext();
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty("com.android.chrome")) {
                    intent.setPackage("com.android.chrome");
                }
                context.bindService(intent, aVar, 33);
                return;
            }
            return;
        }
        AndroidUtils androidUtils = AndroidUtils.f25600a;
        Context appContext = eVar.f();
        androidUtils.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(url, "url");
        int length = url.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.f(url.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        Uri uri = Uri.parse(url.subSequence(i10, length + 1).toString());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(uri, "uri");
        appContext.startActivity(AndroidUtils.j(uri));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object H(u uVar, String str, ArrayList arrayList, p077ed.c cVar) {
        q qVar;
        u uVar2;
        Iterator it;
        uVar.getClass();
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f9703e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f9703e = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(uVar, cVar);
            }
        } else {
            qVar = new q(uVar, cVar);
        }
        Object obj = qVar.f9701c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = qVar.f9703e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            uVar.f9731c.b(str);
            uVar2 = uVar;
            it = arrayList.iterator();
        } else {
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = qVar.f9700b;
            uVar2 = qVar.f9699a;
            kotlin.q.b(obj);
        }
        while (it.hasNext()) {
            X9.f fVar = (X9.f) it.next();
            String str2 = fVar.f9656a;
            if (fVar.f9658c) {
                Cb.a aVar = uVar2.f9736h;
                qVar.f9699a = uVar2;
                qVar.f9700b = it;
                qVar.f9703e = 1;
                if (aVar.c(str2, qVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                float f10 = fVar.f9657b;
                if (f10 > 0.0f) {
                    Cb.a aVar2 = uVar2.f9736h;
                    qVar.f9699a = uVar2;
                    qVar.f9700b = it;
                    qVar.f9703e = 2;
                    if (aVar2.d(str2, f10, qVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    Cb.a aVar3 = uVar2.f9736h;
                    qVar.f9699a = uVar2;
                    qVar.f9700b = it;
                    qVar.f9703e = 3;
                    if (aVar3.b(str2, qVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
        }
        return Unit.f31176a;
    }

    public static final Object I(u uVar, C1277a c1277a, X9.c cVar, p077ed.i iVar) {
        p104g9.b<W9.b> bVar = uVar.f9751w;
        if (!bVar.l()) {
            return Unit.f31176a;
        }
        uVar.f9731c.b(c1277a.f9625a);
        Object objI = F.i(new p104g9.c(bVar, new r(new C1278b(c1277a, cVar), null), null), iVar);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object J(u uVar, C1277a c1277a, X9.c cVar, p077ed.c cVar2) {
        s sVar;
        String clickId;
        uVar.getClass();
        if (cVar2 instanceof s) {
            sVar = (s) cVar2;
            int i10 = sVar.f9711f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f9711f = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(uVar, cVar2);
            }
        } else {
            sVar = new s(uVar, cVar2);
        }
        s sVar2 = sVar;
        Object obj = sVar2.f9709d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = sVar2.f9711f;
        if (i11 == 0) {
            kotlin.q.b(obj);
            p010aa.a.f10648a.getClass();
            String strA = p010aa.a.a(c1277a, uVar.f9745q);
            if (strA == null) {
                return Unit.f31176a;
            }
            clickId = cVar.f9639a;
            boolean z10 = c1277a.f9629e.f9665f;
            LinkedHashSet linkedHashSet = uVar.f9718B;
            LinkedHashSet linkedHashSet2 = c1277a.f9628d;
            if (z10 && clickId != null) {
                Intrinsics.checkNotNullParameter(clickId, "clickId");
                if (linkedHashSet2.contains(clickId)) {
                    if (CollectionsKt.B(linkedHashSet, clickId)) {
                        return Unit.f31176a;
                    }
                }
            } else if (CollectionsKt.B(linkedHashSet, clickId)) {
                return Unit.f31176a;
            }
            if (clickId != null) {
                linkedHashSet.add(clickId);
                Intrinsics.checkNotNullParameter(clickId, "clickId");
                linkedHashSet2.add(clickId);
            }
            try {
                Y9.b bVar = uVar.f9740l;
                String appId = uVar.f9732d.f().getAppId();
                String id2 = uVar.f9735g.E().a().getId();
                String str = c1277a.f9625a;
                boolean z11 = cVar.f9646h;
                sVar2.f9706a = uVar;
                sVar2.f9707b = c1277a;
                sVar2.f9708c = clickId;
                sVar2.f9711f = 1;
                if (bVar.c(appId, id2, strA, str, clickId, z11, sVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (p120h9.a unused) {
                P.a(uVar.f9718B).remove(clickId);
                if (clickId != null) {
                    c1277a.getClass();
                    Intrinsics.checkNotNullParameter(clickId, "clickId");
                    c1277a.f9628d.remove(clickId);
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = sVar2.f9708c;
            c1277a = sVar2.f9707b;
            u uVar2 = sVar2.f9706a;
            try {
                kotlin.q.b(obj);
                clickId = str2;
                uVar = uVar2;
            } catch (p120h9.a unused2) {
                clickId = str2;
                uVar = uVar2;
                P.a(uVar.f9718B).remove(clickId);
                if (clickId != null) {
                    c1277a.getClass();
                    Intrinsics.checkNotNullParameter(clickId, "clickId");
                    c1277a.f9628d.remove(clickId);
                }
            }
        }
        uVar.f9738j.b(uVar.f9718B);
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object K(u uVar, C1277a c1277a, X9.g gVar, p077ed.c cVar) {
        t tVar;
        String strH;
        uVar.getClass();
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f9716e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f9716e = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(uVar, cVar);
            }
        } else {
            tVar = new t(uVar, cVar);
        }
        t tVar2 = tVar;
        Object obj = tVar2.f9714c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = tVar2.f9716e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            p010aa.a.f10648a.getClass();
            String strA = p010aa.a.a(c1277a, uVar.f9745q);
            if (strA == null) {
                return Unit.f31176a;
            }
            String str = gVar.f9659a;
            strH = p246p8.a.h(c1277a.f9625a, str, new StringBuilder());
            LinkedHashSet linkedHashSet = uVar.f9717A;
            if (linkedHashSet.contains(strH)) {
                S9.a.h("InAppMessagesManager: Already sent page impression for id: " + str);
                return Unit.f31176a;
            }
            linkedHashSet.add(strH);
            try {
                Y9.b bVar = uVar.f9740l;
                String appId = uVar.f9732d.f().getAppId();
                String id2 = uVar.f9735g.E().a().getId();
                String str2 = c1277a.f9625a;
                tVar2.f9712a = uVar;
                tVar2.f9713b = strH;
                tVar2.f9716e = 1;
                if (bVar.b(appId, id2, strA, str2, str, tVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (p120h9.a unused) {
                uVar.f9717A.remove(strH);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = tVar2.f9713b;
            u uVar2 = tVar2.f9712a;
            try {
                kotlin.q.b(obj);
                strH = str3;
                uVar = uVar2;
            } catch (p120h9.a unused2) {
                strH = str3;
                uVar = uVar2;
                uVar.f9717A.remove(strH);
            }
        }
        uVar.f9738j.g(uVar.f9717A);
        return Unit.f31176a;
    }

    @Override // Yb.a
    public final void A(@NotNull p028bc.e subscription) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
    }

    @Override // p074ea.a
    public final void B(@NotNull C1277a message) {
        Intrinsics.checkNotNullParameter(message, "message");
        p104g9.b<W9.c> bVar = this.f9750v;
        if (bVar.l()) {
            bVar.f(new g(message));
        } else {
            S9.a.h("InAppMessagesManager.onMessageWasDisplayed: inAppMessageLifecycleHandler is null");
        }
        if (message.f9635k) {
            return;
        }
        LinkedHashSet linkedHashSet = this.f9754z;
        String str = message.f9625a;
        if (linkedHashSet.contains(str)) {
            return;
        }
        linkedHashSet.add(str);
        p010aa.a.f10648a.getClass();
        String strA = p010aa.a.a(message, this.f9745q);
        if (strA == null) {
            return;
        }
        F.g(new h(strA, message, null));
    }

    @Override // W9.d
    public final void C(@NotNull W9.c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("InAppMessagesManager.addLifecycleListener(listener: " + listener + ')');
        this.f9750v.q(listener);
    }

    @Override // W9.d
    public final boolean D() {
        return this.f9737i.f33677a;
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #0 {all -> 0x00b5, blocks: (B:33:0x0098, B:35:0x00a1, B:37:0x00af, B:49:0x00e5, B:42:0x00ba, B:44:0x00c0, B:45:0x00c6, B:47:0x00ca, B:48:0x00d0), top: B:74:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:33:0x0098, B:35:0x00a1, B:37:0x00af, B:49:0x00e5, B:42:0x00ba, B:44:0x00c0, B:45:0x00c6, B:47:0x00ca, B:48:0x00d0), top: B:74:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:33:0x0098, B:35:0x00a1, B:37:0x00af, B:49:0x00e5, B:42:0x00ba, B:44:0x00c0, B:45:0x00c6, B:47:0x00ca, B:48:0x00d0), top: B:74:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:33:0x0098, B:35:0x00a1, B:37:0x00af, B:49:0x00e5, B:42:0x00ba, B:44:0x00c0, B:45:0x00c6, B:47:0x00ca, B:48:0x00d0), top: B:74:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:33:0x0098, B:35:0x00a1, B:37:0x00af, B:49:0x00e5, B:42:0x00ba, B:44:0x00c0, B:45:0x00c6, B:47:0x00ca, B:48:0x00d0), top: B:74:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    public final Object M(p077ed.c cVar) {
        X9.k kVar;
        u uVar;
        I i10;
        Ce.a aVar;
        p216na.a aVar2;
        ArrayList arrayList;
        T t10;
        Object objA;
        I i11;
        Boolean bool;
        T t11;
        T t12;
        if (cVar instanceof X9.k) {
            kVar = (X9.k) cVar;
            int i12 = kVar.f9676f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                kVar.f9676f = i12 - Integer.MIN_VALUE;
            } else {
                kVar = new X9.k(this, cVar);
            }
        } else {
            kVar = new X9.k(this, cVar);
        }
        Object objK = kVar.f9674d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = kVar.f9676f;
        if (i13 == 0) {
            kotlin.q.b(objK);
            kVar.f9671a = this;
            kVar.f9676f = 1;
            objK = this.f9729a.k(kVar);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
            uVar = this;
        } else {
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        if (i13 == 4) {
                            kotlin.q.b(objK);
                            return Unit.f31176a;
                        }
                        if (i13 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.q.b(objK);
                        return Unit.f31176a;
                    }
                    i11 = kVar.f9672b;
                    uVar = kVar.f9671a;
                    kotlin.q.b(objK);
                    bool = (Boolean) objK;
                    if (bool == null) {
                        uVar.f9737i.f33678b = null;
                        t12 = i11.f31220a;
                        Intrinsics.c(t12);
                        kVar.f9671a = null;
                        kVar.f9672b = null;
                        kVar.f9676f = 4;
                        if (uVar.S((C1277a) t12, kVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return Unit.f31176a;
                    }
                    if (bool.equals(Boolean.FALSE)) {
                        uVar.f9737i.f33678b = null;
                        List<C1277a> list = uVar.f9752x;
                        P.a(list).remove(i11.f31220a);
                        t11 = i11.f31220a;
                        Intrinsics.c(t11);
                        kVar.f9671a = null;
                        kVar.f9672b = null;
                        kVar.f9676f = 5;
                        if (uVar.Q((C1277a) t11, true, kVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return Unit.f31176a;
                    }
                    return Unit.f31176a;
                }
                Ce.a aVar3 = kVar.f9673c;
                I i14 = kVar.f9672b;
                u uVar2 = kVar.f9671a;
                kotlin.q.b(objK);
                i10 = i14;
                aVar = aVar3;
                uVar = uVar2;
                try {
                    StringBuilder sb2 = new StringBuilder("InAppMessagesManager.attemptToShowInAppMessage: ");
                    ArrayList arrayList2 = uVar.f9719C;
                    aVar2 = uVar.f9737i;
                    sb2.append(arrayList2);
                    S9.a.b(sb2.toString());
                    if (aVar2.f33677a) {
                        S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: In app messaging is currently paused, in app messages will not be shown!");
                    } else {
                        arrayList = uVar.f9719C;
                        if (arrayList.isEmpty()) {
                            S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: There are no IAMs left in the queue!");
                        } else if (aVar2.f33678b != null) {
                            S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: There is an IAM currently showing!");
                        } else {
                            S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: No IAM showing currently, showing first item in the queue!");
                            ?? Remove = arrayList.remove(0);
                            i10.f31220a = Remove;
                            Intrinsics.c(Remove);
                            aVar2.f33678b = ((C1277a) Remove).f9625a;
                        }
                    }
                    Unit unit = Unit.f31176a;
                    aVar.b(null);
                    t10 = i10.f31220a;
                    if (t10 != 0) {
                        kVar.f9671a = uVar;
                        kVar.f9672b = i10;
                        kVar.f9673c = null;
                        kVar.f9676f = 3;
                        objA = uVar.f9743o.a((C1277a) t10, kVar);
                        if (objA == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i11 = i10;
                        objK = objA;
                        bool = (Boolean) objK;
                        if (bool == null) {
                            uVar.f9737i.f33678b = null;
                            t12 = i11.f31220a;
                            Intrinsics.c(t12);
                            kVar.f9671a = null;
                            kVar.f9672b = null;
                            kVar.f9676f = 4;
                            if (uVar.S((C1277a) t12, kVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return Unit.f31176a;
                        }
                        if (bool.equals(Boolean.FALSE)) {
                            uVar.f9737i.f33678b = null;
                            List<C1277a> list2 = uVar.f9752x;
                            P.a(list2).remove(i11.f31220a);
                            t11 = i11.f31220a;
                            Intrinsics.c(t11);
                            kVar.f9671a = null;
                            kVar.f9672b = null;
                            kVar.f9676f = 5;
                            if (uVar.Q((C1277a) t11, true, kVar) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return Unit.f31176a;
                        }
                    }
                    return Unit.f31176a;
                } catch (Throwable th) {
                    aVar.b(null);
                    throw th;
                }
            }
            uVar = kVar.f9671a;
            kotlin.q.b(objK);
        }
        if (!((Boolean) objK).booleanValue()) {
            S9.a.i("InAppMessagesManager.attemptToShowInAppMessage: In app message not showing due to system condition not correct", null);
            return Unit.f31176a;
        }
        i10 = new I();
        aVar = uVar.f9720D;
        kVar.f9671a = uVar;
        kVar.f9672b = i10;
        kVar.f9673c = aVar;
        kVar.f9676f = 2;
        if (aVar.a(kVar, null) == coroutineSingletons) {
            return coroutineSingletons;
        }
        StringBuilder sb3 = new StringBuilder("InAppMessagesManager.attemptToShowInAppMessage: ");
        ArrayList arrayList3 = uVar.f9719C;
        aVar2 = uVar.f9737i;
        sb3.append(arrayList3);
        S9.a.b(sb3.toString());
        if (aVar2.f33677a) {
            S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: In app messaging is currently paused, in app messages will not be shown!");
        } else {
            arrayList = uVar.f9719C;
            if (arrayList.isEmpty()) {
                S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: There are no IAMs left in the queue!");
            } else if (aVar2.f33678b != null) {
                S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: There is an IAM currently showing!");
            } else {
                S9.a.b("InAppMessagesManager.attemptToShowInAppMessage: No IAM showing currently, showing first item in the queue!");
                ?? Remove2 = arrayList.remove(0);
                i10.f31220a = Remove2;
                Intrinsics.c(Remove2);
                aVar2.f33678b = ((C1277a) Remove2).f9625a;
            }
        }
        Unit unit2 = Unit.f31176a;
        aVar.b(null);
        t10 = i10.f31220a;
        if (t10 != 0) {
            kVar.f9671a = uVar;
            kVar.f9672b = i10;
            kVar.f9673c = null;
            kVar.f9676f = 3;
            objA = uVar.f9743o.a((C1277a) t10, kVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            i11 = i10;
            objK = objA;
            bool = (Boolean) objK;
            if (bool == null) {
                uVar.f9737i.f33678b = null;
                t12 = i11.f31220a;
                Intrinsics.c(t12);
                kVar.f9671a = null;
                kVar.f9672b = null;
                kVar.f9676f = 4;
                if (uVar.S((C1277a) t12, kVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            if (bool.equals(Boolean.FALSE)) {
                uVar.f9737i.f33678b = null;
                List<C1277a> list3 = uVar.f9752x;
                P.a(list3).remove(i11.f31220a);
                t11 = i11.f31220a;
                Intrinsics.c(t11);
                kVar.f9671a = null;
                kVar.f9672b = null;
                kVar.f9676f = 5;
                if (uVar.Q((C1277a) t11, true, kVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(p077ed.c cVar) {
        X9.l lVar;
        u uVar;
        Iterator it;
        if (cVar instanceof X9.l) {
            lVar = (X9.l) cVar;
            int i10 = lVar.f9681e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f9681e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new X9.l(this, cVar);
            }
        } else {
            lVar = new X9.l(this, cVar);
        }
        Object obj = lVar.f9679c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = lVar.f9681e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            S9.a.b("InAppMessagesManager.evaluateInAppMessages()");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f9752x) {
                try {
                    for (C1277a c1277a : this.f9752x) {
                        if (this.f9741m.B(c1277a)) {
                            T(c1277a);
                            if (!this.f9753y.contains(c1277a.f9625a)) {
                                Date date = c1277a.f9634j;
                                if (!(date == null ? false : date.before(new Date()))) {
                                    arrayList.add(c1277a);
                                }
                            }
                        }
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            uVar = this;
            it = arrayList.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = lVar.f9678b;
            uVar = lVar.f9677a;
            kotlin.q.b(obj);
        }
        while (it.hasNext()) {
            C1277a c1277a2 = (C1277a) it.next();
            lVar.f9677a = uVar;
            lVar.f9678b = it;
            lVar.f9681e = 1;
            if (uVar.S(c1277a2, lVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object O(String str, String str2, p057d9.b bVar, X9.o oVar, p077ed.c cVar) {
        X9.m mVar;
        u uVar;
        boolean z10;
        String str3;
        if (cVar instanceof X9.m) {
            mVar = (X9.m) cVar;
            int i10 = mVar.f9687f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f9687f = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new X9.m(this, cVar);
            }
        } else {
            mVar = new X9.m(this, cVar);
        }
        X9.m mVar2 = mVar;
        Object objE = mVar2.f9685d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar2.f9687f;
        if (i11 == 0) {
            kotlin.q.b(objE);
            boolean zB = this.f9749u.b();
            String externalId = this.f9734f.f().getExternalId();
            Triple triple = (!zB || externalId == null) ? new Triple("onesignal_id", this.f9734f.f().getOnesignalId(), null) : new Triple("external_id", externalId, this.f9748t.b(externalId));
            String str4 = (String) triple.f10360a;
            String str5 = (String) triple.f10361b;
            String str6 = (String) triple.f10362c;
            if (zB && externalId != null) {
                this.f9724H = externalId;
                this.f9725I = bVar;
            }
            try {
                Y9.b bVar2 = this.f9740l;
                mVar2.f9682a = this;
                mVar2.f9683b = externalId;
                mVar2.f9684c = zB;
                mVar2.f9687f = 1;
                objE = bVar2.e(str, str4, str5, str2, bVar, oVar, str6, mVar2);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                uVar = this;
                z10 = zB;
                str3 = externalId;
            } catch (p120h9.a e10) {
                e = e10;
                uVar = this;
                z10 = zB;
                str3 = externalId;
                if (z10) {
                }
                S9.a.i("InAppMessagesManager: IAM fetch returned " + e.f28705a + ": " + e.f28706b, null);
                return null;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = mVar2.f9684c;
            str3 = mVar2.f9683b;
            uVar = mVar2.f9682a;
            try {
                kotlin.q.b(objE);
            } catch (p120h9.a e11) {
                e = e11;
                if (z10 || str3 == null) {
                    S9.a.i("InAppMessagesManager: IAM fetch returned " + e.f28705a + ": " + e.f28706b, null);
                    return null;
                }
                S9.a.d("InAppMessagesManager: IAM fetch returned " + e.f28705a + ", awaiting JWT refresh for " + str3, null);
                uVar.f9723G = null;
                return null;
            }
        }
        List list = (List) objE;
        uVar.f9724H = null;
        uVar.f9725I = null;
        return list;
    }

    public final void P(Collection<String> collection, boolean z10) {
        synchronized (this.f9752x) {
            try {
                for (C1277a c1277a : this.f9752x) {
                    boolean zContains = this.f9721E.contains(c1277a);
                    boolean zH = this.f9741m.h(c1277a, collection);
                    boolean zR = this.f9741m.r(c1277a);
                    if (!c1277a.f9632h && zContains && (zH || (z10 && zR))) {
                        S9.a.b("InAppMessagesManager.makeRedisplayMessagesAvailableWithTriggers: Trigger changed for message: " + c1277a);
                        c1277a.f9632h = true;
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(C1277a c1277a, boolean z10, p077ed.c cVar) {
        v vVar;
        u uVar;
        p216na.a aVar;
        p104g9.b<W9.c> bVar;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i10 = vVar.f9801e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.f9801e = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, cVar);
            }
        } else {
            vVar = new v(this, cVar);
        }
        Object obj = vVar.f9799c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = vVar.f9801e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            if (c1277a.f9635k) {
                uVar = this;
            } else {
                LinkedHashSet linkedHashSet = this.f9753y;
                linkedHashSet.add(c1277a.f9625a);
                if (!z10) {
                    this.f9738j.f(linkedHashSet);
                    this.f9737i.f33679c = new Long(this.f9746r.b());
                    vVar.f9797a = this;
                    vVar.f9798b = c1277a;
                    vVar.f9801e = 1;
                    if (R(c1277a, vVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                uVar = this;
            }
            uVar.f9731c.f();
            aVar = uVar.f9737i;
            if (aVar.f33680d != null) {
                S9.a.b("InAppMessagesManager.messageWasDismissed: Stop evaluateMessageDisplayQueue because prompt is currently displayed");
                return Unit.f31176a;
            }
            bVar = uVar.f9750v;
            if (bVar.l()) {
                bVar.f(new w(c1277a));
            }
            aVar.f33678b = null;
            if (uVar.f9719C.isEmpty()) {
                S9.a.b("InAppMessagesManager.messageWasDismissed: In app message dismissed evaluating messages");
                vVar.f9797a = null;
                vVar.f9798b = null;
                vVar.f9801e = 3;
                if (uVar.N(vVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            S9.a.b("InAppMessagesManager.messageWasDismissed: In app message on queue available, attempting to show");
            vVar.f9797a = null;
            vVar.f9798b = null;
            vVar.f9801e = 2;
            if (uVar.M(vVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                kotlin.q.b(obj);
                return Unit.f31176a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
            return Unit.f31176a;
        }
        c1277a = vVar.f9798b;
        uVar = vVar.f9797a;
        kotlin.q.b(obj);
        S9.a.b("InAppMessagesManager.messageWasDismissed: dismissedMessages: " + uVar.f9753y);
        uVar.f9731c.f();
        aVar = uVar.f9737i;
        if (aVar.f33680d != null) {
            S9.a.b("InAppMessagesManager.messageWasDismissed: Stop evaluateMessageDisplayQueue because prompt is currently displayed");
            return Unit.f31176a;
        }
        bVar = uVar.f9750v;
        if (bVar.l()) {
            bVar.f(new w(c1277a));
        }
        aVar.f33678b = null;
        if (uVar.f9719C.isEmpty()) {
            S9.a.b("InAppMessagesManager.messageWasDismissed: In app message on queue available, attempting to show");
            vVar.f9797a = null;
            vVar.f9798b = null;
            vVar.f9801e = 2;
            if (uVar.M(vVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
        S9.a.b("InAppMessagesManager.messageWasDismissed: In app message dismissed evaluating messages");
        vVar.f9797a = null;
        vVar.f9798b = null;
        vVar.f9801e = 3;
        if (uVar.N(vVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(C1277a c1277a, p077ed.c cVar) {
        x xVar;
        u uVar;
        if (cVar instanceof x) {
            xVar = (x) cVar;
            int i10 = xVar.f9807e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f9807e = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, cVar);
            }
        } else {
            xVar = new x(this, cVar);
        }
        Object obj = xVar.f9805c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = xVar.f9807e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            long jB = this.f9746r.b() / ((long) 1000);
            X9.h hVar = c1277a.f9629e;
            hVar.f9661b = jB;
            hVar.f9662c++;
            c1277a.f9632h = false;
            c1277a.f9631g = true;
            xVar.f9803a = this;
            xVar.f9804b = c1277a;
            xVar.f9807e = 1;
            if (this.f9739k.a(c1277a, xVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            uVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1277a = xVar.f9804b;
            uVar = xVar.f9803a;
            kotlin.q.b(obj);
        }
        uVar.f9738j.c(uVar.f9737i.f33679c);
        ArrayList arrayList = uVar.f9721E;
        int iIndexOf = arrayList.indexOf(c1277a);
        if (iIndexOf != -1) {
            arrayList.set(iIndexOf, c1277a);
        } else {
            arrayList.add(c1277a);
        }
        S9.a.b("InAppMessagesManager.persistInAppMessage: " + c1277a + " with msg array data: " + arrayList);
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object S(C1277a c1277a, p077ed.c cVar) {
        y yVar;
        Ce.d dVar;
        u uVar;
        if (cVar instanceof y) {
            yVar = (y) cVar;
            int i10 = yVar.f9813f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                yVar.f9813f = i10 - Integer.MIN_VALUE;
            } else {
                yVar = new y(this, cVar);
            }
        } else {
            yVar = new y(this, cVar);
        }
        Object obj = yVar.f9811d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = yVar.f9813f;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    Ce.d dVar2 = yVar.f9810c;
                    C1277a c1277a2 = yVar.f9809b;
                    uVar = yVar.f9808a;
                    kotlin.q.b(obj);
                    dVar = dVar2;
                    c1277a = c1277a2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            dVar = this.f9720D;
            yVar.f9808a = this;
            yVar.f9809b = c1277a;
            yVar.f9810c = dVar;
            yVar.f9813f = 1;
            if (dVar.a(yVar, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            uVar = this;
            if (!uVar.f9719C.contains(c1277a) && !Intrinsics.a(uVar.f9737i.f33678b, c1277a.f9625a)) {
                uVar.f9719C.add(c1277a);
                S9.a.b("InAppMessagesManager.queueMessageForDisplay: In app message with id: " + c1277a.f9625a + ", added to the queue");
            }
            Unit unit = Unit.f31176a;
            dVar.b(null);
            yVar.f9808a = null;
            yVar.f9809b = null;
            yVar.f9810c = null;
            yVar.f9813f = 2;
            if (uVar.M(yVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        } catch (Throwable th) {
            dVar.b(null);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.util.List] */
    public final void T(C1277a c1277a) {
        boolean z10;
        LinkedHashSet linkedHashSet = this.f9753y;
        boolean zContains = linkedHashSet.contains(c1277a.f9625a);
        ArrayList arrayList = this.f9721E;
        int iIndexOf = arrayList.indexOf(c1277a);
        if (!zContains || iIndexOf == -1) {
            return;
        }
        C1277a c1277a2 = (C1277a) arrayList.get(iIndexOf);
        X9.h displayStats = c1277a2.f9629e;
        X9.h hVar = c1277a.f9629e;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(displayStats, "displayStats");
        hVar.f9661b = displayStats.f9661b;
        hVar.f9662c = displayStats.f9662c;
        c1277a.f9631g = c1277a2.f9631g;
        if (this.f9741m.r(c1277a)) {
            z10 = !c1277a.f9631g;
        } else {
            z10 = c1277a.f9632h || (!c1277a.f9631g && c1277a.f9627c.isEmpty());
        }
        S9.a.b("InAppMessagesManager.setDataForRedisplay: " + c1277a + " triggerHasChanged: " + z10);
        if (z10) {
            if (hVar.f9661b >= 0) {
                long jB = hVar.f9660a.b() / ((long) 1000);
                long j10 = jB - hVar.f9661b;
                StringBuilder sb2 = new StringBuilder("OSInAppMessage lastDisplayTime: ");
                sb2.append(hVar.f9661b);
                sb2.append(" currentTimeInSeconds: ");
                sb2.append(jB);
                sb2.append(" diffInSeconds: ");
                sb2.append(j10);
                sb2.append(" displayDelay: ");
                long j11 = hVar.f9664e;
                sb2.append(j11);
                S9.a.b(sb2.toString());
                if (j10 < j11) {
                    return;
                }
            }
            boolean z11 = hVar.f9662c < hVar.f9663d;
            S9.a.b("OSInAppMessage shouldDisplayAgain: " + z11);
            if (z11) {
                StringBuilder sb3 = new StringBuilder("InAppMessagesManager.setDataForRedisplay message available for redisplay: ");
                String str = c1277a.f9625a;
                sb3.append(str);
                S9.a.b(sb3.toString());
                linkedHashSet.remove(str);
                this.f9754z.remove(str);
                LinkedHashSet linkedHashSet2 = this.f9717A;
                linkedHashSet2.clear();
                this.f9738j.g(linkedHashSet2);
                c1277a.f9628d.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:18:0x0052->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x009b -> B:16:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object U(X9.C1277a r11, java.util.List r12, p077ed.c r13) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X9.u.U(X9.a, java.util.List, ed.c):java.lang.Object");
    }

    @Override // p136i9.e
    public final void a(@NotNull p136i9.h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(args.f28817c, "appId")) {
            F.g(new p(this, null));
        }
    }

    @Override // W9.d
    public final void b(@NotNull W9.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("InAppMessagesManager.addClickListener(listener: " + listener + ')');
        this.f9751w.q(listener);
    }

    @Override // W9.d
    public final void c(@NotNull W9.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("InAppMessagesManager.removeClickListener(listener: " + listener + ')');
        this.f9751w.t(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.d
    public final void d(@NotNull Map<String, String> triggers) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        S9.a.b("InAppMessagesManager.addTriggers(triggers: " + triggers + ')');
        if (p041c9.f.a("addTriggers", triggers, true)) {
            return;
        }
        for (Map.Entry<String, String> entry : triggers.entrySet()) {
            String value = entry.getKey();
            String value2 = entry.getValue();
            Intrinsics.checkNotNullParameter(value, "key");
            Intrinsics.checkNotNullParameter(value2, "value");
            S9.a.b("InAppMessagesManager.addTrigger(key: " + value + ", value: " + value2 + ')');
            if (!p041c9.f.c(value, "addTrigger: key")) {
                synchronized (this.f9727K) {
                    try {
                        if (!this.f9726J) {
                            S9.a.h("InAppMessagesManager: Tracking trigger added early on cold start: " + value);
                            this.f9727K.add(value);
                        }
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                p232oa.c cVar = (p232oa.c) this.f9742n.n(value);
                if (cVar != null) {
                    Intrinsics.checkNotNullParameter(value2, "value");
                    p136i9.g.T(cVar, "value", value2, true, 4);
                } else {
                    p232oa.c cVar2 = new p232oa.c();
                    cVar2.W(value);
                    Intrinsics.checkNotNullParameter(value, "value");
                    p136i9.g.f0(cVar2, Constants.KEY, value, null, 12);
                    Intrinsics.checkNotNullParameter(value2, "value");
                    p136i9.g.T(cVar2, "value", value2, true, 4);
                    this.f9742n.F(cVar2, "NORMAL");
                }
            }
        }
    }

    @Override // W9.d
    public final void e(@NotNull Collection<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        S9.a.b("InAppMessagesManager.removeTriggers(keys: " + keys + ')');
        if (p041c9.f.d("removeTriggers: key", keys)) {
            return;
        }
        Iterator<T> it = keys.iterator();
        while (it.hasNext()) {
            p((String) it.next());
        }
    }

    @Override // Yb.a
    public final void f(@NotNull p028bc.e subscription, @NotNull p136i9.h args) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(args, "args");
        if ((subscription instanceof p028bc.b) && Intrinsics.a(args.f28816b, "id")) {
            F.g(new p(this, null));
        }
    }

    @Override // p074ea.a
    public final void g(@NotNull C1277a message) {
        Intrinsics.checkNotNullParameter(message, "message");
        F.g(new f(message, null));
    }

    @Override // Yb.a
    public final void h(@NotNull p028bc.e subscription) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
    }

    @Override // p074ea.a
    public final void i(@NotNull C1277a message, @NotNull X9.c action) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(action, "action");
        F.g(new c(action, message, this, null));
    }

    @Override // p136i9.e
    public final void j(p136i9.g gVar, String tag) {
        p311t9.a model = (p311t9.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        F.g(new p(this, null));
    }

    @Override // p074ea.a
    public final void k(@NotNull C1277a message, @NotNull X9.c action) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(action, "action");
        F.g(new d(action, message, this, null));
    }

    @Override // Fb.a
    public final void l() {
        Iterator it = this.f9721E.iterator();
        while (it.hasNext()) {
            ((C1277a) it.next()).f9631g = false;
        }
        F.g(new p(this, null));
    }

    @Override // p074ea.a
    public final void m(@NotNull C1277a message) {
        Intrinsics.checkNotNullParameter(message, "message");
        p104g9.b<W9.c> bVar = this.f9750v;
        if (bVar.l()) {
            bVar.f(new j(message));
        } else {
            S9.a.h("InAppMessagesManager.onMessageWillDisplay: inAppMessageLifecycleHandler is null");
        }
    }

    @Override // Fb.a
    public final void n(long j10) {
    }

    @Override // p074ea.a
    public final void o(@NotNull C1277a message) {
        Intrinsics.checkNotNullParameter(message, "message");
        p104g9.b<W9.c> bVar = this.f9750v;
        if (bVar.l()) {
            bVar.f(new i(message));
        } else {
            S9.a.h("InAppMessagesManager.onMessageWillDismiss: inAppMessageLifecycleHandler is null");
        }
    }

    @Override // W9.d
    public final void p(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        S9.a.b("InAppMessagesManager.removeTrigger(key: " + key + ')');
        if (p041c9.f.c(key, "removeTrigger: key")) {
            return;
        }
        synchronized (this.f9727K) {
            try {
                if (!this.f9726J) {
                    this.f9727K.remove(key);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f9742n.x(key, "NORMAL");
    }

    @Override // p074ea.a
    public final void q(@NotNull C1277a message, @NotNull X9.g page) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(page, "page");
        if (message.f9635k) {
            return;
        }
        F.g(new e(message, page, null));
    }

    @Override // W9.d
    public final void r() {
        S9.a.b("InAppMessagesManager.clearTriggers()");
        synchronized (this.f9727K) {
            try {
                if (!this.f9726J) {
                    this.f9727K.clear();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f9742n.l("NORMAL");
    }

    @Override // p232oa.b
    public final void s(@NotNull String triggerId) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        S9.a.b("InAppMessagesManager.onTriggerCompleted: called with triggerId: " + triggerId);
        new HashSet().add(triggerId);
    }

    @Override // M9.b
    public final void start() {
        p105ga.a aVar = this.f9738j;
        Set<String> setD = aVar.d();
        if (setD != null) {
            this.f9753y.addAll(setD);
        }
        Long lI = aVar.i();
        if (lI != null) {
            this.f9737i.f33679c = lI;
        }
        this.f9735g.q(this);
        this.f9732d.q(this);
        this.f9744p.q(this);
        this.f9741m.q(this);
        this.f9730b.q(this);
        this.f9729a.d(this);
        this.f9734f.q(this.f9728L);
        Qb.c cVar = this.f9748t;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        cVar.f6335d.q(this);
        F.g(new o(null));
    }

    @Override // p232oa.b
    public final void t(@NotNull String newTriggerKey) {
        Intrinsics.checkNotNullParameter(newTriggerKey, "newTriggerKey");
        S9.a.b("InAppMessagesManager.onTriggerChanged(newTriggerKey: " + newTriggerKey + ')');
        P(C2979o.c(newTriggerKey), true);
        F.f(new k(null));
    }

    @Override // p215n9.d
    public final void u() {
    }

    @Override // Fb.a
    public final void v() {
    }

    @Override // W9.d
    public final void w(@NotNull W9.c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("InAppMessagesManager.removeLifecycleListener(listener: " + listener + ')');
        this.f9750v.t(listener);
    }

    @Override // p232oa.b
    public final void x(@NotNull String triggerId) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        S9.a.b("InAppMessagesManager.onTriggerConditionChanged()");
        P(C2979o.c(triggerId), false);
        F.f(new l(null));
    }

    @Override // W9.d
    public final void y(boolean z10) {
        S9.a.b("InAppMessagesManager.setPaused(value: " + z10 + ')');
        p216na.a aVar = this.f9737i;
        boolean z11 = aVar.f33677a;
        aVar.f33677a = z10;
        if (z10 && aVar.f33678b != null) {
            F.h(new m(null));
        }
        if (!z11 || z10) {
            return;
        }
        F.f(new n(null));
    }

    @Override // Qb.a
    public final void z(@NotNull String externalId) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        String str = this.f9724H;
        p057d9.b bVar = this.f9725I;
        if (str == null || !str.equals(externalId) || bVar == null) {
            return;
        }
        this.f9724H = null;
        this.f9725I = null;
        S9.a.d("InAppMessagesManager: JWT refreshed for " + externalId + ", retrying IAM fetch", null);
        F.g(new b(bVar, null));
    }
}
