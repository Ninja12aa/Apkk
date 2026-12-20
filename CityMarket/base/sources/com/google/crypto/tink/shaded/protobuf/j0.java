package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: TextFormatEscaper.java */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC2416i f21338a;

        public a(AbstractC2416i abstractC2416i) {
            this.f21338a = abstractC2416i;
        }
    }

    private j0() {
    }

    public static String a(AbstractC2416i abstractC2416i) {
        AbstractC2416i abstractC2416i2 = new a(abstractC2416i).f21338a;
        StringBuilder sb2 = new StringBuilder(abstractC2416i2.size());
        for (int i10 = 0; i10 < abstractC2416i2.size(); i10++) {
            byte b10 = abstractC2416i2.b(i10);
            if (b10 == 34) {
                sb2.append("\\\"");
            } else if (b10 == 39) {
                sb2.append("\\'");
            } else if (b10 != 92) {
                switch (b10) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b10 < 32 || b10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b10 >>> 6) & 3) + 48));
                            sb2.append((char) (((b10 >>> 3) & 7) + 48));
                            sb2.append((char) ((b10 & 7) + 48));
                        } else {
                            sb2.append((char) b10);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
