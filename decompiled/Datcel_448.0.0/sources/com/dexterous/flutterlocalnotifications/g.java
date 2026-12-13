package com.dexterous.flutterlocalnotifications;

import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final NotificationDetails f9898a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9899b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f9900c;

    public g(NotificationDetails notificationDetails, int i9, ArrayList arrayList) {
        this.f9898a = notificationDetails;
        this.f9899b = i9;
        this.f9900c = arrayList;
    }

    public final String toString() {
        return "ForegroundServiceStartParameter{notificationData=" + this.f9898a + ", startMode=" + this.f9899b + ", foregroundServiceTypes=" + this.f9900c + '}';
    }
}
