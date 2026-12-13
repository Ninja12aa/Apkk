package e7;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r extends Z6.w {

    /* renamed from: e, reason: collision with root package name */
    public static final r f11814e = new r(0);

    /* renamed from: f, reason: collision with root package name */
    public static final r f11815f = new r(1);

    /* renamed from: g, reason: collision with root package name */
    public static final r f11816g = new r(2);

    /* renamed from: h, reason: collision with root package name */
    public static final r f11817h = new r(3);

    /* renamed from: i, reason: collision with root package name */
    public static final r f11818i = new r(4);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11819d;

    public /* synthetic */ r(int i9) {
        this.f11819d = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        C c3;
        C c9;
        switch (this.f11819d) {
            case 0:
                switch (b9) {
                    case Byte.MIN_VALUE:
                        return C0702n.a((ArrayList) e(byteBuffer));
                    case -127:
                        return B.a((ArrayList) e(byteBuffer));
                    case -126:
                        ArrayList arrayList = (ArrayList) e(byteBuffer);
                        C c10 = new C();
                        c10.f11679a = (String) arrayList.get(0);
                        c10.f11680b = (String) arrayList.get(1);
                        c3 = c10;
                        break;
                    case -125:
                        return D.a((ArrayList) e(byteBuffer));
                    case -124:
                        return E.a((ArrayList) e(byteBuffer));
                    case -123:
                        return F.a((ArrayList) e(byteBuffer));
                    case -122:
                        return G.a((ArrayList) e(byteBuffer));
                    case -121:
                        return H.a((ArrayList) e(byteBuffer));
                    case -120:
                        return I.a((ArrayList) e(byteBuffer));
                    case -119:
                        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                        J j9 = new J();
                        String str = (String) arrayList2.get(0);
                        if (str == null) {
                            throw new IllegalStateException("Nonnull field \"id\" is null.");
                        }
                        j9.f11715a = str;
                        c3 = j9;
                        break;
                    case -118:
                        return K.a((ArrayList) e(byteBuffer));
                    case -117:
                        return L.a((ArrayList) e(byteBuffer));
                    case -116:
                        return M.a((ArrayList) e(byteBuffer));
                    case -115:
                        return N.a((ArrayList) e(byteBuffer));
                    case -114:
                        return O.a((ArrayList) e(byteBuffer));
                    case -113:
                        return P.a((ArrayList) e(byteBuffer));
                    case -112:
                        return Q.a((ArrayList) e(byteBuffer));
                    case -111:
                        return S.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b9, byteBuffer);
                }
                return c3;
            case 1:
                switch (b9) {
                    case Byte.MIN_VALUE:
                        return C0702n.a((ArrayList) e(byteBuffer));
                    case -127:
                        return B.a((ArrayList) e(byteBuffer));
                    case -126:
                        ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                        C c11 = new C();
                        c11.f11679a = (String) arrayList3.get(0);
                        c11.f11680b = (String) arrayList3.get(1);
                        c9 = c11;
                        break;
                    case -125:
                        return D.a((ArrayList) e(byteBuffer));
                    case -124:
                        return E.a((ArrayList) e(byteBuffer));
                    case -123:
                        return F.a((ArrayList) e(byteBuffer));
                    case -122:
                        return G.a((ArrayList) e(byteBuffer));
                    case -121:
                        return H.a((ArrayList) e(byteBuffer));
                    case -120:
                        return I.a((ArrayList) e(byteBuffer));
                    case -119:
                        ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                        J j10 = new J();
                        String str2 = (String) arrayList4.get(0);
                        if (str2 == null) {
                            throw new IllegalStateException("Nonnull field \"id\" is null.");
                        }
                        j10.f11715a = str2;
                        c9 = j10;
                        break;
                    case -118:
                        return K.a((ArrayList) e(byteBuffer));
                    case -117:
                        return L.a((ArrayList) e(byteBuffer));
                    case -116:
                        return M.a((ArrayList) e(byteBuffer));
                    case -115:
                        return N.a((ArrayList) e(byteBuffer));
                    case -114:
                        return O.a((ArrayList) e(byteBuffer));
                    case -113:
                        return P.a((ArrayList) e(byteBuffer));
                    case -112:
                        return Q.a((ArrayList) e(byteBuffer));
                    case -111:
                        return S.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b9, byteBuffer);
                }
                return c9;
            case 2:
                switch (b9) {
                    case Byte.MIN_VALUE:
                        return E.a((ArrayList) e(byteBuffer));
                    case -127:
                        return F.a((ArrayList) e(byteBuffer));
                    case -126:
                        return K.a((ArrayList) e(byteBuffer));
                    case -125:
                        return N.a((ArrayList) e(byteBuffer));
                    case -124:
                        return O.a((ArrayList) e(byteBuffer));
                    case -123:
                        return P.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b9, byteBuffer);
                }
            case 3:
                return b9 != Byte.MIN_VALUE ? super.f(b9, byteBuffer) : M.a((ArrayList) e(byteBuffer));
            default:
                switch (b9) {
                    case Byte.MIN_VALUE:
                        return C0702n.a((ArrayList) e(byteBuffer));
                    case -127:
                        return I.a((ArrayList) e(byteBuffer));
                    case -126:
                        ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                        J j11 = new J();
                        String str3 = (String) arrayList5.get(0);
                        if (str3 == null) {
                            throw new IllegalStateException("Nonnull field \"id\" is null.");
                        }
                        j11.f11715a = str3;
                        return j11;
                    case -125:
                        return K.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b9, byteBuffer);
                }
        }
    }

    @Override // Z6.w
    public final void k(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        switch (this.f11819d) {
            case 0:
                if (!(obj instanceof C0702n)) {
                    if (!(obj instanceof B)) {
                        if (!(obj instanceof C)) {
                            if (!(obj instanceof D)) {
                                if (!(obj instanceof E)) {
                                    if (!(obj instanceof F)) {
                                        if (!(obj instanceof G)) {
                                            if (!(obj instanceof H)) {
                                                if (!(obj instanceof I)) {
                                                    if (!(obj instanceof J)) {
                                                        if (!(obj instanceof K)) {
                                                            if (!(obj instanceof L)) {
                                                                if (!(obj instanceof M)) {
                                                                    if (!(obj instanceof N)) {
                                                                        if (!(obj instanceof O)) {
                                                                            if (!(obj instanceof P)) {
                                                                                if (!(obj instanceof Q)) {
                                                                                    if (!(obj instanceof S)) {
                                                                                        super.k(byteArrayOutputStream, obj);
                                                                                        break;
                                                                                    } else {
                                                                                        byteArrayOutputStream.write(145);
                                                                                        k(byteArrayOutputStream, ((S) obj).b());
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    byteArrayOutputStream.write(144);
                                                                                    Q q4 = (Q) obj;
                                                                                    q4.getClass();
                                                                                    ArrayList arrayList = new ArrayList(4);
                                                                                    arrayList.add(q4.f11742a);
                                                                                    arrayList.add(q4.f11743b);
                                                                                    arrayList.add(q4.f11744c);
                                                                                    arrayList.add(q4.f11745d);
                                                                                    k(byteArrayOutputStream, arrayList);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                byteArrayOutputStream.write(143);
                                                                                k(byteArrayOutputStream, ((P) obj).b());
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            byteArrayOutputStream.write(142);
                                                                            k(byteArrayOutputStream, ((O) obj).b());
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        byteArrayOutputStream.write(141);
                                                                        k(byteArrayOutputStream, ((N) obj).b());
                                                                        break;
                                                                    }
                                                                } else {
                                                                    byteArrayOutputStream.write(140);
                                                                    k(byteArrayOutputStream, ((M) obj).b());
                                                                    break;
                                                                }
                                                            } else {
                                                                byteArrayOutputStream.write(139);
                                                                L l = (L) obj;
                                                                l.getClass();
                                                                ArrayList arrayList2 = new ArrayList(3);
                                                                arrayList2.add(l.f11718a);
                                                                arrayList2.add(l.f11719b);
                                                                arrayList2.add(l.f11720c);
                                                                k(byteArrayOutputStream, arrayList2);
                                                                break;
                                                            }
                                                        } else {
                                                            byteArrayOutputStream.write(138);
                                                            k(byteArrayOutputStream, ((K) obj).b());
                                                            break;
                                                        }
                                                    } else {
                                                        byteArrayOutputStream.write(137);
                                                        J j9 = (J) obj;
                                                        j9.getClass();
                                                        ArrayList arrayList3 = new ArrayList(1);
                                                        arrayList3.add(j9.f11715a);
                                                        k(byteArrayOutputStream, arrayList3);
                                                        break;
                                                    }
                                                } else {
                                                    byteArrayOutputStream.write(136);
                                                    k(byteArrayOutputStream, ((I) obj).b());
                                                    break;
                                                }
                                            } else {
                                                byteArrayOutputStream.write(135);
                                                k(byteArrayOutputStream, ((H) obj).b());
                                                break;
                                            }
                                        } else {
                                            byteArrayOutputStream.write(134);
                                            k(byteArrayOutputStream, ((G) obj).b());
                                            break;
                                        }
                                    } else {
                                        byteArrayOutputStream.write(133);
                                        k(byteArrayOutputStream, ((F) obj).b());
                                        break;
                                    }
                                } else {
                                    byteArrayOutputStream.write(132);
                                    k(byteArrayOutputStream, ((E) obj).b());
                                    break;
                                }
                            } else {
                                byteArrayOutputStream.write(131);
                                k(byteArrayOutputStream, ((D) obj).b());
                                break;
                            }
                        } else {
                            byteArrayOutputStream.write(130);
                            C c3 = (C) obj;
                            c3.getClass();
                            ArrayList arrayList4 = new ArrayList(2);
                            arrayList4.add(c3.f11679a);
                            arrayList4.add(c3.f11680b);
                            k(byteArrayOutputStream, arrayList4);
                            break;
                        }
                    } else {
                        byteArrayOutputStream.write(129);
                        B b9 = (B) obj;
                        b9.getClass();
                        ArrayList arrayList5 = new ArrayList(2);
                        int i9 = b9.f11677a;
                        arrayList5.add(i9 == 0 ? null : Integer.valueOf(B.j.d(i9)));
                        arrayList5.add(b9.f11678b);
                        k(byteArrayOutputStream, arrayList5);
                        break;
                    }
                } else {
                    byteArrayOutputStream.write(128);
                    k(byteArrayOutputStream, ((C0702n) obj).b());
                    break;
                }
            case 1:
                if (!(obj instanceof C0702n)) {
                    if (!(obj instanceof B)) {
                        if (!(obj instanceof C)) {
                            if (!(obj instanceof D)) {
                                if (!(obj instanceof E)) {
                                    if (!(obj instanceof F)) {
                                        if (!(obj instanceof G)) {
                                            if (!(obj instanceof H)) {
                                                if (!(obj instanceof I)) {
                                                    if (!(obj instanceof J)) {
                                                        if (!(obj instanceof K)) {
                                                            if (!(obj instanceof L)) {
                                                                if (!(obj instanceof M)) {
                                                                    if (!(obj instanceof N)) {
                                                                        if (!(obj instanceof O)) {
                                                                            if (!(obj instanceof P)) {
                                                                                if (!(obj instanceof Q)) {
                                                                                    if (!(obj instanceof S)) {
                                                                                        super.k(byteArrayOutputStream, obj);
                                                                                        break;
                                                                                    } else {
                                                                                        byteArrayOutputStream.write(145);
                                                                                        k(byteArrayOutputStream, ((S) obj).b());
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    byteArrayOutputStream.write(144);
                                                                                    Q q5 = (Q) obj;
                                                                                    q5.getClass();
                                                                                    ArrayList arrayList6 = new ArrayList(4);
                                                                                    arrayList6.add(q5.f11742a);
                                                                                    arrayList6.add(q5.f11743b);
                                                                                    arrayList6.add(q5.f11744c);
                                                                                    arrayList6.add(q5.f11745d);
                                                                                    k(byteArrayOutputStream, arrayList6);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                byteArrayOutputStream.write(143);
                                                                                k(byteArrayOutputStream, ((P) obj).b());
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            byteArrayOutputStream.write(142);
                                                                            k(byteArrayOutputStream, ((O) obj).b());
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        byteArrayOutputStream.write(141);
                                                                        k(byteArrayOutputStream, ((N) obj).b());
                                                                        break;
                                                                    }
                                                                } else {
                                                                    byteArrayOutputStream.write(140);
                                                                    k(byteArrayOutputStream, ((M) obj).b());
                                                                    break;
                                                                }
                                                            } else {
                                                                byteArrayOutputStream.write(139);
                                                                L l8 = (L) obj;
                                                                l8.getClass();
                                                                ArrayList arrayList7 = new ArrayList(3);
                                                                arrayList7.add(l8.f11718a);
                                                                arrayList7.add(l8.f11719b);
                                                                arrayList7.add(l8.f11720c);
                                                                k(byteArrayOutputStream, arrayList7);
                                                                break;
                                                            }
                                                        } else {
                                                            byteArrayOutputStream.write(138);
                                                            k(byteArrayOutputStream, ((K) obj).b());
                                                            break;
                                                        }
                                                    } else {
                                                        byteArrayOutputStream.write(137);
                                                        J j10 = (J) obj;
                                                        j10.getClass();
                                                        ArrayList arrayList8 = new ArrayList(1);
                                                        arrayList8.add(j10.f11715a);
                                                        k(byteArrayOutputStream, arrayList8);
                                                        break;
                                                    }
                                                } else {
                                                    byteArrayOutputStream.write(136);
                                                    k(byteArrayOutputStream, ((I) obj).b());
                                                    break;
                                                }
                                            } else {
                                                byteArrayOutputStream.write(135);
                                                k(byteArrayOutputStream, ((H) obj).b());
                                                break;
                                            }
                                        } else {
                                            byteArrayOutputStream.write(134);
                                            k(byteArrayOutputStream, ((G) obj).b());
                                            break;
                                        }
                                    } else {
                                        byteArrayOutputStream.write(133);
                                        k(byteArrayOutputStream, ((F) obj).b());
                                        break;
                                    }
                                } else {
                                    byteArrayOutputStream.write(132);
                                    k(byteArrayOutputStream, ((E) obj).b());
                                    break;
                                }
                            } else {
                                byteArrayOutputStream.write(131);
                                k(byteArrayOutputStream, ((D) obj).b());
                                break;
                            }
                        } else {
                            byteArrayOutputStream.write(130);
                            C c9 = (C) obj;
                            c9.getClass();
                            ArrayList arrayList9 = new ArrayList(2);
                            arrayList9.add(c9.f11679a);
                            arrayList9.add(c9.f11680b);
                            k(byteArrayOutputStream, arrayList9);
                            break;
                        }
                    } else {
                        byteArrayOutputStream.write(129);
                        B b10 = (B) obj;
                        b10.getClass();
                        ArrayList arrayList10 = new ArrayList(2);
                        int i10 = b10.f11677a;
                        arrayList10.add(i10 == 0 ? null : Integer.valueOf(B.j.d(i10)));
                        arrayList10.add(b10.f11678b);
                        k(byteArrayOutputStream, arrayList10);
                        break;
                    }
                } else {
                    byteArrayOutputStream.write(128);
                    k(byteArrayOutputStream, ((C0702n) obj).b());
                    break;
                }
            case 2:
                if (!(obj instanceof E)) {
                    if (!(obj instanceof F)) {
                        if (!(obj instanceof K)) {
                            if (!(obj instanceof N)) {
                                if (!(obj instanceof O)) {
                                    if (!(obj instanceof P)) {
                                        super.k(byteArrayOutputStream, obj);
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(133);
                                        k(byteArrayOutputStream, ((P) obj).b());
                                        break;
                                    }
                                } else {
                                    byteArrayOutputStream.write(132);
                                    k(byteArrayOutputStream, ((O) obj).b());
                                    break;
                                }
                            } else {
                                byteArrayOutputStream.write(131);
                                k(byteArrayOutputStream, ((N) obj).b());
                                break;
                            }
                        } else {
                            byteArrayOutputStream.write(130);
                            k(byteArrayOutputStream, ((K) obj).b());
                            break;
                        }
                    } else {
                        byteArrayOutputStream.write(129);
                        k(byteArrayOutputStream, ((F) obj).b());
                        break;
                    }
                } else {
                    byteArrayOutputStream.write(128);
                    k(byteArrayOutputStream, ((E) obj).b());
                    break;
                }
            case 3:
                if (!(obj instanceof M)) {
                    super.k(byteArrayOutputStream, obj);
                    break;
                } else {
                    byteArrayOutputStream.write(128);
                    k(byteArrayOutputStream, ((M) obj).b());
                    break;
                }
            default:
                if (!(obj instanceof C0702n)) {
                    if (!(obj instanceof I)) {
                        if (!(obj instanceof J)) {
                            if (!(obj instanceof K)) {
                                super.k(byteArrayOutputStream, obj);
                                break;
                            } else {
                                byteArrayOutputStream.write(131);
                                k(byteArrayOutputStream, ((K) obj).b());
                                break;
                            }
                        } else {
                            byteArrayOutputStream.write(130);
                            J j11 = (J) obj;
                            j11.getClass();
                            ArrayList arrayList11 = new ArrayList(1);
                            arrayList11.add(j11.f11715a);
                            k(byteArrayOutputStream, arrayList11);
                            break;
                        }
                    } else {
                        byteArrayOutputStream.write(129);
                        k(byteArrayOutputStream, ((I) obj).b());
                        break;
                    }
                } else {
                    byteArrayOutputStream.write(128);
                    k(byteArrayOutputStream, ((C0702n) obj).b());
                    break;
                }
        }
    }
}
