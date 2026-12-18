package com.dynatrace.agent.events.enrichment;

import com.dynatrace.agent.api.OkHttpEventModifier;
import com.dynatrace.android.agent.util.Utility;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

/* compiled from: OkHttpModifierRegistry.kt */
/* loaded from: classes.dex */
public final class OkHttpModifierRegistry {
    public static final OkHttpModifierRegistry INSTANCE = new OkHttpModifierRegistry();
    private static final ConcurrentLinkedQueue modifiers = new ConcurrentLinkedQueue();

    private OkHttpModifierRegistry() {
    }

    public final void registerModifier(OkHttpEventModifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        modifiers.add(modifier);
    }

    public final void unregisterModifier(OkHttpEventModifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        modifiers.remove(modifier);
    }

    public final WebContext modifyEvent(final Request request, final Response response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (modifiers.isEmpty()) {
            return null;
        }
        return processModifiers(new Function1() { // from class: com.dynatrace.agent.events.enrichment.OkHttpModifierRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                JSONObject modifyEvent$lambda$0;
                modifyEvent$lambda$0 = OkHttpModifierRegistry.modifyEvent$lambda$0(Request.this, response, (OkHttpEventModifier) obj);
                return modifyEvent$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject modifyEvent$lambda$0(Request request, Response response, OkHttpEventModifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        return modifier.modifyEvent(request, response);
    }

    public final WebContext modifyEvent(final Request request, final Throwable exception) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (modifiers.isEmpty()) {
            return null;
        }
        return processModifiers(new Function1() { // from class: com.dynatrace.agent.events.enrichment.OkHttpModifierRegistry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                JSONObject modifyEvent$lambda$1;
                modifyEvent$lambda$1 = OkHttpModifierRegistry.modifyEvent$lambda$1(Request.this, exception, (OkHttpEventModifier) obj);
                return modifyEvent$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject modifyEvent$lambda$1(Request request, Throwable th, OkHttpEventModifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        return modifier.modifyEvent(request, th);
    }

    private final WebContext processModifiers(Function1 function1) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        Iterator it = modifiers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (it.hasNext()) {
            OkHttpEventModifier okHttpEventModifier = (OkHttpEventModifier) it.next();
            try {
                Intrinsics.checkNotNull(okHttpEventModifier);
                jSONObject = (JSONObject) function1.invoke(okHttpEventModifier);
            } catch (Exception e) {
                Utility.devLog("dtxEnrichment", "OkHttp callback listener " + okHttpEventModifier.getClass().getName() + " threw an exception " + e.getClass().getName());
                z = true;
            }
            if (jSONObject == null) {
                Utility.devLog("dtxEnrichment", "Explicitly dropping the event in modifier " + okHttpEventModifier.getClass().getName());
                return new WebContext(null, z);
            }
            JsonObjectExtensionsKt.putAllAttributesOf$default(jSONObject2, jSONObject, null, 2, null);
        }
        return new WebContext(jSONObject2, z);
    }
}
