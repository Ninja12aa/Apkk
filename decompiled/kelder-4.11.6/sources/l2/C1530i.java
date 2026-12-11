package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1530i implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1530i f10638a = new C1530i();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10639b = FieldDescriptor.of("eventTimeMs");

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10640c = FieldDescriptor.of("eventCode");

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f10641d = FieldDescriptor.of("complianceData");

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f10642e = FieldDescriptor.of("eventUptimeMs");

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f10643f = FieldDescriptor.of("sourceExtension");

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f10644g = FieldDescriptor.of("sourceExtensionJsonProto3");

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f10645h = FieldDescriptor.of("timezoneOffsetSeconds");

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f10646i = FieldDescriptor.of("networkConnectionInfo");
    public static final FieldDescriptor j = FieldDescriptor.of("experimentIds");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        t tVar = (t) ((AbstractC1520F) obj);
        objectEncoderContext2.add(f10639b, tVar.f10677a);
        objectEncoderContext2.add(f10640c, tVar.f10678b);
        objectEncoderContext2.add(f10641d, tVar.f10679c);
        objectEncoderContext2.add(f10642e, tVar.f10680d);
        objectEncoderContext2.add(f10643f, tVar.f10681e);
        objectEncoderContext2.add(f10644g, tVar.f10682f);
        objectEncoderContext2.add(f10645h, tVar.f10683g);
        objectEncoderContext2.add(f10646i, tVar.f10684h);
        objectEncoderContext2.add(j, tVar.f10685i);
    }
}
