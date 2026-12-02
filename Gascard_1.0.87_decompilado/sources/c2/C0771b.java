package c2;

import B.AbstractC0025m0;
import android.content.Context;
import k2.InterfaceC1369a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0771b extends AbstractC0773d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6422a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1369a f6423b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1369a f6424c;

    /* renamed from: d, reason: collision with root package name */
    public final String f6425d;

    public C0771b(Context context, InterfaceC1369a interfaceC1369a, InterfaceC1369a interfaceC1369a2, String str) {
        if (context != null) {
            this.f6422a = context;
            if (interfaceC1369a != null) {
                this.f6423b = interfaceC1369a;
                if (interfaceC1369a2 != null) {
                    this.f6424c = interfaceC1369a2;
                    if (str != null) {
                        this.f6425d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0773d) {
            C0771b c0771b = (C0771b) ((AbstractC0773d) obj);
            if (this.f6422a.equals(c0771b.f6422a) && this.f6423b.equals(c0771b.f6423b) && this.f6424c.equals(c0771b.f6424c) && this.f6425d.equals(c0771b.f6425d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f6422a.hashCode() ^ 1000003) * 1000003) ^ this.f6423b.hashCode()) * 1000003) ^ this.f6424c.hashCode()) * 1000003) ^ this.f6425d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f6422a);
        sb.append(", wallClock=");
        sb.append(this.f6423b);
        sb.append(", monotonicClock=");
        sb.append(this.f6424c);
        sb.append(", backendName=");
        return AbstractC0025m0.o(sb, this.f6425d, "}");
    }
}
