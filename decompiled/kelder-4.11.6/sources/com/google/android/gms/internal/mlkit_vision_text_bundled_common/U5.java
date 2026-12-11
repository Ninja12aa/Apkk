package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class U5 {

    /* renamed from: c, reason: collision with root package name */
    public static final U5 f7778c = new U5();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f7780b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final L5 f7779a = new L5();

    public final X5 a(Class cls) {
        X5 w3;
        Charset charset = F5.f7706a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f7780b;
        X5 x52 = (X5) concurrentHashMap.get(cls);
        if (x52 != null) {
            return x52;
        }
        L5 l52 = this.f7779a;
        l52.getClass();
        C1166s5 c1166s5 = Y5.f7795a;
        AbstractC1208y5.class.isAssignableFrom(cls);
        W5 a3 = ((L5) l52.f7724a).a(cls);
        if ((a3.f7793d & 2) == 2) {
            C1166s5 c1166s52 = Y5.f7795a;
            C1166s5 c1166s53 = AbstractC1128n5.f7931a;
            w3 = new S5(c1166s52, a3.f7790a);
        } else {
            int i5 = T5.f7775a;
            int i6 = J5.f7719a;
            C1166s5 c1166s54 = Y5.f7795a;
            C1166s5 c1166s55 = a3.a() + (-1) != 1 ? AbstractC1128n5.f7931a : null;
            int i7 = O5.f7729a;
            w3 = R5.w(a3, c1166s54, c1166s55);
        }
        X5 x53 = (X5) concurrentHashMap.putIfAbsent(cls, w3);
        return x53 == null ? w3 : x53;
    }
}
