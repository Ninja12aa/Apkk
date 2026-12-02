package a4;

import S3.s;
import V3.h;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0672a {

    /* renamed from: a, reason: collision with root package name */
    public static C0672a f5475a;

    public static void a(C0673b c0673b) {
        if (c0673b instanceof h) {
            h hVar = (h) c0673b;
            hVar.Y(EnumC0674c.NAME);
            Map.Entry entry = (Map.Entry) ((Iterator) hVar.c0()).next();
            hVar.e0(entry.getValue());
            hVar.e0(new s((String) entry.getKey()));
            return;
        }
        int i6 = c0673b.f5483a0;
        if (i6 == 0) {
            i6 = c0673b.b();
        }
        if (i6 == 13) {
            c0673b.f5483a0 = 9;
            return;
        }
        if (i6 == 12) {
            c0673b.f5483a0 = 8;
        } else {
            if (i6 == 14) {
                c0673b.f5483a0 = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + c0673b.R() + c0673b.E());
        }
    }
}
