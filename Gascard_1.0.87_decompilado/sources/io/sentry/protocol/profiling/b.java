package io.sentry.protocol.profiling;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEventType;
import io.sentry.rrweb.f;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements I {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10166a;

    public /* synthetic */ b(int i6) {
        this.f10166a = i6;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.protocol.profiling.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.sentry.protocol.profiling.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.sentry.rrweb.i, java.lang.Object] */
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        boolean z3;
        char c6;
        HashMap hashMap = null;
        switch (this.f10166a) {
            case 0:
                objectReader.d();
                ?? obj = new Object();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M6 = objectReader.M();
                    M6.getClass();
                    switch (M6.hashCode()) {
                        case -1562235024:
                            if (M6.equals("thread_id")) {
                                z3 = false;
                                break;
                            }
                            break;
                        case 55126294:
                            if (M6.equals("timestamp")) {
                                z3 = true;
                                break;
                            }
                            break;
                        case 1302676018:
                            if (M6.equals("stack_id")) {
                                z3 = 2;
                                break;
                            }
                            break;
                    }
                    z3 = -1;
                    switch (z3) {
                        case false:
                            obj.f10169M = objectReader.z();
                            break;
                        case true:
                            obj.f10167H = objectReader.nextDouble();
                            break;
                        case true:
                            obj.f10168L = objectReader.nextInt();
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M6);
                            break;
                    }
                }
                obj.f10170Q = hashMap;
                objectReader.f();
                return obj;
            case 1:
                objectReader.d();
                ?? obj2 = new Object();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M7 = objectReader.M();
                    M7.getClass();
                    if (!M7.equals("priority")) {
                        if (!M7.equals("name")) {
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M7);
                        } else {
                            obj2.f10171H = objectReader.z();
                        }
                    } else {
                        obj2.f10172L = objectReader.nextInt();
                    }
                }
                obj2.f10173M = hashMap;
                objectReader.f();
                return obj2;
            case 2:
                return RRWebEventType.values()[objectReader.nextInt()];
            case 3:
                return io.sentry.rrweb.c.values()[objectReader.nextInt()];
            case 4:
                return f.values()[objectReader.nextInt()];
            default:
                objectReader.d();
                ?? obj3 = new Object();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M8 = objectReader.M();
                    M8.getClass();
                    switch (M8.hashCode()) {
                        case 120:
                            if (M8.equals("x")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case 121:
                            if (M8.equals("y")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case 3355:
                            if (M8.equals(User.JsonKeys.ID)) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case 665490880:
                            if (M8.equals("timeOffset")) {
                                c6 = 3;
                                break;
                            }
                            break;
                    }
                    c6 = 65535;
                    switch (c6) {
                        case 0:
                            obj3.f10271L = objectReader.nextFloat();
                            break;
                        case 1:
                            obj3.f10272M = objectReader.nextFloat();
                            break;
                        case 2:
                            obj3.f10270H = objectReader.nextInt();
                            break;
                        case 3:
                            obj3.f10273Q = objectReader.nextLong();
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M8);
                            break;
                    }
                }
                obj3.f10274X = hashMap;
                objectReader.f();
                return obj3;
        }
    }
}
