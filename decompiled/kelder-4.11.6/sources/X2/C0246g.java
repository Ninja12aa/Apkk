package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0246g implements ObjectEncoderContext {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f3820f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f3821g = AbstractC0020i.g(1, FieldDescriptor.builder(Constants.KEY));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f3822h = AbstractC0020i.g(2, FieldDescriptor.builder("value"));

    /* renamed from: i, reason: collision with root package name */
    public static final C0240f f3823i = C0240f.f3807b;

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f3824a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3825b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3826c;

    /* renamed from: d, reason: collision with root package name */
    public final C0240f f3827d;

    /* renamed from: e, reason: collision with root package name */
    public final C0252h f3828e = new C0252h(this, 0);

    public C0246g(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, C0240f c0240f) {
        this.f3824a = byteArrayOutputStream;
        this.f3825b = hashMap;
        this.f3826c = hashMap2;
        this.f3827d = c0240f;
    }

    public static int g(FieldDescriptor fieldDescriptor) {
        InterfaceC0234e interfaceC0234e = (InterfaceC0234e) fieldDescriptor.getProperty(InterfaceC0234e.class);
        if (interfaceC0234e != null) {
            return ((C0210a) interfaceC0234e).f3767b;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public final void a(FieldDescriptor fieldDescriptor, double d4, boolean z2) {
        if (z2 && d4 == 0.0d) {
            return;
        }
        i((g(fieldDescriptor) << 3) | 1);
        this.f3824a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d4).array());
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d4) {
        a(fieldDescriptor, d4, true);
        return this;
    }

    public final void b(FieldDescriptor fieldDescriptor, float f6, boolean z2) {
        if (z2 && f6 == 0.0f) {
            return;
        }
        i((g(fieldDescriptor) << 3) | 5);
        this.f3824a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(f6).array());
    }

    public final void c(FieldDescriptor fieldDescriptor, Object obj, boolean z2) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z2 && charSequence.length() == 0) {
                return;
            }
            i((g(fieldDescriptor) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f3820f);
            i(bytes.length);
            this.f3824a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                c(fieldDescriptor, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                h(f3823i, fieldDescriptor, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            a(fieldDescriptor, ((Double) obj).doubleValue(), z2);
            return;
        }
        if (obj instanceof Float) {
            b(fieldDescriptor, ((Float) obj).floatValue(), z2);
            return;
        }
        if (obj instanceof Number) {
            e(fieldDescriptor, ((Number) obj).longValue(), z2);
            return;
        }
        if (obj instanceof Boolean) {
            d(fieldDescriptor, ((Boolean) obj).booleanValue() ? 1 : 0, z2);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return;
            }
            i((g(fieldDescriptor) << 3) | 2);
            i(bArr.length);
            this.f3824a.write(bArr);
            return;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.f3825b.get(obj.getClass());
        if (objectEncoder != null) {
            h(objectEncoder, fieldDescriptor, obj, z2);
            return;
        }
        ValueEncoder valueEncoder = (ValueEncoder) this.f3826c.get(obj.getClass());
        if (valueEncoder != null) {
            C0252h c0252h = this.f3828e;
            c0252h.f3841b = false;
            c0252h.f3843d = fieldDescriptor;
            c0252h.f3842c = z2;
            valueEncoder.encode(obj, c0252h);
            return;
        }
        if (obj instanceof InterfaceC0222c) {
            d(fieldDescriptor, ((InterfaceC0222c) obj).zza(), true);
        } else if (obj instanceof Enum) {
            d(fieldDescriptor, ((Enum) obj).ordinal(), true);
        } else {
            h(this.f3827d, fieldDescriptor, obj, z2);
        }
    }

    public final void d(FieldDescriptor fieldDescriptor, int i5, boolean z2) {
        if (z2 && i5 == 0) {
            return;
        }
        InterfaceC0234e interfaceC0234e = (InterfaceC0234e) fieldDescriptor.getProperty(InterfaceC0234e.class);
        if (interfaceC0234e == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        i(((C0210a) interfaceC0234e).f3767b << 3);
        i(i5);
    }

    public final void e(FieldDescriptor fieldDescriptor, long j, boolean z2) {
        if (z2 && j == 0) {
            return;
        }
        InterfaceC0234e interfaceC0234e = (InterfaceC0234e) fieldDescriptor.getProperty(InterfaceC0234e.class);
        if (interfaceC0234e == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        i(((C0210a) interfaceC0234e).f3767b << 3);
        j(j);
    }

    public final void f(Object obj) {
        if (obj == null) {
            return;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.f3825b.get(obj.getClass());
        if (objectEncoder == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        objectEncoder.encode(obj, this);
    }

    public final void h(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) {
        C0216b c0216b = new C0216b(0);
        c0216b.f3780T = 0L;
        try {
            OutputStream outputStream = this.f3824a;
            this.f3824a = c0216b;
            try {
                objectEncoder.encode(obj, this);
                this.f3824a = outputStream;
                long j = c0216b.f3780T;
                c0216b.close();
                if (z2 && j == 0) {
                    return;
                }
                i((g(fieldDescriptor) << 3) | 2);
                j(j);
                objectEncoder.encode(obj, this);
            } catch (Throwable th) {
                this.f3824a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c0216b.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void i(int i5) {
        while ((i5 & (-128)) != 0) {
            this.f3824a.write((i5 & 127) | 128);
            i5 >>>= 7;
        }
        this.f3824a.write(i5 & 127);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext inline(Object obj) {
        f(obj);
        return this;
    }

    public final void j(long j) {
        while (((-128) & j) != 0) {
            this.f3824a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f3824a.write(((int) j) & 127);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext nested(FieldDescriptor fieldDescriptor) {
        throw new EncodingException("nested() is not implemented for protobuf encoding.");
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(FieldDescriptor fieldDescriptor, float f6) {
        b(fieldDescriptor, f6, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext nested(String str) {
        nested(FieldDescriptor.of(str));
        throw null;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* synthetic */ ObjectEncoderContext add(FieldDescriptor fieldDescriptor, int i5) {
        d(fieldDescriptor, i5, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* synthetic */ ObjectEncoderContext add(FieldDescriptor fieldDescriptor, long j) {
        e(fieldDescriptor, j, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj) {
        c(fieldDescriptor, obj, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final /* synthetic */ ObjectEncoderContext add(FieldDescriptor fieldDescriptor, boolean z2) {
        d(fieldDescriptor, z2 ? 1 : 0, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, double d4) {
        a(FieldDescriptor.of(str), d4, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, int i5) {
        d(FieldDescriptor.of(str), i5, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, long j) {
        e(FieldDescriptor.of(str), j, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, Object obj) {
        c(FieldDescriptor.of(str), obj, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public final ObjectEncoderContext add(String str, boolean z2) {
        d(FieldDescriptor.of(str), z2 ? 1 : 0, true);
        return this;
    }
}
