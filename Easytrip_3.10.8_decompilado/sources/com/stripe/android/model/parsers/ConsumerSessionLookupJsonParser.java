package com.stripe.android.model.parsers;

import com.stripe.android.model.ConsumerSessionLookup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ConsumerSessionLookupJsonParser.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\f"}, d2 = {"Lcom/stripe/android/model/parsers/ConsumerSessionLookupJsonParser;", "Lcom/stripe/android/model/parsers/ModelJsonParser;", "Lcom/stripe/android/model/ConsumerSessionLookup;", "()V", "parse", "json", "Lorg/json/JSONObject;", "parseConsumerSession", "Lcom/stripe/android/model/ConsumerSessionLookup$ConsumerSession;", "parseVerificationSession", "Lcom/stripe/android/model/ConsumerSessionLookup$VerificationSession;", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ConsumerSessionLookupJsonParser implements ModelJsonParser<ConsumerSessionLookup> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String FIELD_CONSUMER_SESSION = "consumer_session";

    @Deprecated
    private static final String FIELD_CONSUMER_SESSION_EMAIL = "email_address";

    @Deprecated
    private static final String FIELD_CONSUMER_SESSION_PHONE = "redacted_phone_number";

    @Deprecated
    private static final String FIELD_CONSUMER_SESSION_SECRET = "client_secret";

    @Deprecated
    private static final String FIELD_CONSUMER_SESSION_VERIFICATION_SESSIONS = "verification_sessions";

    @Deprecated
    private static final String FIELD_ERROR_MESSAGE = "error_message";

    @Deprecated
    private static final String FIELD_EXISTS = "exists";

    @Deprecated
    private static final String FIELD_VERIFICATION_SESSION_STATE = "state";

    @Deprecated
    private static final String FIELD_VERIFICATION_SESSION_TYPE = "type";

    @Override // com.stripe.android.model.parsers.ModelJsonParser
    public ConsumerSessionLookup parse(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        boolean z = json.getBoolean(FIELD_EXISTS);
        ConsumerSessionLookup.ConsumerSession parseConsumerSession = parseConsumerSession(json.optJSONObject(FIELD_CONSUMER_SESSION));
        String it = json.optString("error_message");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (StringsKt.isBlank(it) || it.equals("null")) {
            it = null;
        }
        return new ConsumerSessionLookup(z, parseConsumerSession, it);
    }

    private final ConsumerSessionLookup.ConsumerSession parseConsumerSession(JSONObject json) {
        if (json == null) {
            return null;
        }
        JSONArray optJSONArray = json.optJSONArray(FIELD_CONSUMER_SESSION_VERIFICATION_SESSIONS);
        IntRange until = RangesKt.until(0, optJSONArray.length());
        ArrayList<JSONObject> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(optJSONArray.getJSONObject(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (JSONObject it2 : arrayList) {
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            ConsumerSessionLookup.VerificationSession parseVerificationSession = parseVerificationSession(it2);
            if (parseVerificationSession != null) {
                arrayList2.add(parseVerificationSession);
            }
        }
        String string = json.getString("client_secret");
        Intrinsics.checkNotNullExpressionValue(string, "json.getString(FIELD_CONSUMER_SESSION_SECRET)");
        String string2 = json.getString(FIELD_CONSUMER_SESSION_EMAIL);
        Intrinsics.checkNotNullExpressionValue(string2, "json.getString(FIELD_CONSUMER_SESSION_EMAIL)");
        String string3 = json.getString(FIELD_CONSUMER_SESSION_PHONE);
        Intrinsics.checkNotNullExpressionValue(string3, "json.getString(FIELD_CONSUMER_SESSION_PHONE)");
        return new ConsumerSessionLookup.ConsumerSession(string, string2, string3, arrayList2);
    }

    private final ConsumerSessionLookup.VerificationSession parseVerificationSession(JSONObject json) {
        String string = json.getString("type");
        Intrinsics.checkNotNullExpressionValue(string, "json.getString(FIELD_VERIFICATION_SESSION_TYPE)");
        ConsumerSessionLookup.VerificationSession.SessionType valueOf = ConsumerSessionLookup.VerificationSession.SessionType.valueOf(string);
        String string2 = json.getString("state");
        Intrinsics.checkNotNullExpressionValue(string2, "json.getString(FIELD_VERIFICATION_SESSION_STATE)");
        return new ConsumerSessionLookup.VerificationSession(valueOf, ConsumerSessionLookup.VerificationSession.SessionState.valueOf(string2));
    }

    /* compiled from: ConsumerSessionLookupJsonParser.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/stripe/android/model/parsers/ConsumerSessionLookupJsonParser$Companion;", "", "()V", "FIELD_CONSUMER_SESSION", "", "FIELD_CONSUMER_SESSION_EMAIL", "FIELD_CONSUMER_SESSION_PHONE", "FIELD_CONSUMER_SESSION_SECRET", "FIELD_CONSUMER_SESSION_VERIFICATION_SESSIONS", "FIELD_ERROR_MESSAGE", "FIELD_EXISTS", "FIELD_VERIFICATION_SESSION_STATE", "FIELD_VERIFICATION_SESSION_TYPE", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
