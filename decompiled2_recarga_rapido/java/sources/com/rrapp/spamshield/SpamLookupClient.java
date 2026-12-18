package com.rrapp.spamshield;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import com.rrapp.spamshield.SpamShieldStorage;
import com.twilio.voice.Constants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* compiled from: SpamLookupClient.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/rrapp/spamshield/SpamLookupClient;", "", "<init>", "()V", "TAG", "", "CONNECT_TIMEOUT_MS", "", "READ_TIMEOUT_MS", "lookup", "Lcom/rrapp/spamshield/SpamShieldStorage$ReputationMeta;", "phoneE164", "creds", "Lcom/rrapp/spamshield/SpamShieldStorage$AuthCreds;", "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class SpamLookupClient {
    private static final int CONNECT_TIMEOUT_MS = 2000;
    public static final SpamLookupClient INSTANCE = new SpamLookupClient();
    private static final int READ_TIMEOUT_MS = 2500;
    private static final String TAG = "SpamShield-lookup";

    private SpamLookupClient() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpamShieldStorage.ReputationMeta lookup(String phoneE164, SpamShieldStorage.AuthCreds creds) {
        HttpURLConnection httpURLConnection;
        Intrinsics.checkNotNullParameter(phoneE164, "phoneE164");
        Intrinsics.checkNotNullParameter(creds, "creds");
        URL url = new URL(StringsKt.trimEnd(creds.getBaseUrl(), IOUtils.DIR_SEPARATOR_UNIX) + "/spam/lookup");
        ?? r6 = 0;
        try {
            try {
                URLConnection openConnection = url.openConnection();
                Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(2000);
                httpURLConnection.setReadTimeout(READ_TIMEOUT_MS);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, Constants.APP_JSON_PAYLOAD_TYPE);
                httpURLConnection.setRequestProperty(HttpHeaders.AUTHORIZATION, "Bearer " + creds.getToken());
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, Constants.APP_JSON_PAYLOAD_TYPE);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("phone", phoneE164);
                    jSONObject.put("country_iso", "US");
                    BufferedReader outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), Charsets.UTF_8);
                    try {
                        outputStreamWriter.write(jSONObject.toString());
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStreamWriter, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != 200) {
                            Log.i(TAG, "lookup " + phoneE164 + " → HTTP " + responseCode);
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused) {
                            }
                            return null;
                        }
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                        outputStreamWriter = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            String readText = TextStreamsKt.readText(outputStreamWriter);
                            CloseableKt.closeFinally(outputStreamWriter, null);
                            JSONObject jSONObject2 = new JSONObject(readText);
                            String optString = jSONObject2.optString("verdict", "unknown");
                            String optString2 = jSONObject2.isNull(Constants.ScionAnalytics.PARAM_LABEL) ? null : jSONObject2.optString(Constants.ScionAnalytics.PARAM_LABEL, "");
                            int optInt = jSONObject2.optInt("risk_score", 0);
                            Log.i(TAG, "lookup " + phoneE164 + " → verdict=" + optString + " score=" + optInt + " label=" + optString2);
                            Intrinsics.checkNotNull(optString);
                            SpamShieldStorage.ReputationMeta reputationMeta = new SpamShieldStorage.ReputationMeta(optString, optString2, optInt);
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused2) {
                            }
                            return reputationMeta;
                        } finally {
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    Log.w(TAG, "lookup " + phoneE164 + " failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r6 = url;
                if (r6 != 0) {
                    try {
                        r6.disconnect();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (r6 != 0) {
            }
            throw th;
        }
    }
}
