package io.sentry;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Attachment {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f8466a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.protocol.y f8467b;

    /* renamed from: c, reason: collision with root package name */
    public final Callable f8468c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8469d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8470e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8471f;

    public Attachment(String str, String str2, byte[] bArr) {
        this(bArr, str, str2, "event.attachment");
    }

    public Attachment(byte[] bArr, String str, String str2, String str3) {
        this.f8466a = bArr;
        this.f8467b = null;
        this.f8468c = null;
        this.f8469d = str;
        this.f8470e = str2;
        this.f8471f = str3;
    }

    public Attachment(io.sentry.protocol.y yVar) {
        this.f8466a = null;
        this.f8467b = yVar;
        this.f8468c = null;
        this.f8469d = "view-hierarchy.json";
        this.f8470e = "application/json";
        this.f8471f = "event.view_hierarchy";
    }

    public Attachment(Callable callable, String str, String str2) {
        this.f8466a = null;
        this.f8467b = null;
        this.f8468c = callable;
        this.f8469d = str;
        this.f8470e = str2;
        this.f8471f = "event.attachment";
    }
}
