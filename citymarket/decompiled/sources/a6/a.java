package a6;

import j4.b;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import n5.p;
import org.apache.commons.io.IOUtils;
import u3.g0;

/* loaded from: classes.dex */
public abstract class a extends p.a {

    /* renamed from: b, reason: collision with root package name */
    private final String f498b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f499c;

    /* renamed from: d, reason: collision with root package name */
    private final String f500d;

    public a(String str, boolean z10, String str2) {
        this.f498b = str;
        this.f499c = z10;
        this.f500d = str2;
    }

    @Override // n5.p.a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public b d() {
        s2.a aVar = new s2.a();
        try {
            InputStream fileInputStream = this.f499c ? new FileInputStream(this.f498b) : IOUtils.toInputStream(this.f498b);
            try {
                b a10 = aVar.a(fileInputStream, this.f500d);
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return a10;
            } finally {
            }
        } catch (IOException e10) {
            g0.f34465j.t("KmlDeserializer", e10.getMessage());
            return null;
        }
    }
}
