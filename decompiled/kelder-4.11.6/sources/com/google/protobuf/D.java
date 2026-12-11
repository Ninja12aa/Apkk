package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0630m;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class D extends AbstractC1218b {
    private final I defaultInstance;
    protected I instance;

    public D(I i5) {
        this.defaultInstance = i5;
        if (i5.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = i5.newMutableInstance();
    }

    public final void copyOnWrite() {
        if (this.instance.isMutable()) {
            return;
        }
        copyOnWriteInternal();
    }

    public void copyOnWriteInternal() {
        I newMutableInstance = this.defaultInstance.newMutableInstance();
        C1262x0.f8423c.b(newMutableInstance).a(newMutableInstance, this.instance);
        this.instance = newMutableInstance;
    }

    public final boolean isInitialized() {
        return I.isInitialized(this.instance, false);
    }

    /* renamed from: build, reason: merged with bridge method [inline-methods] */
    public final I m12build() {
        I buildPartial = buildPartial();
        if (buildPartial.isInitialized()) {
            return buildPartial;
        }
        throw AbstractC1218b.newUninitializedMessageException(buildPartial);
    }

    @Override // com.google.protobuf.InterfaceC1243n0
    public I buildPartial() {
        if (!this.instance.isMutable()) {
            return this.instance;
        }
        this.instance.makeImmutable();
        return this.instance;
    }

    /* renamed from: clear, reason: merged with bridge method [inline-methods] */
    public final D m13clear() {
        if (this.defaultInstance.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = this.defaultInstance.newMutableInstance();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1247p0
    public I getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    @Override // com.google.protobuf.AbstractC1218b
    public D internalMergeFrom(I i5) {
        return mergeFrom(i5);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public D m16clone() {
        D newBuilderForType = getDefaultInstanceForType().newBuilderForType();
        newBuilderForType.instance = buildPartial();
        return newBuilderForType;
    }

    public D mergeFrom(I i5) {
        if (getDefaultInstanceForType().equals(i5)) {
            return this;
        }
        copyOnWrite();
        I i6 = this.instance;
        C1262x0.f8423c.b(i6).a(i6, i5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1218b
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public D m19mergeFrom(byte[] bArr, int i5, int i6, C1259w c1259w) {
        copyOnWrite();
        try {
            C1262x0.f8423c.b(this.instance).h(this.instance, bArr, i5, i5 + i6, new com.google.android.gms.internal.measurement.P(c1259w));
            return this;
        } catch (X e6) {
            throw e6;
        } catch (IOException e7) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e7);
        } catch (IndexOutOfBoundsException unused) {
            throw X.g();
        }
    }

    @Override // com.google.protobuf.AbstractC1218b
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public D m18mergeFrom(byte[] bArr, int i5, int i6) {
        return m19mergeFrom(bArr, i5, i6, C1259w.a());
    }

    @Override // com.google.protobuf.AbstractC1218b
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public D m17mergeFrom(AbstractC1244o abstractC1244o, C1259w c1259w) {
        copyOnWrite();
        try {
            A0 b2 = C1262x0.f8423c.b(this.instance);
            I i5 = this.instance;
            C0630m c0630m = abstractC1244o.f8386b;
            if (c0630m == null) {
                c0630m = new C0630m(abstractC1244o);
            }
            b2.j(i5, c0630m, c1259w);
            return this;
        } catch (RuntimeException e6) {
            if (e6.getCause() instanceof IOException) {
                throw ((IOException) e6.getCause());
            }
            throw e6;
        }
    }
}
