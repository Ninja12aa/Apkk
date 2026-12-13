package j$.time;

import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.util.Objects;

/* loaded from: classes2.dex */
final class z extends ZoneId {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f13239d = 0;
    private static final long serialVersionUID = 8386373296231747096L;

    /* renamed from: b, reason: collision with root package name */
    private final String f13240b;

    /* renamed from: c, reason: collision with root package name */
    private final transient j$.time.zone.f f13241c;

    static z c0(String str, boolean z8) {
        j$.time.zone.f fVar;
        Objects.requireNonNull(str, "zoneId");
        int length = str.length();
        if (length >= 2) {
            for (int i9 = 0; i9 < length; i9++) {
                char charAt = str.charAt(i9);
                if ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && ((charAt != '/' || i9 == 0) && ((charAt < '0' || charAt > '9' || i9 == 0) && ((charAt != '~' || i9 == 0) && ((charAt != '.' || i9 == 0) && ((charAt != '_' || i9 == 0) && ((charAt != '+' || i9 == 0) && (charAt != '-' || i9 == 0))))))))) {
                    throw new c("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
                }
            }
            try {
                fVar = j$.time.zone.j.b(str, true);
            } catch (j$.time.zone.g e9) {
                if (z8) {
                    throw e9;
                }
                fVar = null;
            }
            return new z(str, fVar);
        }
        throw new c("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
    }

    z(String str, j$.time.zone.f fVar) {
        this.f13240b = str;
        this.f13241c = fVar;
    }

    @Override // j$.time.ZoneId
    public final String t() {
        return this.f13240b;
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f C() {
        j$.time.zone.f fVar = this.f13241c;
        return fVar != null ? fVar : j$.time.zone.j.b(this.f13240b, false);
    }

    private Object writeReplace() {
        return new u((byte) 7, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.ZoneId
    final void Y(ObjectOutput objectOutput) {
        objectOutput.writeByte(7);
        objectOutput.writeUTF(this.f13240b);
    }

    final void d0(DataOutput dataOutput) {
        dataOutput.writeUTF(this.f13240b);
    }
}
