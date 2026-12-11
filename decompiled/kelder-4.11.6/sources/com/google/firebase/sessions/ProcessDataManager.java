package com.google.firebase.sessions;

import G4.t;
import java.util.Map;

/* loaded from: classes.dex */
public interface ProcessDataManager {

    public static final class DefaultImpls {
        public static Map<String, ProcessData> generateProcessDataMap(ProcessDataManager processDataManager) {
            return processDataManager.updateProcessDataMap(t.f1730S);
        }
    }

    Map<String, ProcessData> generateProcessDataMap();

    int getMyPid();

    String getMyProcessName();

    String getMyUuid();

    boolean isColdStart(Map<String, ProcessData> map);

    boolean isMyProcessStale(Map<String, ProcessData> map);

    void onSessionGenerated();

    Map<String, ProcessData> updateProcessDataMap(Map<String, ProcessData> map);
}
