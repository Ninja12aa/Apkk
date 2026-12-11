package com.google.firebase.sessions;

import F4.h;
import G4.v;
import X2.AbstractC0317s;
import android.content.Context;
import android.os.Process;
import com.google.firebase.sessions.ProcessDataManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ProcessDataManagerImpl implements ProcessDataManager {
    private final Context appContext;
    private boolean hasGeneratedSession;
    private final int myPid;
    private final F4.d myProcessDetails$delegate;
    private final F4.d myProcessName$delegate;
    private final F4.d myUuid$delegate;

    public ProcessDataManagerImpl(Context appContext, UuidGenerator uuidGenerator) {
        l.f(appContext, "appContext");
        l.f(uuidGenerator, "uuidGenerator");
        this.appContext = appContext;
        final int i5 = 0;
        this.myProcessName$delegate = AbstractC0317s.b(new R4.a(this) { // from class: com.google.firebase.sessions.e

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ ProcessDataManagerImpl f8237T;

            {
                this.f8237T = this;
            }

            @Override // R4.a
            public final Object invoke() {
                String myProcessName_delegate$lambda$0;
                ProcessDetails myProcessDetails_delegate$lambda$2;
                switch (i5) {
                    case 0:
                        myProcessName_delegate$lambda$0 = ProcessDataManagerImpl.myProcessName_delegate$lambda$0(this.f8237T);
                        return myProcessName_delegate$lambda$0;
                    default:
                        myProcessDetails_delegate$lambda$2 = ProcessDataManagerImpl.myProcessDetails_delegate$lambda$2(this.f8237T);
                        return myProcessDetails_delegate$lambda$2;
                }
            }
        });
        this.myPid = Process.myPid();
        this.myUuid$delegate = AbstractC0317s.b(new c(2, uuidGenerator));
        final int i6 = 1;
        this.myProcessDetails$delegate = AbstractC0317s.b(new R4.a(this) { // from class: com.google.firebase.sessions.e

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ ProcessDataManagerImpl f8237T;

            {
                this.f8237T = this;
            }

            @Override // R4.a
            public final Object invoke() {
                String myProcessName_delegate$lambda$0;
                ProcessDetails myProcessDetails_delegate$lambda$2;
                switch (i6) {
                    case 0:
                        myProcessName_delegate$lambda$0 = ProcessDataManagerImpl.myProcessName_delegate$lambda$0(this.f8237T);
                        return myProcessName_delegate$lambda$0;
                    default:
                        myProcessDetails_delegate$lambda$2 = ProcessDataManagerImpl.myProcessDetails_delegate$lambda$2(this.f8237T);
                        return myProcessDetails_delegate$lambda$2;
                }
            }
        });
    }

    private final List<ProcessDetails> getAppProcessDetails() {
        return ProcessDetailsProvider.INSTANCE.getAppProcessDetails(this.appContext);
    }

    private final ProcessDetails getMyProcessDetails() {
        return (ProcessDetails) this.myProcessDetails$delegate.getValue();
    }

    private final boolean isProcessStale(ProcessDetails processDetails, ProcessData processData) {
        return l.a(getMyProcessName(), processDetails.getProcessName()) ? (processDetails.getPid() == processData.getPid() && l.a(getMyUuid(), processData.getUuid())) ? false : true : processDetails.getPid() != processData.getPid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProcessDetails myProcessDetails_delegate$lambda$2(ProcessDataManagerImpl processDataManagerImpl) {
        return ProcessDetailsProvider.INSTANCE.getMyProcessDetails(processDataManagerImpl.appContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String myProcessName_delegate$lambda$0(ProcessDataManagerImpl processDataManagerImpl) {
        return processDataManagerImpl.getMyProcessDetails().getProcessName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String myUuid_delegate$lambda$1(UuidGenerator uuidGenerator) {
        String uuid = uuidGenerator.next().toString();
        l.e(uuid, "toString(...)");
        return uuid;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public Map<String, ProcessData> generateProcessDataMap() {
        return ProcessDataManager.DefaultImpls.generateProcessDataMap(this);
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public int getMyPid() {
        return this.myPid;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public String getMyProcessName() {
        return (String) this.myProcessName$delegate.getValue();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public String getMyUuid() {
        return (String) this.myUuid$delegate.getValue();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public boolean isColdStart(Map<String, ProcessData> processDataMap) {
        l.f(processDataMap, "processDataMap");
        if (this.hasGeneratedSession) {
            return false;
        }
        List<ProcessDetails> appProcessDetails = getAppProcessDetails();
        ArrayList<h> arrayList = new ArrayList();
        for (ProcessDetails processDetails : appProcessDetails) {
            ProcessData processData = processDataMap.get(processDetails.getProcessName());
            h hVar = processData != null ? new h(processDetails, processData) : null;
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        for (h hVar2 : arrayList) {
            if (!isProcessStale((ProcessDetails) hVar2.f1646S, (ProcessData) hVar2.f1647T)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public boolean isMyProcessStale(Map<String, ProcessData> processDataMap) {
        l.f(processDataMap, "processDataMap");
        ProcessData processData = processDataMap.get(getMyProcessName());
        return (processData != null && processData.getPid() == getMyPid() && l.a(processData.getUuid(), getMyUuid())) ? false : true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public void onSessionGenerated() {
        this.hasGeneratedSession = true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public Map<String, ProcessData> updateProcessDataMap(Map<String, ProcessData> map) {
        if (map == null) {
            return v.d(new h(getMyProcessName(), new ProcessData(Process.myPid(), getMyUuid())));
        }
        LinkedHashMap i5 = v.i(map);
        i5.put(getMyProcessName(), new ProcessData(Process.myPid(), getMyUuid()));
        return v.h(i5);
    }
}
