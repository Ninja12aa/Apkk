package com.onesignal.influence.data;

import com.onesignal.OSLogger;
import com.onesignal.OSSharedPreferences;
import com.onesignal.OSTime;
import com.onesignal.OneSignal;
import com.onesignal.OneSignalRemoteParams;
import com.onesignal.influence.OSInfluenceConstants;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSTrackerFactory {
    private final OSInfluenceDataRepository dataRepository;
    private final ConcurrentHashMap<String, OSChannelTracker> trackers;

    @Metadata
    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OSInfluenceChannel.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[OSInfluenceChannel.NOTIFICATION.ordinal()] = 1;
            iArr[OSInfluenceChannel.IAM.ordinal()] = 2;
        }
    }

    public OSTrackerFactory(@NotNull OSSharedPreferences oSSharedPreferences, @NotNull OSLogger oSLogger, @NotNull OSTime oSTime) {
        h.f(oSSharedPreferences, "preferences");
        h.f(oSLogger, "logger");
        h.f(oSTime, "timeProvider");
        ConcurrentHashMap<String, OSChannelTracker> concurrentHashMap = new ConcurrentHashMap<>();
        this.trackers = concurrentHashMap;
        OSInfluenceDataRepository oSInfluenceDataRepository = new OSInfluenceDataRepository(oSSharedPreferences);
        this.dataRepository = oSInfluenceDataRepository;
        OSInfluenceConstants oSInfluenceConstants = OSInfluenceConstants.INSTANCE;
        concurrentHashMap.put(oSInfluenceConstants.getIAM_TAG(), new OSInAppMessageTracker(oSInfluenceDataRepository, oSLogger, oSTime));
        concurrentHashMap.put(oSInfluenceConstants.getNOTIFICATION_TAG(), new OSNotificationTracker(oSInfluenceDataRepository, oSLogger, oSTime));
    }

    public final void addSessionData(@NotNull JSONObject jSONObject, @NotNull List<OSInfluence> list) {
        h.f(jSONObject, "jsonObject");
        h.f(list, "influences");
        for (OSInfluence oSInfluence : list) {
            if (WhenMappings.$EnumSwitchMapping$0[oSInfluence.getInfluenceChannel().ordinal()] == 1) {
                getNotificationChannelTracker().addSessionData(jSONObject, oSInfluence);
            }
        }
    }

    @Nullable
    public final OSChannelTracker getChannelByEntryAction(@NotNull OneSignal.AppEntryAction appEntryAction) {
        h.f(appEntryAction, "entryAction");
        if (appEntryAction.isNotificationClick()) {
            return getNotificationChannelTracker();
        }
        return null;
    }

    @NotNull
    public final List<OSChannelTracker> getChannels() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getNotificationChannelTracker());
        arrayList.add(getIAMChannelTracker());
        return arrayList;
    }

    @NotNull
    public final List<OSChannelTracker> getChannelsToResetByEntryAction(@NotNull OneSignal.AppEntryAction appEntryAction) {
        OSChannelTracker oSChannelTracker;
        h.f(appEntryAction, "entryAction");
        ArrayList arrayList = new ArrayList();
        if (appEntryAction.isAppClose()) {
            return arrayList;
        }
        if (appEntryAction.isAppOpen()) {
            oSChannelTracker = getNotificationChannelTracker();
        } else {
            oSChannelTracker = null;
        }
        if (oSChannelTracker != null) {
            arrayList.add(oSChannelTracker);
        }
        arrayList.add(getIAMChannelTracker());
        return arrayList;
    }

    @NotNull
    public final OSChannelTracker getIAMChannelTracker() {
        OSChannelTracker oSChannelTracker = this.trackers.get(OSInfluenceConstants.INSTANCE.getIAM_TAG());
        h.c(oSChannelTracker);
        return oSChannelTracker;
    }

    @NotNull
    public final List<OSInfluence> getInfluences() {
        Collection<OSChannelTracker> values = this.trackers.values();
        h.e(values, "trackers.values");
        Collection<OSChannelTracker> collection = values;
        ArrayList arrayList = new ArrayList(m.t(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((OSChannelTracker) it.next()).getCurrentSessionInfluence());
        }
        return arrayList;
    }

    @NotNull
    public final OSChannelTracker getNotificationChannelTracker() {
        OSChannelTracker oSChannelTracker = this.trackers.get(OSInfluenceConstants.INSTANCE.getNOTIFICATION_TAG());
        h.c(oSChannelTracker);
        return oSChannelTracker;
    }

    @NotNull
    public final List<OSInfluence> getSessionInfluences() {
        Collection<OSChannelTracker> values = this.trackers.values();
        h.e(values, "trackers.values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (!h.a(((OSChannelTracker) obj).getIdTag(), OSInfluenceConstants.INSTANCE.getIAM_TAG())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(m.t(arrayList, 10));
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList.get(i6);
            i6++;
            arrayList2.add(((OSChannelTracker) obj2).getCurrentSessionInfluence());
        }
        return arrayList2;
    }

    public final void initFromCache() {
        Collection<OSChannelTracker> values = this.trackers.values();
        h.e(values, "trackers.values");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            ((OSChannelTracker) it.next()).initInfluencedTypeFromCache();
        }
    }

    public final void saveInfluenceParams(@NotNull OneSignalRemoteParams.InfluenceParams influenceParams) {
        h.f(influenceParams, "influenceParams");
        this.dataRepository.saveInfluenceParams(influenceParams);
    }
}
