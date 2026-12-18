package com.dynatrace.android.agent.conf;

import java.util.Map;

/* compiled from: ConfigurationSubscriber.kt */
/* loaded from: classes.dex */
public interface ConfigurationSubscriber {
    void notify(Map<String, ? extends Object> map);
}
