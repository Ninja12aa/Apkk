package com.google.firebase.sessions;

import B.l;
import E.z;
import O7.e;
import P0.f0;
import U4.j;
import Y7.C1283e;
import Y7.C1284f;
import Y7.C1290l;
import Y7.InterfaceC1291m;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p008a8.d;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.f;
import p245p7.b;
import p261q7.i;
import p261q7.s;
import p316te.C;

/* JADX INFO: compiled from: FirebaseSessionsRegistrar.kt */
/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lq7/a;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final a Companion = new a(null);

    @Deprecated
    @NotNull
    public static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final s<Context> appContext;

    @NotNull
    private static final s<C> backgroundDispatcher;

    @NotNull
    private static final s<C> blockingDispatcher;

    @NotNull
    private static final s<f> firebaseApp;

    @NotNull
    private static final s<e> firebaseInstallationsApi;

    @NotNull
    private static final s<InterfaceC1291m> firebaseSessionsComponent;

    @NotNull
    private static final s<j> transportFactory;

    /* JADX INFO: compiled from: FirebaseSessionsRegistrar.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;", "", "<init>", "()V", "", "LIBRARY_NAME", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        s<Context> sVarA = s.a(Context.class);
        Intrinsics.checkNotNullExpressionValue(sVarA, "unqualified(...)");
        appContext = sVarA;
        s<f> sVarA2 = s.a(f.class);
        Intrinsics.checkNotNullExpressionValue(sVarA2, "unqualified(...)");
        firebaseApp = sVarA2;
        s<e> sVarA3 = s.a(e.class);
        Intrinsics.checkNotNullExpressionValue(sVarA3, "unqualified(...)");
        firebaseInstallationsApi = sVarA3;
        s<C> sVar = new s<>(p245p7.a.class, C.class);
        Intrinsics.checkNotNullExpressionValue(sVar, "qualified(...)");
        backgroundDispatcher = sVar;
        s<C> sVar2 = new s<>(b.class, C.class);
        Intrinsics.checkNotNullExpressionValue(sVar2, "qualified(...)");
        blockingDispatcher = sVar2;
        s<j> sVarA4 = s.a(j.class);
        Intrinsics.checkNotNullExpressionValue(sVarA4, "unqualified(...)");
        transportFactory = sVarA4;
        s<InterfaceC1291m> sVarA5 = s.a(InterfaceC1291m.class);
        Intrinsics.checkNotNullExpressionValue(sVarA5, "unqualified(...)");
        firebaseSessionsComponent = sVarA5;
        try {
            f0.f5696a.getClass();
        } catch (NoClassDefFoundError unused) {
            Log.w("FirebaseSessions", "Your app is experiencing a known issue in the Android Gradle plugin, see https://issuetracker.google.com/328687152\n\nIt affects Java-only apps using AGP version 8.3.2 and under. To avoid the issue, either:\n\n1. Upgrade Android Gradle plugin to 8.4.0+\n   Follow the guide at https://developer.android.com/build/agp-upgrade-assistant\n\n2. Or, add the Kotlin plugin to your app\n   Follow the guide at https://developer.android.com/kotlin/add-kotlin\n\n3. Or, do the technical workaround described in https://issuetracker.google.com/issues/328687152#comment3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1290l getComponents$lambda$0(p261q7.b bVar) {
        return ((InterfaceC1291m) bVar.f(firebaseSessionsComponent)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1291m getComponents$lambda$1(p261q7.b bVar) {
        C1283e c1283e = new C1283e();
        Object objF = bVar.f(appContext);
        Intrinsics.checkNotNullExpressionValue(objF, "get(...)");
        Context context = (Context) objF;
        context.getClass();
        c1283e.f10027a = context;
        Object objF2 = bVar.f(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objF2, "get(...)");
        CoroutineContext coroutineContext = (CoroutineContext) objF2;
        coroutineContext.getClass();
        c1283e.f10028b = coroutineContext;
        Object objF3 = bVar.f(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objF3, "get(...)");
        CoroutineContext coroutineContext2 = (CoroutineContext) objF3;
        coroutineContext2.getClass();
        c1283e.f10029c = coroutineContext2;
        Object objF4 = bVar.f(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objF4, "get(...)");
        f fVar = (f) objF4;
        fVar.getClass();
        c1283e.f10030d = fVar;
        Object objF5 = bVar.f(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objF5, "get(...)");
        e eVar = (e) objF5;
        eVar.getClass();
        c1283e.f10031e = eVar;
        N7.b<j> bVarA = bVar.a(transportFactory);
        Intrinsics.checkNotNullExpressionValue(bVarA, "getProvider(...)");
        bVarA.getClass();
        c1283e.f10032f = bVarA;
        d.a(c1283e.f10027a, Context.class);
        d.a(c1283e.f10028b, CoroutineContext.class);
        d.a(c1283e.f10029c, CoroutineContext.class);
        d.a(c1283e.f10030d, f.class);
        d.a(c1283e.f10031e, e.class);
        d.a(c1283e.f10032f, N7.b.class);
        return new C1284f(c1283e.f10027a, c1283e.f10028b, c1283e.f10029c, c1283e.f10030d, c1283e.f10031e, c1283e.f10032f);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<p261q7.a<? extends Object>> getComponents() {
        q7.a.b bVarA = p261q7.a.a(C1290l.class);
        bVarA.f35212a = LIBRARY_NAME;
        bVarA.a(i.f(firebaseSessionsComponent));
        bVarA.f35217f = new l(26);
        bVarA.d(2);
        p261q7.a aVarB = bVarA.b();
        q7.a.b bVarA2 = p261q7.a.a(InterfaceC1291m.class);
        bVarA2.f35212a = "fire-sessions-component";
        bVarA2.a(i.f(appContext));
        bVarA2.a(i.f(backgroundDispatcher));
        bVarA2.a(i.f(blockingDispatcher));
        bVarA2.a(i.f(firebaseApp));
        bVarA2.a(i.f(firebaseInstallationsApi));
        bVarA2.a(i.h(transportFactory));
        bVarA2.f35217f = new z(25);
        return p.g(aVarB, bVarA2.b(), W7.f.a(LIBRARY_NAME, "4.0.1"));
    }
}
