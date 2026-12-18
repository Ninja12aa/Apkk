package com.twilio.voice;

import android.os.Handler;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.twilio.voice.Constants;
import com.twilio.voice.EventPayload;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class HttpsRegistrar {
    static final String DEFAULT_REGISTRATION_FAILED_MESSAGE = "Registration failed";
    static final String DEFAULT_UNREGISTRATION_FAILED_MESSAGE = "Unregistration failed";
    static final String JSON_CODE_KEY = "code";
    static final String JSON_MESSAGE_KEY = "message";
    private static final String REGISTRATION_ID_LOCATION = "Location";

    private HttpsRegistrar() {
    }

    public static void register(String str, String str2, String str3, RegistrarListener registrarListener) {
        register(str, str2, str3, false, registrarListener);
    }

    public static void register(final String str, final String str2, final String str3, final boolean z, final RegistrarListener registrarListener) {
        final String generateGUID = SidUtil.generateGUID("RQ", str);
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        final Handler createHandler = Utils.createHandler();
        newCachedThreadPool.execute(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                HttpsRegistrar.lambda$register$3(str, str3, generateGUID, str2, z, createHandler, registrarListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$register$3(String str, String str2, String str3, String str4, boolean z, Handler handler, final RegistrarListener registrarListener) {
        String str5 = DEFAULT_UNREGISTRATION_FAILED_MESSAGE;
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                httpsURLConnection = VoiceURLConnection.create(str, str2, "POST");
                httpsURLConnection.addRequestProperty("X-Twilio-Request-Id", str3);
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                outputStreamWriter.write(str4);
                outputStreamWriter.close();
                int responseCode = httpsURLConnection.getResponseCode();
                String responseMessage = httpsURLConnection.getResponseMessage();
                if (responseCode == 201) {
                    final String headerField = httpsURLConnection.getHeaderField("Location");
                    if (headerField != null) {
                        if (!z) {
                            publishRegistrationSuccessfulEvent(str, str3, EventGroupType.REGISTRATION_EVENT_GROUP);
                        }
                        handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                RegistrarListener.this.onSuccess(headerField);
                            }
                        });
                    } else {
                        final String str6 = z ? DEFAULT_UNREGISTRATION_FAILED_MESSAGE : DEFAULT_REGISTRATION_FAILED_MESSAGE;
                        publishError(z, str, str3, responseCode, responseMessage);
                        handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                RegistrarListener.this.onError(new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str6, "Registration Location is null"));
                            }
                        });
                    }
                } else {
                    JSONObject processJSONError = processJSONError(httpsURLConnection.getErrorStream());
                    final RegistrationException handleHttpErrorCode = handleHttpErrorCode(z, responseCode, processJSONError.getInt("code"), processJSONError.getString("message"), responseMessage);
                    publishError(z, str, str3, handleHttpErrorCode.getErrorCode(), handleHttpErrorCode.getMessage() + " : " + handleHttpErrorCode.getExplanation());
                    handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            RegistrarListener.this.onError(handleHttpErrorCode);
                        }
                    });
                }
            } catch (Exception e) {
                handleException(Boolean.valueOf(z), e, null, handler, registrarListener);
                if (!z) {
                    str5 = DEFAULT_REGISTRATION_FAILED_MESSAGE;
                }
                publishError(z, str, str3, RegistrationException.EXCEPTION_REGISTRATION_ERROR, str5 + " : " + e.getMessage());
            }
        } finally {
            VoiceURLConnection.release(null);
        }
    }

    public static void unregister(final String str, final String str2, final RegistrarListener registrarListener) {
        final String generateGUID = SidUtil.generateGUID("RQ", str);
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        final Handler createHandler = Utils.createHandler();
        newCachedThreadPool.execute(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                HttpsRegistrar.lambda$unregister$6(str, str2, generateGUID, createHandler, registrarListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$unregister$6(String str, String str2, String str3, Handler handler, final RegistrarListener registrarListener) {
        int responseCode;
        String responseMessage;
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                httpsURLConnection = VoiceURLConnection.create(str, str2, VoiceURLConnection.METHOD_TYPE_DELETE);
                httpsURLConnection.addRequestProperty("X-Twilio-Request-Id", str3);
                httpsURLConnection.connect();
                responseCode = httpsURLConnection.getResponseCode();
                responseMessage = httpsURLConnection.getResponseMessage();
            } catch (Exception e) {
                handleException(true, e, httpsURLConnection, handler, registrarListener);
                publishError(true, str, str3, RegistrationException.EXCEPTION_REGISTRATION_ERROR, "Unregistration failed : " + e.getMessage());
            }
            if (responseCode != 200 && responseCode != 204) {
                JSONObject processJSONError = processJSONError(httpsURLConnection.getErrorStream());
                final RegistrationException handleHttpErrorCode = handleHttpErrorCode(true, responseCode, processJSONError.getInt("code"), processJSONError.getString("message"), responseMessage);
                publishRegistrationErrorEvent(str, str3, "unregistration-error", handleHttpErrorCode.getErrorCode(), handleHttpErrorCode.getMessage() + " : " + handleHttpErrorCode.getExplanation());
                handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        RegistrarListener.this.onError(handleHttpErrorCode);
                    }
                });
            }
            publishRegistrationSuccessfulEvent(str, str3, "unregistration");
            handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    RegistrarListener.this.onSuccess(null);
                }
            });
        } finally {
            VoiceURLConnection.release(httpsURLConnection);
        }
    }

    private static void handleException(final Boolean bool, final Exception exc, HttpsURLConnection httpsURLConnection, Handler handler, final RegistrarListener registrarListener) {
        final String str;
        if (bool.booleanValue()) {
            str = DEFAULT_UNREGISTRATION_FAILED_MESSAGE;
        } else {
            str = DEFAULT_REGISTRATION_FAILED_MESSAGE;
        }
        if (httpsURLConnection != null) {
            try {
                JSONObject processJSONError = processJSONError(httpsURLConnection.getErrorStream());
                final int i = processJSONError.getInt("code");
                final String string = processJSONError.getString("message");
                handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RegistrarListener.this.onError(HttpsRegistrar.handleHttpAuthErrorCode(bool.booleanValue(), i, string));
                    }
                });
                return;
            } catch (Exception unused) {
                handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        RegistrarListener.this.onError(new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str, exc.getMessage()));
                    }
                });
                return;
            }
        }
        handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                RegistrarListener.this.onError(new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str, exc.getMessage()));
            }
        });
    }

    static RegistrationException handleHttpErrorCode(boolean z, int i, int i2, String str, String str2) {
        String str3;
        String explanation;
        RegistrationException registrationException;
        String explanation2;
        String explanation3;
        String explanation4;
        String explanation5;
        String explanation6;
        String explanation7;
        String explanation8;
        String explanation9;
        String explanation10;
        String explanation11;
        if (z) {
            str3 = DEFAULT_UNREGISTRATION_FAILED_MESSAGE;
        } else {
            str3 = DEFAULT_REGISTRATION_FAILED_MESSAGE;
        }
        String str4 = String.valueOf(i2) + " : " + str;
        if (i == 400) {
            int errorCode = RegistrationException.BadRequestException.getErrorCode();
            String message = RegistrationException.BadRequestException.getMessage();
            if (str != null) {
                explanation = i2 + " : " + str;
            } else {
                explanation = RegistrationException.BadRequestException.getExplanation();
            }
            registrationException = new RegistrationException(errorCode, message, explanation);
        } else {
            if (i == 401) {
                return handleHttpAuthErrorCode(z, i2, str);
            }
            if (i == 403) {
                int errorCode2 = RegistrationException.ForbiddenException.getErrorCode();
                String message2 = RegistrationException.ForbiddenException.getMessage();
                if (str != null) {
                    explanation2 = i2 + " : " + str;
                } else {
                    explanation2 = RegistrationException.ForbiddenException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode2, message2, explanation2);
            } else if (i == 404) {
                int errorCode3 = RegistrationException.NotFoundException.getErrorCode();
                String message3 = RegistrationException.NotFoundException.getMessage();
                if (str != null) {
                    explanation3 = i2 + " : " + str;
                } else {
                    explanation3 = RegistrationException.NotFoundException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode3, message3, explanation3);
            } else if (i == 408) {
                int errorCode4 = RegistrationException.RequestTimeoutException.getErrorCode();
                String message4 = RegistrationException.RequestTimeoutException.getMessage();
                if (str != null) {
                    explanation4 = i2 + " : " + str;
                } else {
                    explanation4 = RegistrationException.RequestTimeoutException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode4, message4, explanation4);
            } else if (i == 409) {
                int errorCode5 = RegistrationException.ConflictException.getErrorCode();
                String message5 = RegistrationException.ConflictException.getMessage();
                if (str != null) {
                    explanation5 = i2 + " : " + str;
                } else {
                    explanation5 = RegistrationException.ConflictException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode5, message5, explanation5);
            } else if (i == 426) {
                int errorCode6 = RegistrationException.UpgradeRequiredException.getErrorCode();
                String message6 = RegistrationException.UpgradeRequiredException.getMessage();
                if (str != null) {
                    explanation6 = i2 + " : " + str;
                } else {
                    explanation6 = RegistrationException.UpgradeRequiredException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode6, message6, explanation6);
            } else if (i == 429) {
                int errorCode7 = RegistrationException.TooManyRequestException.getErrorCode();
                String message7 = RegistrationException.TooManyRequestException.getMessage();
                if (str != null) {
                    explanation7 = i2 + " : " + str;
                } else {
                    explanation7 = RegistrationException.TooManyRequestException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode7, message7, explanation7);
            } else if (i == 500) {
                int errorCode8 = RegistrationException.InternalServerErrorException.getErrorCode();
                String message8 = RegistrationException.InternalServerErrorException.getMessage();
                if (str != null) {
                    explanation8 = i2 + " : " + str;
                } else {
                    explanation8 = RegistrationException.InternalServerErrorException.getExplanation();
                }
                registrationException = new RegistrationException(errorCode8, message8, explanation8);
            } else {
                switch (i) {
                    case TypedValues.PositionType.TYPE_DRAWPATH /* 502 */:
                        int errorCode9 = RegistrationException.BadGatewayException.getErrorCode();
                        String message9 = RegistrationException.BadGatewayException.getMessage();
                        if (str != null) {
                            explanation9 = i2 + " : " + str;
                        } else {
                            explanation9 = RegistrationException.BadGatewayException.getExplanation();
                        }
                        registrationException = new RegistrationException(errorCode9, message9, explanation9);
                        break;
                    case TypedValues.PositionType.TYPE_PERCENT_WIDTH /* 503 */:
                        int errorCode10 = RegistrationException.ServiceUnavailableException.getErrorCode();
                        String message10 = RegistrationException.ServiceUnavailableException.getMessage();
                        if (str != null) {
                            explanation10 = i2 + " : " + str;
                        } else {
                            explanation10 = RegistrationException.ServiceUnavailableException.getExplanation();
                        }
                        registrationException = new RegistrationException(errorCode10, message10, explanation10);
                        break;
                    case TypedValues.PositionType.TYPE_PERCENT_HEIGHT /* 504 */:
                        int errorCode11 = RegistrationException.GatewayTimeoutException.getErrorCode();
                        String message11 = RegistrationException.GatewayTimeoutException.getMessage();
                        if (str != null) {
                            explanation11 = i2 + " : " + str;
                        } else {
                            explanation11 = RegistrationException.GatewayTimeoutException.getExplanation();
                        }
                        registrationException = new RegistrationException(errorCode11, message11, explanation11);
                        break;
                    default:
                        if (i2 == 0) {
                            str4 = String.valueOf(i) + " : " + str2;
                        }
                        return new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str3, str4);
                }
            }
        }
        return registrationException;
    }

    private static RegistrationException handleHttpAuthErrorCode(boolean z, int i, String str) {
        String str2 = i + " : " + str;
        if (i != 20151 && i != 20157 && i != 20403 && i != 51007) {
            switch (i) {
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN /* 20101 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_HEADER /* 20102 */:
                case VoiceException.EXCEPTION_INVALID_ISSUER_SUBJECT /* 20103 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_EXPIRY /* 20104 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_NOT_VALID_YET /* 20105 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_GRANT /* 20106 */:
                case VoiceException.EXCEPTION_INVALID_SIGNATURE /* 20107 */:
                    break;
                default:
                    if (!z) {
                        return new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, DEFAULT_REGISTRATION_FAILED_MESSAGE, str2);
                    }
                    return new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, DEFAULT_UNREGISTRATION_FAILED_MESSAGE, str2);
            }
        }
        return new RegistrationException(i, str, str2);
    }

    private static JSONObject processJSONError(InputStream inputStream) throws IOException, JSONException {
        StringBuilder sb = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append('\n');
            }
            bufferedReader.close();
        }
        return new JSONObject(sb.toString());
    }

    private static void publishError(boolean z, String str, String str2, int i, String str3) {
        if (!z) {
            publishRegistrationErrorEvent(str, str2, "registration-error", i, str3);
        } else {
            publishRegistrationErrorEvent(str, str2, "unregistration-registration-error", i, str3);
        }
    }

    private static void publishRegistrationErrorEvent(String str, String str2, String str3, int i, String str4) {
        EventPublisher eventPublisher = new EventPublisher(Constants.getClientSdkProductName(), str);
        try {
            eventPublisher.publish(Constants.SeverityLevel.ERROR, EventGroupType.REGISTRATION_EVENT_GROUP, str3, eventPublisher.createEvent(Constants.SeverityLevel.ERROR, EventGroupType.REGISTRATION_EVENT_GROUP, str3, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).requestId(str2).errorCode(Long.valueOf(i)).errorMessage(str4).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).build().getPayload()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void publishRegistrationSuccessfulEvent(String str, String str2, String str3) {
        EventPublisher eventPublisher = new EventPublisher(Constants.getClientSdkProductName(), str);
        try {
            eventPublisher.publish(Constants.SeverityLevel.INFO, EventGroupType.REGISTRATION_EVENT_GROUP, str3, eventPublisher.createEvent(Constants.SeverityLevel.INFO, EventGroupType.REGISTRATION_EVENT_GROUP, str3, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).requestId(str2).payLoadType(Constants.APP_JSON_PAYLOAD_TYPE).build().getPayload()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
