package io.sentry.android.core.internal.tombstone;

import O2.V6;
import io.sentry.protocol.DebugImage;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f9215a;

    /* renamed from: b, reason: collision with root package name */
    public String f9216b;

    /* renamed from: c, reason: collision with root package name */
    public long f9217c;

    /* renamed from: d, reason: collision with root package name */
    public long f9218d;

    /* renamed from: e, reason: collision with root package name */
    public long f9219e;

    /* renamed from: f, reason: collision with root package name */
    public long f9220f;

    /* renamed from: g, reason: collision with root package name */
    public long f9221g;

    public final DebugImage a() {
        long j = this.f9217c;
        String str = this.f9216b;
        if (str.isEmpty()) {
            return null;
        }
        DebugImage debugImage = new DebugImage();
        debugImage.setCodeId(str);
        debugImage.setCodeFile(this.f9215a);
        String a6 = V6.a(str);
        if (a6 != null) {
            str = a6;
        }
        debugImage.setDebugId(str);
        debugImage.setImageAddr(String.format("0x%x", Long.valueOf(j)));
        debugImage.setImageSize(this.f9218d - j);
        debugImage.setType("elf");
        return debugImage;
    }
}
