package io.sentry.config;

import B.AbstractC0025m0;
import io.sentry.util.p;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f9860a;

    /* renamed from: b, reason: collision with root package name */
    public final Properties f9861b;

    public e(String str, Properties properties) {
        this.f9860a = str;
        io.sentry.util.a.s("properties are required", properties);
        this.f9861b = properties;
    }

    @Override // io.sentry.config.d
    public final Map a() {
        String o6 = AbstractC0025m0.o(new StringBuilder(), this.f9860a, "tags.");
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f9861b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str = (String) entry.getKey();
                if (str.startsWith(o6)) {
                    hashMap.put(str.substring(o6.length()), p.c((String) entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    @Override // io.sentry.config.d
    public final String getProperty(String str) {
        return p.c(this.f9861b.getProperty(this.f9860a + str));
    }

    public e(Properties properties) {
        this("", properties);
    }
}
