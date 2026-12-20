package hc;

import com.google.api.client.http.HttpStatusCodes;
import com.medallia.digital.mobilesdk.j3;
import java.util.Random;

/* loaded from: classes3.dex */
abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private static int[] f28783a = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, j3.f23712d, 131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 239, 241, 251, 257, 263, 269, 271, 277, 281, 283, 293, HttpStatusCodes.STATUS_CODE_TEMPORARY_REDIRECT, 311, 313, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, HttpStatusCodes.STATUS_CODE_UNAUTHORIZED, 409, 419, 421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 479, 487, 491, 499, HttpStatusCodes.STATUS_CODE_SERVICE_UNAVAILABLE, 509, 521, 523, 541, 547, 557, 563, 569, 571, 577, 587, 593, 599, 601, 607, 613, 617, 619, 631, 641, 643, 647, 653, 659, 661, 673, 677, 683, 691, 701, 709, 719, 727};

    static void a(int[] iArr) {
        Random random = new Random();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int[] iArr2 = f28783a;
            iArr[i10] = iArr2[random.nextInt(iArr2.length)];
        }
    }
}
