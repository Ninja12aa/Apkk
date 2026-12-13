package defpackage;

import Z6.w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.k;
import r2.AbstractC1198l;
import r7.C1217d;
import r7.C1218e;
import r7.C1219f;
import r7.g;
import r7.j;
import r7.n;
import r7.o;
import r7.q;
import r7.r;
import r7.s;
import r7.t;
import r7.v;
import u7.EnumC1305M;
import u7.EnumC1320j;
import u7.EnumC1327q;
import u7.EnumC1331u;
import u7.EnumC1332v;

/* loaded from: classes.dex */
public class f extends w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11836d;

    public /* synthetic */ f(int i9) {
        this.f11836d = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v47, types: [r7.o[]] */
    /* JADX WARN: Type inference failed for: r2v48, types: [r7.q[]] */
    /* JADX WARN: Type inference failed for: r6v10, types: [r7.o] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [r7.q] */
    @Override // Z6.w
    public Object f(byte b9, ByteBuffer byteBuffer) {
        Object gVar;
        Object sVar;
        Object obj;
        switch (this.f11836d) {
            case 0:
                if (b9 != -127) {
                    if (b9 != -126) {
                        break;
                    } else {
                        Object e9 = e(byteBuffer);
                        List list = e9 instanceof List ? (List) e9 : null;
                        if (list != null) {
                            break;
                        }
                    }
                } else {
                    Object e10 = e(byteBuffer);
                    List list2 = e10 instanceof List ? (List) e10 : null;
                    if (list2 != null) {
                        break;
                    }
                }
                break;
            case 1:
                int i9 = 0;
                if (b9 != -127) {
                    if (b9 != -126) {
                        if (b9 != -125) {
                            if (b9 != -124) {
                                if (b9 != -123) {
                                    if (b9 != -122) {
                                        if (b9 != -121) {
                                            if (b9 != -120) {
                                                if (b9 != -119) {
                                                    if (b9 != -118) {
                                                        if (b9 != -117) {
                                                            if (b9 != -116) {
                                                                if (b9 != -115) {
                                                                    break;
                                                                } else {
                                                                    Object e11 = e(byteBuffer);
                                                                    List list3 = e11 instanceof List ? (List) e11 : null;
                                                                    if (list3 != null) {
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                Object e12 = e(byteBuffer);
                                                                List list4 = e12 instanceof List ? (List) e12 : null;
                                                                if (list4 != null) {
                                                                    Object obj2 = list4.get(0);
                                                                    k.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                                                                    long longValue = ((Long) obj2).longValue();
                                                                    Object obj3 = list4.get(1);
                                                                    k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                                                                    long longValue2 = ((Long) obj3).longValue();
                                                                    String str = (String) list4.get(2);
                                                                    String str2 = (String) list4.get(3);
                                                                    Object obj4 = list4.get(4);
                                                                    k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    gVar = new g(longValue, longValue2, str, str2, ((Boolean) obj4).booleanValue(), (Long) list4.get(5), (Long) list4.get(6), (Long) list4.get(7), (String) list4.get(8));
                                                                }
                                                            }
                                                        } else {
                                                            Object e13 = e(byteBuffer);
                                                            List list5 = e13 instanceof List ? (List) e13 : null;
                                                            if (list5 != null) {
                                                                Object obj5 = list5.get(0);
                                                                k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                                                                String str3 = (String) obj5;
                                                                Object obj6 = list5.get(1);
                                                                k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                                                                String str4 = (String) obj6;
                                                                Object obj7 = list5.get(2);
                                                                k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                                                                String str5 = (String) obj7;
                                                                Object obj8 = list5.get(3);
                                                                k.d(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                                                                gVar = new C1218e(str3, str4, str5, ((Boolean) obj8).booleanValue(), (Long) list5.get(4), (Long) list5.get(5), (Long) list5.get(6), (String) list5.get(7));
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        Object e14 = e(byteBuffer);
                                                        List list6 = e14 instanceof List ? (List) e14 : null;
                                                        if (list6 != null) {
                                                            Object obj9 = list6.get(0);
                                                            k.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                                                            long longValue3 = ((Long) obj9).longValue();
                                                            Object obj10 = list6.get(1);
                                                            k.d(obj10, "null cannot be cast to non-null type kotlin.Long");
                                                            sVar = new s(longValue3, ((Long) obj10).longValue());
                                                        }
                                                    }
                                                } else {
                                                    Object e15 = e(byteBuffer);
                                                    List list7 = e15 instanceof List ? (List) e15 : null;
                                                    if (list7 != null) {
                                                        Object obj11 = list7.get(0);
                                                        k.d(obj11, "null cannot be cast to non-null type kotlin.Long");
                                                        long longValue4 = ((Long) obj11).longValue();
                                                        Object obj12 = list7.get(1);
                                                        k.d(obj12, "null cannot be cast to non-null type kotlin.Long");
                                                        sVar = new v(longValue4, ((Long) obj12).longValue());
                                                    }
                                                }
                                                break;
                                            } else {
                                                Object e16 = e(byteBuffer);
                                                List list8 = e16 instanceof List ? (List) e16 : null;
                                                if (list8 != null) {
                                                    Object obj13 = list8.get(0);
                                                    k.d(obj13, "null cannot be cast to non-null type kotlin.String");
                                                    q qVar = (q) list8.get(1);
                                                    Object obj14 = list8.get(2);
                                                    k.d(obj14, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                                                    break;
                                                }
                                            }
                                        } else {
                                            Object e17 = e(byteBuffer);
                                            List list9 = e17 instanceof List ? (List) e17 : null;
                                            if (list9 != null) {
                                                Object obj15 = list9.get(0);
                                                k.d(obj15, "null cannot be cast to non-null type kotlin.Long");
                                                break;
                                            }
                                        }
                                    } else {
                                        Object e18 = e(byteBuffer);
                                        List list10 = e18 instanceof List ? (List) e18 : null;
                                        if (list10 != null) {
                                            break;
                                        }
                                    }
                                } else {
                                    Object e19 = e(byteBuffer);
                                    List list11 = e19 instanceof List ? (List) e19 : null;
                                    if (list11 != null) {
                                        Object obj16 = list11.get(0);
                                        k.d(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                                        break;
                                    }
                                }
                            } else {
                                Object e20 = e(byteBuffer);
                                List list12 = e20 instanceof List ? (List) e20 : null;
                                if (list12 != null) {
                                    Object obj17 = list12.get(0);
                                    k.d(obj17, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.PlatformPlaybackState");
                                    break;
                                }
                            }
                        } else {
                            Object e21 = e(byteBuffer);
                            List list13 = e21 instanceof List ? (List) e21 : null;
                            if (list13 != null) {
                                Object obj18 = list13.get(0);
                                k.d(obj18, "null cannot be cast to non-null type kotlin.Long");
                                long longValue5 = ((Long) obj18).longValue();
                                Object obj19 = list13.get(1);
                                k.d(obj19, "null cannot be cast to non-null type kotlin.Long");
                                long longValue6 = ((Long) obj19).longValue();
                                Object obj20 = list13.get(2);
                                k.d(obj20, "null cannot be cast to non-null type kotlin.Long");
                                long longValue7 = ((Long) obj20).longValue();
                                Object obj21 = list13.get(3);
                                k.d(obj21, "null cannot be cast to non-null type kotlin.Long");
                                break;
                            }
                        }
                    } else {
                        Long l = (Long) e(byteBuffer);
                        if (l != null) {
                            int longValue8 = (int) l.longValue();
                            o.f15794b.getClass();
                            ?? values = o.values();
                            int length = values.length;
                            while (i9 < length) {
                                obj = values[i9];
                                if (obj.f15801a != longValue8) {
                                    i9++;
                                }
                            }
                            break;
                        }
                    }
                } else {
                    Long l8 = (Long) e(byteBuffer);
                    if (l8 != null) {
                        int longValue9 = (int) l8.longValue();
                        q.f15802b.getClass();
                        ?? values2 = q.values();
                        int length2 = values2.length;
                        while (i9 < length2) {
                            obj = values2[i9];
                            if (obj.f15804a != longValue9) {
                                i9++;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                int i10 = 0;
                if (b9 != -127) {
                    if (b9 != -126) {
                        if (b9 != -125) {
                            if (b9 != -124) {
                                if (b9 != -123) {
                                    break;
                                } else {
                                    Long l9 = (Long) e(byteBuffer);
                                    if (l9 != null) {
                                        int longValue10 = (int) l9.longValue();
                                        EnumC1331u.f16704b.getClass();
                                        EnumC1331u[] values3 = EnumC1331u.values();
                                        int length3 = values3.length;
                                        while (i10 < length3) {
                                            EnumC1331u enumC1331u = values3[i10];
                                            if (enumC1331u.f16706a == longValue10) {
                                                break;
                                            } else {
                                                i10++;
                                            }
                                        }
                                        break;
                                    }
                                }
                            } else {
                                Long l10 = (Long) e(byteBuffer);
                                if (l10 != null) {
                                    int longValue11 = (int) l10.longValue();
                                    EnumC1305M.f16598b.getClass();
                                    EnumC1305M[] values4 = EnumC1305M.values();
                                    int length4 = values4.length;
                                    while (i10 < length4) {
                                        EnumC1305M enumC1305M = values4[i10];
                                        if (enumC1305M.f16607a == longValue11) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                    break;
                                }
                            }
                        } else {
                            Long l11 = (Long) e(byteBuffer);
                            if (l11 != null) {
                                int longValue12 = (int) l11.longValue();
                                EnumC1332v.f16707b.getClass();
                                EnumC1332v[] values5 = EnumC1332v.values();
                                int length5 = values5.length;
                                while (i10 < length5) {
                                    EnumC1332v enumC1332v = values5[i10];
                                    if (enumC1332v.f16710a == longValue12) {
                                        break;
                                    } else {
                                        i10++;
                                    }
                                }
                                break;
                            }
                        }
                    } else {
                        Long l12 = (Long) e(byteBuffer);
                        if (l12 != null) {
                            int longValue13 = (int) l12.longValue();
                            EnumC1320j.f16672b.getClass();
                            EnumC1320j[] values6 = EnumC1320j.values();
                            int length6 = values6.length;
                            while (i10 < length6) {
                                EnumC1320j enumC1320j = values6[i10];
                                if (enumC1320j.f16680a == longValue13) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            break;
                        }
                    }
                } else {
                    Long l13 = (Long) e(byteBuffer);
                    if (l13 != null) {
                        int longValue14 = (int) l13.longValue();
                        EnumC1327q.f16693b.getClass();
                        EnumC1327q[] values7 = EnumC1327q.values();
                        int length7 = values7.length;
                        while (i10 < length7) {
                            EnumC1327q enumC1327q = values7[i10];
                            if (enumC1327q.f16699a == longValue14) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                        break;
                    }
                }
                break;
        }
        return super.f(b9, byteBuffer);
    }

    @Override // Z6.w
    public void k(ByteArrayOutputStream stream, Object obj) {
        switch (this.f11836d) {
            case 0:
                k.f(stream, "stream");
                if (!(obj instanceof b)) {
                    if (!(obj instanceof a)) {
                        super.k(stream, obj);
                        break;
                    } else {
                        stream.write(130);
                        k(stream, AbstractC1198l.m(((a) obj).f8249a));
                        break;
                    }
                } else {
                    stream.write(129);
                    k(stream, AbstractC1198l.m(((b) obj).f9297a));
                    break;
                }
            case 1:
                k.f(stream, "stream");
                if (!(obj instanceof q)) {
                    if (!(obj instanceof o)) {
                        if (!(obj instanceof j)) {
                            if (!(obj instanceof t)) {
                                if (!(obj instanceof r7.k)) {
                                    if (!(obj instanceof C1217d)) {
                                        if (!(obj instanceof r)) {
                                            if (!(obj instanceof C1219f)) {
                                                if (!(obj instanceof v)) {
                                                    if (!(obj instanceof s)) {
                                                        if (!(obj instanceof C1218e)) {
                                                            if (!(obj instanceof g)) {
                                                                if (!(obj instanceof n)) {
                                                                    super.k(stream, obj);
                                                                    break;
                                                                } else {
                                                                    stream.write(141);
                                                                    k(stream, AbstractC1198l.m(((n) obj).f15793a));
                                                                    break;
                                                                }
                                                            } else {
                                                                stream.write(140);
                                                                k(stream, ((g) obj).a());
                                                                break;
                                                            }
                                                        } else {
                                                            stream.write(139);
                                                            k(stream, ((C1218e) obj).a());
                                                            break;
                                                        }
                                                    } else {
                                                        stream.write(138);
                                                        k(stream, ((s) obj).a());
                                                        break;
                                                    }
                                                } else {
                                                    stream.write(137);
                                                    k(stream, ((v) obj).a());
                                                    break;
                                                }
                                            } else {
                                                stream.write(136);
                                                k(stream, ((C1219f) obj).a());
                                                break;
                                            }
                                        } else {
                                            stream.write(135);
                                            k(stream, AbstractC1198l.m(Long.valueOf(((r) obj).f15805a)));
                                            break;
                                        }
                                    } else {
                                        stream.write(134);
                                        k(stream, AbstractC1198l.m(((C1217d) obj).f15758a));
                                        break;
                                    }
                                } else {
                                    stream.write(133);
                                    k(stream, AbstractC1198l.m(Boolean.valueOf(((r7.k) obj).f15790a)));
                                    break;
                                }
                            } else {
                                stream.write(132);
                                k(stream, AbstractC1198l.m(((t) obj).f15808a));
                                break;
                            }
                        } else {
                            stream.write(131);
                            k(stream, ((j) obj).a());
                            break;
                        }
                    } else {
                        stream.write(130);
                        k(stream, Long.valueOf(((o) obj).f15801a));
                        break;
                    }
                } else {
                    stream.write(129);
                    k(stream, Long.valueOf(((q) obj).f15804a));
                    break;
                }
            default:
                k.f(stream, "stream");
                if (!(obj instanceof EnumC1327q)) {
                    if (!(obj instanceof EnumC1320j)) {
                        if (!(obj instanceof EnumC1332v)) {
                            if (!(obj instanceof EnumC1305M)) {
                                if (!(obj instanceof EnumC1331u)) {
                                    super.k(stream, obj);
                                    break;
                                } else {
                                    stream.write(133);
                                    k(stream, Long.valueOf(((EnumC1331u) obj).f16706a));
                                    break;
                                }
                            } else {
                                stream.write(132);
                                k(stream, Long.valueOf(((EnumC1305M) obj).f16607a));
                                break;
                            }
                        } else {
                            stream.write(131);
                            k(stream, Long.valueOf(((EnumC1332v) obj).f16710a));
                            break;
                        }
                    } else {
                        stream.write(130);
                        k(stream, Long.valueOf(((EnumC1320j) obj).f16680a));
                        break;
                    }
                } else {
                    stream.write(129);
                    k(stream, Long.valueOf(((EnumC1327q) obj).f16699a));
                    break;
                }
        }
    }
}
