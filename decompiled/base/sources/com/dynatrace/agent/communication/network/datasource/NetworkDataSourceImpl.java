package com.dynatrace.agent.communication.network.datasource;

import com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker;
import com.dynatrace.agent.communication.LocalServerData;
import com.dynatrace.agent.communication.api.ServerDataUpdate;
import com.dynatrace.agent.communication.network.request.ConfigRequestFactory;
import com.dynatrace.agent.communication.network.request.DataRequestFactory;
import com.dynatrace.agent.communication.network.response.ConfigurationsParser;
import com.dynatrace.agent.communication.network.response.ResponseResult;
import com.dynatrace.agent.communication.network.response.ResponseResultKt;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.android.agent.util.Utility;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: NetworkDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class NetworkDataSourceImpl implements NetworkDataSource {
    private final Call.Factory client;
    private final ConfigRequestFactory configRequestFactory;
    private final ConfigurationsParser configurationsParser;
    private final NetworkConnectivityChecker connectivityChecker;
    private final DataRequestFactory dataRequestFactory;

    public NetworkDataSourceImpl(Call.Factory client, ConfigRequestFactory configRequestFactory, DataRequestFactory dataRequestFactory, ConfigurationsParser configurationsParser, NetworkConnectivityChecker connectivityChecker) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(configRequestFactory, "configRequestFactory");
        Intrinsics.checkNotNullParameter(dataRequestFactory, "dataRequestFactory");
        Intrinsics.checkNotNullParameter(configurationsParser, "configurationsParser");
        Intrinsics.checkNotNullParameter(connectivityChecker, "connectivityChecker");
        this.client = client;
        this.configRequestFactory = configRequestFactory;
        this.dataRequestFactory = dataRequestFactory;
        this.configurationsParser = configurationsParser;
        this.connectivityChecker = connectivityChecker;
    }

    @Override // com.dynatrace.agent.communication.network.datasource.NetworkDataSource
    public Object executeDataRequest(DataRequest dataRequest, Continuation continuation) {
        try {
            if (!this.connectivityChecker.currentNetworkState().isConnected()) {
                Utility.devLog("dtxCommunication", "data request failed: no connectivity");
                return new ResponseResult.RetryExecution("No internet connection");
            }
            Call.Factory factory = this.client;
            Request createRequest = this.dataRequestFactory.createRequest(dataRequest);
            Utility.devLog("dtxCommunication", "data request: " + createRequest);
            Utility.devLog("dtxCommunication", "data request body: " + dataRequest.getBody());
            return handleResponse(factory.newCall(createRequest).execute(), dataRequest.getServerData(), dataRequest.getEndPointInfo());
        } catch (Exception e) {
            Utility.devLog("dtxCommunication", "data request failed with exception:", e);
            return new ResponseResult.RetryExecution("unknown_error");
        }
    }

    @Override // com.dynatrace.agent.communication.network.datasource.NetworkDataSource
    public Object executeConfigRequest(ConfigRequest configRequest, Continuation continuation) {
        try {
            if (!this.connectivityChecker.currentNetworkState().isConnected()) {
                Utility.devLog("dtxCommunication", "config request failed: no connectivity");
                return new ResponseResult.RetryExecution("No internet connection");
            }
            Call.Factory factory = this.client;
            Request createRequest = this.configRequestFactory.createRequest(configRequest);
            Utility.devLog("dtxCommunication", "config request: " + createRequest);
            return handleResponse(factory.newCall(createRequest).execute(), configRequest.getServerData(), configRequest.getEndPointInfo());
        } catch (Exception e) {
            Utility.devLog("dtxCommunication", "config request failed with exception:", e);
            return new ResponseResult.RetryExecution("unknown_error");
        }
    }

    private final ResponseResult handleResponse(Response response, LocalServerData localServerData, EndPointInfo endPointInfo) {
        long j;
        if (ResponseResultKt.isTooManyRequest(response)) {
            String str = response.headers().get("Retry-After");
            Long longOrNull = str != null ? StringsKt.toLongOrNull(str) : null;
            if (longOrNull == null) {
                j = NetworkDataSourceImplKt.TOO_MANY_REQUESTS_DEFAULT_DELAY;
            } else {
                Duration.Companion companion = Duration.Companion;
                j = DurationKt.toDuration(longOrNull.longValue(), DurationUnit.SECONDS);
            }
            Utility.devLog("dtxCommunication", "erroneous response: too many requests; retry-after: " + longOrNull);
            return new ResponseResult.TooManyRequests(j, null);
        }
        if (ResponseResultKt.isUnexpectedError(response)) {
            ResponseBody body = response.body();
            Utility.devLog("dtxCommunication", "erroneous response: unexpected response code: " + response.code() + "; body: " + (body != null ? body.string() : null));
            return ResponseResult.UnexpectedError.INSTANCE;
        }
        ResponseBody body2 = response.body();
        String string = body2 != null ? body2.string() : null;
        if (string == null) {
            Utility.devLog("dtxCommunication", "erroneous response: no body; response code: " + response.code());
            return ResponseResult.UnexpectedError.INSTANCE;
        }
        ServerDataUpdate parse$com_dynatrace_agent_release = this.configurationsParser.parse$com_dynatrace_agent_release(string, localServerData, endPointInfo);
        if (parse$com_dynatrace_agent_release == null) {
            Utility.devLog("dtxCommunication", "erroneous config received: parsing error; response code: " + response.code() + "; body: " + string);
            return ResponseResult.UnexpectedError.INSTANCE;
        }
        if (ResponseResultKt.isSuccess(response)) {
            Utility.devLog("dtxCommunication", "successful response: " + string);
            return new ResponseResult.Success(parse$com_dynatrace_agent_release);
        }
        Utility.devLog("dtxCommunication", "retrying due to erroneous response code: " + response.code() + "; body: " + string);
        return new ResponseResult.Retry(String.valueOf(response.code()), parse$com_dynatrace_agent_release);
    }
}
