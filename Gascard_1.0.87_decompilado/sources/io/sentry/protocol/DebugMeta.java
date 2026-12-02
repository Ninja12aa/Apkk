package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryOptions;
import io.sentry.T;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class DebugMeta implements T {

    /* renamed from: H, reason: collision with root package name */
    public n f10003H;

    /* renamed from: L, reason: collision with root package name */
    public List f10004L;

    /* renamed from: M, reason: collision with root package name */
    public HashMap f10005M;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    public static DebugMeta a(DebugMeta debugMeta, SentryOptions sentryOptions) {
        boolean z3;
        ArrayList arrayList = new ArrayList();
        if (sentryOptions.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(sentryOptions.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : sentryOptions.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (debugMeta == 0 && arrayList.isEmpty()) {
            return null;
        }
        if (debugMeta == 0) {
            debugMeta = new Object();
        }
        if (!arrayList.isEmpty()) {
            if (debugMeta.f10004L == null) {
                debugMeta.b(new ArrayList());
            }
            List list = debugMeta.f10004L;
            if (list != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DebugImage debugImage3 = (DebugImage) it.next();
                    Iterator it2 = list.iterator();
                    while (true) {
                        z3 = true;
                        if (!it2.hasNext()) {
                            break;
                        }
                        DebugImage debugImage4 = (DebugImage) it2.next();
                        if (DebugImage.PROGUARD.equals(debugImage3.getType())) {
                            z3 = DebugImage.PROGUARD.equals(debugImage4.getType());
                        } else if (!DebugImage.JVM.equals(debugImage3.getType()) || !DebugImage.JVM.equals(debugImage4.getType()) || debugImage3.getDebugId() == null || !debugImage3.getDebugId().equals(debugImage4.getDebugId())) {
                            z3 = false;
                        }
                        if (z3) {
                            z3 = false;
                            break;
                        }
                    }
                    if (z3) {
                        list.add(debugImage3);
                    }
                }
            }
        }
        return debugMeta;
    }

    public final void b(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        this.f10004L = arrayList;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10003H != null) {
            objectWriter.H("sdk_info").v(iLogger, this.f10003H);
        }
        if (this.f10004L != null) {
            objectWriter.H("images").v(iLogger, this.f10004L);
        }
        HashMap hashMap = this.f10005M;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10005M.get(str));
            }
        }
        objectWriter.f();
    }
}
