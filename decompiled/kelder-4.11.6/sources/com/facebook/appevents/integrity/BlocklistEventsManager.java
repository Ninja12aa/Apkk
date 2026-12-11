package com.facebook.appevents.integrity;

import N1.C0178t;
import N1.K;
import N1.w;
import S1.a;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class BlocklistEventsManager {
    public static final BlocklistEventsManager INSTANCE = new BlocklistEventsManager();
    private static Set<String> blocklist = new HashSet();
    private static boolean enabled;

    private BlocklistEventsManager() {
    }

    public static final void disable() {
        if (a.b(BlocklistEventsManager.class)) {
            return;
        }
        try {
            enabled = false;
            blocklist = new HashSet();
        } catch (Throwable th) {
            a.a(BlocklistEventsManager.class, th);
        }
    }

    public static final void enable() {
        if (a.b(BlocklistEventsManager.class)) {
            return;
        }
        try {
            INSTANCE.loadBlocklistEvents();
            Set<String> set = blocklist;
            if (set != null && !set.isEmpty()) {
                enabled = true;
            }
        } catch (Throwable th) {
            a.a(BlocklistEventsManager.class, th);
        }
    }

    public static final boolean isInBlocklist(String eventName) {
        if (a.b(BlocklistEventsManager.class)) {
            return false;
        }
        try {
            l.f(eventName, "eventName");
            if (enabled) {
                return blocklist.contains(eventName);
            }
            return false;
        } catch (Throwable th) {
            a.a(BlocklistEventsManager.class, th);
            return false;
        }
    }

    private final void loadBlocklistEvents() {
        HashSet e6;
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = w.k(H1.w.b(), false);
            if (k6 == null || (e6 = K.e(k6.f2724o)) == null) {
                return;
            }
            blocklist = e6;
        } catch (Throwable th) {
            a.a(this, th);
        }
    }
}
