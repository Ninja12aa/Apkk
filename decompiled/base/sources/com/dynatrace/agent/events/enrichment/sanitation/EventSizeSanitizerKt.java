package com.dynatrace.agent.events.enrichment.sanitation;

import com.dynatrace.agent.communication.protocol.EventRequestEnvelope;
import com.dynatrace.agent.events.enrichment.JsonObjectExtensionsKt;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.util.Utility;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: EventSizeSanitizer.kt */
/* loaded from: classes.dex */
public final class EventSizeSanitizerKt {
    public static final void performSizeSanitation(JSONObject finalEventJson, ServerConfigurationV4 config, Function2<? super Integer, ? super String, Unit> onSanitizedEvent) {
        Intrinsics.checkNotNullParameter(finalEventJson, "finalEventJson");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onSanitizedEvent, "onSanitizedEvent");
        if (JsonObjectExtensionsKt.hasCharacteristic(finalEventJson, "characteristics.has_crash") || JsonObjectExtensionsKt.hasCharacteristic(finalEventJson, "characteristics.has_anr") || JsonObjectExtensionsKt.hasCharacteristic(finalEventJson, "characteristics.has_exception")) {
            handleCrashOrErrorEvent(finalEventJson, config, onSanitizedEvent);
            return;
        }
        String jSONObject = finalEventJson.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        long maxEventSizeKib = config.getMaxEventSizeKib() * 1024;
        if (length <= maxEventSizeKib) {
            onSanitizedEvent.invoke(Integer.valueOf(length), jSONObject);
            return;
        }
        Utility.devLog("dtxDispatchingEvents", "event is dropped because it is too big: " + length + " bytes (max: " + maxEventSizeKib + " bytes)");
    }

    private static final void handleCrashOrErrorEvent(JSONObject jSONObject, ServerConfigurationV4 serverConfigurationV4, Function2 function2) {
        CharSequence charSequence;
        int maxBeaconSizeKib = (serverConfigurationV4.getMaxBeaconSizeKib() * 1024) - EventRequestEnvelope.INSTANCE.calculateEnvelopeSize(1);
        if (jSONObject.has("exception.message")) {
            String string = jSONObject.getString("exception.message");
            if (string.length() > 5000) {
                Intrinsics.checkNotNull(string);
                jSONObject.put("exception.message", StringsKt.take(string, 5000));
                Utility.devLog("dtxDispatchingEvents", "trimmed exception message to 5000 characters");
            }
        }
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = jSONObject2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        if (!jSONObject.has("exception.stack_trace")) {
            Utility.devLog("dtxDispatchingEvents", "encountered crash/anr/exception event without stacktrace, dropping event");
            return;
        }
        if (length <= maxBeaconSizeKib) {
            function2.invoke(Integer.valueOf(length), jSONObject2);
            return;
        }
        int i = length - maxBeaconSizeKib;
        String string2 = jSONObject.getString("exception.stack_trace");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        byte[] bytes2 = string2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        int length2 = bytes2.length;
        String str = new String(ArraysKt.copyOfRange(bytes2, 0, length2 - i), charset);
        int length3 = str.length() - 1;
        if (length3 >= 0) {
            while (true) {
                int i2 = length3 - 1;
                if (str.charAt(length3) != 65533) {
                    charSequence = str.subSequence(0, length3 + 1);
                    break;
                } else if (i2 < 0) {
                    break;
                } else {
                    length3 = i2;
                }
            }
            String obj = charSequence.toString();
            jSONObject.put("exception.stack_trace", obj);
            StringBuilder sb = new StringBuilder();
            sb.append("trimmed stacktrace to a length of ");
            Charset charset2 = Charsets.UTF_8;
            byte[] bytes3 = obj.getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            sb.append(bytes3.length);
            sb.append(" bytes (original: ");
            sb.append(length2);
            sb.append(" bytes)");
            Utility.devLog("dtxDispatchingEvents", sb.toString());
            String jSONObject3 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
            byte[] bytes4 = jSONObject3.getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            function2.invoke(Integer.valueOf(bytes4.length), jSONObject3);
        }
        charSequence = "";
        String obj2 = charSequence.toString();
        jSONObject.put("exception.stack_trace", obj2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("trimmed stacktrace to a length of ");
        Charset charset22 = Charsets.UTF_8;
        byte[] bytes32 = obj2.getBytes(charset22);
        Intrinsics.checkNotNullExpressionValue(bytes32, "getBytes(...)");
        sb2.append(bytes32.length);
        sb2.append(" bytes (original: ");
        sb2.append(length2);
        sb2.append(" bytes)");
        Utility.devLog("dtxDispatchingEvents", sb2.toString());
        String jSONObject32 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject32, "toString(...)");
        byte[] bytes42 = jSONObject32.getBytes(charset22);
        Intrinsics.checkNotNullExpressionValue(bytes42, "getBytes(...)");
        function2.invoke(Integer.valueOf(bytes42.length), jSONObject32);
    }
}
