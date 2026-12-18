package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.util.Utility;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigurationPublisher.kt */
/* loaded from: classes.dex */
public final class ConfigurationPublisher {
    private Map configurationsMap;
    private final Object lock;
    private final int maxSubscribers;
    private final Set subscribers;

    /* JADX WARN: Multi-variable type inference failed */
    public ConfigurationPublisher() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public ConfigurationPublisher(int i, Set subscribers) {
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        this.maxSubscribers = i;
        this.subscribers = subscribers;
        this.configurationsMap = new LinkedHashMap();
        this.lock = new Object();
    }

    public /* synthetic */ ConfigurationPublisher(int i, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10 : i, (i2 & 2) != 0 ? new LinkedHashSet() : set);
    }

    public final void register(ConfigurationSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        synchronized (this.lock) {
            try {
                if (this.subscribers.size() < this.maxSubscribers) {
                    this.subscribers.add(subscriber);
                    subscriber.notify(this.configurationsMap);
                } else {
                    Utility.devLog("dtxStartStop", "There are already " + this.maxSubscribers + " subscribers registered,cannot add another one: Dropping this subscriber.");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void updateConfigChanges(Map map) {
        if (map.isEmpty()) {
            this.configurationsMap.clear();
        } else {
            this.configurationsMap.putAll(map);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ConfigurationPublisher.kt */
    /* loaded from: classes.dex */
    public static final class ConfigChange {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConfigChange[] $VALUES;
        private final String id;
        public static final ConfigChange IS_3RDGEN_ENABLED = new ConfigChange("IS_3RDGEN_ENABLED", 0, "3rd_gen_enabled");
        public static final ConfigChange IS_TOUCHES_ENABLED = new ConfigChange("IS_TOUCHES_ENABLED", 1, "touch_interaction_enabled");
        public static final ConfigChange TRACESTATE_KEY_PREFIX = new ConfigChange("TRACESTATE_KEY_PREFIX", 2, "tracestate_key_prefix");
        public static final ConfigChange INSTANCE_ID = new ConfigChange("INSTANCE_ID", 3, "instance_id");
        public static final ConfigChange SESSION_ID = new ConfigChange("SESSION_ID", 4, "session_id");
        public static final ConfigChange APPLICATION_ID = new ConfigChange("APPLICATION_ID", 5, "application_id");

        private static final /* synthetic */ ConfigChange[] $values() {
            return new ConfigChange[]{IS_3RDGEN_ENABLED, IS_TOUCHES_ENABLED, TRACESTATE_KEY_PREFIX, INSTANCE_ID, SESSION_ID, APPLICATION_ID};
        }

        private ConfigChange(String str, int i, String str2) {
            this.id = str2;
        }

        public final String getId() {
            return this.id;
        }

        static {
            ConfigChange[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public static ConfigChange valueOf(String str) {
            return (ConfigChange) Enum.valueOf(ConfigChange.class, str);
        }

        public static ConfigChange[] values() {
            return (ConfigChange[]) $VALUES.clone();
        }
    }

    public final void notify(Map configChanges) {
        Intrinsics.checkNotNullParameter(configChanges, "configChanges");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(configChanges.size()));
        for (Map.Entry entry : configChanges.entrySet()) {
            linkedHashMap.put(((ConfigChange) entry.getKey()).getId(), entry.getValue());
        }
        synchronized (this.lock) {
            try {
                updateConfigChanges(linkedHashMap);
                Iterator it = this.subscribers.iterator();
                while (it.hasNext()) {
                    ((ConfigurationSubscriber) it.next()).notify(linkedHashMap);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
