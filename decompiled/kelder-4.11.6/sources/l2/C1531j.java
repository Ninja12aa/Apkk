package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531j implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1531j f10647a = new C1531j();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10648b = FieldDescriptor.of("requestTimeMs");

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10649c = FieldDescriptor.of("requestUptimeMs");

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f10650d = FieldDescriptor.of("clientInfo");

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f10651e = FieldDescriptor.of("logSource");

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f10652f = FieldDescriptor.of("logSourceName");

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f10653g = FieldDescriptor.of("logEvent");

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f10654h = FieldDescriptor.of("qosTier");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        u uVar = (u) ((AbstractC1521G) obj);
        objectEncoderContext2.add(f10648b, uVar.f10686a);
        objectEncoderContext2.add(f10649c, uVar.f10687b);
        objectEncoderContext2.add(f10650d, uVar.f10688c);
        objectEncoderContext2.add(f10651e, uVar.f10689d);
        objectEncoderContext2.add(f10652f, uVar.f10690e);
        objectEncoderContext2.add(f10653g, uVar.f10691f);
        objectEncoderContext2.add(f10654h, K.f10609S);
    }
}
