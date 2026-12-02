package io.sentry;

import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1190y0 {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f10482a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryId f10483b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f10484c;

    /* renamed from: d, reason: collision with root package name */
    public final File f10485d;

    /* renamed from: e, reason: collision with root package name */
    public final double f10486e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10487f = "android";

    /* renamed from: g, reason: collision with root package name */
    public String f10488g;

    public C1190y0(SentryId sentryId, SentryId sentryId2, Map map, File file, P0 p02) {
        this.f10482a = sentryId;
        this.f10483b = sentryId2;
        this.f10484c = new ConcurrentHashMap(map);
        this.f10485d = file;
        this.f10486e = p02.e() / 1.0E9d;
    }
}
