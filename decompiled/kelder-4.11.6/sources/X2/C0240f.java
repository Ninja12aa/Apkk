package X2;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.nio.charset.Charset;
import java.util.Map;

/* renamed from: X2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0240f implements ObjectEncoder {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C0240f f3807b = new C0240f(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C0240f f3808c = new C0240f(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3809a;

    public /* synthetic */ C0240f(int i5) {
        this.f3809a = i5;
    }

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        switch (this.f3809a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
                Charset charset = C0246g.f3820f;
                objectEncoderContext2.add(C0246g.f3821g, entry.getKey());
                objectEncoderContext2.add(C0246g.f3822h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
