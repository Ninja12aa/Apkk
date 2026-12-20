package com.onesignal.notifications.internal.ingress;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/b;", "", "", "id", "Lcom/onesignal/notifications/internal/ingress/IngressKind;", "kind", "action", "payload", "", "createdAtMs", "", "attemptCount", "<init>", "(Ljava/lang/String;Lcom/onesignal/notifications/internal/ingress/IngressKind;Ljava/lang/String;Ljava/lang/String;JI)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final IngressKind f25928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f25929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f25930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25932f;

    public b(@NotNull String id2, @Nullable IngressKind ingressKind, @Nullable String str, @NotNull String payload, long j10, int i10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f25927a = id2;
        this.f25928b = ingressKind;
        this.f25929c = str;
        this.f25930d = payload;
        this.f25931e = j10;
        this.f25932f = i10;
    }

    public /* synthetic */ b(String str, IngressKind ingressKind, String str2, String str3, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, ingressKind, str2, str3, j10, (i11 & 32) != 0 ? 0 : i10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f25927a, bVar.f25927a) && this.f25928b == bVar.f25928b && Intrinsics.a(this.f25929c, bVar.f25929c) && Intrinsics.a(this.f25930d, bVar.f25930d) && this.f25931e == bVar.f25931e && this.f25932f == bVar.f25932f;
    }

    public final int hashCode() {
        int iHashCode = this.f25927a.hashCode() * 31;
        IngressKind ingressKind = this.f25928b;
        int iHashCode2 = (iHashCode + (ingressKind == null ? 0 : ingressKind.hashCode())) * 31;
        String str = this.f25929c;
        return Integer.hashCode(this.f25932f) + B.l.h(this.f25931e, p183l7.i.a((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f25930d), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IngressRecord(id=");
        sb2.append(this.f25927a);
        sb2.append(", kind=");
        sb2.append(this.f25928b);
        sb2.append(", action=");
        sb2.append(this.f25929c);
        sb2.append(", payload=");
        sb2.append(this.f25930d);
        sb2.append(", createdAtMs=");
        sb2.append(this.f25931e);
        sb2.append(", attemptCount=");
        return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f25932f, ')');
    }
}
