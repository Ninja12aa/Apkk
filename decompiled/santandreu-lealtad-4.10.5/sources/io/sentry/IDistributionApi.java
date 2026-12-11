package io.sentry;

import java.util.concurrent.Future;

/* loaded from: classes4.dex */
public interface IDistributionApi {
    Future<UpdateStatus> checkForUpdate();

    UpdateStatus checkForUpdateBlocking();

    void downloadUpdate(UpdateInfo updateInfo);

    boolean isEnabled();
}
