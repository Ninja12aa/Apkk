package j$.time.format;

import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* loaded from: classes2.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12215a;

    public /* synthetic */ h(int i6) {
        this.f12215a = i6;
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        switch (this.f12215a) {
            case 0:
                Long a7 = pVar.a(j$.time.temporal.a.INSTANT_SECONDS);
                j$.time.temporal.n nVar = pVar.f12243a;
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
                Long valueOf = nVar.e(aVar) ? Long.valueOf(nVar.v(aVar)) : null;
                int i6 = 0;
                if (a7 == null) {
                    return false;
                }
                long longValue = a7.longValue();
                int a8 = aVar.f12290b.a(valueOf != null ? valueOf.longValue() : 0L, aVar);
                if (longValue >= -62167219200L) {
                    long j6 = longValue - 253402300800L;
                    long E = j$.com.android.tools.r8.a.E(j6, 315569520000L) + 1;
                    LocalDateTime F = LocalDateTime.F(j$.com.android.tools.r8.a.D(j6, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
                    if (E > 0) {
                        sb.append('+');
                        sb.append(E);
                    }
                    sb.append(F);
                    if (F.f12123b.f12265c == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j7 = longValue + 62167219200L;
                    long j8 = j7 / 315569520000L;
                    long j9 = j7 % 315569520000L;
                    LocalDateTime F2 = LocalDateTime.F(j9 - 62167219200L, 0, ZoneOffset.UTC);
                    int length = sb.length();
                    sb.append(F2);
                    if (F2.f12123b.f12265c == 0) {
                        sb.append(":00");
                    }
                    if (j8 < 0) {
                        if (F2.f12122a.f12253a == -10000) {
                            sb.replace(length, length + 2, Long.toString(j8 - 1));
                        } else if (j9 == 0) {
                            sb.insert(length, j8);
                        } else {
                            sb.insert(length + 1, Math.abs(j8));
                        }
                    }
                }
                if (a8 > 0) {
                    sb.append('.');
                    int i7 = 100000000;
                    while (true) {
                        if (a8 > 0 || i6 % 3 != 0 || i6 < -2) {
                            int i8 = a8 / i7;
                            sb.append((char) (i8 + 48));
                            a8 -= i8 * i7;
                            i7 /= 10;
                            i6++;
                        }
                    }
                }
                sb.append('Z');
                return true;
            default:
                a aVar2 = n.f12233f;
                j$.time.temporal.n nVar2 = pVar.f12243a;
                Object k6 = nVar2.k(aVar2);
                if (k6 == null && pVar.f12245c == 0) {
                    throw new RuntimeException("Unable to extract " + aVar2 + " from temporal " + nVar2);
                }
                ZoneId zoneId = (ZoneId) k6;
                if (zoneId == null) {
                    return false;
                }
                sb.append(zoneId.getId());
                return true;
        }
    }

    public final String toString() {
        switch (this.f12215a) {
            case 0:
                return "Instant()";
            default:
                return "ZoneRegionId()";
        }
    }
}
