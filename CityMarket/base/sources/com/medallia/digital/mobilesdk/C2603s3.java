package com.medallia.digital.mobilesdk;

import com.medallia.mobile.sdk.internal.eventbus.Event;
import com.medallia.mobile.sdk.internal.eventbus.EventBus;
import com.medallia.mobile.sdk.internal.eventbus.Subscriber;
import com.medallia.mobile.sdk.internal.eventbus.Subscription;
import com.medallia.mobile.sdk.internal.eventbus.events.DFFormSubmitted;
import com.medallia.mobile.sdk.internal.eventbus.events.DFSubmitFeedback;
import com.medallia.mobile.sdk.internal.eventbus.events.DXAEvent;
import com.medallia.mobile.sdk.internal.eventbus.events.DXALeadIdUpdated;
import com.medallia.mobile.sdk.internal.eventbus.events.DXAScreenNameUpdated;
import com.medallia.mobile.sdk.internal.eventbus.events.DXASessionIdUpdated;
import com.medallia.mobile.sdk.internal.eventbus.events.MXOEvent;
import com.medallia.mobile.sdk.internal.eventbus.events.MXOInteractionNameUpdated;
import com.medallia.mobile.sdk.internal.eventbus.events.MXOTidUpdated;
import com.medallia.mobile.sdk.internal.eventbus.events.MXOWebviewUrlUpdated;
import com.medallia.mobile.sdk.internal.eventbus.events.model.FormSubmission;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2603s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C2603s3 f25276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String f25277b = "com.medallia.mobile.sdk.internal.eventbus.EventBus";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f25278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private static Boolean f25279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static Object f25280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final ConcurrentHashMap<String, DXAEvent<?>> f25281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final ConcurrentHashMap<String, MXOEvent<?>> f25282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final Set<Integer> f25283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final Set<String> f25284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private static Function1<? super a, Unit> f25285j;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s3$a */
    public enum a {
        DXA_SCREEN_NAME,
        MXO_INTERACTION_NAME,
        MXO_WEBVIEW_URL;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ p092fd.a f25290e = p092fd.b.a(a());

        @NotNull
        public static p092fd.a<a> b() {
            return f25290e;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s3$b */
    public static final class b implements Subscriber {
        @Override // com.medallia.mobile.sdk.internal.eventbus.Subscriber
        public void onEvent(Event<?> event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (C2603s3.f25283h.contains(Integer.valueOf(event.getId()))) {
                J1.e("DF BridgeService: Event " + event.getId() + " was already processed with payload " + event.getPayload());
                return;
            }
            if (event instanceof DXAEvent) {
                DXAEvent dXAEvent = (DXAEvent) event;
                if (dXAEvent instanceof DXALeadIdUpdated) {
                    J1.e(B.l.k("DF BridgeService: Receiving DXA LeadId ", ((DXALeadIdUpdated) event).getPayload()));
                } else if (dXAEvent instanceof DXASessionIdUpdated) {
                    J1.e(B.l.k("DF BridgeService: Receiving DXA SessionId ", ((DXASessionIdUpdated) event).getPayload()));
                } else {
                    if (!(dXAEvent instanceof DXAScreenNameUpdated)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DXAScreenNameUpdated dXAScreenNameUpdated = (DXAScreenNameUpdated) event;
                    if (C2603s3.f25284i.contains(dXAScreenNameUpdated.getPayload())) {
                        J1.e(B.l.k("DF BridgeService: Ignoring DXA Screen Name ", dXAScreenNameUpdated.getPayload()));
                        return;
                    }
                    J1.e(B.l.k("DF BridgeService: Receiving DXA Screen Name ", dXAScreenNameUpdated.getPayload()));
                    Function1 function1 = C2603s3.f25285j;
                    if (function1 != null) {
                        function1.invoke(a.DXA_SCREEN_NAME);
                    }
                }
                C2603s3.f25281f.put(event.getClass().getName(), event);
                C2603s3.f25283h.add(Integer.valueOf(dXAEvent.getId()));
                return;
            }
            if (event instanceof MXOEvent) {
                MXOEvent mXOEvent = (MXOEvent) event;
                if (mXOEvent instanceof MXOTidUpdated) {
                    J1.e(B.l.k("DF BridgeService: Receiving MXO TID: ", ((MXOTidUpdated) event).getPayload()));
                } else if (mXOEvent instanceof MXOInteractionNameUpdated) {
                    J1.e(B.l.k("DF BridgeService: Receiving MXO Interaction Name: ", ((MXOInteractionNameUpdated) event).getPayload()));
                    Function1 function2 = C2603s3.f25285j;
                    if (function2 != null) {
                        function2.invoke(a.MXO_INTERACTION_NAME);
                    }
                } else {
                    if (!(mXOEvent instanceof MXOWebviewUrlUpdated)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    J1.e(B.l.k("DF BridgeService: Receiving MXO Webview URL: ", ((MXOWebviewUrlUpdated) event).getPayload()));
                    Function1 function3 = C2603s3.f25285j;
                    if (function3 != null) {
                        function3.invoke(a.MXO_WEBVIEW_URL);
                    }
                }
                C2603s3.f25282g.put(event.getClass().getName(), event);
                C2603s3.f25283h.add(Integer.valueOf(mXOEvent.getId()));
            }
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.Subscriber
        public void onSubscribe(List<? extends Event<?>> queue, List<? extends Event<?>> stack) {
            Intrinsics.checkNotNullParameter(queue, "queue");
            Intrinsics.checkNotNullParameter(stack, "stack");
            J1.e("DF BridgeService: onSubscribe. stack " + stack + ", queue " + queue);
            Iterator<T> it = queue.iterator();
            while (it.hasNext()) {
                onEvent((Event) it.next());
            }
            Iterator it2 = CollectionsKt.X(stack).iterator();
            while (it2.hasNext()) {
                onEvent((Event) it2.next());
            }
        }
    }

    static {
        C2603s3 c2603s3 = new C2603s3();
        f25276a = c2603s3;
        f25281f = new ConcurrentHashMap<>();
        f25282g = new ConcurrentHashMap<>();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        f25283h = keySetViewNewKeySet;
        String[] elements = {"MedalliaFullFormActivity", "MedalliaModalFormActivity"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f25284i = C2978n.I(elements);
        f25278c = c2603s3.l();
    }

    private C2603s3() {
    }

    private final /* synthetic */ <T> T a(Function0<? extends T> function0) {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            return function0.invoke();
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(C2603s3 c2603s3, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        c2603s3.a((Function1<? super a, Unit>) function1);
    }

    private final boolean l() {
        try {
            EventBus eventBus = EventBus.INSTANCE;
            return true;
        } catch (ClassNotFoundException unused) {
            J1.f("DF BridgeService: Bridge dependency is not included");
            return false;
        }
    }

    @Nullable
    public final Unit a(@NotNull String ccid) {
        Intrinsics.checkNotNullParameter(ccid, "ccid");
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            EventBus.INSTANCE.emit(new DFSubmitFeedback(ccid));
            J1.e("DF BridgeService: Emitting CCID: " + ccid);
            return Unit.f31176a;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    @Nullable
    public final Unit a(@NotNull String uuid, @NotNull String ccid, @NotNull String formId, @NotNull String formType, @Nullable JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(ccid, "ccid");
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(formType, "formType");
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            FormSubmission formSubmission = new FormSubmission(uuid, ccid, formId, formType, S0.a(jSONArray));
            EventBus.INSTANCE.emit(new DFFormSubmitted(formSubmission));
            J1.e("DF BridgeService: Emitting FormSubmitted: " + formSubmission);
            return Unit.f31176a;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    public final synchronized void a(@Nullable Function1<? super a, Unit> function1) {
        if (f25280e != null) {
            J1.c("DF BridgeService: Is already subscribed");
            return;
        }
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            f25280e = EventBus.INSTANCE.subscribe(new b());
            f25285j = function1;
            J1.e("DF BridgeService: Subscribed successfully");
            return;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
    }

    public final void a(boolean z10) {
        Boolean bool = f25279d;
        if (bool != null && bool.equals(Boolean.valueOf(z10))) {
            J1.c("DF BridgeService: Communication is already ".concat(z10 ? "enabled" : "disabled"));
        } else {
            f25279d = Boolean.valueOf(z10);
            J1.e(android.support.v4.media.session.c.k("DF BridgeService: Communication ", z10 ? "enabled" : "disabled", " (by the feature flag)"));
        }
    }

    @Nullable
    public final String f() {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            DXAEvent<?> dXAEvent = f25281f.get(DXALeadIdUpdated.class.getName());
            if (dXAEvent != null) {
                return ((DXALeadIdUpdated) dXAEvent).getPayload();
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    @Nullable
    public final String g() {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            DXAEvent<?> dXAEvent = f25281f.get(DXAScreenNameUpdated.class.getName());
            if (dXAEvent != null) {
                return ((DXAScreenNameUpdated) dXAEvent).getPayload();
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    @Nullable
    public final String h() {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            DXAEvent<?> dXAEvent = f25281f.get(DXASessionIdUpdated.class.getName());
            if (dXAEvent != null) {
                return ((DXASessionIdUpdated) dXAEvent).getPayload();
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    @Nullable
    public final String i() {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            MXOEvent<?> mXOEvent = f25282g.get(MXOInteractionNameUpdated.class.getName());
            if (mXOEvent != null) {
                return ((MXOInteractionNameUpdated) mXOEvent).getPayload();
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    @Nullable
    public final String j() {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            MXOEvent<?> mXOEvent = f25282g.get(MXOTidUpdated.class.getName());
            if (mXOEvent != null) {
                return ((MXOTidUpdated) mXOEvent).getPayload();
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    @Nullable
    public final String k() {
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            MXOEvent<?> mXOEvent = f25282g.get(MXOWebviewUrlUpdated.class.getName());
            if (mXOEvent != null) {
                return ((MXOWebviewUrlUpdated) mXOEvent).getPayload();
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
        return null;
    }

    public final boolean m() {
        return f25278c;
    }

    public final boolean n() {
        Boolean bool = f25279d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final synchronized void o() {
        if (f25280e == null) {
            J1.c("DF BridgeService: Is already unsubscribed");
            return;
        }
        if (f25278c && Intrinsics.a(f25279d, Boolean.TRUE)) {
            Object obj = f25280e;
            Intrinsics.d(obj, "null cannot be cast to non-null type com.medallia.mobile.sdk.internal.eventbus.Subscription");
            ((Subscription) obj).unsubscribe();
            Unit unit = Unit.f31176a;
            f25280e = null;
            f25285j = null;
            J1.e("DF BridgeService: Unsubscribed successfully");
            return;
        }
        StringBuilder sb2 = new StringBuilder("DF BridgeService: Bridge dependency is ");
        sb2.append(f25278c ? "included" : "not included");
        sb2.append(". Bridge functionality is ");
        sb2.append(Intrinsics.a(f25279d, Boolean.TRUE) ? "enabled" : "disabled");
        J1.f(sb2.toString());
    }
}
