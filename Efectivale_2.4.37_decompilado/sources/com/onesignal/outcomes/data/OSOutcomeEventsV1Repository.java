package com.onesignal.outcomes.data;

import com.onesignal.OSLogger;
import com.onesignal.OSOutcomeEvent;
import com.onesignal.OneSignalApiResponseHandler;
import com.onesignal.influence.domain.OSInfluenceType;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.onesignal.outcomes.domain.OSOutcomeEventParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSOutcomeEventsV1Repository extends OSOutcomeEventsRepository {

    @Metadata
    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OSInfluenceType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[OSInfluenceType.DIRECT.ordinal()] = 1;
            iArr[OSInfluenceType.INDIRECT.ordinal()] = 2;
            iArr[OSInfluenceType.UNATTRIBUTED.ordinal()] = 3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSOutcomeEventsV1Repository(@NotNull OSLogger oSLogger, @NotNull OSOutcomeEventsCache oSOutcomeEventsCache, @NotNull OutcomeEventsService outcomeEventsService) {
        super(oSLogger, oSOutcomeEventsCache, outcomeEventsService);
        h.f(oSLogger, "logger");
        h.f(oSOutcomeEventsCache, "outcomeEventsCache");
        h.f(outcomeEventsService, "outcomeEventsService");
    }

    private final void requestMeasureDirectOutcomeEvent(String str, int i6, OSOutcomeEvent oSOutcomeEvent, OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        try {
            JSONObject put = oSOutcomeEvent.toJSONObjectForMeasure().put(OSOutcomeConstants.APP_ID, str).put(OSOutcomeConstants.DEVICE_TYPE, i6).put("direct", true);
            OutcomeEventsService outcomeEventsService = getOutcomeEventsService();
            h.e(put, "jsonObject");
            outcomeEventsService.sendOutcomeEvent(put, oneSignalApiResponseHandler);
        } catch (JSONException e6) {
            getLogger().error("Generating direct outcome:JSON Failed.", e6);
        }
    }

    private final void requestMeasureIndirectOutcomeEvent(String str, int i6, OSOutcomeEvent oSOutcomeEvent, OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        try {
            JSONObject put = oSOutcomeEvent.toJSONObjectForMeasure().put(OSOutcomeConstants.APP_ID, str).put(OSOutcomeConstants.DEVICE_TYPE, i6).put("direct", false);
            OutcomeEventsService outcomeEventsService = getOutcomeEventsService();
            h.e(put, "jsonObject");
            outcomeEventsService.sendOutcomeEvent(put, oneSignalApiResponseHandler);
        } catch (JSONException e6) {
            getLogger().error("Generating indirect outcome:JSON Failed.", e6);
        }
    }

    private final void requestMeasureUnattributedOutcomeEvent(String str, int i6, OSOutcomeEvent oSOutcomeEvent, OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        try {
            JSONObject put = oSOutcomeEvent.toJSONObjectForMeasure().put(OSOutcomeConstants.APP_ID, str).put(OSOutcomeConstants.DEVICE_TYPE, i6);
            OutcomeEventsService outcomeEventsService = getOutcomeEventsService();
            h.e(put, "jsonObject");
            outcomeEventsService.sendOutcomeEvent(put, oneSignalApiResponseHandler);
        } catch (JSONException e6) {
            getLogger().error("Generating unattributed outcome:JSON Failed.", e6);
        }
    }

    @Override // com.onesignal.outcomes.data.OSOutcomeEventsRepository, com.onesignal.outcomes.domain.OSOutcomeEventsRepository
    public void requestMeasureOutcomeEvent(@NotNull String str, int i6, @NotNull OSOutcomeEventParams oSOutcomeEventParams, @NotNull OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        h.f(str, "appId");
        h.f(oSOutcomeEventParams, "eventParams");
        h.f(oneSignalApiResponseHandler, "responseHandler");
        OSOutcomeEvent fromOutcomeEventParamsV2toOutcomeEventV1 = OSOutcomeEvent.fromOutcomeEventParamsV2toOutcomeEventV1(oSOutcomeEventParams);
        h.e(fromOutcomeEventParamsV2toOutcomeEventV1, "event");
        OSInfluenceType session = fromOutcomeEventParamsV2toOutcomeEventV1.getSession();
        if (session != null) {
            int i7 = WhenMappings.$EnumSwitchMapping$0[session.ordinal()];
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        return;
                    }
                    requestMeasureUnattributedOutcomeEvent(str, i6, fromOutcomeEventParamsV2toOutcomeEventV1, oneSignalApiResponseHandler);
                    return;
                }
                requestMeasureIndirectOutcomeEvent(str, i6, fromOutcomeEventParamsV2toOutcomeEventV1, oneSignalApiResponseHandler);
                return;
            }
            requestMeasureDirectOutcomeEvent(str, i6, fromOutcomeEventParamsV2toOutcomeEventV1, oneSignalApiResponseHandler);
        }
    }
}
